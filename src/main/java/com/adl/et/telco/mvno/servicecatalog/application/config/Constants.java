package com.adl.et.telco.mvno.servicecatalog.application.config;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class Constants {

    @NoArgsConstructor(access = AccessLevel.PRIVATE)
    public static class UrlConstants {
        public static final String SERVICE_SPECIFICATION_RESOURCE = "serviceSpecification";
        public static final String SERVICE_CATEGORY_RESOURCE = "serviceCategory";
        public static final String SERVICE_CATALOG_RESOURCE = "serviceCatalog";
        public static final String ATTACHMENT_RESOURCE = "attachment";
        public static final String SERVICE_CANDIDATE_RESOURCE = "serviceCandidate";
    }
}
