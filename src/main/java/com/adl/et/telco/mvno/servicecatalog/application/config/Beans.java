package com.adl.et.telco.mvno.servicecatalog.application.config;

import com.adl.et.telco.dte.mvno.plugin.tmf.external.adaptors.util.TmfUrlConfig;
import com.adl.et.telco.mvno.servicecatalog.domain.entities.servicecatalog.*;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Beans {

    @Bean
    public ModelMapper modelMapper() {

        ModelMapper mapper = new ModelMapper();
        mapper.getConfiguration()
                .setSkipNullEnabled(true);

        return mapper;
    }

    @Bean
    public TmfUrlConfig urlConfig() {

        return new TmfUrlConfig()
                .addConfig(ServiceSpecification.class, Constants.UrlConstants.SERVICE_SPECIFICATION_RESOURCE)
                .addConfig(ServiceCategory.class, Constants.UrlConstants.SERVICE_CATEGORY_RESOURCE)
                .addConfig(ServiceCatalog.class, Constants.UrlConstants.SERVICE_CATALOG_RESOURCE)
                .addConfig(AttachmentRefOrValue.class.getSimpleName(), Constants.UrlConstants.ATTACHMENT_RESOURCE)
                .addConfig(AttachmentRefOrValueDocument.class.getSimpleName(), Constants.UrlConstants.ATTACHMENT_RESOURCE)
                .addConfig(ServiceCandidate.class, Constants.UrlConstants.SERVICE_CANDIDATE_RESOURCE);
    }
}
