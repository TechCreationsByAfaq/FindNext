package com.mapbox.common;

import S0.r;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public class SdkInformation implements Serializable {
    private final String name;
    private final String packageName;
    private final String version;

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public SdkInformation(String r12, String r22, String r32) {
        this.name = r12;
        this.version = r22;
        this.packageName = r32;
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
        SdkInformation r53 = (SdkInformation) r52;
        if (Objects.equals(this.name, r53.name) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.version, r53.version) == true) goto L17;
        return false;
    L17:
        if (Objects.equals(this.packageName, r53.packageName) == true) goto L19;
        return false;
    L19:
        return true;
    }

    public String getName() {
        return this.name;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public String getVersion() {
        return this.version;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.name, this.version, this.packageName});
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[name: ");
        r.z(this.name, r02, ", version: ");
        r.z(this.version, r02, ", packageName: ");
        return r.s(this.packageName, r02, "]");
    }
}
