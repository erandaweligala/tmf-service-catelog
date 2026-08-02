package com.adl.et.telco.mvno.servicecatalog.domain.processor;

import com.adl.et.telco.dte.mvno.plugin.tmf.domain.boundary.ResourceRepositoryInterface;
import com.adl.et.telco.dte.mvno.plugin.tmf.domain.boundary.UrlResolverAdaptorInterface;
import com.adl.et.telco.dte.mvno.plugin.tmf.domain.exception.DomainException;
import com.adl.et.telco.mvno.servicecatalog.domain.entities.servicecatalog.ServiceCandidate;
import com.adl.et.telco.mvno.servicecatalog.domain.entities.servicecatalog.ServiceCategory;
import com.adl.et.telco.mvno.servicecatalog.domain.processor.utils.ProcessorUtils;
import org.springframework.stereotype.Component;

@Component
public class ServiceCategoryProcessor extends AbstractResourceProcessor<ServiceCategory> {

    private final ProcessorUtils processorUtils;
    private final ResourceRepositoryInterface<ServiceCategory> categoryRepository;
    private final ResourceRepositoryInterface<ServiceCandidate> serviceCandidateRepository;

    protected ServiceCategoryProcessor(UrlResolverAdaptorInterface urlResolver,
                                       ProcessorUtils processorUtils,
                                       ResourceRepositoryInterface<ServiceCategory> categoryRepository,
                                       ResourceRepositoryInterface<ServiceCandidate> serviceCandidateRepository) {

        super(urlResolver);
        this.processorUtils = processorUtils;
        this.categoryRepository = categoryRepository;
        this.serviceCandidateRepository = serviceCandidateRepository;
    }

    @Override
    protected void validate(ServiceCategory serviceCategory) {

        if (Boolean.TRUE.equals(serviceCategory.getIsRoot())) {
            if (serviceCategory.getParentId() != null) {
                throw new DomainException("Should not have parentId for root category",
                        "INVALID_CATEGORY_PARENT");
            }
        } else if (serviceCategory.getParentId() == null || serviceCategory.getParentId().isEmpty()) {
            throw new DomainException("Should define parentId for non root category",
                    "NO_CATEGORY_PARENT");
        }

        processorUtils.checkRef(serviceCategory.getCategory(), ServiceCategory.class, categoryRepository);
        processorUtils.checkRef(serviceCategory.getServiceCandidate(), ServiceCandidate.class, serviceCandidateRepository);
    }
}
