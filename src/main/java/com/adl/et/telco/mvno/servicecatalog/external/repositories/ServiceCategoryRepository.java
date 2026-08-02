package com.adl.et.telco.mvno.servicecatalog.external.repositories;

import com.adl.et.telco.dte.mvno.plugin.tmf.domain.entities.Filter;
import com.adl.et.telco.dte.mvno.plugin.tmf.external.repositories.AbstractResourceRepository;
import com.adl.et.telco.mvno.servicecatalog.domain.entities.servicecatalog.ServiceCategory;
import com.adl.et.telco.mvno.servicecatalog.external.repositories.utils.RepositoryUtils;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.concurrent.Executor;

@Component
public class ServiceCategoryRepository extends AbstractResourceRepository<ServiceCategory> {

    public ServiceCategoryRepository(MongoTemplate mongoTemplate,
                                     @Qualifier("queryExecutor") Executor queryExecutor) {

        super(mongoTemplate, ServiceCategory.class, queryExecutor);
    }

    /**
     * Kept for the conversions the catalog needs on its own filters. tmf-plugin no longer
     * calls this hook, it types filter values itself when it builds the query criteria.
     */
    @Override
    protected void modifyFilters(List<Filter> filters) {

        filters.forEach(RepositoryUtils::convertFilterValueToDate);
    }
}
