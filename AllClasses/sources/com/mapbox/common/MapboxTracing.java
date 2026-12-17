package com.mapbox.common;

/* loaded from: classes.dex */
public final class MapboxTracing {
    public static final MapboxTracing INSTANCE = null;
    public static final String MAPBOX_TRACE_ID = "mbx";
    private static boolean platformTracingEnabled;

    static {
        INSTANCE = new MapboxTracing();
    }

    private MapboxTracing() {
    }

    public final void disableAll() {
        platformTracingEnabled = false;
        Tracing.setTracingBackendType(TracingBackendType.NOOP);
    }

    public final void enableAll() {
        platformTracingEnabled = true;
        Tracing.setTracingBackendType(TracingBackendType.PLATFORM);
    }

    public final void enableCore() {
        Tracing.setTracingBackendType(TracingBackendType.PLATFORM);
    }

    public final void enablePlatform() {
        platformTracingEnabled = true;
    }

    public final boolean getPlatformTracingEnabled() {
        return platformTracingEnabled;
    }
}
