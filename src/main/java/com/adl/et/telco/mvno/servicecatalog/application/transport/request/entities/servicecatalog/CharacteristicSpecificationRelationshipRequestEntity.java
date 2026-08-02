package com.adl.et.telco.mvno.servicecatalog.application.transport.request.entities.servicecatalog;

import com.adl.et.telco.mvno.servicecatalog.domain.entities.servicecatalog.TimePeriod;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class CharacteristicSpecificationRelationshipRequestEntity {
    @JsonProperty("characteristicSpecificationId")
    private String characteristicSpecificationId = null;

    @JsonProperty("name")
    private String name = null;

    @JsonProperty("parentSpecificationHref")
    private String parentSpecificationHref = null;

    @JsonProperty("parentSpecificationId")
    private String parentSpecificationId = null;

    @JsonProperty("relationshipType")
    private String relationshipType = null;

    @JsonProperty("validFor")
    private TimePeriod validFor = null;
}
