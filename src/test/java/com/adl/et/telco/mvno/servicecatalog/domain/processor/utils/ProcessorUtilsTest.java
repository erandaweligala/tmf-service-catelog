package com.adl.et.telco.mvno.servicecatalog.domain.processor.utils;

import com.adl.et.telco.dte.mvno.plugin.tmf.domain.boundary.UrlResolverAdaptorInterface;
import com.adl.et.telco.dte.mvno.plugin.tmf.domain.exception.DomainException;
import com.adl.et.telco.mvno.servicecatalog.domain.boundary.SchemaValidationAdaptorInterface;
import com.adl.et.telco.mvno.servicecatalog.domain.dto.SchemaValidationResult;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.mockito.Mockito;
import org.modelmapper.ModelMapper;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class ProcessorUtilsTest {

    private SchemaValidationAdaptorInterface mockSchemaValidationAdaptor;

    private ProcessorUtils processorUtils;

    @BeforeEach
    void setUp() {

        mockSchemaValidationAdaptor = Mockito.mock(SchemaValidationAdaptorInterface.class);

        processorUtils = new ProcessorUtils(new ModelMapper(),
                Mockito.mock(UrlResolverAdaptorInterface.class), mockSchemaValidationAdaptor);
    }

    @Test
    void validateBySchemaValidTest() {

        Map<String, Object> json = new HashMap<>();
        json.put("msisdn", "0771234567");

        Mockito.when(mockSchemaValidationAdaptor.validate(null, "MobileService", json))
                .thenReturn(result(true, true, Collections.emptyList()));

        processorUtils.validateBySchema(json, "MobileService");

        Mockito.verify(mockSchemaValidationAdaptor, Mockito.times(1))
                .validate(null, "MobileService", json);
    }

    @Test
    void validateBySchemaInvalidTest() {

        Map<String, Object> json = new HashMap<>();
        json.put("msisdn", 771234567);

        Mockito.when(mockSchemaValidationAdaptor.validate(null, "MobileService", json))
                .thenReturn(result(true, false, Arrays.asList("$.msisdn - integer found, string expected",
                        "$.imsi - is missing but it is required")));

        DomainException thrown = Assertions.assertThrows(
                DomainException.class,
                () -> processorUtils.validateBySchema(json, "MobileService")
        );

        Assertions.assertTrue(thrown.getMessage().contains("$.msisdn - integer found, string expected"));
        Assertions.assertTrue(thrown.getMessage().contains("$.imsi - is missing but it is required"));
    }

    @Test
    void validateBySchemaWithoutStoredSchemaTest() {

        Map<String, Object> json = new HashMap<>();
        json.put("msisdn", "0771234567");

        Mockito.when(mockSchemaValidationAdaptor.validate(null, "MobileService", json))
                .thenReturn(result(false, false, Collections.emptyList()));

        DomainException thrown = Assertions.assertThrows(
                DomainException.class,
                () -> processorUtils.validateBySchema(json, "MobileService")
        );

        Assertions.assertTrue(thrown.getMessage().contains("No schema for MobileService"));
    }

    @Test
    void validateBySchemaByTypeOfDocumentTest() {

        Map<String, Object> json = new HashMap<>();
        json.put("@type", "MobileService");
        json.put("msisdn", "0771234567");

        Mockito.when(mockSchemaValidationAdaptor.validate(null, "MobileService", json))
                .thenReturn(result(true, true, Collections.emptyList()));

        processorUtils.validateBySchema(json);

        Mockito.verify(mockSchemaValidationAdaptor, Mockito.times(1))
                .validate(null, "MobileService", json);
    }

    @Test
    void validateBySchemaWithoutTypeTest() {

        Map<String, Object> json = new HashMap<>();
        json.put("msisdn", "0771234567");

        processorUtils.validateBySchema(json);

        Mockito.verify(mockSchemaValidationAdaptor, Mockito.never())
                .validate(ArgumentMatchers.any(), ArgumentMatchers.any(), ArgumentMatchers.any());
    }

    private SchemaValidationResult result(boolean schemaFound, boolean valid, List<String> errors) {

        SchemaValidationResult result = new SchemaValidationResult();

        result.setSchemaFound(schemaFound);
        result.setValid(valid);
        result.setName("MobileService");
        result.setErrors(errors);

        return result;
    }
}
