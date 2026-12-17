package com.mapbox.maps;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public class InteractionContext implements Serializable {
    private final CoordinateInfo coordinateInfo;
    private final ScreenCoordinate screenCoordinate;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public InteractionContext(CoordinateInfo r12, ScreenCoordinate r22) {
        this.coordinateInfo = r12;
        this.screenCoordinate = r22;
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
        InteractionContext r53 = (InteractionContext) r52;
        if (Objects.equals(this.coordinateInfo, r53.coordinateInfo) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.screenCoordinate, r53.screenCoordinate) == true) goto L16;
        return false;
    L16:
        return true;
    }

    public CoordinateInfo getCoordinateInfo() {
        return this.coordinateInfo;
    }

    public ScreenCoordinate getScreenCoordinate() {
        return this.screenCoordinate;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.coordinateInfo, this.screenCoordinate});
    }

    public String toString() {
        return "[coordinateInfo: " + RecordUtils.fieldToString(this.coordinateInfo) + ", screenCoordinate: " + RecordUtils.fieldToString(this.screenCoordinate) + "]";
    }
}
