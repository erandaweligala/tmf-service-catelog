package com.adl.et.telco.mvno.servicecatalog.application.transport.request.entities.servicecatalog;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import javax.validation.Valid;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.time.OffsetDateTime;
import java.util.List;

@Data
public class ServiceCategoryCreateRequestEntity {

    @JsonProperty("description")
    private String description = null;

    @JsonProperty("isRoot")
    private Boolean isRoot = null;

    @JsonProperty("lastUpdate")
    private OffsetDateTime lastUpdate = null;

    @JsonProperty("lifecycleStatus")
    private String lifecycleStatus = null;

    @JsonProperty("name")
    @NotNull
    @NotEmpty
    private String name = null;

    @JsonProperty("parentId")
    private String parentId = null;

    @JsonProperty("version")
    private String version = "1.0";

    @JsonProperty("category")
    private List<ServiceCategoryRefRequestEntity> category = null;

    @JsonProperty("serviceCandidate")
    private List<ServiceCandidateRefRequestEntity> serviceCandidate = null;

    @JsonProperty("validFor")
    private TimePeriodRequestEntity validFor = null;

    @JsonProperty("@baseType")
    private String baseType = null;

    @JsonProperty("@schemaLocation")
    private String schemaLocation = null;

    @JsonProperty("@type")
    private String type = null;

}
