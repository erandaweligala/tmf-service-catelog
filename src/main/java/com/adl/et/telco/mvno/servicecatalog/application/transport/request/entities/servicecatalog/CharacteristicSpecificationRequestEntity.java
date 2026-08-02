package com.adl.et.telco.mvno.servicecatalog.application.transport.request.entities.servicecatalog;

import com.adl.et.telco.mvno.servicecatalog.domain.entities.servicecatalog.TimePeriod;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class CharacteristicSpecificationRequestEntity {

    @JsonProperty("id")
    private String id = null;

    @JsonProperty("configurable")
    private Boolean configurable = null;

    @JsonProperty("description")
    private String description = null;

    @JsonProperty("extensible")
    private Boolean extensible = null;

    @JsonProperty("isUnique")
    private Boolean isUnique = null;

    @JsonProperty("maxCardinality")
    private Integer maxCardinality = null;

    @JsonProperty("minCardinality")
    private Integer minCardinality = null;

    @JsonProperty("name")
    private String name = null;

    @JsonProperty("regex")
    private String regex = null;

    @JsonProperty("valueType")
    private String valueType = null;

    @JsonProperty("charType")
    private String charType;

    @JsonProperty("charSpecRelationship")
    private List<CharacteristicSpecificationRelationshipRequestEntity> charSpecRelationship = null;

    @JsonProperty("characteristicValueSpecification")
    private List<CharacteristicValueSpecificationRequestEntity> characteristicValueSpecification = null;

    @JsonProperty("validFor")
    private TimePeriod validFor = null;

    @JsonProperty("@baseType")
    private String baseType = null;

    @JsonProperty("@schemaLocation")
    private String schemaLocation = null;

    @JsonProperty("@type")
    private String type = null;

    @JsonProperty("@valueSchemaLocation")
    private String valueSchemaLocation = null;

}
