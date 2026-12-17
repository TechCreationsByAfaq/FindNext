package com.mapbox.maps;

/* loaded from: classes.dex */
public enum StylePropertyValueKind extends Enum<StylePropertyValueKind> {
    private static final /* synthetic */ StylePropertyValueKind[] $VALUES = null;
    public static final StylePropertyValueKind CONSTANT = null;
    public static final StylePropertyValueKind EXPRESSION = null;
    public static final StylePropertyValueKind TRANSITION = null;
    public static final StylePropertyValueKind UNDEFINED = null;

    private static /* synthetic */ StylePropertyValueKind[] $values() {
        return new StylePropertyValueKind[]{UNDEFINED, CONSTANT, EXPRESSION, TRANSITION};
    }

    static {
        UNDEFINED = new StylePropertyValueKind("UNDEFINED", 0);
        CONSTANT = new StylePropertyValueKind("CONSTANT", 1);
        EXPRESSION = new StylePropertyValueKind("EXPRESSION", 2);
        TRANSITION = new StylePropertyValueKind("TRANSITION", 3);
        $VALUES = $values();
    }

    StylePropertyValueKind(String r12, int r22) {
    }

    private int getValue() {
        return ordinal();
    }

    public static StylePropertyValueKind valueOf(String r12) {
        return (StylePropertyValueKind) Enum.valueOf(StylePropertyValueKind.class, r12);
    }

    public static StylePropertyValueKind[] values() {
        return (StylePropertyValueKind[]) $VALUES.clone();
    }
}
