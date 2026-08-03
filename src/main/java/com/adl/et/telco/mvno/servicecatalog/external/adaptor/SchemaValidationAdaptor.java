package com.adl.et.telco.mvno.servicecatalog.external.adaptor;

import com.adl.et.telco.dte.mvno.plugin.tmf.domain.exception.DomainException;
import com.adl.et.telco.dte.mvno.plugin.tmf.external.webclients.util.RestClient;
import com.adl.et.telco.mvno.servicecatalog.domain.boundary.SchemaValidationAdaptorInterface;
import com.adl.et.telco.mvno.servicecatalog.domain.dto.SchemaValidationRequest;
import com.adl.et.telco.mvno.servicecatalog.domain.dto.SchemaValidationResult;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.Objects;

/**
 * Calls the schema validation API of Product Catalog Management over REST.
 *
 * <p>The base URL of that service is configured with {@code tmf.services.productCatalog.url} and
 * has to point at its API context, for example
 * {@code http://localhost:31001/tmf-api/productCatalogManagement/v4}.</p>
 */
@Component
public class SchemaValidationAdaptor implements SchemaValidationAdaptorInterface {

    private static final String VALIDATION_PATH = "/schema/validate";
    private static final String SCHEMA_VALIDATION_FAILED_CODE = "SCHEMA_VALIDATION_FAILED";

    private final RestClient restClient;
    private final ObjectMapper objectMapper;
    private final String productCatalogUrl;

    public SchemaValidationAdaptor(RestClient restClient, ObjectMapper objectMapper,
                                   @Value("${tmf.services.productCatalog.url}") String productCatalogUrl) {

        this.restClient = restClient;
        this.objectMapper = objectMapper;
        this.productCatalogUrl = normalize(productCatalogUrl);
    }

    @Override
    public SchemaValidationResult validate(String schemaType, String name, Map<String, Object> data) {

        SchemaValidationRequest request = new SchemaValidationRequest();

        request.setSchemaType(schemaType);
        request.setName(name);
        request.setData(data);

        String body;
        try {
            body = objectMapper.writeValueAsString(request);
        } catch (JsonProcessingException e) {
            throw new DomainException("Could not read json validated against schema " + name,
                    SCHEMA_VALIDATION_FAILED_CODE);
        }

        SchemaValidationResult result = restClient
                .postRequest(productCatalogUrl + VALIDATION_PATH, body, headers(), SchemaValidationResult.class);

        if (Objects.isNull(result)) {
            throw new DomainException("No response from the schema validation service for schema " + name,
                    SCHEMA_VALIDATION_FAILED_CODE);
        }

        return result;
    }

    /**
     * Strip the surrounding whitespace and the trailing slash of the configured URL. A value that
     * carries a leading space, which a configuration file or a config map gives away easily, is
     * encoded to {@code %20http://...} by the RestTemplate and makes every call fail with
     * "Illegal character in scheme name".
     *
     * @param url configured base URL of the product catalog.
     * @return URL the validation path is appended to.
     */
    private static String normalize(String url) {

        String trimmed = Objects.isNull(url) ? "" : url.trim();

        return trimmed.endsWith("/") ? trimmed.substring(0, trimmed.length() - 1) : trimmed;
    }

    private HttpHeaders headers() {

        HttpHeaders headers = new HttpHeaders();

        headers.setContentType(MediaType.APPLICATION_JSON);

        return headers;
    }
}
