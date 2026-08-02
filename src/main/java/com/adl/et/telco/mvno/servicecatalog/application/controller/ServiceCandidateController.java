package com.adl.et.telco.mvno.servicecatalog.application.controller;

import com.adl.et.telco.dte.mvno.plugin.tmf.application.controller.BaseResourceController;
import com.adl.et.telco.dte.mvno.plugin.tmf.application.transport.response.transformers.ResponseTransformer;
import com.adl.et.telco.dte.mvno.plugin.tmf.application.validator.RequestEntityValidator;
import com.adl.et.telco.mvno.servicecatalog.application.config.Constants;
import com.adl.et.telco.mvno.servicecatalog.application.transport.request.entities.servicecatalog.ServiceCandidateCreateRequestEntity;
import com.adl.et.telco.mvno.servicecatalog.application.transport.request.entities.servicecatalog.ServiceCandidateUpdateRequestEntity;
import com.adl.et.telco.mvno.servicecatalog.domain.entities.servicecatalog.ServiceCandidate;
import com.adl.et.telco.mvno.servicecatalog.domain.service.ServiceCandidateService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("${app.context.absolute}/" + Constants.UrlConstants.SERVICE_CANDIDATE_RESOURCE)
public class ServiceCandidateController extends BaseResourceController<ServiceCandidate,
        ServiceCandidateCreateRequestEntity,
        ServiceCandidateUpdateRequestEntity> {
    public ServiceCandidateController(ServiceCandidateService service,
                                      ResponseTransformer<ServiceCandidate> transformer,
                                      RequestEntityValidator validator) {

        super(service, transformer, validator, ServiceCandidate.class,
                ServiceCandidateUpdateRequestEntity.class);
    }
}
