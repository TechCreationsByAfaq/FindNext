package com.mapbox.common;

/* loaded from: classes.dex */
public enum TileRegionErrorType extends Enum<TileRegionErrorType> {
    private static final /* synthetic */ TileRegionErrorType[] $VALUES = null;
    public static final TileRegionErrorType CANCELED = null;
    public static final TileRegionErrorType DISK_FULL = null;
    public static final TileRegionErrorType DOES_NOT_EXIST = null;
    public static final TileRegionErrorType OTHER = null;
    public static final TileRegionErrorType TILESET_DESCRIPTOR = null;
    public static final TileRegionErrorType TILE_COUNT_EXCEEDED = null;
    private String str;

    private static /* synthetic */ TileRegionErrorType[] $values() {
        return new TileRegionErrorType[]{CANCELED, DOES_NOT_EXIST, TILESET_DESCRIPTOR, DISK_FULL, OTHER, TILE_COUNT_EXCEEDED};
    }

    static {
        CANCELED = new TileRegionErrorType("CANCELED", 0, "Canceled");
        DOES_NOT_EXIST = new TileRegionErrorType("DOES_NOT_EXIST", 1, "DoesNotExist");
        TILESET_DESCRIPTOR = new TileRegionErrorType("TILESET_DESCRIPTOR", 2, "TilesetDescriptor");
        DISK_FULL = new TileRegionErrorType("DISK_FULL", 3, "DiskFull");
        OTHER = new TileRegionErrorType("OTHER", 4, "Other");
        TILE_COUNT_EXCEEDED = new TileRegionErrorType("TILE_COUNT_EXCEEDED", 5, "TileCountExceeded");
        $VALUES = $values();
    }

    TileRegionErrorType(String r12, int r22, String r32) {
        this.str = r32;
    }

    private int getValue() {
        return ordinal();
    }

    public static TileRegionErrorType valueOf(String r12) {
        return (TileRegionErrorType) Enum.valueOf(TileRegionErrorType.class, r12);
    }

    public static TileRegionErrorType[] values() {
        return (TileRegionErrorType[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.str;
    }
}
