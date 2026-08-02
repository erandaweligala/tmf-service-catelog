package com.adl.et.telco.mvno.servicecatalog.application.controller;

import com.adl.et.telco.dte.mvno.plugin.tmf.application.controller.BaseResourceController;
import com.adl.et.telco.dte.mvno.plugin.tmf.application.transport.response.transformers.ResponseTransformer;
import com.adl.et.telco.dte.mvno.plugin.tmf.application.validator.RequestEntityValidator;
import com.adl.et.telco.dte.mvno.plugin.tmf.domain.service.BaseResourceService;
import com.adl.et.telco.mvno.servicecatalog.application.config.Constants;
import com.adl.et.telco.mvno.servicecatalog.application.transport.request.entities.servicecatalog.ServiceCategoryCreateRequestEntity;
import com.adl.et.telco.mvno.servicecatalog.application.transport.request.entities.servicecatalog.ServiceCategoryUpdateRequestEntity;
import com.adl.et.telco.mvno.servicecatalog.domain.entities.servicecatalog.ServiceCategory;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("${app.context.absolute}/" + Constants.UrlConstants.SERVICE_CATEGORY_RESOURCE)
public class ServiceCategoryController extends BaseResourceController<ServiceCategory,
        ServiceCategoryCreateRequestEntity,
        ServiceCategoryUpdateRequestEntity> {

    public ServiceCategoryController(BaseResourceService<ServiceCategory> service,
                                     ResponseTransformer<ServiceCategory> transformer,
                                     RequestEntityValidator validator) {

        super(service, transformer, validator, ServiceCategory.class,
                ServiceCategoryUpdateRequestEntity.class);
    }
}
