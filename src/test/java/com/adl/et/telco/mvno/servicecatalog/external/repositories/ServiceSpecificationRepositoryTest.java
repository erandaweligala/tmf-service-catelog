package com.adl.et.telco.mvno.servicecatalog.external.repositories;


import com.adl.et.telco.mvno.servicecatalog.domain.entities.servicecatalog.ServiceSpecification;
import com.mongodb.client.result.DeleteResult;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Query;
import java.util.Optional;

class ServiceSpecificationRepositoryTest {

    ServiceSpecificationRepository repository;
    MongoTemplate mockMongoTemplate;

    @BeforeEach
    void setUp() {
        mockMongoTemplate = Mockito.mock(MongoTemplate.class);
        // Run the parallel count and results queries on the calling thread.
        repository = new ServiceSpecificationRepository(mockMongoTemplate, Runnable::run);
    }

//    @Test
//    void noFieldNoFilterNoPaginationTest() {
//
//        List<Filter> filters = new ArrayList<>();
//        String fields = "";
//        Pageable pageable = new Pageable();
//
//        AggregationResults<ServiceSpecification> mockResult = Mockito.mock(AggregationResults.class);
//
//        Mockito.when(mockMongoTemplate.aggregate(
//                Mockito.argThat(aggregation -> !aggregation.getPipeline().getOperations().isEmpty()
//                        && aggregation.getPipeline().getOperations().get(0) instanceof ProjectionOperation),
//                Mockito.eq(ServiceSpecification.class),
//                Mockito.eq(ServiceSpecification.class)
//        )).thenReturn(mockResult);
//
//        ServiceSpecification result1 = new ServiceSpecification();
//        result1.setId("1");
//        ServiceSpecification result2 = new ServiceSpecification();
//        result2.setId("2");
//
//        Mockito.when(mockResult.getMappedResults()).thenReturn(Arrays.asList(result1, result2));
//
//        Page<ServiceSpecification> result = repository.query(filters, fields, pageable);
//
//        Assertions.assertEquals(2, result.getContent().size());
//        Assertions.assertEquals(result1.getId(), result.getContent().get(0).getId());
//        Assertions.assertEquals(result2.getId(), result.getContent().get(1).getId());
//    }
//
//    @Test
//    void fieldFilterPaginationTest() {
//
//        List<Filter> filters = Arrays.asList(
//                new Filter("name", new Object[]{"name"}, FilterOperation.IS),
//                new Filter("description", new Object[]{"description"}, FilterOperation.REGEX),
//                new Filter("productSpecCharacteristic.maxCardinality", new Object[]{"1"}, FilterOperation.REGEX),
//                new Filter("lastUpdate", new Object[]{"2021-06-03T09:59:34.533+05:30"}, FilterOperation.LT)
//        );
//
//        String fields = "name,description,attachment";
//        Pageable pageable = new Pageable(10, 10);
//
//        AggregationResults<ServiceSpecification> mockResult = Mockito.mock(AggregationResults.class);
//
//        Mockito.when(mockMongoTemplate.aggregate(
//                Mockito.argThat(aggregation -> aggregation.getPipeline().getOperations().size() == 4 &&
//                        aggregation.getPipeline().getOperations().get(0) instanceof MatchOperation),
//                Mockito.eq(ServiceSpecification.class),
//                Mockito.eq(ServiceSpecification.class)
//        )).thenReturn(mockResult);
//
//        Mockito.when(mockMongoTemplate.count(Mockito.any(Query.class), Mockito.eq(ServiceSpecification.class)))
//                .thenReturn(2L);
//
//        ServiceSpecification result1 = new ServiceSpecification();
//        result1.setId("1");
//        ServiceSpecification result2 = new ServiceSpecification();
//        result2.setId("2");
//
//        Mockito.when(mockResult.getMappedResults()).thenReturn(Arrays.asList(result1, result2));
//
//        Page<ServiceSpecification> result = repository.query(filters, fields, pageable);
//
//        Assertions.assertEquals(2, result.getContent().size());
//        Assertions.assertEquals(result1.getId(), result.getContent().get(0).getId());
//        Assertions.assertEquals(result2.getId(), result.getContent().get(1).getId());
//        Assertions.assertEquals(2, result.getTotal());
//    }

    @Test
    void getByIdTest() {

        ServiceSpecification result = new ServiceSpecification();
        result.setId("id");

        Mockito.when(mockMongoTemplate.findById("id", ServiceSpecification.class))
                .thenReturn(result);

        Optional<ServiceSpecification> actual = repository.get("id");

        Assertions.assertTrue(actual.isPresent());
        Assertions.assertEquals("id", actual.get().getId());
    }

    @Test
    void saveTest() {

        ServiceSpecification toSave = new ServiceSpecification();
        toSave.setName("name");

        ServiceSpecification saved = new ServiceSpecification();
        saved.setName("name");
        saved.setId("id");

        Mockito.when(mockMongoTemplate.save(Mockito.argThat(value -> value instanceof ServiceSpecification &&
                "name".equals(((ServiceSpecification) value).getName()))))
                .thenReturn(saved);

        ServiceSpecification result = repository.save(toSave);

        Assertions.assertEquals("id", result.getId());
    }

    @Test
    void deleteTest() {

        Mockito.when(mockMongoTemplate.remove(Mockito.any(Query.class), Mockito.eq(ServiceSpecification.class)))
                .thenReturn(Mockito.mock(DeleteResult.class));

        repository.delete("id");

        Mockito.verify(mockMongoTemplate, Mockito.times(1))
                .remove(Mockito.any(Query.class), Mockito.eq(ServiceSpecification.class));
    }
}