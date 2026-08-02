package com.adl.et.telco.mvno.servicecatalog.external.repositories;

import com.adl.et.telco.dte.mvno.plugin.tmf.domain.entities.Filter;
import com.adl.et.telco.dte.mvno.plugin.tmf.external.repositories.AbstractResourceRepository;
import com.adl.et.telco.mvno.servicecatalog.domain.entities.servicecatalog.ServiceCategory;
import com.adl.et.telco.mvno.servicecatalog.external.repositories.utils.RepositoryUtils;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ServiceCategoryRepository extends AbstractResourceRepository<ServiceCategory> {

    public ServiceCategoryRepository(MongoTemplate mongoTemplate) {

        super(mongoTemplate, ServiceCategory.class);
    }

    @Override
    protected void modifyFilters(List<Filter> filters) {

        filters.forEach(RepositoryUtils::convertFilterValueToDate);
    }
}
