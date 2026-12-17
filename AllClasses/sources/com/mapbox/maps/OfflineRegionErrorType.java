package com.mapbox.maps;

@Deprecated
/* loaded from: classes.dex */
public enum OfflineRegionErrorType extends Enum<OfflineRegionErrorType> {
    private static final /* synthetic */ OfflineRegionErrorType[] $VALUES = null;
    public static final OfflineRegionErrorType CONNECTION = null;
    public static final OfflineRegionErrorType DISK_FULL = null;
    public static final OfflineRegionErrorType NOT_FOUND = null;
    public static final OfflineRegionErrorType OTHER = null;
    public static final OfflineRegionErrorType RATE_LIMIT = null;
    public static final OfflineRegionErrorType SERVER = null;
    public static final OfflineRegionErrorType TILE_COUNT_LIMIT_EXCEEDED = null;

    private static /* synthetic */ OfflineRegionErrorType[] $values() {
        return new OfflineRegionErrorType[]{NOT_FOUND, SERVER, CONNECTION, RATE_LIMIT, DISK_FULL, TILE_COUNT_LIMIT_EXCEEDED, OTHER};
    }

    static {
        NOT_FOUND = new OfflineRegionErrorType("NOT_FOUND", 0);
        SERVER = new OfflineRegionErrorType("SERVER", 1);
        CONNECTION = new OfflineRegionErrorType("CONNECTION", 2);
        RATE_LIMIT = new OfflineRegionErrorType("RATE_LIMIT", 3);
        DISK_FULL = new OfflineRegionErrorType("DISK_FULL", 4);
        TILE_COUNT_LIMIT_EXCEEDED = new OfflineRegionErrorType("TILE_COUNT_LIMIT_EXCEEDED", 5);
        OTHER = new OfflineRegionErrorType("OTHER", 6);
        $VALUES = $values();
    }

    OfflineRegionErrorType(String r12, int r22) {
    }

    private int getValue() {
        return ordinal();
    }

    public static OfflineRegionErrorType valueOf(String r12) {
        return (OfflineRegionErrorType) Enum.valueOf(OfflineRegionErrorType.class, r12);
    }

    public static OfflineRegionErrorType[] values() {
        return (OfflineRegionErrorType[]) $VALUES.clone();
    }
}
