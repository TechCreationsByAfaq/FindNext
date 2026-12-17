package com.mapbox.maps;

import S0.r;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

@Deprecated
/* loaded from: classes.dex */
public final class OfflineRegionError implements Serializable {
    private final boolean isFatal;
    private final String message;
    private final Date retryAfter;
    private final OfflineRegionErrorType type;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public OfflineRegionError(OfflineRegionErrorType r12, String r22, boolean r32, Date r42) {
        this.type = r12;
        this.message = r22;
        this.isFatal = r32;
        this.retryAfter = r42;
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L23:
        return false;
    L8:
        if (OfflineRegionError.class != r52.getClass()) goto L23;
        OfflineRegionError r53 = (OfflineRegionError) r52;
        if (Objects.equals(this.type, r53.type) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.message, r53.message) == true) goto L17;
        return false;
    L17:
        if (this.isFatal == r53.isFatal) goto L20;
        return false;
    L20:
        if (Objects.equals(this.retryAfter, r53.retryAfter) == true) goto L22;
        return false;
    L22:
        return true;
    }

    public boolean getIsFatal() {
        return this.isFatal;
    }

    public String getMessage() {
        return this.message;
    }

    public Date getRetryAfter() {
        return this.retryAfter;
    }

    public OfflineRegionErrorType getType() {
        return this.type;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.type, this.message, Boolean.valueOf(this.isFatal), this.retryAfter});
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[type: ");
        r02.append(RecordUtils.fieldToString(this.type));
        r02.append(", message: ");
        r.z(this.message, r02, ", isFatal: ");
        r02.append(RecordUtils.fieldToString(Boolean.valueOf(this.isFatal)));
        r02.append(", retryAfter: ");
        r02.append(RecordUtils.fieldToString(this.retryAfter));
        r02.append("]");
        return r02.toString();
    }
}
