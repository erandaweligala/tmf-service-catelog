package com.adl.et.telco.mvno.servicecatalog.domain.service;

import com.adl.et.telco.dte.mvno.plugin.tmf.domain.boundary.MergeAdaptorInterface;
import com.adl.et.telco.dte.mvno.plugin.tmf.domain.boundary.NotifierAdaptorInterface;
import com.adl.et.telco.dte.mvno.plugin.tmf.domain.boundary.ResourceRepositoryInterface;
import com.adl.et.telco.dte.mvno.plugin.tmf.domain.notification.ResourceNotificationCreator;
import com.adl.et.telco.dte.mvno.plugin.tmf.domain.processor.ResourceProcessor;
import com.adl.et.telco.dte.mvno.plugin.tmf.domain.service.BaseResourceService;
import com.adl.et.telco.mvno.servicecatalog.domain.entities.servicecatalog.ServiceSpecification;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletRequest;

@Service
public class ServiceSpecificationService extends BaseResourceService<ServiceSpecification> {

    public ServiceSpecificationService(ResourceRepositoryInterface<ServiceSpecification> repository,
                                       MergeAdaptorInterface mergeAdaptor,
                                       ResourceProcessor<ServiceSpecification> processor,
                                       ResourceNotificationCreator<ServiceSpecification> notificationCreator,
                                       NotifierAdaptorInterface notifier, HttpServletRequest httpServletRequest) {

        super(repository, "SERVICE_SPECIFICATION", mergeAdaptor, processor, ServiceSpecification.class,
                notificationCreator, notifier,httpServletRequest);
    }
}
