package com.mapbox.maps;

import S0.r;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public final class RequestInfo implements Serializable {
    private final List<RequestLoadingMethodType> loadingMethod;
    private final RequestPriorityType priority;
    private final RequestResourceType resource;
    private final String url;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public RequestInfo(String r12, RequestResourceType r22, RequestPriorityType r32, List<RequestLoadingMethodType> r42) {
        this.url = r12;
        this.resource = r22;
        this.priority = r32;
        this.loadingMethod = r42;
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L23:
        return false;
    L8:
        if (RequestInfo.class != r52.getClass()) goto L23;
        RequestInfo r53 = (RequestInfo) r52;
        if (Objects.equals(this.url, r53.url) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.resource, r53.resource) == true) goto L17;
        return false;
    L17:
        if (Objects.equals(this.priority, r53.priority) == true) goto L20;
        return false;
    L20:
        if (Objects.equals(this.loadingMethod, r53.loadingMethod) == true) goto L22;
        return false;
    L22:
        return true;
    }

    public List<RequestLoadingMethodType> getLoadingMethod() {
        return this.loadingMethod;
    }

    public RequestPriorityType getPriority() {
        return this.priority;
    }

    public RequestResourceType getResource() {
        return this.resource;
    }

    public String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.url, this.resource, this.priority, this.loadingMethod});
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[url: ");
        r.z(this.url, r02, ", resource: ");
        r02.append(RecordUtils.fieldToString(this.resource));
        r02.append(", priority: ");
        r02.append(RecordUtils.fieldToString(this.priority));
        r02.append(", loadingMethod: ");
        r02.append(RecordUtils.fieldToString(this.loadingMethod));
        r02.append("]");
        return r02.toString();
    }
}
