package com.mapbox.maps;

import com.mapbox.bindgen.Value;
import com.mapbox.maps.interactions.FeaturesetFeature;

/* loaded from: classes.dex */
public final class DragInteraction<T extends FeaturesetFeature<?>> extends MapInteraction {
    public static final Companion Companion = null;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f r12) {
            this();
        }

        public static /* synthetic */ MapInteraction featureset$default(Companion r10, String r11, String r12, Value r13, Double r14, B5.e r15, B5.c r16, B5.c r17, int r18, Object r19) {
            if ((r18 & 2) == 0) goto L5;
            String r42 = null;
        L7:
            if ((r18 & 4) == 0) goto L9;
            Value r52 = null;
        L11:
            if ((r18 & 8) == 0) goto L13;
            Double r6 = null;
        L15:
            return r10.featureset(r11, r42, r52, r6, r15, r16, r17);
        L13:
            r6 = r14;
            goto L15
        L9:
            r52 = r13;
            goto L11
        L5:
            r42 = r12;
            goto L7
        }

        public static /* synthetic */ MapInteraction layer$default(Companion r6, String r7, Value r8, B5.e r9, B5.c r10, B5.c r11, int r12, Object r13) {
            if ((r12 & 2) == 0) goto L6;
            r8 = null;
        L6:
            return r6.layer(r7, r8, r9, r10, r11);
        }

        public final MapInteraction featureset(String r12, B5.e r13, B5.c r14, B5.c r15) {
            kotlin.jvm.internal.l.g(r12, "id");
            kotlin.jvm.internal.l.g(r13, "onDragBegin");
            kotlin.jvm.internal.l.g(r14, "onDrag");
            kotlin.jvm.internal.l.g(r15, "onDragEnd");
            return featureset$default(this, r12, null, null, null, r13, r14, r15, 14, null);
        }

        public final /* synthetic */ DragInteraction invoke(B5.c r32, B5.c r42, B5.c r52) {
            kotlin.jvm.internal.l.g(r32, "onDragBegin");
            kotlin.jvm.internal.l.g(r42, "onDrag");
            kotlin.jvm.internal.l.g(r52, "onDragEnd");
            return new DragInteraction(r32, r42, r52, null);
        }

        public final MapInteraction layer(String r10, B5.e r11, B5.c r12, B5.c r13) {
            kotlin.jvm.internal.l.g(r10, "id");
            kotlin.jvm.internal.l.g(r11, "onDragBegin");
            kotlin.jvm.internal.l.g(r12, "onDrag");
            kotlin.jvm.internal.l.g(r13, "onDragEnd");
            return layer$default(this, r10, null, r11, r12, r13, 2, null);
        }

        private Companion() {
        }

        public final MapInteraction featureset(String r12, String r13, B5.e r14, B5.c r15, B5.c r16) {
            kotlin.jvm.internal.l.g(r12, "id");
            kotlin.jvm.internal.l.g(r14, "onDragBegin");
            kotlin.jvm.internal.l.g(r15, "onDrag");
            kotlin.jvm.internal.l.g(r16, "onDragEnd");
            return featureset$default(this, r12, r13, null, null, r14, r15, r16, 12, null);
        }

        public final MapInteraction layer(String r11, Value r12, B5.e r13, B5.c r14, B5.c r15) {
            kotlin.jvm.internal.l.g(r11, "id");
            kotlin.jvm.internal.l.g(r13, "onDragBegin");
            kotlin.jvm.internal.l.g(r14, "onDrag");
            kotlin.jvm.internal.l.g(r15, "onDragEnd");
            Double r42 = null;
            return new DragInteraction(new FeaturesetDescriptor(null, null, r11), r12, r42, r13, r14, r15, new DragInteraction$Companion$layer$1(r11), null);
        }

        public final MapInteraction featureset(String r12, String r13, Value r14, B5.e r15, B5.c r16, B5.c r17) {
            kotlin.jvm.internal.l.g(r12, "id");
            kotlin.jvm.internal.l.g(r15, "onDragBegin");
            kotlin.jvm.internal.l.g(r16, "onDrag");
            kotlin.jvm.internal.l.g(r17, "onDragEnd");
            return featureset$default(this, r12, r13, r14, null, r15, r16, r17, 8, null);
        }

        public final MapInteraction featureset(String r13, String r14, Value r15, Double r16, B5.e r17, B5.c r18, B5.c r19) {
            kotlin.jvm.internal.l.g(r13, "id");
            kotlin.jvm.internal.l.g(r17, "onDragBegin");
            kotlin.jvm.internal.l.g(r18, "onDrag");
            kotlin.jvm.internal.l.g(r19, "onDragEnd");
            return new DragInteraction(new FeaturesetDescriptor(r13, r14, null), r15, r16, r17, r18, r19, new DragInteraction$Companion$featureset$1(r13, r14), null);
        }
    }

    static {
        Companion = new Companion(null);
    }

    public /* synthetic */ DragInteraction(B5.c r12, B5.c r22, B5.c r32, kotlin.jvm.internal.f r42) {
        this(r12, r22, r32);
    }

    public static final MapInteraction featureset(String r12, B5.e r22, B5.c r32, B5.c r42) {
        return Companion.featureset(r12, r22, r32, r42);
    }

    public static final MapInteraction layer(String r12, B5.e r22, B5.c r32, B5.c r42) {
        return Companion.layer(r12, r22, r32, r42);
    }

    public /* synthetic */ DragInteraction(FeaturesetDescriptor r12, Value r22, Double r32, B5.e r42, B5.c r52, B5.c r6, B5.f r7, kotlin.jvm.internal.f r8) {
        this(r12, r22, r32, r42, r52, r6, r7);
    }

    public static final MapInteraction featureset(String r6, String r7, B5.e r8, B5.c r9, B5.c r10) {
        return Companion.featureset(r6, r7, r8, r9, r10);
    }

    public static final MapInteraction layer(String r6, Value r7, B5.e r8, B5.c r9, B5.c r10) {
        return Companion.layer(r6, r7, r8, r9, r10);
    }

    public /* synthetic */ DragInteraction(FeaturesetDescriptor r11, Value r12, Double r13, B5.e r14, B5.c r15, B5.c r16, B5.f r17, int r18, kotlin.jvm.internal.f r19) {
        if ((r18 & 2) == 0) goto L5;
        Value r42 = null;
    L7:
        if ((r18 & 4) == 0) goto L9;
        Double r52 = null;
    L10:
        this(r11, r42, r52, r14, r15, r16, r17);
        return;
    L9:
        r52 = r13;
        goto L10
    L5:
        r42 = r12;
        goto L7
    }

    public static final MapInteraction featureset(String r7, String r8, Value r9, B5.e r10, B5.c r11, B5.c r12) {
        return Companion.featureset(r7, r8, r9, r10, r11, r12);
    }

    private DragInteraction(FeaturesetDescriptor r8, Value r9, Double r10, final B5.e r11, final B5.c r12, final B5.c r13, final B5.f r14) {
        this.coreInteraction = new Interaction(r8, r9, InteractionType.DRAG, new AnonymousClass1(r11, r14, r12, r13), r10);
    }

    public static final MapInteraction featureset(String r8, String r9, Value r10, Double r11, B5.e r12, B5.c r13, B5.c r14) {
        return Companion.featureset(r8, r9, r10, r11, r12, r13, r14);
    }

    private DragInteraction(final B5.c r8, final B5.c r9, final B5.c r10) {
        this.coreInteraction = new Interaction(null, null, InteractionType.DRAG, new AnonymousClass2(r8, r9, r10), null);
    }
}
