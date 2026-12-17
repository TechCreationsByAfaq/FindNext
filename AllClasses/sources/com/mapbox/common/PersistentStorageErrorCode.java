package com.mapbox.common;

/* loaded from: classes.dex */
public enum PersistentStorageErrorCode extends Enum<PersistentStorageErrorCode> {
    private static final /* synthetic */ PersistentStorageErrorCode[] $VALUES = null;
    public static final PersistentStorageErrorCode CORRUPTED_DATA = null;
    public static final PersistentStorageErrorCode IOERROR = null;
    public static final PersistentStorageErrorCode KEY_ALREADY_EXISTS = null;
    public static final PersistentStorageErrorCode KEY_NOT_FOUND = null;
    public static final PersistentStorageErrorCode UNKNOWN = null;

    private static /* synthetic */ PersistentStorageErrorCode[] $values() {
        return new PersistentStorageErrorCode[]{KEY_ALREADY_EXISTS, KEY_NOT_FOUND, CORRUPTED_DATA, IOERROR, UNKNOWN};
    }

    static {
        KEY_ALREADY_EXISTS = new PersistentStorageErrorCode("KEY_ALREADY_EXISTS", 0);
        KEY_NOT_FOUND = new PersistentStorageErrorCode("KEY_NOT_FOUND", 1);
        CORRUPTED_DATA = new PersistentStorageErrorCode("CORRUPTED_DATA", 2);
        IOERROR = new PersistentStorageErrorCode("IOERROR", 3);
        UNKNOWN = new PersistentStorageErrorCode("UNKNOWN", 4);
        $VALUES = $values();
    }

    PersistentStorageErrorCode(String r12, int r22) {
    }

    private int getValue() {
        return ordinal();
    }

    public static PersistentStorageErrorCode valueOf(String r12) {
        return (PersistentStorageErrorCode) Enum.valueOf(PersistentStorageErrorCode.class, r12);
    }

    public static PersistentStorageErrorCode[] values() {
        return (PersistentStorageErrorCode[]) $VALUES.clone();
    }
}
