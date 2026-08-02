package com.adl.et.telco.mvno.servicecatalog.application.transport.request.entities.servicecatalog;

import com.adl.et.telco.mvno.servicecatalog.domain.entities.servicecatalog.AssociationSpecificationRef;
import com.adl.et.telco.mvno.servicecatalog.domain.entities.servicecatalog.TimePeriod;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class EntitySpecificationRelationshipRequestEntity {

    @JsonProperty("id")
    private String id = null;

    @JsonProperty("href")
    private String href = null;

    @JsonProperty("name")
    private String name = null;

    @JsonProperty("relationshipType")
    private String relationshipType = null;

    @JsonProperty("role")
    private String role = null;

    @JsonProperty("associationSpec")
    private AssociationSpecificationRef associationSpec = null;

    @JsonProperty("validFor")
    private TimePeriod validFor = null;

    @JsonProperty("@baseType")
    private String baseType = null;

    @JsonProperty("@schemaLocation")
    private String schemaLocation = null;

    @JsonProperty("@type")
    private String type = null;

    @JsonProperty("@referredType")
    private String referredType = null;

}
