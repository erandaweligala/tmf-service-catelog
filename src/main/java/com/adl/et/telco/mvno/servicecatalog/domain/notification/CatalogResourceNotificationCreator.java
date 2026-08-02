package com.adl.et.telco.mvno.servicecatalog.domain.notification;

import com.adl.et.telco.dte.mvno.plugin.tmf.domain.entities.Notification;
import com.adl.et.telco.dte.mvno.plugin.tmf.domain.entities.PatchDef;
import com.adl.et.telco.dte.mvno.plugin.tmf.domain.notification.AbstractResourceNotificationCreator;
import com.adl.et.telco.mvno.servicecatalog.domain.entities.servicecatalog.CatalogResourceDocument;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public abstract class CatalogResourceNotificationCreator<T extends CatalogResourceDocument>
        extends AbstractResourceNotificationCreator<T> {

    private static final String UPDATE_EVENT_POSTFIX = "ChangeNotification";

    private final String eventTypeName;

    protected CatalogResourceNotificationCreator(String eventPayloadName,
                                                 String eventTypeName,
                                                 ObjectMapper mapper) {

        super(eventPayloadName, eventTypeName, mapper);

        this.eventTypeName = eventTypeName;
    }

    @Override
    public List<Notification> updateNotifications(Map<String, Object> changeReq, T original, T merged, T updated) {
        if (!(changeReq.isEmpty() || Objects.equals(original, updated))) {
            return Collections.singletonList(createNotification(eventTypeName + UPDATE_EVENT_POSTFIX,
                    updated));
        }
        return Collections.emptyList();
    }

    @Override
    public List<Notification> updateNotifications(List<PatchDef> changeReq, T original, T merged, T updated) {
        if (!(changeReq.isEmpty() || Objects.equals(original, updated))) {
            return Collections.singletonList(createNotification(eventTypeName + UPDATE_EVENT_POSTFIX,
                    updated));
        }
        return Collections.emptyList();
    }
}
