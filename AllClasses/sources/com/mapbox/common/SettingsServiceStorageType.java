package com.mapbox.common;

/* loaded from: classes.dex */
public enum SettingsServiceStorageType extends Enum<SettingsServiceStorageType> {
    private static final /* synthetic */ SettingsServiceStorageType[] $VALUES = null;
    public static final SettingsServiceStorageType NON_PERSISTENT = null;
    public static final SettingsServiceStorageType PERSISTENT = null;

    private static /* synthetic */ SettingsServiceStorageType[] $values() {
        return new SettingsServiceStorageType[]{PERSISTENT, NON_PERSISTENT};
    }

    static {
        PERSISTENT = new SettingsServiceStorageType("PERSISTENT", 0);
        NON_PERSISTENT = new SettingsServiceStorageType("NON_PERSISTENT", 1);
        $VALUES = $values();
    }

    SettingsServiceStorageType(String r12, int r22) {
    }

    private int getValue() {
        return ordinal();
    }

    public static SettingsServiceStorageType valueOf(String r12) {
        return (SettingsServiceStorageType) Enum.valueOf(SettingsServiceStorageType.class, r12);
    }

    public static SettingsServiceStorageType[] values() {
        return (SettingsServiceStorageType[]) $VALUES.clone();
    }
}
