package com.mapbox.common;

import S0.r;
import com.mapbox.bindgen.DataRef;
import com.mapbox.bindgen.RecordUtils;
import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

/* loaded from: classes.dex */
public class PersistentStorageData implements Serializable {
    private final String key;
    private final Date timestamp;
    private final DataRef value;

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public PersistentStorageData(String r12, Date r22, DataRef r32) {
        this.key = r12;
        this.timestamp = r22;
        this.value = r32;
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L20:
        return false;
    L8:
        if (getClass() != r52.getClass()) goto L20;
        PersistentStorageData r53 = (PersistentStorageData) r52;
        if (Objects.equals(this.key, r53.key) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.timestamp, r53.timestamp) == true) goto L17;
        return false;
    L17:
        if (Objects.equals(this.value, r53.value) == true) goto L19;
        return false;
    L19:
        return true;
    }

    public String getKey() {
        return this.key;
    }

    public Date getTimestamp() {
        return this.timestamp;
    }

    public DataRef getValue() {
        return this.value;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.key, this.timestamp, this.value});
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[key: ");
        r.z(this.key, r02, ", timestamp: ");
        r02.append(RecordUtils.fieldToString(this.timestamp));
        r02.append(", value: ");
        r02.append(RecordUtils.fieldToString(this.value));
        r02.append("]");
        return r02.toString();
    }
}
