package com.mapbox.maps;

import S0.r;
import com.mapbox.bindgen.PartialEq;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class PerformanceStatistics implements Serializable {
    private final double collectionDurationMillis;
    private final CumulativeRenderingStatistics cumulativeStatistics;
    private final DurationStatistics mapRenderDurationStatistics;
    private final PerFrameRenderingStatistics perFrameStatistics;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public PerformanceStatistics(double r12, DurationStatistics r32, CumulativeRenderingStatistics r42, PerFrameRenderingStatistics r52) {
        this.collectionDurationMillis = r12;
        this.mapRenderDurationStatistics = r32;
        this.cumulativeStatistics = r42;
        this.perFrameStatistics = r52;
    }

    public boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L23:
        return false;
    L8:
        if (PerformanceStatistics.class != r7.getClass()) goto L23;
        PerformanceStatistics r72 = (PerformanceStatistics) r7;
        if (PartialEq.compare(this.collectionDurationMillis, r72.collectionDurationMillis) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.mapRenderDurationStatistics, r72.mapRenderDurationStatistics) == true) goto L17;
        return false;
    L17:
        if (Objects.equals(this.cumulativeStatistics, r72.cumulativeStatistics) == true) goto L20;
        return false;
    L20:
        if (Objects.equals(this.perFrameStatistics, r72.perFrameStatistics) == true) goto L22;
        return false;
    L22:
        return true;
    }

    public double getCollectionDurationMillis() {
        return this.collectionDurationMillis;
    }

    public CumulativeRenderingStatistics getCumulativeStatistics() {
        return this.cumulativeStatistics;
    }

    public DurationStatistics getMapRenderDurationStatistics() {
        return this.mapRenderDurationStatistics;
    }

    public PerFrameRenderingStatistics getPerFrameStatistics() {
        return this.perFrameStatistics;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{Double.valueOf(this.collectionDurationMillis), this.mapRenderDurationStatistics, this.cumulativeStatistics, this.perFrameStatistics});
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[collectionDurationMillis: ");
        r.x(this.collectionDurationMillis, r02, ", mapRenderDurationStatistics: ");
        r02.append(RecordUtils.fieldToString(this.mapRenderDurationStatistics));
        r02.append(", cumulativeStatistics: ");
        r02.append(RecordUtils.fieldToString(this.cumulativeStatistics));
        r02.append(", perFrameStatistics: ");
        r02.append(RecordUtils.fieldToString(this.perFrameStatistics));
        r02.append("]");
        return r02.toString();
    }
}
