package com.mapbox.maps;

import com.mapbox.bindgen.PartialEq;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class DepthRange implements Serializable {
    private final float max;
    private final float min;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public DepthRange(float r12, float r22) {
        this.min = r12;
        this.max = r22;
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L17:
        return false;
    L8:
        if (DepthRange.class != r52.getClass()) goto L17;
        DepthRange r53 = (DepthRange) r52;
        if (PartialEq.compare(this.min, r53.min) == true) goto L14;
        return false;
    L14:
        if (PartialEq.compare(this.max, r53.max) == true) goto L16;
        return false;
    L16:
        return true;
    }

    public float getMax() {
        return this.max;
    }

    public float getMin() {
        return this.min;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{Float.valueOf(this.min), Float.valueOf(this.max)});
    }

    public String toString() {
        return "[min: " + RecordUtils.fieldToString(Float.valueOf(this.min)) + ", max: " + RecordUtils.fieldToString(Float.valueOf(this.max)) + "]";
    }
}
