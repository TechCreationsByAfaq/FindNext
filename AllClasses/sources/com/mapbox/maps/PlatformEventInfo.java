package com.mapbox.maps;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public class PlatformEventInfo implements Serializable {
    private final ScreenCoordinate screenCoordinate;
    private final PlatformEventType type;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public PlatformEventInfo(PlatformEventType r12, ScreenCoordinate r22) {
        this.type = r12;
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
        PlatformEventInfo r53 = (PlatformEventInfo) r52;
        if (Objects.equals(this.type, r53.type) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.screenCoordinate, r53.screenCoordinate) == true) goto L16;
        return false;
    L16:
        return true;
    }

    public ScreenCoordinate getScreenCoordinate() {
        return this.screenCoordinate;
    }

    public PlatformEventType getType() {
        return this.type;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.type, this.screenCoordinate});
    }

    public String toString() {
        return "[type: " + RecordUtils.fieldToString(this.type) + ", screenCoordinate: " + RecordUtils.fieldToString(this.screenCoordinate) + "]";
    }
}
