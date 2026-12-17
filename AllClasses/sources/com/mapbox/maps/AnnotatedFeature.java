package com.mapbox.maps;

import com.mapbox.geojson.Geometry;

/* loaded from: classes.dex */
public class AnnotatedFeature {
    private Type type;
    private Object value;

    public enum Type extends Enum<Type> {
        private static final /* synthetic */ Type[] $VALUES = null;
        public static final Type ANNOTATED_LAYER_FEATURE = null;
        public static final Type GEOMETRY = null;

        private static /* synthetic */ Type[] $values() {
            return new Type[]{GEOMETRY, ANNOTATED_LAYER_FEATURE};
        }

        static {
            GEOMETRY = new Type("GEOMETRY", 0);
            ANNOTATED_LAYER_FEATURE = new Type("ANNOTATED_LAYER_FEATURE", 1);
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

    public AnnotatedFeature(Geometry r22) {
        this.type = Type.GEOMETRY;
        this.value = r22;
    }

    public static AnnotatedFeature valueOf(Geometry r12) {
        return new AnnotatedFeature(r12);
    }

    public AnnotatedLayerFeature getAnnotatedLayerFeature() {
        if (isAnnotatedLayerFeature() == false) goto L7;
        return (AnnotatedLayerFeature) this.value;
    L7:
        throw new IllegalStateException("The content of the variant does not have type (AnnotatedLayerFeature)");
    }

    public Geometry getGeometry() {
        if (isGeometry() == false) goto L7;
        return (Geometry) this.value;
    L7:
        throw new IllegalStateException("The content of the variant does not have type (Geometry)");
    }

    public Type getTypeInfo() {
        return this.type;
    }

    public boolean isAnnotatedLayerFeature() {
        if (this.type != Type.ANNOTATED_LAYER_FEATURE) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isGeometry() {
        if (this.type != Type.GEOMETRY) goto L5;
        return true;
    L5:
        return false;
    }

    public String toString() {
        return String.valueOf(this.value);
    }

    public static AnnotatedFeature valueOf(AnnotatedLayerFeature r12) {
        return new AnnotatedFeature(r12);
    }

    public AnnotatedFeature(AnnotatedLayerFeature r22) {
        this.type = Type.ANNOTATED_LAYER_FEATURE;
        this.value = r22;
    }
}
