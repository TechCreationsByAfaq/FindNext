package com.mapbox.maps;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class ScreenBox implements Serializable {
    private final ScreenCoordinate max;
    private final ScreenCoordinate min;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public ScreenBox(ScreenCoordinate r12, ScreenCoordinate r22) {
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
        if (ScreenBox.class != r52.getClass()) goto L17;
        ScreenBox r53 = (ScreenBox) r52;
        if (Objects.equals(this.min, r53.min) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.max, r53.max) == true) goto L16;
        return false;
    L16:
        return true;
    }

    public ScreenCoordinate getMax() {
        return this.max;
    }

    public ScreenCoordinate getMin() {
        return this.min;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.min, this.max});
    }

    public String toString() {
        return "[min: " + RecordUtils.fieldToString(this.min) + ", max: " + RecordUtils.fieldToString(this.max) + "]";
    }
}
