package com.mapbox.common;

/* loaded from: classes.dex */
public enum ResourceLoadErrorType extends Enum<ResourceLoadErrorType> {
    private static final /* synthetic */ ResourceLoadErrorType[] $VALUES = null;
    public static final ResourceLoadErrorType CANCELED = null;
    public static final ResourceLoadErrorType ERRORED = null;
    public static final ResourceLoadErrorType INSUFFICIENT_STORAGE = null;
    public static final ResourceLoadErrorType INTEGRITY_CHECK_ERROR = null;
    public static final ResourceLoadErrorType INVALID_ARGUMENT = null;
    public static final ResourceLoadErrorType UNSATISFIED = null;

    private static /* synthetic */ ResourceLoadErrorType[] $values() {
        return new ResourceLoadErrorType[]{ERRORED, UNSATISFIED, CANCELED, INVALID_ARGUMENT, INSUFFICIENT_STORAGE, INTEGRITY_CHECK_ERROR};
    }

    static {
        ERRORED = new ResourceLoadErrorType("ERRORED", 0);
        UNSATISFIED = new ResourceLoadErrorType("UNSATISFIED", 1);
        CANCELED = new ResourceLoadErrorType("CANCELED", 2);
        INVALID_ARGUMENT = new ResourceLoadErrorType("INVALID_ARGUMENT", 3);
        INSUFFICIENT_STORAGE = new ResourceLoadErrorType("INSUFFICIENT_STORAGE", 4);
        INTEGRITY_CHECK_ERROR = new ResourceLoadErrorType("INTEGRITY_CHECK_ERROR", 5);
        $VALUES = $values();
    }

    ResourceLoadErrorType(String r12, int r22) {
    }

    private int getValue() {
        return ordinal();
    }

    public static ResourceLoadErrorType valueOf(String r12) {
        return (ResourceLoadErrorType) Enum.valueOf(ResourceLoadErrorType.class, r12);
    }

    public static ResourceLoadErrorType[] values() {
        return (ResourceLoadErrorType[]) $VALUES.clone();
    }
}
