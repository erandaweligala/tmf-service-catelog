package com.adl.et.telco.mvno.servicecatalog.domain.service;

import com.adl.et.telco.dte.mvno.plugin.tmf.domain.boundary.MergeAdaptorInterface;
import com.adl.et.telco.dte.mvno.plugin.tmf.domain.boundary.NotifierAdaptorInterface;
import com.adl.et.telco.dte.mvno.plugin.tmf.domain.boundary.ResourceRepositoryInterface;
import com.adl.et.telco.dte.mvno.plugin.tmf.domain.notification.ResourceNotificationCreator;
import com.adl.et.telco.dte.mvno.plugin.tmf.domain.processor.ResourceProcessor;
import com.adl.et.telco.dte.mvno.plugin.tmf.domain.service.BaseResourceService;
import com.adl.et.telco.mvno.servicecatalog.domain.entities.servicecatalog.ServiceCategory;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletRequest;

@Service
public class ServiceCategoryService extends BaseResourceService<ServiceCategory> {

    protected ServiceCategoryService(ResourceRepositoryInterface<ServiceCategory> repository,
                                     MergeAdaptorInterface mergeAdaptor,
                                     ResourceProcessor<ServiceCategory> processor,
                                     ResourceNotificationCreator<ServiceCategory> notificationCreator,
                                     NotifierAdaptorInterface notifier, HttpServletRequest httpServletRequest) {

        super(repository, "SERVICE_CATEGORY", mergeAdaptor, processor, ServiceCategory.class, notificationCreator, notifier, httpServletRequest);
    }
}
