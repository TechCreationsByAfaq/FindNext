package com.mapbox.maps;

import S0.r;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class ResourceRequestError implements Serializable {
    private final String message;
    private final RequestErrorType reason;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public ResourceRequestError(RequestErrorType r12, String r22) {
        this.reason = r12;
        this.message = r22;
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L17:
        return false;
    L8:
        if (ResourceRequestError.class != r52.getClass()) goto L17;
        ResourceRequestError r53 = (ResourceRequestError) r52;
        if (Objects.equals(this.reason, r53.reason) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.message, r53.message) == true) goto L16;
        return false;
    L16:
        return true;
    }

    public String getMessage() {
        return this.message;
    }

    public RequestErrorType getReason() {
        return this.reason;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.reason, this.message});
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[reason: ");
        r02.append(RecordUtils.fieldToString(this.reason));
        r02.append(", message: ");
        return r.s(this.message, r02, "]");
    }
}
