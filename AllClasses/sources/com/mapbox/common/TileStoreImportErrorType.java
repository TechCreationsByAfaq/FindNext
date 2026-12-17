package com.mapbox.common;

/* loaded from: classes.dex */
public enum TileStoreImportErrorType extends Enum<TileStoreImportErrorType> {
    private static final /* synthetic */ TileStoreImportErrorType[] $VALUES = null;
    public static final TileStoreImportErrorType CANCELED = null;
    public static final TileStoreImportErrorType DISK_FULL = null;
    public static final TileStoreImportErrorType DOES_NOT_EXIST = null;
    public static final TileStoreImportErrorType INTEGRITY_CHECK_ERROR = null;
    public static final TileStoreImportErrorType OTHER = null;
    private String str;

    private static /* synthetic */ TileStoreImportErrorType[] $values() {
        return new TileStoreImportErrorType[]{CANCELED, DOES_NOT_EXIST, DISK_FULL, OTHER, INTEGRITY_CHECK_ERROR};
    }

    static {
        CANCELED = new TileStoreImportErrorType("CANCELED", 0, "Canceled");
        DOES_NOT_EXIST = new TileStoreImportErrorType("DOES_NOT_EXIST", 1, "DoesNotExist");
        DISK_FULL = new TileStoreImportErrorType("DISK_FULL", 2, "DiskFull");
        OTHER = new TileStoreImportErrorType("OTHER", 3, "Other");
        INTEGRITY_CHECK_ERROR = new TileStoreImportErrorType("INTEGRITY_CHECK_ERROR", 4, "IntegrityCheckError");
        $VALUES = $values();
    }

    TileStoreImportErrorType(String r12, int r22, String r32) {
        this.str = r32;
    }

    private int getValue() {
        return ordinal();
    }

    public static TileStoreImportErrorType valueOf(String r12) {
        return (TileStoreImportErrorType) Enum.valueOf(TileStoreImportErrorType.class, r12);
    }

    public static TileStoreImportErrorType[] values() {
        return (TileStoreImportErrorType[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.str;
    }
}
