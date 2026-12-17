package com.mapbox.maps;

/* loaded from: classes.dex */
public enum PerformanceSamplerOptions extends Enum<PerformanceSamplerOptions> {
    private static final /* synthetic */ PerformanceSamplerOptions[] $VALUES = null;
    public static final PerformanceSamplerOptions CUMULATIVE_RENDERING_STATS = null;
    public static final PerformanceSamplerOptions PER_FRAME_RENDERING_STATS = null;

    private static /* synthetic */ PerformanceSamplerOptions[] $values() {
        return new PerformanceSamplerOptions[]{CUMULATIVE_RENDERING_STATS, PER_FRAME_RENDERING_STATS};
    }

    static {
        CUMULATIVE_RENDERING_STATS = new PerformanceSamplerOptions("CUMULATIVE_RENDERING_STATS", 0);
        PER_FRAME_RENDERING_STATS = new PerformanceSamplerOptions("PER_FRAME_RENDERING_STATS", 1);
        $VALUES = $values();
    }

    PerformanceSamplerOptions(String r12, int r22) {
    }

    private int getValue() {
        return ordinal();
    }

    public static PerformanceSamplerOptions valueOf(String r12) {
        return (PerformanceSamplerOptions) Enum.valueOf(PerformanceSamplerOptions.class, r12);
    }

    public static PerformanceSamplerOptions[] values() {
        return (PerformanceSamplerOptions[]) $VALUES.clone();
    }
}
