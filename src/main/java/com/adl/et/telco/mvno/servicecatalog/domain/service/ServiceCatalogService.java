package com.adl.et.telco.mvno.servicecatalog.domain.service;

import com.adl.et.telco.dte.mvno.plugin.tmf.domain.boundary.MergeAdaptorInterface;
import com.adl.et.telco.dte.mvno.plugin.tmf.domain.boundary.NotifierAdaptorInterface;
import com.adl.et.telco.dte.mvno.plugin.tmf.domain.boundary.ResourceRepositoryInterface;
import com.adl.et.telco.dte.mvno.plugin.tmf.domain.notification.ResourceNotificationCreator;
import com.adl.et.telco.dte.mvno.plugin.tmf.domain.processor.ResourceProcessor;
import com.adl.et.telco.dte.mvno.plugin.tmf.domain.service.BaseResourceService;
import com.adl.et.telco.mvno.servicecatalog.domain.entities.servicecatalog.ServiceCatalog;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletRequest;

@Service
public class ServiceCatalogService extends BaseResourceService<ServiceCatalog> {

    protected ServiceCatalogService(ResourceRepositoryInterface<ServiceCatalog> repository,
                                    MergeAdaptorInterface mergeAdaptor,
                                    ResourceProcessor<ServiceCatalog> processor,
                                    ResourceNotificationCreator<ServiceCatalog> notificationCreator,
                                    NotifierAdaptorInterface notifier, HttpServletRequest httpServletRequest) {

        super(repository, "SERVICE_CATALOG", mergeAdaptor, processor, ServiceCatalog.class, notificationCreator, notifier, httpServletRequest);
    }
}
