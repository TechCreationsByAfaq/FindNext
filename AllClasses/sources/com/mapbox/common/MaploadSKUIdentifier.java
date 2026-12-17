package com.mapbox.common;

/* loaded from: classes.dex */
public enum MaploadSKUIdentifier extends Enum<MaploadSKUIdentifier> {
    private static final /* synthetic */ MaploadSKUIdentifier[] $VALUES = null;
    public static final MaploadSKUIdentifier PREMIUM_SDK = null;
    private String str;

    private static /* synthetic */ MaploadSKUIdentifier[] $values() {
        return new MaploadSKUIdentifier[]{PREMIUM_SDK};
    }

    static {
        PREMIUM_SDK = new MaploadSKUIdentifier("PREMIUM_SDK", 0, "PremiumSDK");
        $VALUES = $values();
    }

    MaploadSKUIdentifier(String r12, int r22, String r32) {
        this.str = r32;
    }

    private int getValue() {
        return ordinal();
    }

    public static MaploadSKUIdentifier valueOf(String r12) {
        return (MaploadSKUIdentifier) Enum.valueOf(MaploadSKUIdentifier.class, r12);
    }

    public static MaploadSKUIdentifier[] values() {
        return (MaploadSKUIdentifier[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.str;
    }
}
