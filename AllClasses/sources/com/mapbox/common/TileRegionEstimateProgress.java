package com.mapbox.common;

import S0.r;
import com.mapbox.bindgen.RecordUtils;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public class TileRegionEstimateProgress implements Serializable {
    private final long completedResourceCount;
    private final long erroredResourceCount;
    private final TileRegionEstimateResult partialResult;
    private final long requiredResourceCount;

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public TileRegionEstimateProgress(long r12, long r32, long r52, TileRegionEstimateResult r7) {
        this.requiredResourceCount = r12;
        this.erroredResourceCount = r32;
        this.completedResourceCount = r52;
        this.partialResult = r7;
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
        TileRegionEstimateProgress r72 = (TileRegionEstimateProgress) r7;
        if (this.requiredResourceCount == r72.requiredResourceCount) goto L14;
        return false;
    L14:
        if (this.erroredResourceCount == r72.erroredResourceCount) goto L17;
        return false;
    L17:
        if (this.completedResourceCount == r72.completedResourceCount) goto L20;
        return false;
    L20:
        if (Objects.equals(this.partialResult, r72.partialResult) == true) goto L22;
        return false;
    L22:
        return true;
    }

    public long getCompletedResourceCount() {
        return this.completedResourceCount;
    }

    public long getErroredResourceCount() {
        return this.erroredResourceCount;
    }

    public TileRegionEstimateResult getPartialResult() {
        return this.partialResult;
    }

    public long getRequiredResourceCount() {
        return this.requiredResourceCount;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{Long.valueOf(this.requiredResourceCount), Long.valueOf(this.erroredResourceCount), Long.valueOf(this.completedResourceCount), this.partialResult});
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[requiredResourceCount: ");
        r.y(this.requiredResourceCount, r02, ", erroredResourceCount: ");
        r.y(this.erroredResourceCount, r02, ", completedResourceCount: ");
        r.y(this.completedResourceCount, r02, ", partialResult: ");
        r02.append(RecordUtils.fieldToString(this.partialResult));
        r02.append("]");
        return r02.toString();
    }
}
