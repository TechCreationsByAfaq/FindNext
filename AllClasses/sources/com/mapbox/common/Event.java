package com.mapbox.common;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.bindgen.Value;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public class Event implements Serializable {
    private final Value attributes;
    private final DeferredDeliveryRequestOptions deferredOptions;
    private EventPriority priority;

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public Event(EventPriority r12, Value r22, DeferredDeliveryRequestOptions r32) {
        this.priority = r12;
        this.attributes = r22;
        this.deferredOptions = r32;
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L20:
        return false;
    L8:
        if (getClass() != r52.getClass()) goto L20;
        Event r53 = (Event) r52;
        if (Objects.equals(this.priority, r53.priority) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.attributes, r53.attributes) == true) goto L17;
        return false;
    L17:
        if (Objects.equals(this.deferredOptions, r53.deferredOptions) == true) goto L19;
        return false;
    L19:
        return true;
    }

    public Value getAttributes() {
        return this.attributes;
    }

    public DeferredDeliveryRequestOptions getDeferredOptions() {
        return this.deferredOptions;
    }

    public EventPriority getPriority() {
        return this.priority;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.priority, this.attributes, this.deferredOptions});
    }

    public void setPriority(EventPriority r12) {
        this.priority = r12;
    }

    public String toString() {
        return "[priority: " + RecordUtils.fieldToString(this.priority) + ", attributes: " + RecordUtils.fieldToString(this.attributes) + ", deferredOptions: " + RecordUtils.fieldToString(this.deferredOptions) + "]";
    }

    public Event(Value r12, DeferredDeliveryRequestOptions r22) {
        this.attributes = r12;
        this.deferredOptions = r22;
        this.priority = EventPriority.QUEUED;
    }
}
