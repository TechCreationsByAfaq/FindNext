package com.mapbox.maps;

import S0.r;
import com.mapbox.bindgen.PartialEq;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class ProjectedMeters implements Serializable {
    private final double easting;
    private final double northing;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public ProjectedMeters(double r12, double r32) {
        this.northing = r12;
        this.easting = r32;
    }

    public boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L17:
        return false;
    L8:
        if (ProjectedMeters.class != r7.getClass()) goto L17;
        ProjectedMeters r72 = (ProjectedMeters) r7;
        if (PartialEq.compare(this.northing, r72.northing) == true) goto L14;
        return false;
    L14:
        if (PartialEq.compare(this.easting, r72.easting) == true) goto L16;
        return false;
    L16:
        return true;
    }

    public double getEasting() {
        return this.easting;
    }

    public double getNorthing() {
        return this.northing;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{Double.valueOf(this.northing), Double.valueOf(this.easting)});
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[northing: ");
        r.x(this.northing, r02, ", easting: ");
        r02.append(RecordUtils.fieldToString(Double.valueOf(this.easting)));
        r02.append("]");
        return r02.toString();
    }
}
