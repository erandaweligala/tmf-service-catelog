package com.adl.et.telco.mvno.servicecatalog.domain.notification;

import com.adl.et.telco.mvno.servicecatalog.domain.entities.servicecatalog.ServiceCategory;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;

@Component
public class ServiceCategoryNotificationCreator extends CatalogResourceNotificationCreator<ServiceCategory> {

    protected ServiceCategoryNotificationCreator(ObjectMapper mapper) {

        super("serviceCategory", "ServiceCategory", mapper);
    }
}
