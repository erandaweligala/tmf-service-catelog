# Service Catalog Management Service

## Service Catalog Management API REST Specification
>TMF633 
Release 19.0.0
test

- [API consumer guide](docs/api_consumer_guide.md)

## Build and runtime requirements

- Java 11 (bytecode target 11)
- Spring Boot 2.7.18, Spring Cloud 2021.0.9
- tmf-plugin 5.2.11, pluginenabler 2.0.4

The service uses the `javax.*` servlet and validation namespaces, matching the plugin baseline.

## API documentation

The documentation is served by the `springdoc-openapi-ui` that ships with tmf-plugin:

| Endpoint | Purpose |
| --- | --- |
| `/swagger-ui.html` | Swagger UI |
| `/v3/api-docs` | OpenAPI 3 document as JSON |
| `/v3/api-docs.yaml` | OpenAPI 3 document as YAML |

These paths are relative to the service root, not to `app.context.absolute`, so with
`server.port: 31002` the UI is at `http://localhost:31002/swagger-ui.html`.

Springfox must not be added back. It serves a different, older UI and both libraries register
resource handlers for the documentation paths.

## Schema validation

The values of the specification characteristics are validated against JSON schemas, and those
schemas are owned by Product Catalog Management. This service does not store them and does not
validate on its own: `ProcessorUtils.validateBySchema` posts the document to the schema
validation API of that service, `POST {productCatalogUrl}/schema/validate`, and turns its answer
into the validation error reported to the caller.

The base URL is configured with `tmf.services.productCatalog.url` and has to point at the API
context of the product catalog, for example
`http://localhost:31001/tmf-api/productCatalogManagement/v4`. Every schema used by this service
has to be loaded into the product catalog, a schema that is not there is reported as
`No schema for <type>`.

## Notes on the tmf-plugin integration

- The repositories extend `AbstractResourceRepository`, which runs the count and the results
  query of a paged request in parallel on the shared `queryExecutor` provided by the plugin. The
  executor is a constructor argument, and it has to be injected with
  `@Qualifier("queryExecutor")` because this service also defines an `asyncExecutor`.
- The pooled `RestTemplate` comes from the plugin and is configured with `tmf.http.pool.max-total`
  and `tmf.http.pool.max-per-route`.
- The plugin no longer calls the `modifyFilters` hook; it types filter values itself when it
  builds the query criteria. The overrides in the repositories are kept for the conversions this
  service needs on its own filters.
