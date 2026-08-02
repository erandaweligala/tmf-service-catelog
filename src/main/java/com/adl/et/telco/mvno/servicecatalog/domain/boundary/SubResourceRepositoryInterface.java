package com.adl.et.telco.mvno.servicecatalog.domain.boundary;

import com.adl.et.telco.mvno.servicecatalog.domain.entities.servicecatalog.BaseSubResourceDocument;

public interface SubResourceRepositoryInterface<T extends BaseSubResourceDocument> {

    T save(T entity);

    boolean exists(String id);
}
