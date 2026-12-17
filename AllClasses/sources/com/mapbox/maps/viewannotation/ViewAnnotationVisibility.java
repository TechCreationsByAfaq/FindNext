package com.mapbox.maps.viewannotation;

/* loaded from: classes.dex */
public enum ViewAnnotationVisibility extends Enum<ViewAnnotationVisibility> {
    private static final /* synthetic */ ViewAnnotationVisibility[] $VALUES = null;
    public static final ViewAnnotationVisibility INITIAL = null;
    public static final ViewAnnotationVisibility INVISIBLE = null;
    public static final ViewAnnotationVisibility VISIBLE_AND_NOT_POSITIONED = null;
    public static final ViewAnnotationVisibility VISIBLE_AND_POSITIONED = null;

    private static final /* synthetic */ ViewAnnotationVisibility[] $values() {
        return new ViewAnnotationVisibility[]{INITIAL, VISIBLE_AND_NOT_POSITIONED, VISIBLE_AND_POSITIONED, INVISIBLE};
    }

    static {
        INITIAL = new ViewAnnotationVisibility("INITIAL", 0);
        VISIBLE_AND_NOT_POSITIONED = new ViewAnnotationVisibility("VISIBLE_AND_NOT_POSITIONED", 1);
        VISIBLE_AND_POSITIONED = new ViewAnnotationVisibility("VISIBLE_AND_POSITIONED", 2);
        INVISIBLE = new ViewAnnotationVisibility("INVISIBLE", 3);
        $VALUES = $values();
    }

    ViewAnnotationVisibility(String r12, int r22) {
    }

    public static ViewAnnotationVisibility valueOf(String r12) {
        return (ViewAnnotationVisibility) Enum.valueOf(ViewAnnotationVisibility.class, r12);
    }

    public static ViewAnnotationVisibility[] values() {
        return (ViewAnnotationVisibility[]) $VALUES.clone();
    }
}
