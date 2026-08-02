package com.adl.et.telco.mvno.servicecatalog.application.controller;

import com.adl.et.telco.dte.mvno.plugin.tmf.application.controller.BaseResourceController;
import com.adl.et.telco.dte.mvno.plugin.tmf.application.transport.response.transformers.ResponseTransformer;
import com.adl.et.telco.dte.mvno.plugin.tmf.application.validator.RequestEntityValidator;
import com.adl.et.telco.dte.mvno.plugin.tmf.domain.service.BaseResourceService;
import com.adl.et.telco.mvno.servicecatalog.application.config.Constants;
import com.adl.et.telco.mvno.servicecatalog.application.transport.request.entities.servicecatalog.ServiceCatalogCreateRequestEntity;
import com.adl.et.telco.mvno.servicecatalog.application.transport.request.entities.servicecatalog.ServiceCatalogUpdateRequestEntity;
import com.adl.et.telco.mvno.servicecatalog.domain.entities.servicecatalog.ServiceCatalog;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("${app.context.absolute}/" + Constants.UrlConstants.SERVICE_CATALOG_RESOURCE)
public class ServiceCatalogController extends BaseResourceController<ServiceCatalog,
        ServiceCatalogCreateRequestEntity,
        ServiceCatalogUpdateRequestEntity> {

    public ServiceCatalogController(BaseResourceService<ServiceCatalog> service,
                                    ResponseTransformer<ServiceCatalog> transformer,
                                    RequestEntityValidator validator) {

        super(service, transformer, validator, ServiceCatalog.class,
                ServiceCatalogUpdateRequestEntity.class);
    }
}
