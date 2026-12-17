package com.mapbox.common;

import S0.r;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.bindgen.Value;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public class ConfigurationOptions implements Serializable {
    private final Value data;
    private final String digest;
    private final ConfigurationOptionsSource source;

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public ConfigurationOptions(Value r12, String r22, ConfigurationOptionsSource r32) {
        this.data = r12;
        this.digest = r22;
        this.source = r32;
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
        ConfigurationOptions r53 = (ConfigurationOptions) r52;
        if (Objects.equals(this.data, r53.data) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.digest, r53.digest) == true) goto L17;
        return false;
    L17:
        if (Objects.equals(this.source, r53.source) == true) goto L19;
        return false;
    L19:
        return true;
    }

    public Value getData() {
        return this.data;
    }

    public String getDigest() {
        return this.digest;
    }

    public ConfigurationOptionsSource getSource() {
        return this.source;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.data, this.digest, this.source});
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[data: ");
        r02.append(RecordUtils.fieldToString(this.data));
        r02.append(", digest: ");
        r.z(this.digest, r02, ", source: ");
        r02.append(RecordUtils.fieldToString(this.source));
        r02.append("]");
        return r02.toString();
    }
}
