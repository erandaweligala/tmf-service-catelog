package com.adl.et.telco.mvno.servicecatalog.domain.service;

import com.adl.et.telco.dte.mvno.plugin.tmf.domain.boundary.MergeAdaptorInterface;
import com.adl.et.telco.dte.mvno.plugin.tmf.domain.boundary.NotifierAdaptorInterface;
import com.adl.et.telco.dte.mvno.plugin.tmf.domain.boundary.ResourceRepositoryInterface;
import com.adl.et.telco.dte.mvno.plugin.tmf.domain.entities.*;
import com.adl.et.telco.dte.mvno.plugin.tmf.domain.notification.ResourceNotificationCreator;
import com.adl.et.telco.dte.mvno.plugin.tmf.domain.processor.ResourceProcessor;
import com.adl.et.telco.mvno.servicecatalog.domain.entities.servicecatalog.ServiceCandidate;
import com.adl.et.telco.mvno.servicecatalog.domain.notification.ServiceCandidateNotificationCreator;
import com.adl.et.telco.mvno.servicecatalog.domain.processor.ServiceCandidateProcessor;
import com.adl.et.telco.mvno.servicecatalog.external.repositories.ServiceCandidateRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import javax.servlet.http.HttpServletRequest;
import java.util.*;

class ServiceCandidateServiceTest {

    ServiceCandidateService service;
    ResourceRepositoryInterface<ServiceCandidate> mockRepository;
    MergeAdaptorInterface mockMergeAdaptor;
    ResourceProcessor<ServiceCandidate> mockProcessor;
    ResourceNotificationCreator<ServiceCandidate> mockNotificationCreator;
    NotifierAdaptorInterface mockNotifierAdaptor;
    HttpServletRequest httpServletRequest;

    @BeforeEach
    void setUp() {
        mockRepository = Mockito.mock(ServiceCandidateRepository.class);
        mockMergeAdaptor = Mockito.mock(MergeAdaptorInterface.class);
        mockProcessor = Mockito.mock(ServiceCandidateProcessor.class);
        mockNotificationCreator = Mockito.mock(ServiceCandidateNotificationCreator.class);
        mockNotifierAdaptor = Mockito.mock(NotifierAdaptorInterface.class);
        httpServletRequest = Mockito.mock(HttpServletRequest.class);

        service = new ServiceCandidateService(mockRepository, mockMergeAdaptor, mockProcessor,
                mockNotificationCreator, mockNotifierAdaptor, httpServletRequest);
    }

    @Test
    void createTest() {

        ServiceCandidate candidate = new ServiceCandidate();
        candidate.setName("name");

        ServiceCandidate saved = new ServiceCandidate();
        saved.setName("name");
        saved.setId("id");

        Mockito.when(mockRepository.save(Mockito.argThat(spec -> "name".equals(spec.getName()))))
                .thenReturn(saved);

        Notification notification = new Notification();
        notification.setEventId("abcd");

        Mockito.when(mockNotificationCreator.createNotifications(Mockito.any(ServiceCandidate.class)))
                .thenReturn(Collections.singletonList(notification));

        ServiceCandidate result = service.create(candidate);

        Assertions.assertEquals(saved, result);

        Mockito.verify(mockProcessor, Mockito.times(1)).preCreateProcess(Mockito.any());
        Mockito.verify(mockProcessor, Mockito.times(1)).postProcess(Mockito.any());
        Mockito.verify(mockNotifierAdaptor, Mockito.times(1)).notify(notification);
    }

    @Test
    void updateTest() {

        ServiceCandidate saved = new ServiceCandidate();
        saved.setName("name");
        saved.setId("id");

        Map<String, Object> updateReq = new HashMap<>();
        updateReq.put("name", "name2");
        updateReq.put("description", "desc");

        Mockito.when(mockRepository.get("id"))
                .thenReturn(Optional.of(saved));

        ServiceCandidate merged = new ServiceCandidate();
        merged.setName("name");
        merged.setDescription("desc");
        merged.setId("id");

        Mockito.when(mockMergeAdaptor.mergePatch(updateReq, saved, ServiceCandidate.class))
                .thenReturn(merged);

        Mockito.when(mockRepository.save(merged))
                .thenReturn(merged);

        Notification notification = new Notification();
        notification.setEventId("abcd");

        Mockito.when(mockNotificationCreator.updateNotifications(Mockito.eq(updateReq),
                        Mockito.any(ServiceCandidate.class), Mockito.any(ServiceCandidate.class),
                        Mockito.any(ServiceCandidate.class)))
                .thenReturn(Collections.singletonList(notification));

        ServiceCandidate result = service.update("id", updateReq);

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

        ServiceCandidate candidate1 = new ServiceCandidate();
        candidate1.setId("id1");
        ServiceCandidate candidate2 = new ServiceCandidate();
        candidate2.setId("id2");

        Mockito.when(mockRepository.query(filters, fields, new Pageable()))
                .thenReturn(new Page<>(Arrays.asList(candidate1, candidate2), 2));

        Page<ServiceCandidate> page = service.query(filters, fields, new Pageable());

        Assertions.assertEquals(2, page.getTotal());
        Assertions.assertEquals(2, page.getContent().size());

        Mockito.verify(mockProcessor, Mockito.times(2)).postProcess(Mockito.any());
    }

    @Test
    void getTest() {

        ServiceCandidate candidate = new ServiceCandidate();
        candidate.setId("id");
        candidate.setName("name");

        Mockito.when(mockRepository.get("id"))
                .thenReturn(Optional.of(candidate));

        ServiceCandidate saved = service.get("id");

        Assertions.assertEquals("name", saved.getName());
        Mockito.verify(mockProcessor, Mockito.times(1)).postProcess(Mockito.any());
    }

    @Test
    void deleteTest () {

        ServiceCandidate candidate = new ServiceCandidate();
        candidate.setId("id");

        Mockito.when(mockRepository.get("id"))
                .thenReturn(Optional.of(candidate));

        Notification notification = new Notification();
        notification.setEventId("abcd");

        Mockito.when(mockNotificationCreator.deleteNotifications(candidate))
                .thenReturn(Collections.singletonList(notification));

        service.delete("id");

        Mockito.verify(mockRepository, Mockito.times(1)).delete("id");
        Mockito.verify(mockNotifierAdaptor, Mockito.times(1)).notify(notification);
    }
}