package com.adl.et.telco.mvno.servicecatalog.application.transport.request.entities.servicecatalog;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import javax.validation.Valid;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.time.OffsetDateTime;
import java.util.List;

@Data
public class ServiceSpecificationCreateRequestEntity {

    @JsonProperty("description")
    private String description = null;

    @JsonProperty("isBundle")
    private Boolean isBundle = null;

    @JsonProperty("lastUpdate")
    private OffsetDateTime lastUpdate = null;

    @JsonProperty("lifecycleStatus")
    private String lifecycleStatus = null;

    @JsonProperty("name")
    @NotNull
    @NotEmpty
    private String name = null;

    @JsonProperty("version")
    private String version = "1.0";

    @JsonProperty("attachment")
    @Valid
    private List<AttachmentRefOrValueRequestEntity> attachment = null;

    @JsonProperty("constraint")
    @Valid
    private List<ConstraintRefRequestEntity> constraint = null;

    @JsonProperty("entitySpecRelationship")
    @Valid
    private List<EntitySpecificationRelationshipRequestEntity> entitySpecRelationship = null;

    @JsonProperty("featureSpecification")
    @Valid
    private List<FeatureSpecificationRequestEntity> featureSpecification = null;

    @JsonProperty("relatedParty")
    @Valid
    private List<RelatedPartyRequestEntity> relatedParty = null;

    @JsonProperty("resourceSpecification")
    @Valid
    private List<ResourceSpecificationRefRequestEntity> resourceSpecification = null;

    @JsonProperty("serviceLevelSpecification")
    @Valid
    private List<ServiceLevelSpecificationRefRequestEntity> serviceLevelSpecification = null;

    @JsonProperty("serviceSpecRelationship")
    @Valid
    private List<ServiceSpecRelationshipRequestEntity> serviceSpecRelationship = null;

    @JsonProperty("specCharacteristic")
    @Valid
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
