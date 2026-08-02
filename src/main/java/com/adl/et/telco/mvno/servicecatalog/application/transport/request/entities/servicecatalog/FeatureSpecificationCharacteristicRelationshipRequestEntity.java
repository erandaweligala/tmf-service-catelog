package com.adl.et.telco.mvno.servicecatalog.application.transport.request.entities.servicecatalog;

import com.adl.et.telco.mvno.servicecatalog.domain.entities.servicecatalog.TimePeriod;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class FeatureSpecificationCharacteristicRelationshipRequestEntity {
    @JsonProperty("characteristicId")
    private String characteristicId = null;

    @JsonProperty("featureId")
    private String featureId = null;

    @JsonProperty("name")
    private String name = null;

    @JsonProperty("relationshipType")
    private String relationshipType = null;

    @JsonProperty("resourceSpecificationHref")
    private String resourceSpecificationHref = null;

    @JsonProperty("resourceSpecificationId")
    private String resourceSpecificationId = null;

    @JsonProperty("validFor")
    private TimePeriod validFor = null;
}
