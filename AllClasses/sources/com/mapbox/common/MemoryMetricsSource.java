package com.mapbox.common;

import android.os.Debug;
import com.mapbox.bindgen.Value;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;
import o5.InterfaceC1505e;

/* loaded from: classes.dex */
public final class MemoryMetricsSource implements MetricsSource {
    public static final Companion Companion = null;
    private static final InterfaceC1505e instance$delegate = null;
    private static final String prefix = "mapbox/common/tracker/android/";

    public static final class Companion {
        public /* synthetic */ Companion(f r12) {
            this();
        }

        public final MemoryMetricsSource getInstance() {
            return (MemoryMetricsSource) MemoryMetricsSource.access$getInstance$delegate$cp().getValue();
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion(null);
        instance$delegate = I2.b.L(MemoryMetricsSource$Companion$instance$2.INSTANCE);
    }

    public /* synthetic */ MemoryMetricsSource(f r12) {
        this();
    }

    public static final /* synthetic */ InterfaceC1505e access$getInstance$delegate$cp() {
        return instance$delegate;
    }

    private final Value toMetricValue(String r22) {
        return ValueUtilsKt.toValue(Integer.valueOf(Integer.parseInt(r22)));
    L5:
        return ValueUtilsKt.toValue(r22);
    }

    @Override // com.mapbox.common.MetricsSource
    public List<Metrics> getMetrics() {
        Debug.MemoryInfo r02 = new Debug.MemoryInfo();
        Debug.getMemoryInfo(r02);
        Map<String, String> r03 = r02.getMemoryStats();
        l.f(r03, "memInfo.memoryStats");
        ArrayList r12 = new ArrayList(r03.size());
        Iterator<Map.Entry<String, String>> r04 = r03.entrySet().iterator();
    L4:
        if (r04.hasNext() == false) goto L6;
        Map.Entry<String, String> r22 = r04.next();
        String r42 = prefix + r22.getKey();
        String r23 = r22.getValue();
        l.f(r23, "it.value");
        r12.add(new Metrics(r42, toMetricValue(r23)));
        goto L4
    L6:
        return r12;
    }

    private MemoryMetricsSource() {
    }
}
