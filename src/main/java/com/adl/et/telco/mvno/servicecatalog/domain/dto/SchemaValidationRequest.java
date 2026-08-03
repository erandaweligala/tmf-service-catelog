package com.adl.et.telco.mvno.servicecatalog.domain.dto;

import lombok.Data;

import java.util.Map;

/**
 * Request sent to the schema validation API of Product Catalog Management.
 */
@Data
public class SchemaValidationRequest {

    private String schemaType;

    private String name;

    private Map<String, Object> data;
}
