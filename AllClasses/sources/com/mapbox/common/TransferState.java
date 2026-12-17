package com.mapbox.common;

/* loaded from: classes.dex */
public enum TransferState extends Enum<TransferState> {
    private static final /* synthetic */ TransferState[] $VALUES = null;
    public static final TransferState FAILED = null;
    public static final TransferState FINISHED = null;
    public static final TransferState IN_PROGRESS = null;
    public static final TransferState PENDING = null;

    private static /* synthetic */ TransferState[] $values() {
        return new TransferState[]{PENDING, IN_PROGRESS, FAILED, FINISHED};
    }

    static {
        PENDING = new TransferState("PENDING", 0);
        IN_PROGRESS = new TransferState("IN_PROGRESS", 1);
        FAILED = new TransferState("FAILED", 2);
        FINISHED = new TransferState("FINISHED", 3);
        $VALUES = $values();
    }

    TransferState(String r12, int r22) {
    }

    private int getValue() {
        return ordinal();
    }

    public static TransferState valueOf(String r12) {
        return (TransferState) Enum.valueOf(TransferState.class, r12);
    }

    public static TransferState[] values() {
        return (TransferState[]) $VALUES.clone();
    }
}
