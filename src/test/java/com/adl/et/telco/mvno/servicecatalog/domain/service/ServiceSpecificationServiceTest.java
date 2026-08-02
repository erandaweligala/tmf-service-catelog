package com.adl.et.telco.mvno.servicecatalog.domain.service;

import com.adl.et.telco.dte.mvno.plugin.tmf.domain.boundary.MergeAdaptorInterface;
import com.adl.et.telco.dte.mvno.plugin.tmf.domain.boundary.NotifierAdaptorInterface;
import com.adl.et.telco.dte.mvno.plugin.tmf.domain.boundary.ResourceRepositoryInterface;
import com.adl.et.telco.dte.mvno.plugin.tmf.domain.entities.*;
import com.adl.et.telco.dte.mvno.plugin.tmf.domain.notification.ResourceNotificationCreator;
import com.adl.et.telco.dte.mvno.plugin.tmf.domain.processor.ResourceProcessor;
import com.adl.et.telco.mvno.servicecatalog.domain.entities.servicecatalog.ServiceSpecification;
import com.adl.et.telco.mvno.servicecatalog.domain.notification.ServiceSpecificationNotificationCreator;
import com.adl.et.telco.mvno.servicecatalog.domain.processor.ServiceSpecificationProcessor;
import com.adl.et.telco.mvno.servicecatalog.external.repositories.ServiceSpecificationRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import javax.servlet.http.HttpServletRequest;
import java.util.*;

class ServiceSpecificationServiceTest {

    ServiceSpecificationService service;
    ResourceRepositoryInterface<ServiceSpecification> mockRepository;
    MergeAdaptorInterface mockMergeAdaptor;
    ResourceProcessor<ServiceSpecification> mockProcessor;
    ResourceNotificationCreator<ServiceSpecification> mockNotificationCreator;
    NotifierAdaptorInterface mockNotifierAdaptor;
    HttpServletRequest httpServletRequest;

    @BeforeEach
    void setUp() {
        mockRepository = Mockito.mock(ServiceSpecificationRepository.class);
        mockMergeAdaptor = Mockito.mock(MergeAdaptorInterface.class);
        mockProcessor = Mockito.mock(ServiceSpecificationProcessor.class);
        mockNotificationCreator = Mockito.mock(ServiceSpecificationNotificationCreator.class);
        mockNotifierAdaptor = Mockito.mock(NotifierAdaptorInterface.class);
        httpServletRequest = Mockito.mock(HttpServletRequest.class);

        service = new ServiceSpecificationService(mockRepository, mockMergeAdaptor, mockProcessor,
                mockNotificationCreator, mockNotifierAdaptor,httpServletRequest);
    }

    @Test
    void createTest() {

        ServiceSpecification specification = new ServiceSpecification();
        specification.setName("name");

        ServiceSpecification saved = new ServiceSpecification();
        saved.setName("name");
        saved.setId("id");

        Mockito.when(mockRepository.save(Mockito.argThat(spec -> "name".equals(spec.getName()))))
                .thenReturn(saved);

        Notification notification = new Notification();
        notification.setEventId("abcd");

        Mockito.when(mockNotificationCreator.createNotifications(Mockito.any(ServiceSpecification.class)))
                .thenReturn(Collections.singletonList(notification));

        ServiceSpecification result = service.create(specification);

        Assertions.assertEquals(saved, result);

        Mockito.verify(mockProcessor, Mockito.times(1)).preCreateProcess(Mockito.any());
        Mockito.verify(mockProcessor, Mockito.times(1)).postProcess(Mockito.any());
        Mockito.verify(mockNotifierAdaptor, Mockito.times(1)).notify(notification);
    }

    @Test
    void updateTest() {

        ServiceSpecification saved = new ServiceSpecification();
        saved.setName("name");
        saved.setId("id");

        Map<String, Object> updateReq = new HashMap<>();
        updateReq.put("name", "name2");
        updateReq.put("description", "desc");

        Mockito.when(mockRepository.get("id"))
                .thenReturn(Optional.of(saved));

        ServiceSpecification merged = new ServiceSpecification();
        merged.setName("name");
        merged.setDescription("desc");
        merged.setId("id");

        Mockito.when(mockMergeAdaptor.mergePatch(updateReq, saved, ServiceSpecification.class))
                .thenReturn(merged);

        Mockito.when(mockRepository.save(merged))
                .thenReturn(merged);

        Notification notification = new Notification();
        notification.setEventId("abcd");

        Mockito.when(mockNotificationCreator.updateNotifications(Mockito.eq(updateReq),
                Mockito.any(ServiceSpecification.class), Mockito.any(ServiceSpecification.class),
                Mockito.any(ServiceSpecification.class)))
                .thenReturn(Collections.singletonList(notification));

        ServiceSpecification result = service.update("id", updateReq);

        Assertions.assertEquals(merged, result);

        Mockito.verify(mockProcessor, Mockito.times(1))
                .preMergeProcess(Mockito.any(Map.class), Mockito.any());
        Mockito.verify(mockProcessor, Mockito.times(1)).preUpdateProcess(Mockito.any());
        Mockito.verify(mockProcessor, Mockito.times(1)).postProcess(Mockito.any());
        Mockito.verify(mockNotifierAdaptor, Mockito.times(1)).notify(notification);
    }

    @Test
    void queryTest() {

        List<Filter> filters = Collections
                .singletonList(new Filter("name", new Object[]{"name"}, FilterOperation.IS));
        String fields = "name,description";

        ServiceSpecification specification1 = new ServiceSpecification();
        specification1.setId("id1");
        ServiceSpecification specification2 = new ServiceSpecification();
        specification2.setId("id2");

        Mockito.when(mockRepository.query(filters, fields, new Pageable()))
                .thenReturn(new Page<>(Arrays.asList(specification1, specification2), 2));

        Page<ServiceSpecification> page = service.query(filters, fields, new Pageable());

        Assertions.assertEquals(2, page.getTotal());
        Assertions.assertEquals(2, page.getContent().size());

        Mockito.verify(mockProcessor, Mockito.times(2)).postProcess(Mockito.any());
    }

    @Test
    void getTest() {

        ServiceSpecification specification = new ServiceSpecification();
        specification.setId("id");
        specification.setName("name");

        Mockito.when(mockRepository.get("id"))
                .thenReturn(Optional.of(specification));

        ServiceSpecification saved = service.get("id");

        Assertions.assertEquals("name", saved.getName());
        Mockito.verify(mockProcessor, Mockito.times(1)).postProcess(Mockito.any());
    }

    @Test
    void deleteTest () {

        ServiceSpecification specification = new ServiceSpecification();
        specification.setId("id");

        Mockito.when(mockRepository.get("id"))
                .thenReturn(Optional.of(specification));

        Notification notification = new Notification();
        notification.setEventId("abcd");

        Mockito.when(mockNotificationCreator.deleteNotifications(specification))
                .thenReturn(Collections.singletonList(notification));

        service.delete("id");

        Mockito.verify(mockRepository, Mockito.times(1)).delete("id");
        Mockito.verify(mockNotifierAdaptor, Mockito.times(1)).notify(notification);
    }
}