package com.mapbox.common;

/* loaded from: classes.dex */
public enum TransferErrorCode extends Enum<TransferErrorCode> {
    private static final /* synthetic */ TransferErrorCode[] $VALUES = null;
    public static final TransferErrorCode FILE_SYSTEM_ERROR = null;
    public static final TransferErrorCode NETWORK_ERROR = null;
    private String str;

    private static /* synthetic */ TransferErrorCode[] $values() {
        return new TransferErrorCode[]{FILE_SYSTEM_ERROR, NETWORK_ERROR};
    }

    static {
        FILE_SYSTEM_ERROR = new TransferErrorCode("FILE_SYSTEM_ERROR", 0, "FileSystemError");
        NETWORK_ERROR = new TransferErrorCode("NETWORK_ERROR", 1, "NetworkError");
        $VALUES = $values();
    }

    TransferErrorCode(String r12, int r22, String r32) {
        this.str = r32;
    }

    private int getValue() {
        return ordinal();
    }

    public static TransferErrorCode valueOf(String r12) {
        return (TransferErrorCode) Enum.valueOf(TransferErrorCode.class, r12);
    }

    public static TransferErrorCode[] values() {
        return (TransferErrorCode[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.str;
    }
}
