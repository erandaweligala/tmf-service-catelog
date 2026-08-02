package com.adl.et.telco.mvno.servicecatalog.external.repositories;

import com.adl.et.telco.mvno.servicecatalog.domain.entities.servicecatalog.Schema;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface SchemaRepository extends MongoRepository<Schema, String> {

    Optional<Schema> findOneByName(String name);
}
