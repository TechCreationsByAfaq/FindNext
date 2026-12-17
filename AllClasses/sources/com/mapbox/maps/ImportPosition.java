package com.mapbox.maps;

import S0.r;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class ImportPosition implements Serializable {
    private final String above;
    private final Integer at;
    private final String below;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public ImportPosition(String r12, String r22, Integer r32) {
        this.above = r12;
        this.below = r22;
        this.at = r32;
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L20:
        return false;
    L8:
        if (ImportPosition.class != r52.getClass()) goto L20;
        ImportPosition r53 = (ImportPosition) r52;
        if (Objects.equals(this.above, r53.above) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.below, r53.below) == true) goto L17;
        return false;
    L17:
        if (Objects.equals(this.at, r53.at) == true) goto L19;
        return false;
    L19:
        return true;
    }

    public String getAbove() {
        return this.above;
    }

    public Integer getAt() {
        return this.at;
    }

    public String getBelow() {
        return this.below;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.above, this.below, this.at});
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[above: ");
        r.z(this.above, r02, ", below: ");
        r.z(this.below, r02, ", at: ");
        r02.append(RecordUtils.fieldToString(this.at));
        r02.append("]");
        return r02.toString();
    }
}
