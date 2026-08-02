package com.adl.et.telco.mvno.servicecatalog.application.transport.request.entities.servicecatalog;

import com.adl.et.telco.mvno.servicecatalog.domain.entities.servicecatalog.TimePeriod;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class CharacteristicValueSpecificationRequestEntity {

    @JsonProperty("isDefault")
    private Boolean isDefault = null;

    @JsonProperty("rangeInterval")
    private String rangeInterval = null;

    @JsonProperty("regex")
    private String regex = null;

    @JsonProperty("unitOfMeasure")
    private String unitOfMeasure = null;

    @JsonProperty("valueFrom")
    private Integer valueFrom = null;

    @JsonProperty("valueTo")
    private Integer valueTo = null;

    @JsonProperty("valueType")
    private String valueType = null;

    @JsonProperty("validFor")
    private TimePeriod validFor = null;

    @JsonProperty("value")
    private Object value = null;

    @JsonProperty("@baseType")
    private String baseType = null;

    @JsonProperty("@schemaLocation")
    private String schemaLocation = null;

    @JsonProperty("@type")
    private String type = null;

}
