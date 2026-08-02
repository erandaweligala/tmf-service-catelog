package com.adl.et.telco.mvno.servicecatalog.domain.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ResponseHeader {
    private String requestId;
    private LocalDateTime timestamp;
    private String code;
    private String desc;
}
