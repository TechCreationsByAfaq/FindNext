package com.mapbox.common;

import S0.r;
import com.mapbox.bindgen.PartialEq;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.bindgen.Value;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public class TileRegionEstimateResult implements Serializable {
    private final double errorMargin;
    private final Value extraData;
    private final long storageSize;
    private final long transferSize;

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public TileRegionEstimateResult(double r12, long r32, long r52, Value r7) {
        this.errorMargin = r12;
        this.transferSize = r32;
        this.storageSize = r52;
        this.extraData = r7;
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
        TileRegionEstimateResult r72 = (TileRegionEstimateResult) r7;
        if (PartialEq.compare(this.errorMargin, r72.errorMargin) == true) goto L14;
        return false;
    L14:
        if (this.transferSize == r72.transferSize) goto L17;
        return false;
    L17:
        if (this.storageSize == r72.storageSize) goto L20;
        return false;
    L20:
        if (Objects.equals(this.extraData, r72.extraData) == true) goto L22;
        return false;
    L22:
        return true;
    }

    public double getErrorMargin() {
        return this.errorMargin;
    }

    public Value getExtraData() {
        return this.extraData;
    }

    public long getStorageSize() {
        return this.storageSize;
    }

    public long getTransferSize() {
        return this.transferSize;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{Double.valueOf(this.errorMargin), Long.valueOf(this.transferSize), Long.valueOf(this.storageSize), this.extraData});
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[errorMargin: ");
        r.x(this.errorMargin, r02, ", transferSize: ");
        r.y(this.transferSize, r02, ", storageSize: ");
        r.y(this.storageSize, r02, ", extraData: ");
        r02.append(RecordUtils.fieldToString(this.extraData));
        r02.append("]");
        return r02.toString();
    }
}
