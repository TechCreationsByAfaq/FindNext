package com.mapbox.maps;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class StyleDataLoaded implements Serializable {
    private final EventTimeInterval timeInterval;
    private final StyleDataLoadedType type;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public StyleDataLoaded(StyleDataLoadedType r12, EventTimeInterval r22) {
        this.type = r12;
        this.timeInterval = r22;
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L17:
        return false;
    L8:
        if (StyleDataLoaded.class != r52.getClass()) goto L17;
        StyleDataLoaded r53 = (StyleDataLoaded) r52;
        if (Objects.equals(this.type, r53.type) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.timeInterval, r53.timeInterval) == true) goto L16;
        return false;
    L16:
        return true;
    }

    public EventTimeInterval getTimeInterval() {
        return this.timeInterval;
    }

    public StyleDataLoadedType getType() {
        return this.type;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.type, this.timeInterval});
    }

    public String toString() {
        return "[type: " + RecordUtils.fieldToString(this.type) + ", timeInterval: " + RecordUtils.fieldToString(this.timeInterval) + "]";
    }
}
