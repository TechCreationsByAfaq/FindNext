package com.mapbox.maps;

import com.mapbox.bindgen.PartialEq;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public final class PerformanceStatisticsOptions implements Serializable {
    private final List<PerformanceSamplerOptions> samplerOptions;
    private final double samplingDurationMillis;

    /* renamed from: com.mapbox.maps.PerformanceStatisticsOptions$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private List<PerformanceSamplerOptions> samplerOptions;
        private double samplingDurationMillis;

        public Builder() {
            this.samplingDurationMillis = 1000.0d;
        }

        public PerformanceStatisticsOptions build() {
            if (this.samplerOptions == null) goto L7;
            return new PerformanceStatisticsOptions(this.samplerOptions, this.samplingDurationMillis, null);
        L7:
            throw new NullPointerException("samplerOptions shouldn't be null");
        }

        public Builder samplerOptions(List<PerformanceSamplerOptions> r12) {
            this.samplerOptions = r12;
            return this;
        }

        public Builder samplingDurationMillis(double r12) {
            this.samplingDurationMillis = r12;
            return this;
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public /* synthetic */ PerformanceStatisticsOptions(List r12, double r22, AnonymousClass1 r42) {
        this(r12, r22);
    }

    public boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L17:
        return false;
    L8:
        if (PerformanceStatisticsOptions.class != r7.getClass()) goto L17;
        PerformanceStatisticsOptions r72 = (PerformanceStatisticsOptions) r7;
        if (Objects.equals(this.samplerOptions, r72.samplerOptions) == true) goto L14;
        return false;
    L14:
        if (PartialEq.compare(this.samplingDurationMillis, r72.samplingDurationMillis) == true) goto L16;
        return false;
    L16:
        return true;
    }

    public List<PerformanceSamplerOptions> getSamplerOptions() {
        return this.samplerOptions;
    }

    public double getSamplingDurationMillis() {
        return this.samplingDurationMillis;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.samplerOptions, Double.valueOf(this.samplingDurationMillis)});
    }

    public Builder toBuilder() {
        return new Builder().samplerOptions(this.samplerOptions).samplingDurationMillis(this.samplingDurationMillis);
    }

    public String toString() {
        return "[samplerOptions: " + RecordUtils.fieldToString(this.samplerOptions) + ", samplingDurationMillis: " + RecordUtils.fieldToString(Double.valueOf(this.samplingDurationMillis)) + "]";
    }

    private PerformanceStatisticsOptions(List<PerformanceSamplerOptions> r12, double r22) {
        this.samplerOptions = r12;
        this.samplingDurationMillis = r22;
    }

    private PerformanceStatisticsOptions(List<PerformanceSamplerOptions> r32) {
        this.samplerOptions = r32;
        this.samplingDurationMillis = 1000.0d;
    }
}
