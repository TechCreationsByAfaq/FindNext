package com.mapbox.maps;

import S0.r;
import com.mapbox.bindgen.PartialEq;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class DurationStatistics implements Serializable {
    private final double maxMillis;
    private final double medianMillis;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public DurationStatistics(double r12, double r32) {
        this.maxMillis = r12;
        this.medianMillis = r32;
    }

    public boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L17:
        return false;
    L8:
        if (DurationStatistics.class != r7.getClass()) goto L17;
        DurationStatistics r72 = (DurationStatistics) r7;
        if (PartialEq.compare(this.maxMillis, r72.maxMillis) == true) goto L14;
        return false;
    L14:
        if (PartialEq.compare(this.medianMillis, r72.medianMillis) == true) goto L16;
        return false;
    L16:
        return true;
    }

    public double getMaxMillis() {
        return this.maxMillis;
    }

    public double getMedianMillis() {
        return this.medianMillis;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{Double.valueOf(this.maxMillis), Double.valueOf(this.medianMillis)});
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[maxMillis: ");
        r.x(this.maxMillis, r02, ", medianMillis: ");
        r02.append(RecordUtils.fieldToString(Double.valueOf(this.medianMillis)));
        r02.append("]");
        return r02.toString();
    }
}
