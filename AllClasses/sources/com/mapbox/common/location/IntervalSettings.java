package com.mapbox.common.location;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.common.MapboxSDKCommonInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public class IntervalSettings implements Serializable {
    private final Long interval;
    private final Long maximumInterval;
    private final Long minimumInterval;

    /* renamed from: com.mapbox.common.location.IntervalSettings$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private Long interval;
        private Long maximumInterval;
        private Long minimumInterval;

        public Builder() {
        }

        public IntervalSettings build() {
            return new IntervalSettings(this.minimumInterval, this.maximumInterval, this.interval, null);
        }

        public Builder interval(Long r12) {
            this.interval = r12;
            return this;
        }

        public Builder maximumInterval(Long r12) {
            this.maximumInterval = r12;
            return this;
        }

        public Builder minimumInterval(Long r12) {
            this.minimumInterval = r12;
            return this;
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public /* synthetic */ IntervalSettings(Long r12, Long r22, Long r32, AnonymousClass1 r42) {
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
        IntervalSettings r53 = (IntervalSettings) r52;
        if (Objects.equals(this.minimumInterval, r53.minimumInterval) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.maximumInterval, r53.maximumInterval) == true) goto L17;
        return false;
    L17:
        if (Objects.equals(this.interval, r53.interval) == true) goto L19;
        return false;
    L19:
        return true;
    }

    public Long getInterval() {
        return this.interval;
    }

    public Long getMaximumInterval() {
        return this.maximumInterval;
    }

    public Long getMinimumInterval() {
        return this.minimumInterval;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.minimumInterval, this.maximumInterval, this.interval});
    }

    public Builder toBuilder() {
        return new Builder().minimumInterval(this.minimumInterval).maximumInterval(this.maximumInterval).interval(this.interval);
    }

    public String toString() {
        return "[minimumInterval: " + RecordUtils.fieldToString(this.minimumInterval) + ", maximumInterval: " + RecordUtils.fieldToString(this.maximumInterval) + ", interval: " + RecordUtils.fieldToString(this.interval) + "]";
    }

    private IntervalSettings(Long r12, Long r22, Long r32) {
        this.minimumInterval = r12;
        this.maximumInterval = r22;
        this.interval = r32;
    }
}
