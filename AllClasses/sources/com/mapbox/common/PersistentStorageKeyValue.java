package com.mapbox.common;

import S0.r;
import com.mapbox.bindgen.DataRef;
import com.mapbox.bindgen.RecordUtils;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public class PersistentStorageKeyValue implements Serializable {
    private final String key;
    private final DataRef value;

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public PersistentStorageKeyValue(String r12, DataRef r22) {
        this.key = r12;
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
        if (getClass() != r52.getClass()) goto L17;
        PersistentStorageKeyValue r53 = (PersistentStorageKeyValue) r52;
        if (Objects.equals(this.key, r53.key) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.value, r53.value) == true) goto L16;
        return false;
    L16:
        return true;
    }

    public String getKey() {
        return this.key;
    }

    public DataRef getValue() {
        return this.value;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.key, this.value});
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[key: ");
        r.z(this.key, r02, ", value: ");
        r02.append(RecordUtils.fieldToString(this.value));
        r02.append("]");
        return r02.toString();
    }
}
