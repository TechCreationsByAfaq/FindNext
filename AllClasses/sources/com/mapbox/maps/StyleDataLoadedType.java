package com.mapbox.maps;

/* loaded from: classes.dex */
public enum StyleDataLoadedType extends Enum<StyleDataLoadedType> {
    private static final /* synthetic */ StyleDataLoadedType[] $VALUES = null;
    public static final StyleDataLoadedType SOURCES = null;
    public static final StyleDataLoadedType SPRITE = null;
    public static final StyleDataLoadedType STYLE = null;
    private String str;

    private static /* synthetic */ StyleDataLoadedType[] $values() {
        return new StyleDataLoadedType[]{STYLE, SPRITE, SOURCES};
    }

    static {
        STYLE = new StyleDataLoadedType("STYLE", 0, "Style");
        SPRITE = new StyleDataLoadedType("SPRITE", 1, "Sprite");
        SOURCES = new StyleDataLoadedType("SOURCES", 2, "Sources");
        $VALUES = $values();
    }

    StyleDataLoadedType(String r12, int r22, String r32) {
        this.str = r32;
    }

    private int getValue() {
        return ordinal();
    }

    public static StyleDataLoadedType valueOf(String r12) {
        return (StyleDataLoadedType) Enum.valueOf(StyleDataLoadedType.class, r12);
    }

    public static StyleDataLoadedType[] values() {
        return (StyleDataLoadedType[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.str;
    }
}
