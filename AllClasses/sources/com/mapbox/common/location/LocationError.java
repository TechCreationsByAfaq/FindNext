package com.mapbox.common.location;

import S0.r;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.common.MapboxSDKCommonInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public class LocationError implements Serializable {
    private final LocationErrorCode code;
    private final String message;

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public LocationError(LocationErrorCode r12, String r22) {
        this.code = r12;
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
        if (getClass() != r52.getClass()) goto L17;
        LocationError r53 = (LocationError) r52;
        if (Objects.equals(this.code, r53.code) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.message, r53.message) == true) goto L16;
        return false;
    L16:
        return true;
    }

    public LocationErrorCode getCode() {
        return this.code;
    }

    public String getMessage() {
        return this.message;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.code, this.message});
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[code: ");
        r02.append(RecordUtils.fieldToString(this.code));
        r02.append(", message: ");
        return r.s(this.message, r02, "]");
    }
}
