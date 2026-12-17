package com.mapbox.maps;

import S0.r;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.bindgen.Value;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class GenericEvent implements Serializable {
    private final Value data;
    private final String name;
    private final EventTimeInterval timeInterval;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public GenericEvent(String r12, Value r22, EventTimeInterval r32) {
        this.name = r12;
        this.data = r22;
        this.timeInterval = r32;
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L20:
        return false;
    L8:
        if (GenericEvent.class != r52.getClass()) goto L20;
        GenericEvent r53 = (GenericEvent) r52;
        if (Objects.equals(this.name, r53.name) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.data, r53.data) == true) goto L17;
        return false;
    L17:
        if (Objects.equals(this.timeInterval, r53.timeInterval) == true) goto L19;
        return false;
    L19:
        return true;
    }

    public Value getData() {
        return this.data;
    }

    public String getName() {
        return this.name;
    }

    public EventTimeInterval getTimeInterval() {
        return this.timeInterval;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.name, this.data, this.timeInterval});
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[name: ");
        r.z(this.name, r02, ", data: ");
        r02.append(RecordUtils.fieldToString(this.data));
        r02.append(", timeInterval: ");
        r02.append(RecordUtils.fieldToString(this.timeInterval));
        r02.append("]");
        return r02.toString();
    }
}
