package com.mapbox.maps;

import S0.r;
import com.mapbox.bindgen.PartialEq;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class GroupPerformanceStatistics implements Serializable {
    private final double durationMillis;
    private final String name;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public GroupPerformanceStatistics(double r12, String r32) {
        this.durationMillis = r12;
        this.name = r32;
    }

    public boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L17:
        return false;
    L8:
        if (GroupPerformanceStatistics.class != r7.getClass()) goto L17;
        GroupPerformanceStatistics r72 = (GroupPerformanceStatistics) r7;
        if (PartialEq.compare(this.durationMillis, r72.durationMillis) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.name, r72.name) == true) goto L16;
        return false;
    L16:
        return true;
    }

    public double getDurationMillis() {
        return this.durationMillis;
    }

    public String getName() {
        return this.name;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{Double.valueOf(this.durationMillis), this.name});
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[durationMillis: ");
        r.x(this.durationMillis, r02, ", name: ");
        return r.s(this.name, r02, "]");
    }
}
