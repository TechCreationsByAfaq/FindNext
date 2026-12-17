package com.mapbox.common.location;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.common.MapboxSDKCommonInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public class LocationProviderRequest implements Serializable {
    private final AccuracyLevel accuracy;
    private final Float displacement;
    private final IntervalSettings interval;

    /* renamed from: com.mapbox.common.location.LocationProviderRequest$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private AccuracyLevel accuracy;
        private Float displacement;
        private IntervalSettings interval;

        public Builder() {
        }

        public Builder accuracy(AccuracyLevel r12) {
            this.accuracy = r12;
            return this;
        }

        public LocationProviderRequest build() {
            return new LocationProviderRequest(this.accuracy, this.displacement, this.interval, null);
        }

        public Builder displacement(Float r12) {
            this.displacement = r12;
            return this;
        }

        public Builder interval(IntervalSettings r12) {
            this.interval = r12;
            return this;
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public /* synthetic */ LocationProviderRequest(AccuracyLevel r12, Float r22, IntervalSettings r32, AnonymousClass1 r42) {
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
        LocationProviderRequest r53 = (LocationProviderRequest) r52;
        if (Objects.equals(this.accuracy, r53.accuracy) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.displacement, r53.displacement) == true) goto L17;
        return false;
    L17:
        if (Objects.equals(this.interval, r53.interval) == true) goto L19;
        return false;
    L19:
        return true;
    }

    public AccuracyLevel getAccuracy() {
        return this.accuracy;
    }

    public Float getDisplacement() {
        return this.displacement;
    }

    public IntervalSettings getInterval() {
        return this.interval;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.accuracy, this.displacement, this.interval});
    }

    public Builder toBuilder() {
        return new Builder().accuracy(this.accuracy).displacement(this.displacement).interval(this.interval);
    }

    public String toString() {
        return "[accuracy: " + RecordUtils.fieldToString(this.accuracy) + ", displacement: " + RecordUtils.fieldToString(this.displacement) + ", interval: " + RecordUtils.fieldToString(this.interval) + "]";
    }

    private LocationProviderRequest(AccuracyLevel r12, Float r22, IntervalSettings r32) {
        this.accuracy = r12;
        this.displacement = r22;
        this.interval = r32;
    }
}
