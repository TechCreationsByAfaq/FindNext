package com.mapbox.maps;

/* loaded from: classes.dex */
public class ColorTheme {
    private Type type;
    private Object value;

    public enum Type extends Enum<Type> {
        private static final /* synthetic */ Type[] $VALUES = null;
        public static final Type IMAGE = null;
        public static final Type STYLE_PROPERTY_VALUE = null;

        private static /* synthetic */ Type[] $values() {
            return new Type[]{IMAGE, STYLE_PROPERTY_VALUE};
        }

        static {
            IMAGE = new Type("IMAGE", 0);
            STYLE_PROPERTY_VALUE = new Type("STYLE_PROPERTY_VALUE", 1);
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

    public ColorTheme(Image r22) {
        this.type = Type.IMAGE;
        this.value = r22;
    }

    public static ColorTheme valueOf(Image r12) {
        return new ColorTheme(r12);
    }

    public Image getImage() {
        if (isImage() == false) goto L7;
        return (Image) this.value;
    L7:
        throw new IllegalStateException("The content of the variant does not have type (Image)");
    }

    public StylePropertyValue getStylePropertyValue() {
        if (isStylePropertyValue() == false) goto L7;
        return (StylePropertyValue) this.value;
    L7:
        throw new IllegalStateException("The content of the variant does not have type (StylePropertyValue)");
    }

    public Type getTypeInfo() {
        return this.type;
    }

    public boolean isImage() {
        if (this.type != Type.IMAGE) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isStylePropertyValue() {
        if (this.type != Type.STYLE_PROPERTY_VALUE) goto L5;
        return true;
    L5:
        return false;
    }

    public String toString() {
        return String.valueOf(this.value);
    }

    public static ColorTheme valueOf(StylePropertyValue r12) {
        return new ColorTheme(r12);
    }

    public ColorTheme(StylePropertyValue r22) {
        this.type = Type.STYLE_PROPERTY_VALUE;
        this.value = r22;
    }
}
