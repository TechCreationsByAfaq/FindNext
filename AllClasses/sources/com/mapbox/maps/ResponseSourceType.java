package com.mapbox.maps;

/* loaded from: classes.dex */
public enum ResponseSourceType extends Enum<ResponseSourceType> {
    private static final /* synthetic */ ResponseSourceType[] $VALUES = null;
    public static final ResponseSourceType CACHE = null;
    public static final ResponseSourceType LOCAL_FILE = null;
    public static final ResponseSourceType NETWORK = null;
    public static final ResponseSourceType TILE_STORE = null;
    private String str;

    private static /* synthetic */ ResponseSourceType[] $values() {
        return new ResponseSourceType[]{NETWORK, CACHE, TILE_STORE, LOCAL_FILE};
    }

    static {
        NETWORK = new ResponseSourceType("NETWORK", 0, "Network");
        CACHE = new ResponseSourceType("CACHE", 1, "Cache");
        TILE_STORE = new ResponseSourceType("TILE_STORE", 2, "TileStore");
        LOCAL_FILE = new ResponseSourceType("LOCAL_FILE", 3, "LocalFile");
        $VALUES = $values();
    }

    ResponseSourceType(String r12, int r22, String r32) {
        this.str = r32;
    }

    private int getValue() {
        return ordinal();
    }

    public static ResponseSourceType valueOf(String r12) {
        return (ResponseSourceType) Enum.valueOf(ResponseSourceType.class, r12);
    }

    public static ResponseSourceType[] values() {
        return (ResponseSourceType[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.str;
    }
}
