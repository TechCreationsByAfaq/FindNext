package com.mapbox.maps;

/* loaded from: classes.dex */
public class CustomRasterSourceClient {
    private Type type;
    private Object value;

    public enum Type extends Enum<Type> {
        private static final /* synthetic */ Type[] $VALUES = null;
        public static final Type CUSTOM_RASTER_SOURCE_TILE_RENDERER = null;
        public static final Type CUSTOM_RASTER_SOURCE_TILE_STATUS_CHANGED_CALLBACK = null;

        private static /* synthetic */ Type[] $values() {
            return new Type[]{CUSTOM_RASTER_SOURCE_TILE_STATUS_CHANGED_CALLBACK, CUSTOM_RASTER_SOURCE_TILE_RENDERER};
        }

        static {
            CUSTOM_RASTER_SOURCE_TILE_STATUS_CHANGED_CALLBACK = new Type("CUSTOM_RASTER_SOURCE_TILE_STATUS_CHANGED_CALLBACK", 0);
            CUSTOM_RASTER_SOURCE_TILE_RENDERER = new Type("CUSTOM_RASTER_SOURCE_TILE_RENDERER", 1);
            $VALUES = $values();
        }

        Type(String r12, int r22) {
        }

        public static Type valueOf(String r12) {
            return (Type) Enum.valueOf(Type.class, r12);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }
    }

    public CustomRasterSourceClient(CustomRasterSourceTileStatusChangedCallback r22) {
        this.type = Type.CUSTOM_RASTER_SOURCE_TILE_STATUS_CHANGED_CALLBACK;
        this.value = r22;
    }

    public static CustomRasterSourceClient valueOf(CustomRasterSourceTileStatusChangedCallback r12) {
        return new CustomRasterSourceClient(r12);
    }

    public CustomRasterSourceTileRenderer getCustomRasterSourceTileRenderer() {
        if (isCustomRasterSourceTileRenderer() == false) goto L7;
        return (CustomRasterSourceTileRenderer) this.value;
    L7:
        throw new IllegalStateException("The content of the variant does not have type (CustomRasterSourceTileRenderer)");
    }

    public CustomRasterSourceTileStatusChangedCallback getCustomRasterSourceTileStatusChangedCallback() {
        if (isCustomRasterSourceTileStatusChangedCallback() == false) goto L7;
        return (CustomRasterSourceTileStatusChangedCallback) this.value;
    L7:
        throw new IllegalStateException("The content of the variant does not have type (CustomRasterSourceTileStatusChangedCallback)");
    }

    public Type getTypeInfo() {
        return this.type;
    }

    public boolean isCustomRasterSourceTileRenderer() {
        if (this.type != Type.CUSTOM_RASTER_SOURCE_TILE_RENDERER) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isCustomRasterSourceTileStatusChangedCallback() {
        if (this.type != Type.CUSTOM_RASTER_SOURCE_TILE_STATUS_CHANGED_CALLBACK) goto L5;
        return true;
    L5:
        return false;
    }

    public String toString() {
        return String.valueOf(this.value);
    }

    public static CustomRasterSourceClient valueOf(CustomRasterSourceTileRenderer r12) {
        return new CustomRasterSourceClient(r12);
    }

    public CustomRasterSourceClient(CustomRasterSourceTileRenderer r22) {
        this.type = Type.CUSTOM_RASTER_SOURCE_TILE_RENDERER;
        this.value = r22;
    }
}
