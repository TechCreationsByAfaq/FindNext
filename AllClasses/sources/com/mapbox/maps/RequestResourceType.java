package com.mapbox.maps;

/* loaded from: classes.dex */
public enum RequestResourceType extends Enum<RequestResourceType> {
    private static final /* synthetic */ RequestResourceType[] $VALUES = null;
    public static final RequestResourceType GLYPHS = null;
    public static final RequestResourceType IMAGE = null;
    public static final RequestResourceType MODEL = null;
    public static final RequestResourceType SOURCE = null;
    public static final RequestResourceType SPRITE_IMAGE = null;
    public static final RequestResourceType SPRITE_JSON = null;
    public static final RequestResourceType STYLE = null;
    public static final RequestResourceType TILE = null;
    public static final RequestResourceType UNKNOWN = null;
    private String str;

    private static /* synthetic */ RequestResourceType[] $values() {
        return new RequestResourceType[]{UNKNOWN, STYLE, SOURCE, TILE, GLYPHS, SPRITE_IMAGE, SPRITE_JSON, IMAGE, MODEL};
    }

    static {
        UNKNOWN = new RequestResourceType("UNKNOWN", 0, "Unknown");
        STYLE = new RequestResourceType("STYLE", 1, "Style");
        SOURCE = new RequestResourceType("SOURCE", 2, "Source");
        TILE = new RequestResourceType("TILE", 3, "Tile");
        GLYPHS = new RequestResourceType("GLYPHS", 4, "Glyphs");
        SPRITE_IMAGE = new RequestResourceType("SPRITE_IMAGE", 5, "SpriteImage");
        SPRITE_JSON = new RequestResourceType("SPRITE_JSON", 6, "SpriteJSON");
        IMAGE = new RequestResourceType("IMAGE", 7, "Image");
        MODEL = new RequestResourceType("MODEL", 8, "Model");
        $VALUES = $values();
    }

    RequestResourceType(String r12, int r22, String r32) {
        this.str = r32;
    }

    private int getValue() {
        return ordinal();
    }

    public static RequestResourceType valueOf(String r12) {
        return (RequestResourceType) Enum.valueOf(RequestResourceType.class, r12);
    }

    public static RequestResourceType[] values() {
        return (RequestResourceType[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.str;
    }
}
