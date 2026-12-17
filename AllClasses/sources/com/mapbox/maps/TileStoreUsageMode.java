package com.mapbox.maps;

/* loaded from: classes.dex */
public enum TileStoreUsageMode extends Enum<TileStoreUsageMode> {
    private static final /* synthetic */ TileStoreUsageMode[] $VALUES = null;
    public static final TileStoreUsageMode DISABLED = null;
    public static final TileStoreUsageMode READ_AND_UPDATE = null;
    public static final TileStoreUsageMode READ_ONLY = null;
    private String str;

    private static /* synthetic */ TileStoreUsageMode[] $values() {
        return new TileStoreUsageMode[]{DISABLED, READ_ONLY, READ_AND_UPDATE};
    }

    static {
        DISABLED = new TileStoreUsageMode("DISABLED", 0, "Disabled");
        READ_ONLY = new TileStoreUsageMode("READ_ONLY", 1, "ReadOnly");
        READ_AND_UPDATE = new TileStoreUsageMode("READ_AND_UPDATE", 2, "ReadAndUpdate");
        $VALUES = $values();
    }

    TileStoreUsageMode(String r12, int r22, String r32) {
        this.str = r32;
    }

    private int getValue() {
        return ordinal();
    }

    public static TileStoreUsageMode valueOf(String r12) {
        return (TileStoreUsageMode) Enum.valueOf(TileStoreUsageMode.class, r12);
    }

    public static TileStoreUsageMode[] values() {
        return (TileStoreUsageMode[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.str;
    }
}
