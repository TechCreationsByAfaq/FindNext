package com.mapbox.maps.renderer;

import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;
import p5.C1553s;

/* loaded from: classes.dex */
public final class RenderThreadStats {
    private final List<Double> frameTimeList;
    private final Double percentile50;
    private final Double percentile90;
    private final Double percentile95;
    private final Double percentile99;
    private final long totalDroppedFrames;
    private final long totalFrames;
    private final long totalTime;

    public static final class Builder {
        private List<Double> frameTimeList;
        private Double percentile50;
        private Double percentile90;
        private Double percentile95;
        private Double percentile99;
        private long totalDroppedFrames;
        private long totalFrames;
        private long totalTime;

        public Builder() {
            this.frameTimeList = C1553s.f14914a;
        }

        public final RenderThreadStats build() {
            return new RenderThreadStats(this.totalTime, this.totalFrames, this.totalDroppedFrames, this.frameTimeList, this.percentile50, this.percentile90, this.percentile95, this.percentile99, null);
        }

        public final Builder setFrameTimeList(List<Double> r22) {
            l.g(r22, "frameTimeList");
            this.frameTimeList = r22;
            return this;
        }

        public final Builder setPercentile50(Double r12) {
            this.percentile50 = r12;
            return this;
        }

        public final Builder setPercentile90(Double r12) {
            this.percentile90 = r12;
            return this;
        }

        public final Builder setPercentile95(Double r12) {
            this.percentile95 = r12;
            return this;
        }

        public final Builder setPercentile99(Double r12) {
            this.percentile99 = r12;
            return this;
        }

        public final Builder setTotalDroppedFrames(long r12) {
            this.totalDroppedFrames = r12;
            return this;
        }

        public final Builder setTotalFrames(long r12) {
            this.totalFrames = r12;
            return this;
        }

        public final Builder setTotalTime(long r12) {
            this.totalTime = r12;
            return this;
        }
    }

    public /* synthetic */ RenderThreadStats(long r12, long r32, long r52, List r7, Double r8, Double r9, Double r10, Double r11, f r122) {
        this(r12, r32, r52, r7, r8, r9, r10, r11);
    }

    public boolean equals(Object r8) {
        if (this != r8) goto L5;
        return true;
    L5:
        if (r8 == null) goto L7;
        Class<?> r12 = r8.getClass();
    L9:
        if (RenderThreadStats.class.equals(r12) == true) goto L11;
        return false;
    L11:
        l.e(r8, "null cannot be cast to non-null type com.mapbox.maps.renderer.RenderThreadStats");
        RenderThreadStats r82 = (RenderThreadStats) r8;
        if (this.totalTime == r82.totalTime) goto L15;
        return false;
    L15:
        if (this.totalFrames == r82.totalFrames) goto L18;
        return false;
    L18:
        if (this.totalDroppedFrames == r82.totalDroppedFrames) goto L21;
        return false;
    L21:
        if (l.b(this.percentile50, r82.percentile50) == true) goto L24;
        return false;
    L24:
        if (l.b(this.percentile90, r82.percentile90) == true) goto L27;
        return false;
    L27:
        if (l.b(this.percentile95, r82.percentile95) == true) goto L30;
        return false;
    L30:
        if (l.b(this.percentile99, r82.percentile99) == true) goto L33;
        return false;
    L33:
        if (l.c(this.frameTimeList, r82.frameTimeList) == true) goto L35;
        return false;
    L35:
        return true;
    L7:
        r12 = null;
        goto L9
    }

    public final List<Double> getFrameTimeList() {
        return this.frameTimeList;
    }

    public final Double getPercentile50() {
        return this.percentile50;
    }

    public final Double getPercentile90() {
        return this.percentile90;
    }

    public final Double getPercentile95() {
        return this.percentile95;
    }

    public final Double getPercentile99() {
        return this.percentile99;
    }

    public final long getTotalDroppedFrames() {
        return this.totalDroppedFrames;
    }

    public final long getTotalFrames() {
        return this.totalFrames;
    }

    public final long getTotalTime() {
        return this.totalTime;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{Long.valueOf(this.totalTime), Long.valueOf(this.totalFrames), Long.valueOf(this.totalDroppedFrames), this.percentile50, this.percentile90, this.percentile95, this.percentile99});
    }

    public String toString() {
        return "RenderThreadStats(totalTime=" + this.totalTime + ", totalFrames=" + this.totalFrames + ", totalDroppedFrames=" + this.totalDroppedFrames + ", frameTimeList=" + this.frameTimeList + ", percentile50=" + this.percentile50 + ", percentile90=" + this.percentile90 + ", percentile95=" + this.percentile95 + ", percentile99=" + this.percentile99 + ')';
    }

    private RenderThreadStats(long r12, long r32, long r52, List<Double> r7, Double r8, Double r9, Double r10, Double r11) {
        this.totalTime = r12;
        this.totalFrames = r32;
        this.totalDroppedFrames = r52;
        this.frameTimeList = r7;
        this.percentile50 = r8;
        this.percentile90 = r9;
        this.percentile95 = r10;
        this.percentile99 = r11;
    }
}
