package com.mapbox.common;

import S0.r;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.bindgen.Value;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class Metrics implements Serializable {
    private final String name;
    private final Value value;

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public Metrics(String r12, Value r22) {
        this.name = r12;
        this.value = r22;
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L17:
        return false;
    L8:
        if (Metrics.class != r52.getClass()) goto L17;
        Metrics r53 = (Metrics) r52;
        if (Objects.equals(this.name, r53.name) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.value, r53.value) == true) goto L16;
        return false;
    L16:
        return true;
    }

    public String getName() {
        return this.name;
    }

    public Value getValue() {
        return this.value;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.name, this.value});
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[name: ");
        r.z(this.name, r02, ", value: ");
        r02.append(RecordUtils.fieldToString(this.value));
        r02.append("]");
        return r02.toString();
    }
}
