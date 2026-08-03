package com.adl.et.telco.mvno.servicecatalog.domain.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Result returned by the schema validation API of Product Catalog Management.
 *
 * <p>A schema that is not loaded in the product catalog comes back with {@code schemaFound} false
 * rather than as an error status, so that it can be reported apart from a document that breaks
 * its schema.</p>
 */
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class SchemaValidationResult {

    private boolean schemaFound;

    private boolean valid;

    private String schemaType;

    private String name;

    private List<String> errors = Collections.emptyList();

    public List<String> getErrors() {

        return Objects.isNull(errors) ? Collections.emptyList() : errors;
    }
}
