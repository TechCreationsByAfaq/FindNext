package com.mapbox.common.geofencing;

import K5.g;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class GeofencingOptions implements Serializable {
    private final int maximumMonitoredFeatures;

    public static final class Builder {
        private Integer maximumMonitoredFeatures;

        public Builder() {
            this.maximumMonitoredFeatures = 100000;
        }

        public final GeofencingOptions build() {
            Integer r02 = this.maximumMonitoredFeatures;
            if (r02 == null) goto L7;
            l.d(r02);
            return new GeofencingOptions(r02.intValue(), null);
        L7:
            throw new IllegalArgumentException("Could not build an instance of GeofencingOptions through GeofencingOptions.Builder because maximumMonitoredFeatures was null.");
        }

        public final Integer getMaximumMonitoredFeatures() {
            return this.maximumMonitoredFeatures;
        }

        public final /* synthetic */ void setMaximumMonitoredFeatures(Integer r12) {
            this.maximumMonitoredFeatures = r12;
        }

        public final Builder setMaximumMonitoredFeatures(int r12) {
            this.maximumMonitoredFeatures = Integer.valueOf(r12);
            return this;
        }
    }

    public /* synthetic */ GeofencingOptions(int r12, f r22) {
        this(r12);
    }

    public boolean equals(Object r22) {
        if ((r22 instanceof GeofencingOptions) == true) goto L5;
    L7:
        return false;
    L5:
        if (this.maximumMonitoredFeatures != ((GeofencingOptions) r22).maximumMonitoredFeatures) goto L7;
        return true;
    }

    public final int getMaximumMonitoredFeatures() {
        return this.maximumMonitoredFeatures;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{Integer.valueOf(this.maximumMonitoredFeatures)});
    }

    public final Builder toBuilder() {
        return new Builder().setMaximumMonitoredFeatures(this.maximumMonitoredFeatures);
    }

    public String toString() {
        return g.b0("\n        GeofencingOptions(\n            maximumMonitoredFeatures=" + this.maximumMonitoredFeatures + "\n        )\n    ");
    }

    private GeofencingOptions(int r12) {
        this.maximumMonitoredFeatures = r12;
    }
}
