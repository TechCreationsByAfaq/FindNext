package com.mapbox.common.geofencing;

import K5.g;
import com.mapbox.geojson.Feature;
import java.io.Serializable;
import java.util.Date;
import java.util.Objects;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class GeofencingEvent implements Serializable {
    private final Feature feature;
    private final Date timestamp;

    public static final class Builder {
        private Feature feature;
        private Date timestamp;

        public Builder() {
        }

        public final GeofencingEvent build() {
            Feature r02 = this.feature;
            if (r02 == null) goto L11;
            if (this.timestamp == null) goto L9;
            l.d(r02);
            Date r22 = this.timestamp;
            l.d(r22);
            return new GeofencingEvent(r02, r22, null);
        L9:
            throw new IllegalArgumentException("Could not build an instance of GeofencingEvent through GeofencingEvent.Builder because timestamp was null.");
        L11:
            throw new IllegalArgumentException("Could not build an instance of GeofencingEvent through GeofencingEvent.Builder because feature was null.");
        }

        public final Feature getFeature() {
            return this.feature;
        }

        public final Date getTimestamp() {
            return this.timestamp;
        }

        /* renamed from: setFeature, reason: collision with other method in class */
        public final /* synthetic */ void m14setFeature(Feature r12) {
            this.feature = r12;
        }

        /* renamed from: setTimestamp, reason: collision with other method in class */
        public final /* synthetic */ void m15setTimestamp(Date r12) {
            this.timestamp = r12;
        }

        public final Builder setFeature(Feature r22) {
            l.g(r22, "feature");
            this.feature = r22;
            return this;
        }

        public final Builder setTimestamp(Date r22) {
            l.g(r22, "timestamp");
            this.timestamp = r22;
            return this;
        }
    }

    public /* synthetic */ GeofencingEvent(Feature r12, Date r22, f r32) {
        this(r12, r22);
    }

    public boolean equals(Object r32) {
        if ((r32 instanceof GeofencingEvent) == false) goto L9;
        GeofencingEvent r33 = (GeofencingEvent) r32;
        if (l.c(this.feature, r33.feature) == false) goto L9;
        if (l.c(this.timestamp, r33.timestamp) == false) goto L9;
        return true;
    L9:
        return false;
    }

    public final Feature getFeature() {
        return this.feature;
    }

    public final Date getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.feature, this.timestamp});
    }

    public final Builder toBuilder() {
        return new Builder().setFeature(this.feature).setTimestamp(this.timestamp);
    }

    public String toString() {
        return g.b0("\n        GeofencingEvent(\n            feature=" + this.feature + ",\n            timestamp=" + this.timestamp + "\n        )\n    ");
    }

    private GeofencingEvent(Feature r12, Date r22) {
        this.feature = r12;
        this.timestamp = r22;
    }
}
