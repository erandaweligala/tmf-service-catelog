package com.adl.et.telco.mvno.servicecatalog.domain.notification;

import com.adl.et.telco.mvno.servicecatalog.domain.entities.servicecatalog.ServiceCatalog;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;

@Component
public class ServiceCatalogNotificationCreator extends CatalogResourceNotificationCreator<ServiceCatalog> {

    protected ServiceCatalogNotificationCreator(ObjectMapper mapper) {

        super("serviceCatalog", "ServiceCatalog", mapper);
    }
}
