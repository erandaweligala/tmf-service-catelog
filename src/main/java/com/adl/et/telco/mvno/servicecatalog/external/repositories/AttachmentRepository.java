package com.adl.et.telco.mvno.servicecatalog.external.repositories;

import com.adl.et.telco.mvno.servicecatalog.domain.entities.servicecatalog.AttachmentRefOrValueDocument;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Component;

@Component
public class AttachmentRepository extends AbstractSubResourceRepository<AttachmentRefOrValueDocument> {

    protected AttachmentRepository(MongoTemplate mongoTemplate) {

        super(mongoTemplate, AttachmentRefOrValueDocument.class);
    }
}
