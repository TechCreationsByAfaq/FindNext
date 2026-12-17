package com.mapbox.common.location;

import S0.r;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.common.MapboxSDKCommonInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public class ExtendedLocationProviderParameters implements Serializable {
    private final Boolean allowUserDefined;
    private final DeviceLocationProviderType deviceLocationProviderType;
    private final String locationProviderName;

    /* renamed from: com.mapbox.common.location.ExtendedLocationProviderParameters$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private Boolean allowUserDefined;
        private DeviceLocationProviderType deviceLocationProviderType;
        private String locationProviderName;

        public Builder() {
        }

        public Builder allowUserDefined(Boolean r12) {
            this.allowUserDefined = r12;
            return this;
        }

        public ExtendedLocationProviderParameters build() {
            return new ExtendedLocationProviderParameters(this.deviceLocationProviderType, this.allowUserDefined, this.locationProviderName, null);
        }

        public Builder deviceLocationProviderType(DeviceLocationProviderType r12) {
            this.deviceLocationProviderType = r12;
            return this;
        }

        public Builder locationProviderName(String r12) {
            this.locationProviderName = r12;
            return this;
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public /* synthetic */ ExtendedLocationProviderParameters(DeviceLocationProviderType r12, Boolean r22, String r32, AnonymousClass1 r42) {
        this(r12, r22, r32);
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
        ExtendedLocationProviderParameters r53 = (ExtendedLocationProviderParameters) r52;
        if (Objects.equals(this.deviceLocationProviderType, r53.deviceLocationProviderType) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.allowUserDefined, r53.allowUserDefined) == true) goto L17;
        return false;
    L17:
        if (Objects.equals(this.locationProviderName, r53.locationProviderName) == true) goto L19;
        return false;
    L19:
        return true;
    }

    public Boolean getAllowUserDefined() {
        return this.allowUserDefined;
    }

    public DeviceLocationProviderType getDeviceLocationProviderType() {
        return this.deviceLocationProviderType;
    }

    public String getLocationProviderName() {
        return this.locationProviderName;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.deviceLocationProviderType, this.allowUserDefined, this.locationProviderName});
    }

    public Builder toBuilder() {
        return new Builder().deviceLocationProviderType(this.deviceLocationProviderType).allowUserDefined(this.allowUserDefined).locationProviderName(this.locationProviderName);
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[deviceLocationProviderType: ");
        r02.append(RecordUtils.fieldToString(this.deviceLocationProviderType));
        r02.append(", allowUserDefined: ");
        r02.append(RecordUtils.fieldToString(this.allowUserDefined));
        r02.append(", locationProviderName: ");
        return r.s(this.locationProviderName, r02, "]");
    }

    private ExtendedLocationProviderParameters(DeviceLocationProviderType r12, Boolean r22, String r32) {
        this.deviceLocationProviderType = r12;
        this.allowUserDefined = r22;
        this.locationProviderName = r32;
    }
}
