package com.mapbox.common;

/* loaded from: classes.dex */
public enum CacheClearingErrorType extends Enum<CacheClearingErrorType> {
    private static final /* synthetic */ CacheClearingErrorType[] $VALUES = null;
    public static final CacheClearingErrorType DATABASE_ERROR = null;
    public static final CacheClearingErrorType OTHER_ERROR = null;
    private String str;

    private static /* synthetic */ CacheClearingErrorType[] $values() {
        return new CacheClearingErrorType[]{DATABASE_ERROR, OTHER_ERROR};
    }

    static {
        DATABASE_ERROR = new CacheClearingErrorType("DATABASE_ERROR", 0, "DatabaseError");
        OTHER_ERROR = new CacheClearingErrorType("OTHER_ERROR", 1, "OtherError");
        $VALUES = $values();
    }

    CacheClearingErrorType(String r12, int r22, String r32) {
        this.str = r32;
    }

    private int getValue() {
        return ordinal();
    }

    public static CacheClearingErrorType valueOf(String r12) {
        return (CacheClearingErrorType) Enum.valueOf(CacheClearingErrorType.class, r12);
    }

    public static CacheClearingErrorType[] values() {
        return (CacheClearingErrorType[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.str;
    }
}
