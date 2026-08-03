package com.adl.et.telco.mvno.servicecatalog.domain.boundary;

import com.adl.et.telco.mvno.servicecatalog.domain.dto.SchemaValidationResult;

import java.util.Map;

/**
 * Validation of JSON documents against the schemas of Product Catalog Management. The schemas are
 * owned by that service, this catalog does not keep a copy of them.
 */
public interface SchemaValidationAdaptorInterface {

    /**
     * Validate a document against a stored schema.
     *
     * @param schemaType schema type of the schema. When null the schema is matched by name only.
     * @param name       name of the schema.
     * @param data       document to validate.
     * @return Result carrying whether the schema was found and the validation errors.
     */
    SchemaValidationResult validate(String schemaType, String name, Map<String, Object> data);
}
