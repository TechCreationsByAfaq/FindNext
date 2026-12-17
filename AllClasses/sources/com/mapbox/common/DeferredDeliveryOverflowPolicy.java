package com.mapbox.common;

/* loaded from: classes.dex */
public enum DeferredDeliveryOverflowPolicy extends Enum<DeferredDeliveryOverflowPolicy> {
    private static final /* synthetic */ DeferredDeliveryOverflowPolicy[] $VALUES = null;
    public static final DeferredDeliveryOverflowPolicy DISCARD_INCOMING = null;
    public static final DeferredDeliveryOverflowPolicy RETIRE_OLDEST = null;

    private static /* synthetic */ DeferredDeliveryOverflowPolicy[] $values() {
        return new DeferredDeliveryOverflowPolicy[]{DISCARD_INCOMING, RETIRE_OLDEST};
    }

    static {
        DISCARD_INCOMING = new DeferredDeliveryOverflowPolicy("DISCARD_INCOMING", 0);
        RETIRE_OLDEST = new DeferredDeliveryOverflowPolicy("RETIRE_OLDEST", 1);
        $VALUES = $values();
    }

    DeferredDeliveryOverflowPolicy(String r12, int r22) {
    }

    private int getValue() {
        return ordinal();
    }

    public static DeferredDeliveryOverflowPolicy valueOf(String r12) {
        return (DeferredDeliveryOverflowPolicy) Enum.valueOf(DeferredDeliveryOverflowPolicy.class, r12);
    }

    public static DeferredDeliveryOverflowPolicy[] values() {
        return (DeferredDeliveryOverflowPolicy[]) $VALUES.clone();
    }
}
