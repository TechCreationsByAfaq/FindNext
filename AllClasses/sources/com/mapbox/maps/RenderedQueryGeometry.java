package com.mapbox.maps;

import java.util.List;

/* loaded from: classes.dex */
public class RenderedQueryGeometry {
    private Type type;
    private Object value;

    public enum Type extends Enum<Type> {
        private static final /* synthetic */ Type[] $VALUES = null;
        public static final Type LIST = null;
        public static final Type SCREEN_BOX = null;
        public static final Type SCREEN_COORDINATE = null;

        private static /* synthetic */ Type[] $values() {
            return new Type[]{SCREEN_BOX, SCREEN_COORDINATE, LIST};
        }

        static {
            SCREEN_BOX = new Type("SCREEN_BOX", 0);
            SCREEN_COORDINATE = new Type("SCREEN_COORDINATE", 1);
            LIST = new Type("LIST", 2);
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

    public RenderedQueryGeometry(ScreenBox r22) {
        this.type = Type.SCREEN_BOX;
        this.value = r22;
    }

    public static RenderedQueryGeometry valueOf(ScreenBox r12) {
        return new RenderedQueryGeometry(r12);
    }

    public List<ScreenCoordinate> getList() {
        if (isList() == false) goto L7;
        return (List) this.value;
    L7:
        throw new IllegalStateException("The content of the variant does not have type (List<ScreenCoordinate>)");
    }

    public ScreenBox getScreenBox() {
        if (isScreenBox() == false) goto L7;
        return (ScreenBox) this.value;
    L7:
        throw new IllegalStateException("The content of the variant does not have type (ScreenBox)");
    }

    public ScreenCoordinate getScreenCoordinate() {
        if (isScreenCoordinate() == false) goto L7;
        return (ScreenCoordinate) this.value;
    L7:
        throw new IllegalStateException("The content of the variant does not have type (ScreenCoordinate)");
    }

    public Type getTypeInfo() {
        return this.type;
    }

    public boolean isList() {
        if (this.type != Type.LIST) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isScreenBox() {
        if (this.type != Type.SCREEN_BOX) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isScreenCoordinate() {
        if (this.type != Type.SCREEN_COORDINATE) goto L5;
        return true;
    L5:
        return false;
    }

    public String toString() {
        return String.valueOf(this.value);
    }

    public static RenderedQueryGeometry valueOf(ScreenCoordinate r12) {
        return new RenderedQueryGeometry(r12);
    }

    public static RenderedQueryGeometry valueOf(List<ScreenCoordinate> r12) {
        return new RenderedQueryGeometry(r12);
    }

    public RenderedQueryGeometry(ScreenCoordinate r22) {
        this.type = Type.SCREEN_COORDINATE;
        this.value = r22;
    }

    public RenderedQueryGeometry(List<ScreenCoordinate> r22) {
        this.type = Type.LIST;
        this.value = r22;
    }
}
