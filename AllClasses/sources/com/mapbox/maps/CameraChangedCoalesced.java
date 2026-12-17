package com.mapbox.maps;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

/* loaded from: classes.dex */
public final class CameraChangedCoalesced implements Serializable {
    private final CameraState cameraState;
    private final Date timestamp;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public CameraChangedCoalesced(CameraState r12, Date r22) {
        this.cameraState = r12;
        this.timestamp = r22;
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L17:
        return false;
    L8:
        if (CameraChangedCoalesced.class != r52.getClass()) goto L17;
        CameraChangedCoalesced r53 = (CameraChangedCoalesced) r52;
        if (Objects.equals(this.cameraState, r53.cameraState) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.timestamp, r53.timestamp) == true) goto L16;
        return false;
    L16:
        return true;
    }

    public CameraState getCameraState() {
        return this.cameraState;
    }

    public Date getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.cameraState, this.timestamp});
    }

    public String toString() {
        return "[cameraState: " + RecordUtils.fieldToString(this.cameraState) + ", timestamp: " + RecordUtils.fieldToString(this.timestamp) + "]";
    }
}
