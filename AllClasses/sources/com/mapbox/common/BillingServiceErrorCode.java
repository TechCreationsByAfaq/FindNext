package com.mapbox.common;

/* loaded from: classes.dex */
public enum BillingServiceErrorCode extends Enum<BillingServiceErrorCode> {
    private static final /* synthetic */ BillingServiceErrorCode[] $VALUES = null;
    public static final BillingServiceErrorCode RESUME_FAILED = null;
    public static final BillingServiceErrorCode TOKEN_VALIDATION_FAILED = null;
    private String str;

    private static /* synthetic */ BillingServiceErrorCode[] $values() {
        return new BillingServiceErrorCode[]{TOKEN_VALIDATION_FAILED, RESUME_FAILED};
    }

    static {
        TOKEN_VALIDATION_FAILED = new BillingServiceErrorCode("TOKEN_VALIDATION_FAILED", 0, "TokenValidationFailed");
        RESUME_FAILED = new BillingServiceErrorCode("RESUME_FAILED", 1, "ResumeFailed");
        $VALUES = $values();
    }

    BillingServiceErrorCode(String r12, int r22, String r32) {
        this.str = r32;
    }

    private int getValue() {
        return ordinal();
    }

    public static BillingServiceErrorCode valueOf(String r12) {
        return (BillingServiceErrorCode) Enum.valueOf(BillingServiceErrorCode.class, r12);
    }

    public static BillingServiceErrorCode[] values() {
        return (BillingServiceErrorCode[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.str;
    }
}
