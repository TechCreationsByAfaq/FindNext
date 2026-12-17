package com.mapbox.common.location;

/* loaded from: classes.dex */
public enum DeviceLocationProviderType extends Enum<DeviceLocationProviderType> {
    private static final /* synthetic */ DeviceLocationProviderType[] $VALUES = null;
    public static final DeviceLocationProviderType ANDROID = null;
    public static final DeviceLocationProviderType BEST = null;
    public static final DeviceLocationProviderType GOOGLE_PLAY_SERVICES = null;

    private static /* synthetic */ DeviceLocationProviderType[] $values() {
        return new DeviceLocationProviderType[]{BEST, ANDROID, GOOGLE_PLAY_SERVICES};
    }

    static {
        BEST = new DeviceLocationProviderType("BEST", 0);
        ANDROID = new DeviceLocationProviderType("ANDROID", 1);
        GOOGLE_PLAY_SERVICES = new DeviceLocationProviderType("GOOGLE_PLAY_SERVICES", 2);
        $VALUES = $values();
    }

    DeviceLocationProviderType(String r12, int r22) {
    }

    private int getValue() {
        return ordinal();
    }

    public static DeviceLocationProviderType valueOf(String r12) {
        return (DeviceLocationProviderType) Enum.valueOf(DeviceLocationProviderType.class, r12);
    }

    public static DeviceLocationProviderType[] values() {
        return (DeviceLocationProviderType[]) $VALUES.clone();
    }
}
