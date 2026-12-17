package com.mapbox.common;

/* loaded from: classes.dex */
public enum SessionSKUIdentifier extends Enum<SessionSKUIdentifier> {
    private static final /* synthetic */ SessionSKUIdentifier[] $VALUES = null;
    public static final SessionSKUIdentifier NAV2_SES_FDTRIP = null;
    public static final SessionSKUIdentifier NAV2_SES_TRIP = null;
    public static final SessionSKUIdentifier NAV3_SES_CORE_AGTRIP = null;
    public static final SessionSKUIdentifier NAV3_SES_CORE_FDTRIP = null;
    public static final SessionSKUIdentifier NAV3_SES_UX_AGTRIP = null;
    public static final SessionSKUIdentifier NAV3_SES_UX_FDTRIP = null;
    private String str;

    private static /* synthetic */ SessionSKUIdentifier[] $values() {
        return new SessionSKUIdentifier[]{NAV2_SES_TRIP, NAV2_SES_FDTRIP, NAV3_SES_UX_AGTRIP, NAV3_SES_UX_FDTRIP, NAV3_SES_CORE_AGTRIP, NAV3_SES_CORE_FDTRIP};
    }

    static {
        NAV2_SES_TRIP = new SessionSKUIdentifier("NAV2_SES_TRIP", 0, "Nav2SesTrip");
        NAV2_SES_FDTRIP = new SessionSKUIdentifier("NAV2_SES_FDTRIP", 1, "Nav2SesFDTrip");
        NAV3_SES_UX_AGTRIP = new SessionSKUIdentifier("NAV3_SES_UX_AGTRIP", 2, "Nav3SesUxAGTrip");
        NAV3_SES_UX_FDTRIP = new SessionSKUIdentifier("NAV3_SES_UX_FDTRIP", 3, "Nav3SesUxFDTrip");
        NAV3_SES_CORE_AGTRIP = new SessionSKUIdentifier("NAV3_SES_CORE_AGTRIP", 4, "Nav3SesCoreAGTrip");
        NAV3_SES_CORE_FDTRIP = new SessionSKUIdentifier("NAV3_SES_CORE_FDTRIP", 5, "Nav3SesCoreFDTrip");
        $VALUES = $values();
    }

    SessionSKUIdentifier(String r12, int r22, String r32) {
        this.str = r32;
    }

    private int getValue() {
        return ordinal();
    }

    public static SessionSKUIdentifier valueOf(String r12) {
        return (SessionSKUIdentifier) Enum.valueOf(SessionSKUIdentifier.class, r12);
    }

    public static SessionSKUIdentifier[] values() {
        return (SessionSKUIdentifier[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.str;
    }
}
