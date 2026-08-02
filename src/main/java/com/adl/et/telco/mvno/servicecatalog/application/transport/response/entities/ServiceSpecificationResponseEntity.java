package com.adl.et.telco.mvno.servicecatalog.application.transport.response.entities;

import com.adl.et.telco.mvno.servicecatalog.application.transport.request.entities.servicecatalog.*;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.time.OffsetDateTime;
import java.util.List;

@Data
public class ServiceSpecificationResponseEntity {
    @JsonProperty("id")
    private String id = null;

    @JsonProperty("href")
    private String href = null;

    @JsonProperty("description")
    private String description = null;

    @JsonProperty("isBundle")
    private Boolean isBundle = null;

    @JsonProperty("lastUpdate")
    private OffsetDateTime lastUpdate = null;

    @JsonProperty("lifecycleStatus")
    private String lifecycleStatus = null;

    @JsonProperty("name")
    private String name = null;

    @JsonProperty("version")
    private String version = null;

    @JsonProperty("attachment")
    private List<AttachmentRefOrValueRequestEntity> attachment = null;

    @JsonProperty("constraint")
    private List<ConstraintRefRequestEntity> constraint = null;

    @JsonProperty("entitySpecRelationship")
    private List<EntitySpecificationRelationshipRequestEntity> entitySpecRelationship = null;

    @JsonProperty("featureSpecification")
    private List<FeatureSpecificationRequestEntity> featureSpecification = null;

    @JsonProperty("relatedParty")
    private List<RelatedPartyRequestEntity> relatedParty = null;

    @JsonProperty("resourceSpecification")
    private List<ResourceSpecificationRefRequestEntity> resourceSpecification = null;

    @JsonProperty("serviceLevelSpecification")
    private List<ServiceLevelSpecificationRefRequestEntity> serviceLevelSpecification = null;

    @JsonProperty("serviceSpecRelationship")
    private List<ServiceSpecRelationshipRequestEntity> serviceSpecRelationship = null;

    @JsonProperty("specCharacteristic")
    private List<CharacteristicSpecificationRequestEntity> specCharacteristic = null;

    @JsonProperty("targetEntitySchema")
    private TargetEntitySchemaRequestEntity targetEntitySchema = null;

    @JsonProperty("validFor")
    private TimePeriodRequestEntity validFor = null;

    @JsonProperty("@baseType")
    private String baseType = null;

    @JsonProperty("@schemaLocation")
    private String schemaLocation = null;

    @JsonProperty("@type")
    private String type = null;
}
