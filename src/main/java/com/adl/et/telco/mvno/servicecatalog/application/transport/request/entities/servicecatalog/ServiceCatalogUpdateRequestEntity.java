package com.adl.et.telco.mvno.servicecatalog.application.transport.request.entities.servicecatalog;

import com.adl.et.telco.mvno.servicecatalog.application.transport.request.entities.servicecatalog.RelatedPartyRequestEntity;
import com.adl.et.telco.mvno.servicecatalog.application.transport.request.entities.servicecatalog.TimePeriodRequestEntity;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import javax.validation.Valid;
import java.util.List;

@Data
public class ServiceCatalogUpdateRequestEntity {

    @JsonProperty("description")
    private String description = null;

    @JsonProperty("lifecycleStatus")
    private String lifecycleStatus = null;

    @JsonProperty("name")
    private String name = null;

    @JsonProperty("version")
    private String version = null;

    @JsonProperty("category")
    @Valid
    private List<ServiceCategoryRefRequestEntity> category = null;

    @JsonProperty("relatedParty")
    @Valid
    private List<RelatedPartyRequestEntity> relatedParty = null;

    @JsonProperty("validFor")
    private TimePeriodRequestEntity validFor = null;

    @JsonProperty("@baseType")
    private String baseType = null;

    @JsonProperty("@schemaLocation")
    private String schemaLocation = null;

    @JsonProperty("@type")
    private String type = null;

}
