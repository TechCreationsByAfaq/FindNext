package com.mapbox.maps.module;

import com.mapbox.common.FeatureTelemetryCounter;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class TelemetryEvent {
    public static final Companion Companion = null;
    private final FeatureTelemetryCounter counter;
    private final String name;

    public static final class Companion {
        public /* synthetic */ Companion(f r12) {
            this();
        }

        public final TelemetryEvent create(String r32) {
            l.g(r32, "name");
            return new TelemetryEvent("maps-mobile/".concat(r32), null);
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion(null);
    }

    public /* synthetic */ TelemetryEvent(String r12, f r22) {
        this(r12);
    }

    public final void increment() {
        FeatureTelemetryCounter r02 = this.counter;
        if (r02 == null) goto L6;
        r02.increment();
        return;
    }

    private TelemetryEvent(String r12) {
        this.name = r12;
        FeatureTelemetryCounter r13 = FeatureTelemetryCounter.create(r12);     // Catch: Throwable -> L5
    L6:
        this.counter = r13;
        return;
    L5:
        r13 = null;
        goto L6
    }
}
