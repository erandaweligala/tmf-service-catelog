package com.adl.et.telco.mvno.servicecatalog.domain.processor.utils;

import com.adl.et.telco.dte.mvno.plugin.tmf.domain.boundary.ResourceRepositoryInterface;
import com.adl.et.telco.dte.mvno.plugin.tmf.domain.boundary.UrlResolverAdaptorInterface;
import com.adl.et.telco.dte.mvno.plugin.tmf.domain.exception.DomainException;
import com.adl.et.telco.mvno.servicecatalog.domain.boundary.JsonSubResourceRepositoryInterface;
import com.adl.et.telco.mvno.servicecatalog.domain.boundary.SchemaRepositoryInterface;
import com.adl.et.telco.mvno.servicecatalog.domain.boundary.SubResourceRepositoryInterface;
import com.adl.et.telco.mvno.servicecatalog.domain.entities.servicecatalog.BaseSubResourceDocument;
import com.adl.et.telco.mvno.servicecatalog.domain.entities.servicecatalog.CatalogResourceDocument;
import com.adl.et.telco.mvno.servicecatalog.domain.entities.servicecatalog.Schema;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.networknt.schema.JsonSchema;
import com.networknt.schema.JsonSchemaFactory;
import com.networknt.schema.SpecVersion;
import com.networknt.schema.ValidationMessage;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.Set;

@Component
public class ProcessorUtils {

    private static final String INVALID_SUB_RESOURCE_CODE = "INVALID_SUB_RESOURCE_ID";
    private static final String WITH_ID_MSG_PART = " with ID ";
    private static final String NO_MSG_PART = "No ";

    private final ModelMapper mapper;
    private final UrlResolverAdaptorInterface urlResolver;
    private final SchemaRepositoryInterface schemaRepository;
    private final ObjectMapper objectMapper;

    public ProcessorUtils(ModelMapper mapper, UrlResolverAdaptorInterface urlResolver,
                          SchemaRepositoryInterface schemaRepository, ObjectMapper objectMapper) {
        this.mapper = mapper;
        this.urlResolver = urlResolver;
        this.schemaRepository = schemaRepository;
        this.objectMapper = objectMapper;
    }

    public <T extends BaseSubResourceDocument, D extends T> void updateRefAndDocument(List<T> subResources,
                                                                                      Class<D> documentType,
                                                                                      SubResourceRepositoryInterface<D> repository) {

        if (subResources != null) {
            subResources.forEach(subResource -> {
                if (subResource.getId() == null) {
                    D saved = repository.save(mapper.map(subResource, documentType));

                    subResource.setHref(urlResolver.createHref(documentType, saved.getId()));
                    subResource.setId(saved.getId());
                } else {
                    if (!repository.exists(subResource.getId())) {

                        throw new DomainException(NO_MSG_PART + subResource.getClass().getSimpleName() +
                                WITH_ID_MSG_PART + subResource.getId(), INVALID_SUB_RESOURCE_CODE);
                    }

                    repository.save(mapper.map(subResource, documentType));
                    subResource.setHref(urlResolver.createHref(documentType, subResource.getId()));
                }
            });
        }
    }

    public void updateRefAndDocument(List<Map<String, Object>> subResources,
                                     String collection,
                                     JsonSubResourceRepositoryInterface repository) {

        if (subResources != null) {
            subResources.forEach(subResource -> {
                if (subResource.getOrDefault("id", null) == null) {
                    Map<String, Object> saved = repository.save(collection, subResource);

                    subResource.put("href", urlResolver.createHref(collection, saved.get("id").toString()));
                    subResource.put("id", saved.get("id"));
                } else {
                    if (!repository.exists(collection, subResource.get("id").toString())) {

                        throw new DomainException(NO_MSG_PART + collection +
                                WITH_ID_MSG_PART + subResource.get("id").toString(), INVALID_SUB_RESOURCE_CODE);
                    }

                    repository.save(collection, subResource);
                    subResource.put("href", urlResolver.createHref(collection, subResource.get("id").toString()));
                }
            });
        }
    }

    public <T extends BaseSubResourceDocument, D extends CatalogResourceDocument>
    void checkRef(List<T> subResources,
                  Class<D> documentType,
                  ResourceRepositoryInterface<D> repository) {

        if (subResources != null) {
            subResources.forEach(subResource -> {
                if (subResource.getId() != null && !repository.exists(subResource.getId())) {
                    throw new DomainException(NO_MSG_PART + documentType.getSimpleName() + WITH_ID_MSG_PART +
                            subResource.getId(), INVALID_SUB_RESOURCE_CODE);
                }
            });
        }
    }

    public <T extends BaseSubResourceDocument, D extends CatalogResourceDocument>
    void checkRef(T subResource,
                  Class<D> documentType,
                  ResourceRepositoryInterface<D> repository) {

        if (subResource != null && subResource.getId() != null && !repository.exists(subResource.getId())) {
            throw new DomainException(NO_MSG_PART + documentType.getSimpleName() + WITH_ID_MSG_PART +
                    subResource.getId(), INVALID_SUB_RESOURCE_CODE);
        }
    }

    public void validateBySchema(Map<String, Object> json) {
        if (!json.containsKey("@type")) {
            return;
        }
        String type = json.get("@type").toString();
        validateBySchema(json, type);
    }
    public void validateBySchema(Map<String, Object> json, String type) {
        Schema schema = schemaRepository.findOneByName(type)
                .orElseThrow(() -> new DomainException("No schema for " + type));
        JsonSchemaFactory schemaFactory = JsonSchemaFactory.getInstance(SpecVersion.VersionFlag.V4);
        JsonSchema jsonSchema;
        try {
            jsonSchema = schemaFactory.getSchema(objectMapper.writeValueAsString(schema.getSchema()));
        } catch (JsonProcessingException e) {
            throw new DomainException("Could not read schema");
        }
        try {
            Set<ValidationMessage> errors = jsonSchema
                    .validate(objectMapper.readTree(objectMapper.writeValueAsString(json)));
            if (!errors.isEmpty()) {
                throw new DomainException("Invalid schema with errors : " + formatSchemaErrors(errors));
            }
        } catch (JsonProcessingException e) {
            throw new DomainException("Could not read json");
        }
    }

    private String formatSchemaErrors(Set<ValidationMessage> validationMessages) {

        StringBuilder stringBuilder = new StringBuilder();

        validationMessages.forEach(validationMessage -> {
            if (!stringBuilder.toString().isEmpty()) {
                stringBuilder.append(", ");
            }
            stringBuilder.append(validationMessage.getPath());
            stringBuilder.append(" - ");
            stringBuilder.append(validationMessage.getMessage());
        });

        return stringBuilder.toString();
    }

}
