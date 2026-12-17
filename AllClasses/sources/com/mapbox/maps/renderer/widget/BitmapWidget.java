package com.mapbox.maps.renderer.widget;

import B5.c;
import I0.f;
import android.graphics.Bitmap;
import com.mapbox.maps.renderer.widget.WidgetPosition;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import o5.C1514n;
import o5.InterfaceC1501a;

/* loaded from: classes.dex */
public class BitmapWidget extends Widget {
    private final WidgetPosition originalPosition;
    private final BitmapWidgetRenderer renderer;

    /* renamed from: com.mapbox.maps.renderer.widget.BitmapWidget$1, reason: invalid class name */
    public static final class AnonymousClass1 extends m implements c {
        public static final AnonymousClass1 INSTANCE = null;

        static {
            INSTANCE = new AnonymousClass1();
        }

        public AnonymousClass1() {
            super(1);
        }

        @Override // B5.c
        public /* bridge */ /* synthetic */ Object invoke(Object r12) {
            invoke((WidgetPosition.Builder) r12);
            return C1514n.f14137a;
        }

        public final void invoke(WidgetPosition.Builder r22) {
            l.g(r22, "$this$WidgetPosition");
            r22.m72setVerticalAlignment(WidgetPosition.Vertical.TOP);
            r22.m69setHorizontalAlignment(WidgetPosition.Horizontal.LEFT);
            r22.m70setOffsetX(0.0f);
            r22.m71setOffsetY(0.0f);
        }
    }

    /* renamed from: com.mapbox.maps.renderer.widget.BitmapWidget$2, reason: invalid class name */
    public static final class AnonymousClass2 extends m implements c {
        final /* synthetic */ float $marginX;
        final /* synthetic */ float $marginY;
        final /* synthetic */ WidgetPosition $position;

        /* renamed from: com.mapbox.maps.renderer.widget.BitmapWidget$2$WhenMappings */
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;
            public static final /* synthetic */ int[] $EnumSwitchMapping$1 = null;

            static {
                int[] r02 = new int[WidgetPosition.Horizontal.values().length];
                r02[WidgetPosition.Horizontal.LEFT.ordinal()] = 1;     // Catch: NoSuchFieldError -> L14
            L20:
                r02[WidgetPosition.Horizontal.CENTER.ordinal()] = 2;     // Catch: NoSuchFieldError -> L15
            L26:
                r02[WidgetPosition.Horizontal.RIGHT.ordinal()] = 3;     // Catch: NoSuchFieldError -> L16
            L8:
                $EnumSwitchMapping$0 = r02;
                int[] r03 = new int[WidgetPosition.Vertical.values().length];
                r03[WidgetPosition.Vertical.TOP.ordinal()] = 1;     // Catch: NoSuchFieldError -> L17
            L22:
                r03[WidgetPosition.Vertical.CENTER.ordinal()] = 2;     // Catch: NoSuchFieldError -> L18
            L28:
                r03[WidgetPosition.Vertical.BOTTOM.ordinal()] = 3;     // Catch: NoSuchFieldError -> L19
            L12:
                $EnumSwitchMapping$1 = r03;
            }
        }

        public AnonymousClass2(WidgetPosition r12, float r22, float r32) {
            this.$position = r12;
            this.$marginX = r22;
            this.$marginY = r32;
            super(1);
        }

        @Override // B5.c
        public /* bridge */ /* synthetic */ Object invoke(Object r12) {
            invoke((WidgetPosition.Builder) r12);
            return C1514n.f14137a;
        }

