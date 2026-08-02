package com.adl.et.telco.mvno.servicecatalog.external.repositories;

import com.adl.et.telco.dte.mvno.plugin.tmf.domain.entities.Filter;
import com.adl.et.telco.dte.mvno.plugin.tmf.external.repositories.AbstractResourceRepository;
import com.adl.et.telco.mvno.servicecatalog.domain.entities.servicecatalog.ServiceSpecification;
import com.adl.et.telco.mvno.servicecatalog.external.repositories.utils.RepositoryUtils;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;

@Component
public class ServiceSpecificationRepository extends AbstractResourceRepository<ServiceSpecification> {

    public ServiceSpecificationRepository(MongoTemplate mongoTemplate,
                                          @Qualifier("queryExecutor") Executor queryExecutor) {

        super(mongoTemplate, ServiceSpecification.class, queryExecutor);
    }

    /**
     * Kept for the conversions the catalog needs on its own filters. tmf-plugin no longer
     * calls this hook, it types filter values itself when it builds the query criteria.
     */
    @Override
    protected void modifyFilters(List<Filter> filters) {

        filters.forEach(filter -> {
            // Boolean conversions.
            if (("isBundle".equals(filter.getField()) ||
                    "productSpecCharacteristic.productSpecCharacteristicValue.isDefault".equals(filter.getField()) ||
                    "featureSpecification.isBundle".equals(filter.getField()) ||
                    "featureSpecification.isEnabled".equals(filter.getField()) ||
                    "featureSpecification.featureSpecCharacteristic.configurable".equals(filter.getField()) ||
                    "featureSpecification.featureSpecCharacteristic.extensible".equals(filter.getField()) ||
                    "featureSpecification.featureSpecCharacteristic.isUnique".equals(filter.getField()) ||
                    "featureSpecification.featureSpecCharacteristic.featureSpecCharacteristicValue.isDefault".equals(filter.getField()) ||
                    "specCharacteristic.configurable".equals(filter.getField()) ||
                    "specCharacteristic.extensible".equals(filter.getField()) ||
                    "specCharacteristic.isUnique".equals(filter.getField()) ||
                    "specCharacteristic.characteristicValueSpecification.isDefault".equals(filter.getField())) &&
                    filter.getValue().length > 0) {

                filter.setValue(new Object[]{Boolean.valueOf((String) filter.getValue()[0])});
            }

            // Datetime conversions.
            RepositoryUtils.convertFilterValueToDate(filter);

            // Float conversions.
            if ("attachment.size.amount".equals(filter.getField())) {
                filter.setValue(Arrays.stream(filter.getValue())
                        .map(o -> Float.valueOf((String) o))
                        .toArray());
            }

            // Integer conversions.
            if ("featureSpecification.featureSpecCharacteristic.maxCardinality".equals(filter.getField()) ||
                    "featureSpecification.featureSpecCharacteristic.minCardinality".equals(filter.getField()) ||
                    "specCharacteristic.maxCardinality".equals(filter.getField()) ||
                    "specCharacteristic.minCardinality".equals(filter.getField()) ||
                    "featureSpecification.featureSpecCharacteristic.featureSpecCharacteristicValue.valueFrom".equals(filter.getField()) ||
                    "featureSpecification.featureSpecCharacteristic.featureSpecCharacteristicValue.valueTo".equals(filter.getField()) ||
                    "specCharacteristic.characteristicValueSpecification.valueFrom".equals(filter.getField()) ||
                    "specCharacteristic.characteristicValueSpecification.valueTo".equals(filter.getField())) {
                filter.setValue(Arrays.stream(filter.getValue())
                        .map(o -> Integer.valueOf((String) o))
                        .toArray());
            }
        });
    }
}
