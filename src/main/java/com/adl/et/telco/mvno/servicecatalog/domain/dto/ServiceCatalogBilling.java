package com.adl.et.telco.mvno.servicecatalog.domain.dto;

import lombok.Data;

@Data
public class ServiceCatalogBilling {
    private String name;
    private String description;
    private ExternalReference externalReference;
    private String tmfRef;
}
