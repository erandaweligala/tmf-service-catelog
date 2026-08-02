package com.adl.et.telco.mvno.servicecatalog.application.transport.request.entities.servicecatalog;

import com.adl.et.telco.mvno.servicecatalog.domain.entities.servicecatalog.TimePeriod;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class FeatureSpecificationRequestEntity {

    @JsonProperty("id")
    private String id = null;

    @JsonProperty("isBundle")
    private Boolean isBundle = null;

    @JsonProperty("isEnabled")
    private Boolean isEnabled = null;

    @JsonProperty("name")
    private String name = null;

    @JsonProperty("version")
    private String version = null;

    @JsonProperty("constraint")
    private List<ConstraintRefRequestEntity> constraint = null;

    @JsonProperty("featureSpecCharacteristic")
    private List<FeatureSpecificationCharacteristicRequestEntity> featureSpecCharacteristic = null;

    @JsonProperty("featureSpecRelationship")
    private List<FeatureSpecificationRelationshipRequestEntity> featureSpecRelationship = null;

    @JsonProperty("validFor")
    private TimePeriod validFor = null;


}
