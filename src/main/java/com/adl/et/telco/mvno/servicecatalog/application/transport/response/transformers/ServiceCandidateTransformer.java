package com.adl.et.telco.mvno.servicecatalog.application.transport.response.transformers;

import com.adl.et.telco.dte.mvno.plugin.tmf.application.transport.response.transformers.ResponseTransformer;
import com.adl.et.telco.mvno.servicecatalog.application.transport.response.entities.ServiceCandidateResponseEntity;
import com.adl.et.telco.mvno.servicecatalog.domain.entities.servicecatalog.ServiceCandidate;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class ServiceCandidateTransformer implements ResponseTransformer<ServiceCandidate> {

    private final ObjectMapper objectMapper;
    private final ModelMapper modelMapper;

    public ServiceCandidateTransformer(ObjectMapper objectMapper, ModelMapper modelMapper) {
        this.objectMapper = objectMapper;
        this.modelMapper = modelMapper;
    }

    @Override
    public Map<String, Object> transform(ServiceCandidate entity) {

        return objectMapper.convertValue(modelMapper.map(entity, ServiceCandidateResponseEntity.class),
                objectMapper.getTypeFactory().constructMapType(Map.class, String.class, Object.class));
    }
}
