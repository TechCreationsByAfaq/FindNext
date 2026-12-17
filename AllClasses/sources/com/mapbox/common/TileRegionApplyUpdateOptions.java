package com.mapbox.common;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.bindgen.Value;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class TileRegionApplyUpdateOptions implements Serializable {
    private final Value extraOptions;
    private final NetworkRestriction networkRestriction;

    /* renamed from: com.mapbox.common.TileRegionApplyUpdateOptions$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private Value extraOptions;
        private NetworkRestriction networkRestriction;

        public Builder() {
            this.networkRestriction = NetworkRestriction.DISALLOW_EXPENSIVE;
        }

        public TileRegionApplyUpdateOptions build() {
            if (this.networkRestriction == null) goto L7;
            return new TileRegionApplyUpdateOptions(this.networkRestriction, this.extraOptions, null);
        L7:
            throw new NullPointerException("networkRestriction shouldn't be null");
        }

        public Builder extraOptions(Value r12) {
            this.extraOptions = r12;
            return this;
        }

        public Builder networkRestriction(NetworkRestriction r12) {
            this.networkRestriction = r12;
            return this;
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public /* synthetic */ TileRegionApplyUpdateOptions(NetworkRestriction r12, Value r22, AnonymousClass1 r32) {
        this(r12, r22);
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L17:
        return false;
    L8:
        if (TileRegionApplyUpdateOptions.class != r52.getClass()) goto L17;
        TileRegionApplyUpdateOptions r53 = (TileRegionApplyUpdateOptions) r52;
        if (Objects.equals(this.networkRestriction, r53.networkRestriction) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.extraOptions, r53.extraOptions) == true) goto L16;
        return false;
    L16:
        return true;
    }

    public Value getExtraOptions() {
        return this.extraOptions;
    }

    public NetworkRestriction getNetworkRestriction() {
        return this.networkRestriction;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.networkRestriction, this.extraOptions});
    }

    public Builder toBuilder() {
        return new Builder().networkRestriction(this.networkRestriction).extraOptions(this.extraOptions);
    }

    public String toString() {
        return "[networkRestriction: " + RecordUtils.fieldToString(this.networkRestriction) + ", extraOptions: " + RecordUtils.fieldToString(this.extraOptions) + "]";
    }

    private TileRegionApplyUpdateOptions(NetworkRestriction r12, Value r22) {
        this.networkRestriction = r12;
        this.extraOptions = r22;
    }

    private TileRegionApplyUpdateOptions(Value r12) {
        this.extraOptions = r12;
        this.networkRestriction = NetworkRestriction.DISALLOW_EXPENSIVE;
    }
}
