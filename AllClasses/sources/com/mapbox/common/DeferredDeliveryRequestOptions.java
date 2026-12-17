package com.mapbox.common;

import com.mapbox.bindgen.RecordUtils;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public class DeferredDeliveryRequestOptions implements Serializable {
    private final long ttl;

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public DeferredDeliveryRequestOptions(long r12) {
        this.ttl = r12;
    }

    public boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L14:
        return false;
    L8:
        if (getClass() != r7.getClass()) goto L14;
        if (this.ttl == ((DeferredDeliveryRequestOptions) r7).ttl) goto L13;
        return false;
    L13:
        return true;
    }

    public long getTtl() {
        return this.ttl;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{Long.valueOf(this.ttl)});
    }

    public String toString() {
        return "[ttl: " + RecordUtils.fieldToString(Long.valueOf(this.ttl)) + "]";
    }

    public DeferredDeliveryRequestOptions() {
        this.ttl = 0;
    }
}
