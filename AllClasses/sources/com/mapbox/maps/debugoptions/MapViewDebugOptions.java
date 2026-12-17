package com.mapbox.maps.debugoptions;

import A.AbstractC0028w;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class MapViewDebugOptions {
    public static final MapViewDebugOptions CAMERA = null;
    public static final MapViewDebugOptions COLLISION = null;
    public static final Companion Companion = null;
    public static final MapViewDebugOptions DEPTH_BUFFER = null;
    public static final MapViewDebugOptions LAYERS2_DWIREFRAME = null;
    public static final MapViewDebugOptions LAYERS3_DWIREFRAME = null;
    public static final MapViewDebugOptions LIGHT = null;
    public static final MapViewDebugOptions MODEL_BOUNDS = null;
    public static final MapViewDebugOptions OVERDRAW = null;
    public static final MapViewDebugOptions PADDING = null;
    public static final MapViewDebugOptions PARSE_STATUS = null;
    public static final MapViewDebugOptions STENCIL_CLIP = null;
    public static final MapViewDebugOptions TERRAIN_WIREFRAME = null;
    public static final MapViewDebugOptions TILE_BORDERS = null;
    public static final MapViewDebugOptions TIMESTAMPS = null;
    private final String name;

    public static final class Companion {
        public /* synthetic */ Companion(f r12) {
            this();
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion(null);
        TILE_BORDERS = new MapViewDebugOptions("TILE_BORDERS");
        PARSE_STATUS = new MapViewDebugOptions("PARSE_STATUS");
        TIMESTAMPS = new MapViewDebugOptions("TIMESTAMPS");
        COLLISION = new MapViewDebugOptions("COLLISION");
        OVERDRAW = new MapViewDebugOptions("OVERDRAW");
        STENCIL_CLIP = new MapViewDebugOptions("STENCIL_CLIP");
        DEPTH_BUFFER = new MapViewDebugOptions("DEPTH_BUFFER");
        MODEL_BOUNDS = new MapViewDebugOptions("MODEL_BOUNDS");
        TERRAIN_WIREFRAME = new MapViewDebugOptions("TERRAIN_WIREFRAME");
        LAYERS2_DWIREFRAME = new MapViewDebugOptions("LAYERS2_DWIREFRAME");
        LAYERS3_DWIREFRAME = new MapViewDebugOptions("LAYERS3_DWIREFRAME");
        LIGHT = new MapViewDebugOptions("LIGHT");
        CAMERA = new MapViewDebugOptions("CAMERA");
        PADDING = new MapViewDebugOptions("PADDING");
    }

    public MapViewDebugOptions(String r22) {
        l.g(r22, "name");
        this.name = r22;
    }

    public static /* synthetic */ MapViewDebugOptions copy$default(MapViewDebugOptions r02, String r12, int r22, Object r32) {
        if ((r22 & 1) == 0) goto L6;
        r12 = r02.name;
    L6:
        return r02.copy(r12);
    }

    public final String component1$maps_sdk_release() {
        return this.name;
    }

    public final MapViewDebugOptions copy(String r22) {
        l.g(r22, "name");
        return new MapViewDebugOptions(r22);
    }

    public boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if ((r42 instanceof MapViewDebugOptions) == true) goto L9;
        return false;
    L9:
        if (l.c(this.name, ((MapViewDebugOptions) r42).name) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final String getName$maps_sdk_release() {
        return this.name;
    }

    public int hashCode() {
        return this.name.hashCode();
    }

    public String toString() {
        return AbstractC0028w.q(new StringBuilder("MapViewDebugOptions(name="), this.name, ')');
    }
}
