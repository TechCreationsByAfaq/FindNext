package com.mapbox.common;

import java.util.List;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class PlatformMetrics {
    public static final Companion Companion = null;

    public static final class Companion {
        public /* synthetic */ Companion(f r12) {
            this();
        }

        public final List<MetricsSource> getPlatformMetricsSources(MetricsServiceType r22) {
            l.g(r22, "type");
            return v0.c.W(MemoryMetricsSource.Companion.getInstance());
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion(null);
    }

    public PlatformMetrics() {
    }

    public static final List<MetricsSource> getPlatformMetricsSources(MetricsServiceType r12) {
        return Companion.getPlatformMetricsSources(r12);
    }
}
