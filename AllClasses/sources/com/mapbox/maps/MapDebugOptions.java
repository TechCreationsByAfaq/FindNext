package com.mapbox.maps;

/* loaded from: classes.dex */
public enum MapDebugOptions extends Enum<MapDebugOptions> {
    private static final /* synthetic */ MapDebugOptions[] $VALUES = null;
    public static final MapDebugOptions COLLISION = null;
    public static final MapDebugOptions DEPTH_BUFFER = null;
    public static final MapDebugOptions LAYERS2_DWIREFRAME = null;
    public static final MapDebugOptions LAYERS3_DWIREFRAME = null;
    public static final MapDebugOptions LIGHT = null;
    public static final MapDebugOptions MODEL_BOUNDS = null;
    public static final MapDebugOptions OVERDRAW = null;
    public static final MapDebugOptions PARSE_STATUS = null;
    public static final MapDebugOptions STENCIL_CLIP = null;
    public static final MapDebugOptions TERRAIN_WIREFRAME = null;
    public static final MapDebugOptions TILE_BORDERS = null;
    public static final MapDebugOptions TIMESTAMPS = null;

    private static /* synthetic */ MapDebugOptions[] $values() {
        return new MapDebugOptions[]{TILE_BORDERS, PARSE_STATUS, TIMESTAMPS, COLLISION, OVERDRAW, STENCIL_CLIP, DEPTH_BUFFER, MODEL_BOUNDS, TERRAIN_WIREFRAME, LAYERS2_DWIREFRAME, LAYERS3_DWIREFRAME, LIGHT};
    }

    static {
        TILE_BORDERS = new MapDebugOptions("TILE_BORDERS", 0);
        PARSE_STATUS = new MapDebugOptions("PARSE_STATUS", 1);
        TIMESTAMPS = new MapDebugOptions("TIMESTAMPS", 2);
        COLLISION = new MapDebugOptions("COLLISION", 3);
        OVERDRAW = new MapDebugOptions("OVERDRAW", 4);
        STENCIL_CLIP = new MapDebugOptions("STENCIL_CLIP", 5);
        DEPTH_BUFFER = new MapDebugOptions("DEPTH_BUFFER", 6);
        MODEL_BOUNDS = new MapDebugOptions("MODEL_BOUNDS", 7);
        TERRAIN_WIREFRAME = new MapDebugOptions("TERRAIN_WIREFRAME", 8);
        LAYERS2_DWIREFRAME = new MapDebugOptions("LAYERS2_DWIREFRAME", 9);
        LAYERS3_DWIREFRAME = new MapDebugOptions("LAYERS3_DWIREFRAME", 10);
        LIGHT = new MapDebugOptions("LIGHT", 11);
        $VALUES = $values();
    }

    MapDebugOptions(String r12, int r22) {
    }

    private int getValue() {
        return ordinal();
    }

    public static MapDebugOptions valueOf(String r12) {
        return (MapDebugOptions) Enum.valueOf(MapDebugOptions.class, r12);
    }

    public static MapDebugOptions[] values() {
        return (MapDebugOptions[]) $VALUES.clone();
    }
}
