package com.adl.et.telco.mvno.servicecatalog.domain.notification;

import com.adl.et.telco.mvno.servicecatalog.domain.entities.servicecatalog.ServiceSpecification;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;

@Component
public class ServiceSpecificationNotificationCreator extends CatalogResourceNotificationCreator<ServiceSpecification> {

    protected ServiceSpecificationNotificationCreator(ObjectMapper mapper) {

        super("serviceSpecification", "ServiceSpecification", mapper);
    }
}
