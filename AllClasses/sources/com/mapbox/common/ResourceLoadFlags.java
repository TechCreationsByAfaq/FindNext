package com.mapbox.common;

/* loaded from: classes.dex */
public enum ResourceLoadFlags extends Enum<ResourceLoadFlags> {
    private static final /* synthetic */ ResourceLoadFlags[] $VALUES = null;
    public static final ResourceLoadFlags ACCEPT_EXPIRED = null;
    public static final ResourceLoadFlags CHECK_INTEGRITY = null;
    public static final ResourceLoadFlags CRITICAL = null;
    public static final ResourceLoadFlags FORCE_EXPIRED = null;
    public static final ResourceLoadFlags FORCE_LOAD = null;
    public static final ResourceLoadFlags NONE = null;
    public static final ResourceLoadFlags SKIP_DATA_LOADING = null;
    public static final ResourceLoadFlags SKIP_DATA_TRANSFER = null;
    public static final ResourceLoadFlags SKIP_DECOMPRESSION = null;
    public final int value;

    private static /* synthetic */ ResourceLoadFlags[] $values() {
        return new ResourceLoadFlags[]{NONE, CRITICAL, ACCEPT_EXPIRED, FORCE_LOAD, SKIP_DATA_LOADING, SKIP_DATA_TRANSFER, FORCE_EXPIRED, SKIP_DECOMPRESSION, CHECK_INTEGRITY};
    }

    static {
        NONE = new ResourceLoadFlags("NONE", 0, 0);
        CRITICAL = new ResourceLoadFlags("CRITICAL", 1, 1);
        ACCEPT_EXPIRED = new ResourceLoadFlags("ACCEPT_EXPIRED", 2, 2);
        FORCE_LOAD = new ResourceLoadFlags("FORCE_LOAD", 3, 4);
        SKIP_DATA_LOADING = new ResourceLoadFlags("SKIP_DATA_LOADING", 4, 8);
        SKIP_DATA_TRANSFER = new ResourceLoadFlags("SKIP_DATA_TRANSFER", 5, 24);
        FORCE_EXPIRED = new ResourceLoadFlags("FORCE_EXPIRED", 6, 32);
        SKIP_DECOMPRESSION = new ResourceLoadFlags("SKIP_DECOMPRESSION", 7, 64);
        CHECK_INTEGRITY = new ResourceLoadFlags("CHECK_INTEGRITY", 8, 128);
        $VALUES = $values();
    }

    ResourceLoadFlags(String r12, int r22, int r32) {
        this.value = r32;
    }

    private int getValue() {
        return this.value;
    }

    public static ResourceLoadFlags valueOf(String r12) {
        return (ResourceLoadFlags) Enum.valueOf(ResourceLoadFlags.class, r12);
    }

    public static ResourceLoadFlags[] values() {
        return (ResourceLoadFlags[]) $VALUES.clone();
    }
}
