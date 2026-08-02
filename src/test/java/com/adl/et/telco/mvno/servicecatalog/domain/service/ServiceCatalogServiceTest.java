package com.adl.et.telco.mvno.servicecatalog.domain.service;

import com.adl.et.telco.dte.mvno.plugin.tmf.domain.boundary.MergeAdaptorInterface;
import com.adl.et.telco.dte.mvno.plugin.tmf.domain.boundary.NotifierAdaptorInterface;
import com.adl.et.telco.dte.mvno.plugin.tmf.domain.boundary.ResourceRepositoryInterface;
import com.adl.et.telco.dte.mvno.plugin.tmf.domain.entities.*;
import com.adl.et.telco.dte.mvno.plugin.tmf.domain.notification.ResourceNotificationCreator;
import com.adl.et.telco.dte.mvno.plugin.tmf.domain.processor.ResourceProcessor;
import com.adl.et.telco.mvno.servicecatalog.domain.entities.servicecatalog.ServiceCatalog;
import com.adl.et.telco.mvno.servicecatalog.domain.notification.ServiceCatalogNotificationCreator;
import com.adl.et.telco.mvno.servicecatalog.domain.processor.ServiceCatalogProcessor;
import com.adl.et.telco.mvno.servicecatalog.external.repositories.ServiceCatalogRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import javax.servlet.http.HttpServletRequest;
import java.util.*;

class ServiceCatalogServiceTest {

    ServiceCatalogService service;
    ResourceRepositoryInterface<ServiceCatalog> mockRepository;
    MergeAdaptorInterface mockMergeAdaptor;
    ResourceProcessor<ServiceCatalog> mockProcessor;
    ResourceNotificationCreator<ServiceCatalog> mockNotificationCreator;
    NotifierAdaptorInterface mockNotifierAdaptor;
    HttpServletRequest httpServletRequest;

    @BeforeEach
    void setUp() {
        mockRepository = Mockito.mock(ServiceCatalogRepository.class);
        mockMergeAdaptor = Mockito.mock(MergeAdaptorInterface.class);
        mockProcessor = Mockito.mock(ServiceCatalogProcessor.class);
        mockNotificationCreator = Mockito.mock(ServiceCatalogNotificationCreator.class);
        mockNotifierAdaptor = Mockito.mock(NotifierAdaptorInterface.class);
        httpServletRequest = Mockito.mock(HttpServletRequest.class);

        service = new ServiceCatalogService(mockRepository, mockMergeAdaptor, mockProcessor,
                mockNotificationCreator, mockNotifierAdaptor, httpServletRequest);
    }

    @Test
    void createTest() {

        ServiceCatalog catalog = new ServiceCatalog();
        catalog.setName("name");

        ServiceCatalog saved = new ServiceCatalog();
        saved.setName("name");
        saved.setId("id");

        Mockito.when(mockRepository.save(Mockito.argThat(spec -> "name".equals(spec.getName()))))
                .thenReturn(saved);

        Notification notification = new Notification();
        notification.setEventId("abcd");

        Mockito.when(mockNotificationCreator.createNotifications(Mockito.any(ServiceCatalog.class)))
                .thenReturn(Collections.singletonList(notification));

        ServiceCatalog result = service.create(catalog);

        Assertions.assertEquals(saved, result);

        Mockito.verify(mockProcessor, Mockito.times(1)).preCreateProcess(Mockito.any());
        Mockito.verify(mockProcessor, Mockito.times(1)).postProcess(Mockito.any());
        Mockito.verify(mockNotifierAdaptor, Mockito.times(1)).notify(notification);
    }

    @Test
    void updateTest() {

        ServiceCatalog saved = new ServiceCatalog();
        saved.setName("name");
        saved.setId("id");

        Map<String, Object> updateReq = new HashMap<>();
        updateReq.put("name", "name2");
        updateReq.put("description", "desc");

        Mockito.when(mockRepository.get("id"))
                .thenReturn(Optional.of(saved));

        ServiceCatalog merged = new ServiceCatalog();
        merged.setName("name");
        merged.setDescription("desc");
        merged.setId("id");

        Mockito.when(mockMergeAdaptor.mergePatch(updateReq, saved, ServiceCatalog.class))
                .thenReturn(merged);

        Mockito.when(mockRepository.save(merged))
                .thenReturn(merged);

        Notification notification = new Notification();
        notification.setEventId("abcd");

        Mockito.when(mockNotificationCreator.updateNotifications(Mockito.eq(updateReq),
                        Mockito.any(ServiceCatalog.class), Mockito.any(ServiceCatalog.class),
                        Mockito.any(ServiceCatalog.class)))
                .thenReturn(Collections.singletonList(notification));

        ServiceCatalog result = service.update("id", updateReq);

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

        ServiceCatalog catalog1 = new ServiceCatalog();
        catalog1.setId("id1");
        ServiceCatalog catalog2 = new ServiceCatalog();
        catalog2.setId("id2");

        Mockito.when(mockRepository.query(filters, fields, new Pageable()))
                .thenReturn(new Page<>(Arrays.asList(catalog1, catalog2), 2));

        Page<ServiceCatalog> page = service.query(filters, fields, new Pageable());

        Assertions.assertEquals(2, page.getTotal());
        Assertions.assertEquals(2, page.getContent().size());

        Mockito.verify(mockProcessor, Mockito.times(2)).postProcess(Mockito.any());
    }

    @Test
    void getTest() {

        ServiceCatalog catalog = new ServiceCatalog();
        catalog.setId("id");
        catalog.setName("name");

        Mockito.when(mockRepository.get("id"))
                .thenReturn(Optional.of(catalog));

        ServiceCatalog saved = service.get("id");

        Assertions.assertEquals("name", saved.getName());
        Mockito.verify(mockProcessor, Mockito.times(1)).postProcess(Mockito.any());
    }

    @Test
    void deleteTest () {

        ServiceCatalog catalog = new ServiceCatalog();
        catalog.setId("id");

        Mockito.when(mockRepository.get("id"))
                .thenReturn(Optional.of(catalog));

        Notification notification = new Notification();
        notification.setEventId("abcd");

        Mockito.when(mockNotificationCreator.deleteNotifications(catalog))
                .thenReturn(Collections.singletonList(notification));

        service.delete("id");

        Mockito.verify(mockRepository, Mockito.times(1)).delete("id");
        Mockito.verify(mockNotifierAdaptor, Mockito.times(1)).notify(notification);
    }
}