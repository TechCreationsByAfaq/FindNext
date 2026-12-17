package com.mapbox.maps;

/* loaded from: classes.dex */
public enum MapLoadingErrorType extends Enum<MapLoadingErrorType> {
    private static final /* synthetic */ MapLoadingErrorType[] $VALUES = null;
    public static final MapLoadingErrorType GLYPHS = null;
    public static final MapLoadingErrorType SOURCE = null;
    public static final MapLoadingErrorType SPRITE = null;
    public static final MapLoadingErrorType STYLE = null;
    public static final MapLoadingErrorType TILE = null;
    private String str;

    private static /* synthetic */ MapLoadingErrorType[] $values() {
        return new MapLoadingErrorType[]{STYLE, SPRITE, SOURCE, GLYPHS, TILE};
    }

    static {
        STYLE = new MapLoadingErrorType("STYLE", 0, "Style");
        SPRITE = new MapLoadingErrorType("SPRITE", 1, "Sprite");
        SOURCE = new MapLoadingErrorType("SOURCE", 2, "Source");
        GLYPHS = new MapLoadingErrorType("GLYPHS", 3, "Glyphs");
        TILE = new MapLoadingErrorType("TILE", 4, "Tile");
        $VALUES = $values();
    }

    MapLoadingErrorType(String r12, int r22, String r32) {
        this.str = r32;
    }

    private int getValue() {
        return ordinal();
    }

    public static MapLoadingErrorType valueOf(String r12) {
        return (MapLoadingErrorType) Enum.valueOf(MapLoadingErrorType.class, r12);
    }

    public static MapLoadingErrorType[] values() {
        return (MapLoadingErrorType[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.str;
    }
}
