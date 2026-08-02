package com.adl.et.telco.mvno.servicecatalog.domain.processor;

import com.adl.et.telco.dte.mvno.plugin.tmf.domain.boundary.ResourceRepositoryInterface;
import com.adl.et.telco.dte.mvno.plugin.tmf.domain.boundary.UrlResolverAdaptorInterface;
import com.adl.et.telco.mvno.servicecatalog.domain.boundary.SubResourceRepositoryInterface;
import com.adl.et.telco.mvno.servicecatalog.domain.entities.servicecatalog.AttachmentRefOrValueDocument;
import com.adl.et.telco.mvno.servicecatalog.domain.entities.servicecatalog.ServiceSpecification;
import com.adl.et.telco.mvno.servicecatalog.domain.processor.utils.ProcessorUtils;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class ServiceSpecificationProcessor extends AbstractResourceProcessor<ServiceSpecification> {

    private final SubResourceRepositoryInterface<AttachmentRefOrValueDocument> attachmentRepository;
    private final ResourceRepositoryInterface<ServiceSpecification> serviceSpecificationRepository;
    private final ProcessorUtils processorUtils;

    protected ServiceSpecificationProcessor(UrlResolverAdaptorInterface urlResolver,
                                            SubResourceRepositoryInterface<AttachmentRefOrValueDocument> attachmentRepository,
                                            ResourceRepositoryInterface<ServiceSpecification> serviceSpecificationRepository,
                                            ProcessorUtils processorUtils) {

        super(urlResolver);

        this.attachmentRepository = attachmentRepository;
        this.serviceSpecificationRepository = serviceSpecificationRepository;
        this.processorUtils = processorUtils;
    }

    @Override
    protected void validate(ServiceSpecification specification) {

        processorUtils.checkRef(specification.getServiceSpecRelationship(), ServiceSpecification.class,
                serviceSpecificationRepository);
        if (specification.getSpecCharacteristic() != null) {
            specification.getSpecCharacteristic().stream()
                    .filter(characteristic -> characteristic.getCharacteristicValueSpecification() != null)
                    .forEach(characteristic -> characteristic.getCharacteristicValueSpecification().stream()
                            .filter(value -> value.getValue() instanceof Map)
                            .map(value -> (Map<String, Object>) (value.getValue()))
                            .forEach(json -> processorUtils.validateBySchema(json, characteristic.getValueType())));
        }
        processorUtils.updateRefAndDocument(specification.getAttachment(),
                AttachmentRefOrValueDocument.class, attachmentRepository);
    }

}
