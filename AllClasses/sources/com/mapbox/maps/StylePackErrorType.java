package com.mapbox.maps;

/* loaded from: classes.dex */
public enum StylePackErrorType extends Enum<StylePackErrorType> {
    private static final /* synthetic */ StylePackErrorType[] $VALUES = null;
    public static final StylePackErrorType CANCELED = null;
    public static final StylePackErrorType DISK_FULL = null;
    public static final StylePackErrorType DOES_NOT_EXIST = null;
    public static final StylePackErrorType OTHER = null;
    private String str;

    private static /* synthetic */ StylePackErrorType[] $values() {
        return new StylePackErrorType[]{CANCELED, DOES_NOT_EXIST, DISK_FULL, OTHER};
    }

    static {
        CANCELED = new StylePackErrorType("CANCELED", 0, "Canceled");
        DOES_NOT_EXIST = new StylePackErrorType("DOES_NOT_EXIST", 1, "DoesNotExist");
        DISK_FULL = new StylePackErrorType("DISK_FULL", 2, "DiskFull");
        OTHER = new StylePackErrorType("OTHER", 3, "Other");
        $VALUES = $values();
    }

    StylePackErrorType(String r12, int r22, String r32) {
        this.str = r32;
    }

    private int getValue() {
        return ordinal();
    }

    public static StylePackErrorType valueOf(String r12) {
        return (StylePackErrorType) Enum.valueOf(StylePackErrorType.class, r12);
    }

    public static StylePackErrorType[] values() {
        return (StylePackErrorType[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.str;
    }
}