        public final void invoke(WidgetPosition.Builder r6) {
            l.g(r6, "$this$WidgetPosition");
            r6.m69setHorizontalAlignment(this.$position.getHorizontalAlignment());
            r6.m72setVerticalAlignment(this.$position.getVerticalAlignment());
            WidgetPosition.Horizontal r02 = this.$position.getHorizontalAlignment();
            int r03 = WhenMappings.$EnumSwitchMapping$0[r02.ordinal()];
            if (r03 == 1) goto L9;
            if (r03 == 2) goto L9;
            if (r03 != 3) goto L8;
            float r04 = -this.$marginX;
        L10:
            r6.m70setOffsetX(r04);
            WidgetPosition.Vertical r05 = this.$position.getVerticalAlignment();
            int r06 = WhenMappings.$EnumSwitchMapping$1[r05.ordinal()];
            if (r06 == 1) goto L17;
            if (r06 == 2) goto L17;
            if (r06 != 3) goto L16;
            float r07 = -this.$marginY;
        L18:
            r6.m71setOffsetY(r07);
            return;
        L16:
            throw new f();
        L17:
            r07 = this.$marginY;
            goto L18
        L8:
            throw new f();
        L9:
            r04 = this.$marginX;
            goto L10
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BitmapWidget(Bitmap r32) {
        l.g(r32, "bitmap");
        this(r32, null, 2, 0 == true ? 1 : 0);
    }

    @Override // com.mapbox.maps.renderer.widget.Widget
    public WidgetPosition getPosition() {
        return getRenderer$maps_sdk_release().getPosition();
    }

    @Override // com.mapbox.maps.renderer.widget.Widget
    public /* bridge */ /* synthetic */ WidgetRenderer getRenderer$maps_sdk_release() {
        return getRenderer$maps_sdk_release();
    }

    @Override // com.mapbox.maps.renderer.widget.Widget
    public float getRotation() {
        return getRenderer$maps_sdk_release().getRotation();
    }

    @Override // com.mapbox.maps.renderer.widget.Widget
    public void setPosition(WidgetPosition r22) {
        l.g(r22, "widgetPosition");
        getRenderer$maps_sdk_release().setPosition(r22);
        triggerRepaint$maps_sdk_release();
    }

    @Override // com.mapbox.maps.renderer.widget.Widget
    public void setRotation(float r22) {
        getRenderer$maps_sdk_release().setRotation(r22);
        triggerRepaint$maps_sdk_release();
    }

    public final void updateBitmap(Bitmap r22) {
        l.g(r22, "bitmap");
        getRenderer$maps_sdk_release().updateBitmap(r22);
        triggerRepaint$maps_sdk_release();
    }

    public /* synthetic */ BitmapWidget(Bitmap r12, WidgetPosition r22, int r32, kotlin.jvm.internal.f r42) {
        if ((r32 & 2) == 0) goto L5;
        r22 = WidgetPositionKt.WidgetPosition(AnonymousClass1.INSTANCE);
    L5:
        this(r12, r22);
    }

    @Override // com.mapbox.maps.renderer.widget.Widget
    public BitmapWidgetRenderer getRenderer$maps_sdk_release() {
        return this.renderer;
    }

    public BitmapWidget(Bitmap r22, WidgetPosition r32) {
        l.g(r22, "bitmap");
        l.g(r32, "originalPosition");
        this.originalPosition = r32;
        this.renderer = new BitmapWidgetRenderer(r22, r32);
    }

    public /* synthetic */ BitmapWidget(Bitmap r22, WidgetPosition r32, float r42, float r52, int r6, kotlin.jvm.internal.f r7) {
        if ((r6 & 2) == 0) goto L6;
        r32 = new WidgetPosition(WidgetPosition.Horizontal.LEFT, WidgetPosition.Vertical.TOP);
    L6:
        if ((r6 & 4) == 0) goto L9;
        r42 = 0.0f;
    L9:
        if ((r6 & 8) == 0) goto L11;
        r52 = 0.0f;
    L11:
        this(r22, r32, r42, r52);
    }

    @InterfaceC1501a
    public BitmapWidget(Bitmap r22, WidgetPosition r32, float r42, float r52) {
        l.g(r22, "bitmap");
        l.g(r32, "position");
        this(r22, WidgetPositionKt.WidgetPosition(new AnonymousClass2(r32, r42, r52)));
    }

    public /* synthetic */ BitmapWidget(Bitmap r22, WidgetPosition r32, float r42, int r52, kotlin.jvm.internal.f r6) {
        if ((r52 & 2) == 0) goto L6;
        WidgetPosition.Vertical r33 = WidgetPosition.Vertical.TOP;
        r32 = new WidgetPosition(WidgetPosition.Horizontal.LEFT, r33);
    L6:
        if ((r52 & 4) == 0) goto L8;
        r42 = 0.0f;
    L8:
        this(r22, r32, r42);
    }

    @InterfaceC1501a
    public BitmapWidget(Bitmap r22, WidgetPosition r32, float r42) {
        l.g(r22, "bitmap");
        l.g(r32, "position");
        this(r22, r32, r42, 0.0f);
    }
}
