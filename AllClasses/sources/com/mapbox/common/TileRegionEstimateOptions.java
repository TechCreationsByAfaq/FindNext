package com.mapbox.common;

import S0.r;
import com.mapbox.bindgen.PartialEq;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.bindgen.Value;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public class TileRegionEstimateOptions implements Serializable {
    private final float errorMargin;
    private final Value extraOptions;
    private final long preciseEstimationTimeout;
    private final long timeout;

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public TileRegionEstimateOptions(float r12, long r22, long r42, Value r6) {
        this.errorMargin = r12;
        this.preciseEstimationTimeout = r22;
        this.timeout = r42;
        this.extraOptions = r6;
    }

    public boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L23:
        return false;
    L8:
        if (getClass() != r7.getClass()) goto L23;
        TileRegionEstimateOptions r72 = (TileRegionEstimateOptions) r7;
        if (PartialEq.compare(this.errorMargin, r72.errorMargin) == true) goto L14;
        return false;
    L14:
        if (this.preciseEstimationTimeout == r72.preciseEstimationTimeout) goto L17;
        return false;
    L17:
        if (this.timeout == r72.timeout) goto L20;
        return false;
    L20:
        if (Objects.equals(this.extraOptions, r72.extraOptions) == true) goto L22;
        return false;
    L22:
        return true;
    }

    public float getErrorMargin() {
        return this.errorMargin;
    }

    public Value getExtraOptions() {
        return this.extraOptions;
    }

    public long getPreciseEstimationTimeout() {
        return this.preciseEstimationTimeout;
    }

    public long getTimeout() {
        return this.timeout;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{Float.valueOf(this.errorMargin), Long.valueOf(this.preciseEstimationTimeout), Long.valueOf(this.timeout), this.extraOptions});
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[errorMargin: ");
        r02.append(RecordUtils.fieldToString(Float.valueOf(this.errorMargin)));
        r02.append(", preciseEstimationTimeout: ");
        r.y(this.preciseEstimationTimeout, r02, ", timeout: ");
        r.y(this.timeout, r02, ", extraOptions: ");
        r02.append(RecordUtils.fieldToString(this.extraOptions));
        r02.append("]");
        return r02.toString();
    }

    public TileRegionEstimateOptions(Value r32) {
        this.extraOptions = r32;
        this.errorMargin = 0.05f;
        this.preciseEstimationTimeout = 5000;
        this.timeout = 0;
    }
}
