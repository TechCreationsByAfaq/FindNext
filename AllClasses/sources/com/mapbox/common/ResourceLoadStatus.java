package com.mapbox.common;

/* loaded from: classes.dex */
public enum ResourceLoadStatus extends Enum<ResourceLoadStatus> {
    private static final /* synthetic */ ResourceLoadStatus[] $VALUES = null;
    public static final ResourceLoadStatus AVAILABLE = null;
    public static final ResourceLoadStatus NOT_FOUND = null;
    public static final ResourceLoadStatus UNAUTHORIZED = null;

    private static /* synthetic */ ResourceLoadStatus[] $values() {
        return new ResourceLoadStatus[]{AVAILABLE, NOT_FOUND, UNAUTHORIZED};
    }

    static {
        AVAILABLE = new ResourceLoadStatus("AVAILABLE", 0);
        NOT_FOUND = new ResourceLoadStatus("NOT_FOUND", 1);
        UNAUTHORIZED = new ResourceLoadStatus("UNAUTHORIZED", 2);
        $VALUES = $values();
    }

    ResourceLoadStatus(String r12, int r22) {
    }

    private int getValue() {
        return ordinal();
    }

    public static ResourceLoadStatus valueOf(String r12) {
        return (ResourceLoadStatus) Enum.valueOf(ResourceLoadStatus.class, r12);
    }

    public static ResourceLoadStatus[] values() {
        return (ResourceLoadStatus[]) $VALUES.clone();
    }
}
