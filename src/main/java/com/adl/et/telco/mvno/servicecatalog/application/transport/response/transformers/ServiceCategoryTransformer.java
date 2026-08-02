package com.adl.et.telco.mvno.servicecatalog.application.transport.response.transformers;

import com.adl.et.telco.dte.mvno.plugin.tmf.application.transport.response.transformers.ResponseTransformer;
import com.adl.et.telco.mvno.servicecatalog.application.transport.response.entities.ServiceCategoryResponseEntity;
import com.adl.et.telco.mvno.servicecatalog.domain.entities.servicecatalog.ServiceCategory;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class ServiceCategoryTransformer implements ResponseTransformer<ServiceCategory> {

    private final ObjectMapper objectMapper;
    private final ModelMapper modelMapper;

    public ServiceCategoryTransformer(ObjectMapper objectMapper, ModelMapper modelMapper) {
        this.objectMapper = objectMapper;
        this.modelMapper = modelMapper;
    }

    @Override
    public Map<String, Object> transform(ServiceCategory entity) {

        return objectMapper.convertValue(modelMapper.map(entity, ServiceCategoryResponseEntity.class),
                objectMapper.getTypeFactory().constructMapType(Map.class, String.class, Object.class));
    }
}
