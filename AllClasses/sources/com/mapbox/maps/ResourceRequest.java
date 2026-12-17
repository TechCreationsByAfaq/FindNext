package com.mapbox.maps;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class ResourceRequest implements Serializable {
    private final boolean cancelled;
    private final RequestInfo request;
    private final ResponseInfo response;
    private final RequestDataSourceType source;
    private final EventTimeInterval timeInterval;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public ResourceRequest(RequestDataSourceType r12, RequestInfo r22, ResponseInfo r32, boolean r42, EventTimeInterval r52) {
        this.source = r12;
        this.request = r22;
        this.response = r32;
        this.cancelled = r42;
        this.timeInterval = r52;
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L26:
        return false;
    L8:
        if (ResourceRequest.class != r52.getClass()) goto L26;
        ResourceRequest r53 = (ResourceRequest) r52;
        if (Objects.equals(this.source, r53.source) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.request, r53.request) == true) goto L17;
        return false;
    L17:
        if (Objects.equals(this.response, r53.response) == true) goto L20;
        return false;
    L20:
        if (this.cancelled == r53.cancelled) goto L23;
        return false;
    L23:
        if (Objects.equals(this.timeInterval, r53.timeInterval) == true) goto L25;
        return false;
    L25:
        return true;
    }

    public boolean getCancelled() {
        return this.cancelled;
    }

    public RequestInfo getRequest() {
        return this.request;
    }

    public ResponseInfo getResponse() {
        return this.response;
    }

    public RequestDataSourceType getSource() {
        return this.source;
    }

    public EventTimeInterval getTimeInterval() {
        return this.timeInterval;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.source, this.request, this.response, Boolean.valueOf(this.cancelled), this.timeInterval});
    }

    public String toString() {
        return "[source: " + RecordUtils.fieldToString(this.source) + ", request: " + RecordUtils.fieldToString(this.request) + ", response: " + RecordUtils.fieldToString(this.response) + ", cancelled: " + RecordUtils.fieldToString(Boolean.valueOf(this.cancelled)) + ", timeInterval: " + RecordUtils.fieldToString(this.timeInterval) + "]";
    }
}
