package com.adl.et.telco.mvno.servicecatalog.domain.processor;

import com.adl.et.telco.dte.mvno.plugin.tmf.domain.boundary.ResourceRepositoryInterface;
import com.adl.et.telco.dte.mvno.plugin.tmf.domain.boundary.UrlResolverAdaptorInterface;
import com.adl.et.telco.dte.mvno.plugin.tmf.domain.exception.DomainException;
import com.adl.et.telco.mvno.servicecatalog.domain.boundary.SubResourceRepositoryInterface;
import com.adl.et.telco.mvno.servicecatalog.domain.entities.servicecatalog.*;
import com.adl.et.telco.mvno.servicecatalog.domain.processor.utils.ProcessorUtils;
import com.adl.et.telco.mvno.servicecatalog.external.repositories.AttachmentRepository;
import com.adl.et.telco.mvno.servicecatalog.external.repositories.ServiceSpecificationRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

class ServiceSpecificationProcessorTest {

    private UrlResolverAdaptorInterface mockUrlResolver;
    private SubResourceRepositoryInterface<AttachmentRefOrValueDocument> mockAttachmentRepository;
    private ResourceRepositoryInterface<ServiceSpecification> mockServiceSpecificationRepository;
    private ProcessorUtils mockProcessorUtils;

    ServiceSpecificationProcessor processor;

    @BeforeEach
    void setup() {

        mockUrlResolver = Mockito.mock(UrlResolverAdaptorInterface.class);
        mockAttachmentRepository = Mockito.mock(AttachmentRepository.class);
        mockServiceSpecificationRepository = Mockito.mock(ServiceSpecificationRepository.class);
        mockProcessorUtils = Mockito.mock(ProcessorUtils.class);

        processor = new ServiceSpecificationProcessor(mockUrlResolver, mockAttachmentRepository,
                mockServiceSpecificationRepository, mockProcessorUtils);
    }

    @Test
    void preUpdateProcessValidTest() {

        ServiceSpecification specification = new ServiceSpecification();
        specification.setIsBundle(true);

        EntitySpecificationRelationship entitySpecificationRelationship = new EntitySpecificationRelationship();
        entitySpecificationRelationship.setId("bundledId");

        specification.setEntitySpecRelationship(Collections.singletonList(entitySpecificationRelationship));

        TimePeriod timePeriod = new TimePeriod();
        timePeriod.setEndDateTime(OffsetDateTime.now().plusDays(2));
        timePeriod.setStartDateTime(OffsetDateTime.now());

        specification.setValidFor(timePeriod);

        AttachmentRefOrValue attachmentRefOrValue = new AttachmentRefOrValue();
        attachmentRefOrValue.setName("attachmentName");

        specification.setAttachment(Collections.singletonList(attachmentRefOrValue));

        AttachmentRefOrValueDocument attachmentDocument = new AttachmentRefOrValueDocument();
        attachmentDocument.setName("attachmentName");

        processor.preUpdateProcess(specification);

        Assertions.assertNotNull(specification.getLastUpdate());

        Mockito.verify(mockProcessorUtils, Mockito.times(1)).updateRefAndDocument(Mockito.anyList(), Mockito.eq(AttachmentRefOrValueDocument.class), Mockito.any());
    }

    @Test
    void preUpdateProcessInvalidTimeTest() {

        ServiceSpecification specification = new ServiceSpecification();
        specification.setIsBundle(true);

        EntitySpecificationRelationship entitySpecificationRelationship = new EntitySpecificationRelationship();
        entitySpecificationRelationship.setId("bundledId");

        specification.setEntitySpecRelationship(Collections.singletonList(entitySpecificationRelationship));

        TimePeriod timePeriod = new TimePeriod();
        timePeriod.setEndDateTime(OffsetDateTime.now());
        timePeriod.setStartDateTime(OffsetDateTime.now().plusDays(2));

        specification.setValidFor(timePeriod);

        AttachmentRefOrValue attachmentRefOrValue = new AttachmentRefOrValue();
        attachmentRefOrValue.setName("attachmentName");

        specification.setAttachment(Collections.singletonList(attachmentRefOrValue));

        AttachmentRefOrValueDocument attachmentDocument = new AttachmentRefOrValueDocument();
        attachmentDocument.setName("attachmentName");

        AttachmentRefOrValueDocument savedAttachmentDocument = new AttachmentRefOrValueDocument();
        savedAttachmentDocument.setName("attachmentName");
        savedAttachmentDocument.setId("attId");

        Mockito.when(mockAttachmentRepository.save(attachmentDocument))
                .thenReturn(savedAttachmentDocument);

        DomainException thrown = Assertions.assertThrows(
                DomainException.class,
                () -> processor.preUpdateProcess(specification)
        );

        Assertions.assertEquals("INVALID_TIME_PERIOD", thrown.getCode());
    }

    @Test
    void preMergeProcessTest() {

        Map<String, Object> updateReq = new HashMap<>();
        updateReq.put("name", "name");
        updateReq.put("version", "2.5");
        updateReq.put("id", "id");

        ServiceSpecification existing = new ServiceSpecification();
        existing.setId("id");
        existing.setVersion("2.1");

        processor.preMergeProcess(updateReq, existing);

        Assertions.assertFalse(updateReq.containsKey("id"));
    }

    @Test
    void postProcessTest() {

        ServiceSpecification specification = new ServiceSpecification();
        specification.setId("id");

        Mockito.when(mockUrlResolver.createHref(specification)).thenReturn("serviceSpecification/id");

        processor.postProcess(specification);

        Assertions.assertNotNull(specification.getHref());
        Assertions.assertEquals("serviceSpecification/id", specification.getHref());
    }
}