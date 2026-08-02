package com.adl.et.telco.mvno.servicecatalog.application.transport.request.entities.servicecatalog;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.time.OffsetDateTime;

@Data
public class TimePeriodRequestEntity {

    @JsonProperty("endDateTime")
    private OffsetDateTime endDateTime = null;

    @JsonProperty("startDateTime")
    private OffsetDateTime startDateTime = null;
}
