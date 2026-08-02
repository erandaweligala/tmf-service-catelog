package com.adl.et.telco.mvno.servicecatalog.domain.processor;

import com.adl.et.telco.dte.mvno.plugin.tmf.domain.boundary.ResourceRepositoryInterface;
import com.adl.et.telco.dte.mvno.plugin.tmf.domain.boundary.UrlResolverAdaptorInterface;
import com.adl.et.telco.mvno.servicecatalog.domain.entities.servicecatalog.ServiceCandidate;
import com.adl.et.telco.mvno.servicecatalog.domain.entities.servicecatalog.ServiceCategory;
import com.adl.et.telco.mvno.servicecatalog.domain.entities.servicecatalog.ServiceSpecification;
import com.adl.et.telco.mvno.servicecatalog.domain.processor.utils.ProcessorUtils;
import org.springframework.stereotype.Component;

@Component
public class ServiceCandidateProcessor extends AbstractResourceProcessor<ServiceCandidate> {

    private final ResourceRepositoryInterface<ServiceCategory> serviceCategoryRepository;
    private final ResourceRepositoryInterface<ServiceSpecification> serviceSpecificationRepository;
    private final ProcessorUtils processorUtils;

    protected ServiceCandidateProcessor(UrlResolverAdaptorInterface urlResolver,
                                        ResourceRepositoryInterface<ServiceCategory> serviceCategoryRepository,
                                        ResourceRepositoryInterface<ServiceSpecification> serviceSpecificationRepository,
                                        ProcessorUtils processorUtils) {

        super(urlResolver);

        this.serviceCategoryRepository = serviceCategoryRepository;
        this.serviceSpecificationRepository = serviceSpecificationRepository;
        this.processorUtils = processorUtils;
    }

    @Override
    protected void validate(ServiceCandidate candidate) {

        processorUtils.checkRef(candidate.getCategory(), ServiceCategory.class, serviceCategoryRepository);
        processorUtils.checkRef(candidate.getServiceSpecification(), ServiceSpecification.class, serviceSpecificationRepository);
    }
}
