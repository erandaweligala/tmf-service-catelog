package com.adl.et.telco.mvno.servicecatalog.application.transport.response.entities;

import com.adl.et.telco.mvno.servicecatalog.application.transport.request.entities.servicecatalog.ServiceCandidateRefRequestEntity;
import com.adl.et.telco.mvno.servicecatalog.application.transport.request.entities.servicecatalog.ServiceCategoryRefRequestEntity;
import com.adl.et.telco.mvno.servicecatalog.application.transport.request.entities.servicecatalog.TimePeriodRequestEntity;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.time.OffsetDateTime;
import java.util.List;

@Data
public class ServiceCategoryResponseEntity {

    @JsonProperty("id")
    private String id = null;

    @JsonProperty("href")
    private String href = null;

    @JsonProperty("description")
    private String description = null;

    @JsonProperty("isRoot")
    private Boolean isRoot = null;

    @JsonProperty("lastUpdate")
    private OffsetDateTime lastUpdate = null;

    @JsonProperty("lifecycleStatus")
    private String lifecycleStatus = null;

    @JsonProperty("name")
    private String name = null;

    @JsonProperty("parentId")
    private String parentId = null;

    @JsonProperty("version")
    private String version = null;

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
