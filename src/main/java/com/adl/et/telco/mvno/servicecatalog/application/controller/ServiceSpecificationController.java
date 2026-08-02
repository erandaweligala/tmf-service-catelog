package com.adl.et.telco.mvno.servicecatalog.application.controller;

import com.adl.et.telco.dte.mvno.plugin.tmf.application.controller.BaseResourceController;
import com.adl.et.telco.dte.mvno.plugin.tmf.application.transport.response.transformers.ResponseTransformer;
import com.adl.et.telco.dte.mvno.plugin.tmf.application.validator.RequestEntityValidator;
import com.adl.et.telco.mvno.servicecatalog.application.config.Constants;
import com.adl.et.telco.mvno.servicecatalog.application.transport.request.entities.servicecatalog.ServiceSpecificationCreateRequestEntity;
import com.adl.et.telco.mvno.servicecatalog.application.transport.request.entities.servicecatalog.ServiceSpecificationUpdateRequestEntity;
import com.adl.et.telco.mvno.servicecatalog.domain.entities.servicecatalog.ServiceSpecification;
import com.adl.et.telco.mvno.servicecatalog.domain.service.ServiceSpecificationService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("${app.context.absolute}/" + Constants.UrlConstants.SERVICE_SPECIFICATION_RESOURCE)
public class ServiceSpecificationController extends BaseResourceController<ServiceSpecification,
        ServiceSpecificationCreateRequestEntity,
        ServiceSpecificationUpdateRequestEntity> {

    public ServiceSpecificationController(ServiceSpecificationService service,
                                          ResponseTransformer<ServiceSpecification> transformer,
                                          RequestEntityValidator validator) {

        super(service, transformer, validator, ServiceSpecification.class,
                ServiceSpecificationUpdateRequestEntity.class);
    }
}
