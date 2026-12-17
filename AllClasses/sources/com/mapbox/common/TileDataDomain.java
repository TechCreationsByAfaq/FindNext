package com.mapbox.common;

/* loaded from: classes.dex */
public enum TileDataDomain extends Enum<TileDataDomain> {
    private static final /* synthetic */ TileDataDomain[] $VALUES = null;
    public static final TileDataDomain ADAS = null;
    public static final TileDataDomain MAPS = null;
    public static final TileDataDomain NAVIGATION = null;
    public static final TileDataDomain NAVIGATION_HD = null;
    public static final TileDataDomain SEARCH = null;
    private String str;

    private static /* synthetic */ TileDataDomain[] $values() {
        return new TileDataDomain[]{MAPS, NAVIGATION, SEARCH, ADAS, NAVIGATION_HD};
    }

    static {
        MAPS = new TileDataDomain("MAPS", 0, "Maps");
        NAVIGATION = new TileDataDomain("NAVIGATION", 1, "Navigation");
        SEARCH = new TileDataDomain("SEARCH", 2, "Search");
        ADAS = new TileDataDomain("ADAS", 3, "Adas");
        NAVIGATION_HD = new TileDataDomain("NAVIGATION_HD", 4, "NavigationHD");
        $VALUES = $values();
    }

    TileDataDomain(String r12, int r22, String r32) {
        this.str = r32;
    }

    private int getValue() {
        return ordinal();
    }

    public static TileDataDomain valueOf(String r12) {
        return (TileDataDomain) Enum.valueOf(TileDataDomain.class, r12);
    }

    public static TileDataDomain[] values() {
        return (TileDataDomain[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.str;
    }
}
