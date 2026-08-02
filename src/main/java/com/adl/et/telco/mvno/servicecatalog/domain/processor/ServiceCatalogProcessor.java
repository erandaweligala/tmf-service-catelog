package com.adl.et.telco.mvno.servicecatalog.domain.processor;

import com.adl.et.telco.dte.mvno.plugin.tmf.domain.boundary.ResourceRepositoryInterface;
import com.adl.et.telco.dte.mvno.plugin.tmf.domain.boundary.UrlResolverAdaptorInterface;
import com.adl.et.telco.mvno.servicecatalog.domain.entities.servicecatalog.ServiceCatalog;
import com.adl.et.telco.mvno.servicecatalog.domain.entities.servicecatalog.ServiceCategory;
import com.adl.et.telco.mvno.servicecatalog.domain.processor.utils.ProcessorUtils;
import org.springframework.stereotype.Component;

@Component
public class ServiceCatalogProcessor extends AbstractResourceProcessor<ServiceCatalog> {

    private final ResourceRepositoryInterface<ServiceCategory> categoryRepository;
    private final ProcessorUtils processorUtils;

    protected ServiceCatalogProcessor(UrlResolverAdaptorInterface urlResolver,
                                      ResourceRepositoryInterface<ServiceCategory> categoryRepository, ProcessorUtils processorUtils) {

        super(urlResolver);
        this.categoryRepository = categoryRepository;
        this.processorUtils = processorUtils;
    }

    @Override
    protected void validate(ServiceCatalog catalog) {

        processorUtils.checkRef(catalog.getCategory(), ServiceCategory.class, categoryRepository);
    }
}
