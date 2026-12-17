package com.mapbox.common;

/* loaded from: classes.dex */
public enum TileStoreAmbientCacheType extends Enum<TileStoreAmbientCacheType> {
    private static final /* synthetic */ TileStoreAmbientCacheType[] $VALUES = null;
    public static final TileStoreAmbientCacheType RESOURCES = null;
    public static final TileStoreAmbientCacheType TILES = null;
    private String str;

    private static /* synthetic */ TileStoreAmbientCacheType[] $values() {
        return new TileStoreAmbientCacheType[]{TILES, RESOURCES};
    }

    static {
        TILES = new TileStoreAmbientCacheType("TILES", 0, "Tiles");
        RESOURCES = new TileStoreAmbientCacheType("RESOURCES", 1, "Resources");
        $VALUES = $values();
    }

    TileStoreAmbientCacheType(String r12, int r22, String r32) {
        this.str = r32;
    }

    private int getValue() {
        return ordinal();
    }

    public static TileStoreAmbientCacheType valueOf(String r12) {
        return (TileStoreAmbientCacheType) Enum.valueOf(TileStoreAmbientCacheType.class, r12);
    }

    public static TileStoreAmbientCacheType[] values() {
        return (TileStoreAmbientCacheType[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.str;
    }
}
