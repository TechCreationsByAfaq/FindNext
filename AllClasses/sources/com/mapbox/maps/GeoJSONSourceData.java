package com.mapbox.maps;

import com.mapbox.geojson.Feature;
import com.mapbox.geojson.Geometry;
import java.util.List;

/* loaded from: classes.dex */
public class GeoJSONSourceData {
    private Type type;
    private Object value;

    public enum Type extends Enum<Type> {
        private static final /* synthetic */ Type[] $VALUES = null;
        public static final Type FEATURE = null;
        public static final Type GEOMETRY = null;
        public static final Type LIST = null;
        public static final Type STRING = null;

        private static /* synthetic */ Type[] $values() {
            return new Type[]{GEOMETRY, FEATURE, LIST, STRING};
        }

        static {
            GEOMETRY = new Type("GEOMETRY", 0);
            FEATURE = new Type("FEATURE", 1);
            LIST = new Type("LIST", 2);
            STRING = new Type("STRING", 3);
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

    public GeoJSONSourceData(Geometry r22) {
        this.type = Type.GEOMETRY;
        this.value = r22;
    }

    public static GeoJSONSourceData valueOf(Geometry r12) {
        return new GeoJSONSourceData(r12);
    }

    public Feature getFeature() {
        if (isFeature() == false) goto L7;
        return (Feature) this.value;
    L7:
        throw new IllegalStateException("The content of the variant does not have type (Feature)");
    }

    public Geometry getGeometry() {
        if (isGeometry() == false) goto L7;
        return (Geometry) this.value;
    L7:
        throw new IllegalStateException("The content of the variant does not have type (Geometry)");
    }

    public List<Feature> getList() {
        if (isList() == false) goto L7;
        return (List) this.value;
    L7:
        throw new IllegalStateException("The content of the variant does not have type (List<Feature>)");
    }

    public String getString() {
        if (isString() == false) goto L7;
        return (String) this.value;
    L7:
        throw new IllegalStateException("The content of the variant does not have type (String)");
    }

    public Type getTypeInfo() {
        return this.type;
    }

    public boolean isFeature() {
        if (this.type != Type.FEATURE) goto L5;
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

    public boolean isList() {
        if (this.type != Type.LIST) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isString() {
        if (this.type != Type.STRING) goto L5;
        return true;
    L5:
        return false;
    }

    public String toString() {
        return String.valueOf(this.value);
    }

    public static GeoJSONSourceData valueOf(Feature r12) {
        return new GeoJSONSourceData(r12);
    }

    public static GeoJSONSourceData valueOf(List<Feature> r12) {
        return new GeoJSONSourceData(r12);
    }

    public GeoJSONSourceData(Feature r22) {
        this.type = Type.FEATURE;
        this.value = r22;
    }

    public static GeoJSONSourceData valueOf(String r12) {
        return new GeoJSONSourceData(r12);
    }

    public GeoJSONSourceData(List<Feature> r22) {
        this.type = Type.LIST;
        this.value = r22;
    }

    public GeoJSONSourceData(String r22) {
        this.type = Type.STRING;
        this.value = r22;
    }
}
