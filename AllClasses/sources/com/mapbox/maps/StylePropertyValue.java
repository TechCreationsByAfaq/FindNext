package com.mapbox.maps;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.bindgen.Value;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class StylePropertyValue implements Serializable {
    private final StylePropertyValueKind kind;
    private final Value value;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public StylePropertyValue(Value r12, StylePropertyValueKind r22) {
        this.value = r12;
        this.kind = r22;
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L17:
        return false;
    L8:
        if (StylePropertyValue.class != r52.getClass()) goto L17;
        StylePropertyValue r53 = (StylePropertyValue) r52;
        if (Objects.equals(this.value, r53.value) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.kind, r53.kind) == true) goto L16;
        return false;
    L16:
        return true;
    }

    public StylePropertyValueKind getKind() {
        return this.kind;
    }

    public Value getValue() {
        return this.value;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.value, this.kind});
    }

    public String toString() {
        return "[value: " + RecordUtils.fieldToString(this.value) + ", kind: " + RecordUtils.fieldToString(this.kind) + "]";
    }
}
