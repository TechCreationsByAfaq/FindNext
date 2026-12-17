package com.mapbox.common;

import S0.r;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.bindgen.Value;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public class ResourceLoadOptions implements Serializable {
    private final Value extraOptions;
    private final ResourceLoadFlags flags;
    private final NetworkRestriction networkRestriction;
    private final String tag;

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public ResourceLoadOptions(String r12, ResourceLoadFlags r22, NetworkRestriction r32, Value r42) {
        this.tag = r12;
        this.flags = r22;
        this.networkRestriction = r32;
        this.extraOptions = r42;
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L23:
        return false;
    L8:
        if (getClass() != r52.getClass()) goto L23;
        ResourceLoadOptions r53 = (ResourceLoadOptions) r52;
        if (Objects.equals(this.tag, r53.tag) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.flags, r53.flags) == true) goto L17;
        return false;
    L17:
        if (Objects.equals(this.networkRestriction, r53.networkRestriction) == true) goto L20;
        return false;
    L20:
        if (Objects.equals(this.extraOptions, r53.extraOptions) == true) goto L22;
        return false;
    L22:
        return true;
    }

    public Value getExtraOptions() {
        return this.extraOptions;
    }

    public ResourceLoadFlags getFlags() {
        return this.flags;
    }

    public NetworkRestriction getNetworkRestriction() {
        return this.networkRestriction;
    }

    public String getTag() {
        return this.tag;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.tag, this.flags, this.networkRestriction, this.extraOptions});
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[tag: ");
        r.z(this.tag, r02, ", flags: ");
        r02.append(RecordUtils.fieldToString(this.flags));
        r02.append(", networkRestriction: ");
        r02.append(RecordUtils.fieldToString(this.networkRestriction));
        r02.append(", extraOptions: ");
        r02.append(RecordUtils.fieldToString(this.extraOptions));
        r02.append("]");
        return r02.toString();
    }

    public ResourceLoadOptions(String r12, Value r22) {
        this.tag = r12;
        this.extraOptions = r22;
        this.flags = ResourceLoadFlags.NONE;
        this.networkRestriction = NetworkRestriction.NONE;
    }
}
