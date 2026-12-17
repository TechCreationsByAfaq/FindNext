package com.mapbox.common;

/* loaded from: classes.dex */
public enum UserSKUIdentifier extends Enum<UserSKUIdentifier> {
    private static final /* synthetic */ UserSKUIdentifier[] $VALUES = null;
    public static final UserSKUIdentifier GEOFENCING_MAU = null;
    public static final UserSKUIdentifier MAPS_MAUS = null;
    public static final UserSKUIdentifier NAV2_SES_MAU = null;
    public static final UserSKUIdentifier NAV3_CORE_MAU = null;
    public static final UserSKUIdentifier NAV3_UX_MAU = null;
    public static final UserSKUIdentifier UNITY_MAUS = null;
    public static final UserSKUIdentifier VISION_FLEET_MAUS = null;
    public static final UserSKUIdentifier VISION_MAUS = null;
    private String str;

    private static /* synthetic */ UserSKUIdentifier[] $values() {
        return new UserSKUIdentifier[]{MAPS_MAUS, VISION_MAUS, VISION_FLEET_MAUS, NAV2_SES_MAU, NAV3_UX_MAU, NAV3_CORE_MAU, GEOFENCING_MAU, UNITY_MAUS};
    }

    static {
        MAPS_MAUS = new UserSKUIdentifier("MAPS_MAUS", 0, "MapsMAUS");
        VISION_MAUS = new UserSKUIdentifier("VISION_MAUS", 1, "VisionMAUS");
        VISION_FLEET_MAUS = new UserSKUIdentifier("VISION_FLEET_MAUS", 2, "VisionFleetMAUS");
        NAV2_SES_MAU = new UserSKUIdentifier("NAV2_SES_MAU", 3, "Nav2SesMAU");
        NAV3_UX_MAU = new UserSKUIdentifier("NAV3_UX_MAU", 4, "Nav3UxMAU");
        NAV3_CORE_MAU = new UserSKUIdentifier("NAV3_CORE_MAU", 5, "Nav3CoreMAU");
        GEOFENCING_MAU = new UserSKUIdentifier("GEOFENCING_MAU", 6, "GeofencingMAU");
        UNITY_MAUS = new UserSKUIdentifier("UNITY_MAUS", 7, "UnityMAUS");
        $VALUES = $values();
    }

    UserSKUIdentifier(String r12, int r22, String r32) {
        this.str = r32;
    }

    private int getValue() {
        return ordinal();
    }

    public static UserSKUIdentifier valueOf(String r12) {
        return (UserSKUIdentifier) Enum.valueOf(UserSKUIdentifier.class, r12);
    }

    public static UserSKUIdentifier[] values() {
        return (UserSKUIdentifier[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.str;
    }
}
