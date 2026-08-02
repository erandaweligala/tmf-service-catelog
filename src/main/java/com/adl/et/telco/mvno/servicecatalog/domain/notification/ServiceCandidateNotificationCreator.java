package com.adl.et.telco.mvno.servicecatalog.domain.notification;

import com.adl.et.telco.mvno.servicecatalog.domain.entities.servicecatalog.ServiceCandidate;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;

@Component
public class ServiceCandidateNotificationCreator extends CatalogResourceNotificationCreator<ServiceCandidate> {

    protected ServiceCandidateNotificationCreator(ObjectMapper mapper) {

        super("serviceCandidate", "ServiceCandidate", mapper);

    }

}
