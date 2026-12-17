package com.mapbox.maps.renderer.widget;

import java.util.Objects;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;
import o5.InterfaceC1501a;

/* loaded from: classes.dex */
public final class WidgetPosition {
    private final Horizontal horizontal;
    private final Horizontal horizontalAlignment;
    private final float offsetX;
    private final float offsetY;
    private final Vertical vertical;
    private final Vertical verticalAlignment;

    public static final class Builder {
        private Horizontal horizontalAlignment;
        private float offsetX;
        private float offsetY;
        private Vertical verticalAlignment;

        public Builder() {
            this.horizontalAlignment = Horizontal.LEFT;
            this.verticalAlignment = Vertical.TOP;
        }

        public final WidgetPosition build() {
            return new WidgetPosition(this.horizontalAlignment, this.verticalAlignment, this.offsetX, this.offsetY, null);
        }

        public final Horizontal getHorizontalAlignment() {
            return this.horizontalAlignment;
        }

        public final float getOffsetX() {
            return this.offsetX;
        }

        public final float getOffsetY() {
            return this.offsetY;
        }

        public final Vertical getVerticalAlignment() {
            return this.verticalAlignment;
        }

        /* renamed from: setHorizontalAlignment, reason: collision with other method in class */
        public final /* synthetic */ void m69setHorizontalAlignment(Horizontal r22) {
            l.g(r22, "<set-?>");
            this.horizontalAlignment = r22;
        }

        /* renamed from: setOffsetX, reason: collision with other method in class */
        public final /* synthetic */ void m70setOffsetX(float r12) {
            this.offsetX = r12;
        }

        /* renamed from: setOffsetY, reason: collision with other method in class */
        public final /* synthetic */ void m71setOffsetY(float r12) {
            this.offsetY = r12;
        }

        /* renamed from: setVerticalAlignment, reason: collision with other method in class */
        public final /* synthetic */ void m72setVerticalAlignment(Vertical r22) {
            l.g(r22, "<set-?>");
            this.verticalAlignment = r22;
        }

        public final Builder setHorizontalAlignment(Horizontal r22) {
            l.g(r22, "horizontalAlignment");
            this.horizontalAlignment = r22;
            return this;
        }

        public final Builder setOffsetX(float r12) {
            this.offsetX = r12;
            return this;
        }

        public final Builder setOffsetY(float r12) {
            this.offsetY = r12;
            return this;
        }

        public final Builder setVerticalAlignment(Vertical r22) {
            l.g(r22, "verticalAlignment");
            this.verticalAlignment = r22;
            return this;
        }
    }

    public enum Horizontal extends Enum<Horizontal> {
        private static final /* synthetic */ Horizontal[] $VALUES = null;
        public static final Horizontal CENTER = null;
        public static final Horizontal LEFT = null;
        public static final Horizontal RIGHT = null;

        private static final /* synthetic */ Horizontal[] $values() {
            return new Horizontal[]{LEFT, CENTER, RIGHT};
        }

        static {
            LEFT = new Horizontal("LEFT", 0);
            CENTER = new Horizontal("CENTER", 1);
            RIGHT = new Horizontal("RIGHT", 2);
            $VALUES = $values();
        }

        Horizontal(String r12, int r22) {
        }

        public static Horizontal valueOf(String r12) {
            return (Horizontal) Enum.valueOf(Horizontal.class, r12);
        }

        public static Horizontal[] values() {
            return (Horizontal[]) $VALUES.clone();
        }
    }

    public enum Vertical extends Enum<Vertical> {
        private static final /* synthetic */ Vertical[] $VALUES = null;
        public static final Vertical BOTTOM = null;
        public static final Vertical CENTER = null;
        public static final Vertical TOP = null;

        private static final /* synthetic */ Vertical[] $values() {
            return new Vertical[]{TOP, CENTER, BOTTOM};
        }

        static {
            TOP = new Vertical("TOP", 0);
            CENTER = new Vertical("CENTER", 1);
            BOTTOM = new Vertical("BOTTOM", 2);
            $VALUES = $values();
        }

        Vertical(String r12, int r22) {
        }

        public static Vertical valueOf(String r12) {
            return (Vertical) Enum.valueOf(Vertical.class, r12);
        }

        public static Vertical[] values() {
            return (Vertical[]) $VALUES.clone();
        }
    }

    public /* synthetic */ WidgetPosition(Horizontal r12, Vertical r22, float r32, float r42, f r52) {
        this(r12, r22, r32, r42);
    }

    @InterfaceC1501a
    public static /* synthetic */ void getHorizontal$annotations() {
    }

    @InterfaceC1501a
    public static /* synthetic */ void getVertical$annotations() {
    }

    public boolean equals(Object r32) {
        if ((r32 instanceof WidgetPosition) == false) goto L13;
        WidgetPosition r33 = (WidgetPosition) r32;
        if (this.horizontalAlignment != r33.horizontalAlignment) goto L13;
        if (this.verticalAlignment != r33.verticalAlignment) goto L13;
        if (Float.compare(this.offsetX, r33.offsetX) != 0) goto L13;
        if (Float.compare(this.offsetY, r33.offsetY) != 0) goto L13;
        return true;
    L13:
        return false;
    }

    public final Horizontal getHorizontal() {
        return this.horizontal;
    }

    public final Horizontal getHorizontalAlignment() {
        return this.horizontalAlignment;
    }

    public final float getOffsetX() {
        return this.offsetX;
    }

    public final float getOffsetY() {
        return this.offsetY;
    }

    public final Vertical getVertical() {
        return this.vertical;
    }

    public final Vertical getVerticalAlignment() {
        return this.verticalAlignment;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.horizontalAlignment, this.verticalAlignment, Float.valueOf(this.offsetX), Float.valueOf(this.offsetY)});
    }

    public final Builder toBuilder() {
        return new Builder().setHorizontalAlignment(this.horizontalAlignment).setVerticalAlignment(this.verticalAlignment).setOffsetX(this.offsetX).setOffsetY(this.offsetY);
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("WidgetPosition(horizontalAlignment=");
        r02.append(this.horizontalAlignment);
        r02.append(",verticalAlignment=");
        r02.append(this.verticalAlignment);
        r02.append(",offsetX=");
        r02.append(this.offsetX);
        r02.append(",offsetY=");
        return f5.f.t(r02, this.offsetY, ')');
    }

    private WidgetPosition(Horizontal r12, Vertical r22, float r32, float r42) {
        this.horizontalAlignment = r12;
        this.verticalAlignment = r22;
        this.offsetX = r32;
        this.offsetY = r42;
        this.horizontal = r12;
        this.vertical = r22;
    }

    @InterfaceC1501a
    public WidgetPosition(Horizontal r22, Vertical r32) {
        l.g(r22, "horizontal");
        l.g(r32, "vertical");
        this(r22, r32, 0.0f, 0.0f);
    }
}
