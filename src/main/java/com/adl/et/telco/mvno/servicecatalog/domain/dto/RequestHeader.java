package com.adl.et.telco.mvno.servicecatalog.domain.dto;

import lombok.Data;

@Data
public class RequestHeader {
    private String requestId;
    private String timestamp;
    private String channel;
    private String userId;
    private String tenantId;

}
