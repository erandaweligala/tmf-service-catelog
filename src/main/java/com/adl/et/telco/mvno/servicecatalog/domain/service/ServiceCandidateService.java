package com.adl.et.telco.mvno.servicecatalog.domain.service;

import com.adl.et.telco.dte.mvno.plugin.tmf.domain.boundary.MergeAdaptorInterface;
import com.adl.et.telco.dte.mvno.plugin.tmf.domain.boundary.NotifierAdaptorInterface;
import com.adl.et.telco.dte.mvno.plugin.tmf.domain.boundary.ResourceRepositoryInterface;
import com.adl.et.telco.dte.mvno.plugin.tmf.domain.notification.ResourceNotificationCreator;
import com.adl.et.telco.dte.mvno.plugin.tmf.domain.processor.ResourceProcessor;
import com.adl.et.telco.dte.mvno.plugin.tmf.domain.service.BaseResourceService;
import com.adl.et.telco.dte.mvno.plugin.tmf.external.webclients.util.RestClient;
import com.adl.et.telco.mvno.servicecatalog.domain.boundary.AsyncAdaptorInterface;
import com.adl.et.telco.mvno.servicecatalog.domain.dto.*;
import com.adl.et.telco.mvno.servicecatalog.domain.entities.servicecatalog.CharacteristicSpecification;
import com.adl.et.telco.mvno.servicecatalog.domain.entities.servicecatalog.CharacteristicValueSpecification;
import com.adl.et.telco.mvno.servicecatalog.domain.entities.servicecatalog.ServiceCandidate;
import com.adl.et.telco.mvno.servicecatalog.domain.entities.servicecatalog.ServiceSpecification;
import com.adl.et.telco.mvno.servicecatalog.external.repositories.ServiceSpecificationRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletRequest;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

@Service
public class ServiceCandidateService extends BaseResourceService<ServiceCandidate> {

    @Autowired
    private RestClient restClient;

    @Value("${billing.service_create.url}")
    private String billingUrl;

    @Value("${is.enabled.billing.call}")
    private Boolean enabledBillingCreateBilling;

    @Autowired
    private ServiceSpecificationRepository serviceSpecificationRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private AsyncAdaptorInterface asyncAdaptorInterface;


    public ServiceCandidateService(ResourceRepositoryInterface<ServiceCandidate> repository,
                                   MergeAdaptorInterface mergeAdaptor,
                                   ResourceProcessor<ServiceCandidate> processor,
                                   ResourceNotificationCreator<ServiceCandidate> notificationCreator,
                                   NotifierAdaptorInterface notifier, HttpServletRequest httpServletRequest) {

        super(repository, "SERVICE_CANDIDATE", mergeAdaptor, processor, ServiceCandidate.class,
                notificationCreator, notifier, httpServletRequest);
    }

    @Override
    @SneakyThrows
    public ServiceCandidate create(ServiceCandidate entity) {
        ServiceCandidate serviceCandidate = super.create(entity);

        if (Boolean.TRUE.equals(enabledBillingCreateBilling)) {
            Wrapper wrapper = new Wrapper();
            Optional<ServiceSpecification> serviceSpecification = serviceSpecificationRepository.get(serviceCandidate.getServiceSpecification().getId());
            ServiceCatalogBilling serviceCatalogBilling = new ServiceCatalogBilling();
            serviceCatalogBilling.setName(serviceCandidate.getName());
            serviceCatalogBilling.setTmfRef(serviceCandidate.getId());
            serviceCatalogBilling.setDescription(serviceCandidate.getDescription());
            ExternalReference externalReference = new ExternalReference();
            externalReference.setType("APIId");
            if (serviceSpecification.isPresent()) {
                Optional<List<CharacteristicValueSpecification>> characteristic = serviceSpecification.get().getSpecCharacteristic()
                        .stream()
                        .filter(rs -> "ApiId".equals(rs.getName()) && Objects.nonNull(rs.getCharacteristicValueSpecification()))
                        .map(CharacteristicSpecification::getCharacteristicValueSpecification)
                        .findFirst();
                characteristic.ifPresent(characteristicValueSpecifications -> externalReference.setValue(checkNull(characteristicValueSpecifications.get(0).getValue())));
            }
            serviceCatalogBilling.setExternalReference(externalReference);
            RequestHeader requestHeader = new RequestHeader();
            requestHeader.setRequestId(UUID.randomUUID().toString());
            requestHeader.setTenantId("1");
            requestHeader.setUserId("system-user");
            requestHeader.setChannel("ProductCatalog");
            requestHeader.setTimestamp(LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE));
            wrapper.setRequestBody(serviceCatalogBilling);
            wrapper.setRequestHeader(requestHeader);

            serviceCatalogBilling.setExternalReference(externalReference);
            String requestObject = objectMapper.writeValueAsString(wrapper);
            asyncAdaptorInterface.runAsync(() ->
                    restClient.postRequest(billingUrl, requestObject, addHeaders(), BillingCreationResponseWrapper.class));

        }

        return serviceCandidate;
    }

    private String checkNull(Object val) {
        return Objects.nonNull(val) ? val.toString() : null;
    }

    private HttpHeaders addHeaders() {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        return headers;
    }
}
