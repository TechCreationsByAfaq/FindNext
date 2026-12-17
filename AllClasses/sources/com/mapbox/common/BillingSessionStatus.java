package com.mapbox.common;

/* loaded from: classes.dex */
public enum BillingSessionStatus extends Enum<BillingSessionStatus> {
    private static final /* synthetic */ BillingSessionStatus[] $VALUES = null;
    public static final BillingSessionStatus NO_SESSION = null;
    public static final BillingSessionStatus SESSION_ACTIVE = null;
    public static final BillingSessionStatus SESSION_PAUSED = null;
    private String str;

    private static /* synthetic */ BillingSessionStatus[] $values() {
        return new BillingSessionStatus[]{SESSION_ACTIVE, SESSION_PAUSED, NO_SESSION};
    }

    static {
        SESSION_ACTIVE = new BillingSessionStatus("SESSION_ACTIVE", 0, "SessionActive");
        SESSION_PAUSED = new BillingSessionStatus("SESSION_PAUSED", 1, "SessionPaused");
        NO_SESSION = new BillingSessionStatus("NO_SESSION", 2, "NoSession");
        $VALUES = $values();
    }

    BillingSessionStatus(String r12, int r22, String r32) {
        this.str = r32;
    }

    private int getValue() {
        return ordinal();
    }

    public static BillingSessionStatus valueOf(String r12) {
        return (BillingSessionStatus) Enum.valueOf(BillingSessionStatus.class, r12);
    }

    public static BillingSessionStatus[] values() {
        return (BillingSessionStatus[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.str;
    }
}
