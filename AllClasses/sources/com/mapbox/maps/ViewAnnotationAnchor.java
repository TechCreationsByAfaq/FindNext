package com.mapbox.maps;

/* loaded from: classes.dex */
public enum ViewAnnotationAnchor extends Enum<ViewAnnotationAnchor> {
    private static final /* synthetic */ ViewAnnotationAnchor[] $VALUES = null;
    public static final ViewAnnotationAnchor BOTTOM = null;
    public static final ViewAnnotationAnchor BOTTOM_LEFT = null;
    public static final ViewAnnotationAnchor BOTTOM_RIGHT = null;
    public static final ViewAnnotationAnchor CENTER = null;
    public static final ViewAnnotationAnchor LEFT = null;
    public static final ViewAnnotationAnchor RIGHT = null;
    public static final ViewAnnotationAnchor TOP = null;
    public static final ViewAnnotationAnchor TOP_LEFT = null;
    public static final ViewAnnotationAnchor TOP_RIGHT = null;

    private static /* synthetic */ ViewAnnotationAnchor[] $values() {
        return new ViewAnnotationAnchor[]{CENTER, TOP, LEFT, BOTTOM, RIGHT, TOP_LEFT, BOTTOM_RIGHT, TOP_RIGHT, BOTTOM_LEFT};
    }

    static {
        CENTER = new ViewAnnotationAnchor("CENTER", 0);
        TOP = new ViewAnnotationAnchor("TOP", 1);
        LEFT = new ViewAnnotationAnchor("LEFT", 2);
        BOTTOM = new ViewAnnotationAnchor("BOTTOM", 3);
        RIGHT = new ViewAnnotationAnchor("RIGHT", 4);
        TOP_LEFT = new ViewAnnotationAnchor("TOP_LEFT", 5);
        BOTTOM_RIGHT = new ViewAnnotationAnchor("BOTTOM_RIGHT", 6);
        TOP_RIGHT = new ViewAnnotationAnchor("TOP_RIGHT", 7);
        BOTTOM_LEFT = new ViewAnnotationAnchor("BOTTOM_LEFT", 8);
        $VALUES = $values();
    }

    ViewAnnotationAnchor(String r12, int r22) {
    }

    private int getValue() {
        return ordinal();
    }

    public static ViewAnnotationAnchor valueOf(String r12) {
        return (ViewAnnotationAnchor) Enum.valueOf(ViewAnnotationAnchor.class, r12);
    }

    public static ViewAnnotationAnchor[] values() {
        return (ViewAnnotationAnchor[]) $VALUES.clone();
    }
}
