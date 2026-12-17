package com.mapbox.maps;

import S0.r;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

/* loaded from: classes.dex */
public final class StyleImageRemoveUnused implements Serializable {
    private final String imageId;
    private final Date timestamp;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public StyleImageRemoveUnused(String r12, Date r22) {
        this.imageId = r12;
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
        if (StyleImageRemoveUnused.class != r52.getClass()) goto L17;
        StyleImageRemoveUnused r53 = (StyleImageRemoveUnused) r52;
        if (Objects.equals(this.imageId, r53.imageId) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.timestamp, r53.timestamp) == true) goto L16;
        return false;
    L16:
        return true;
    }

    public String getImageId() {
        return this.imageId;
    }

    public Date getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.imageId, this.timestamp});
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[imageId: ");
        r.z(this.imageId, r02, ", timestamp: ");
        r02.append(RecordUtils.fieldToString(this.timestamp));
        r02.append("]");
        return r02.toString();
    }
}
