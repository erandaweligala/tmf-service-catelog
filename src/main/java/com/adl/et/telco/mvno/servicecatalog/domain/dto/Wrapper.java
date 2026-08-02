package com.adl.et.telco.mvno.servicecatalog.domain.dto;

import lombok.Data;

@Data
public class Wrapper {
    private ServiceCatalogBilling requestBody;
    private RequestHeader requestHeader;
}
