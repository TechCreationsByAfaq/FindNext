package com.mapbox.maps.viewannotation;

import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class ViewAnnotationUpdateMode {
    public static final Companion Companion = null;
    public static final ViewAnnotationUpdateMode MAP_FIXED_DELAY = null;
    public static final ViewAnnotationUpdateMode MAP_SYNCHRONIZED = null;
    private final String mode;

    public static final class Companion {
        public /* synthetic */ Companion(f r12) {
            this();
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion(null);
        MAP_FIXED_DELAY = new ViewAnnotationUpdateMode("MAP_FIXED_DELAY");
        MAP_SYNCHRONIZED = new ViewAnnotationUpdateMode("MAP_SYNCHRONIZED");
    }

    private ViewAnnotationUpdateMode(String r12) {
        this.mode = r12;
    }

    public boolean equals(Object r22) {
        if ((r22 instanceof ViewAnnotationUpdateMode) == true) goto L5;
    L7:
        return false;
    L5:
        if (l.c(this.mode, ((ViewAnnotationUpdateMode) r22).mode) == false) goto L7;
        return true;
    }

    public int hashCode() {
        return this.mode.hashCode();
    }

    public String toString() {
        return this.mode;
    }
}
