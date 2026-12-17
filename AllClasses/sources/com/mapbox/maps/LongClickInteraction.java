package com.mapbox.maps;

import com.mapbox.bindgen.Value;
import com.mapbox.maps.interactions.FeaturesetFeature;

/* loaded from: classes.dex */
public final class LongClickInteraction<T extends FeaturesetFeature<?>> extends MapInteraction {
    public static final Companion Companion = null;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f r12) {
            this();
        }

        public static /* synthetic */ MapInteraction featureset$default(Companion r7, String r8, String r9, Value r10, Double r11, B5.e r12, int r13, Object r14) {
            if ((r13 & 2) == 0) goto L5;
            String r32 = null;
        L7:
            if ((r13 & 4) == 0) goto L9;
            Value r42 = null;
        L11:
            if ((r13 & 8) == 0) goto L13;
            Double r52 = null;
        L15:
            return r7.featureset(r8, r32, r42, r52, r12);
        L13:
            r52 = r11;
            goto L15
        L9:
            r42 = r10;
            goto L11
        L5:
            r32 = r9;
            goto L7
        }

        public static /* synthetic */ MapInteraction layer$default(Companion r12, String r22, Value r32, Double r42, B5.e r52, int r6, Object r7) {
            if ((r6 & 2) == 0) goto L6;
            r32 = null;
        L6:
            if ((r6 & 4) == 0) goto L9;
            r42 = null;
        L9:
            return r12.layer(r22, r32, r42, r52);
        }

        public final MapInteraction featureset(String r10, B5.e r11) {
            kotlin.jvm.internal.l.g(r10, "id");
            kotlin.jvm.internal.l.g(r11, "onLongClick");
            return featureset$default(this, r10, null, null, null, r11, 14, null);
        }

        public final MapInteraction layer(String r9, B5.e r10) {
            kotlin.jvm.internal.l.g(r9, "id");
            kotlin.jvm.internal.l.g(r10, "onLongClick");
            return layer$default(this, r9, null, null, r10, 6, null);
        }

        public final LongClickInteraction map(B5.c r32) {
            kotlin.jvm.internal.l.g(r32, "onLongClick");
            return new LongClickInteraction(r32, null);
        }

        private Companion() {
        }

        public final MapInteraction featureset(String r10, String r11, B5.e r12) {
            kotlin.jvm.internal.l.g(r10, "id");
            kotlin.jvm.internal.l.g(r12, "onLongClick");
            return featureset$default(this, r10, r11, null, null, r12, 12, null);
        }

        public final MapInteraction layer(String r9, Value r10, B5.e r11) {
            kotlin.jvm.internal.l.g(r9, "id");
            kotlin.jvm.internal.l.g(r11, "onLongClick");
            return layer$default(this, r9, r10, null, r11, 4, null);
        }

        public final MapInteraction featureset(String r10, String r11, Value r12, B5.e r13) {
            kotlin.jvm.internal.l.g(r10, "id");
            kotlin.jvm.internal.l.g(r13, "onLongClick");
            return featureset$default(this, r10, r11, r12, null, r13, 8, null);
        }

        public final MapInteraction layer(String r8, Value r9, Double r10, B5.e r11) {
            kotlin.jvm.internal.l.g(r8, "id");
            kotlin.jvm.internal.l.g(r11, "onLongClick");
            return new LongClickInteraction(new FeaturesetDescriptor(null, null, r8), r9, r10, r11, new LongClickInteraction$Companion$layer$1(r8));
        }

        public final MapInteraction featureset(String r8, String r9, Value r10, Double r11, B5.e r12) {
            kotlin.jvm.internal.l.g(r8, "id");
            kotlin.jvm.internal.l.g(r12, "onLongClick");
            return new LongClickInteraction(new FeaturesetDescriptor(r8, r9, null), r10, r11, r12, new LongClickInteraction$Companion$featureset$1(r8, r9));
        }
    }

    static {
        Companion = new Companion(null);
    }

    public /* synthetic */ LongClickInteraction(B5.c r12, kotlin.jvm.internal.f r22) {
        this(r12);
    }

    public static final MapInteraction featureset(String r12, B5.e r22) {
        return Companion.featureset(r12, r22);
    }

    public static final MapInteraction layer(String r12, B5.e r22) {
        return Companion.layer(r12, r22);
    }

    public static final LongClickInteraction map(B5.c r12) {
        return Companion.map(r12);
    }

    public /* synthetic */ LongClickInteraction(FeaturesetDescriptor r8, Value r9, Double r10, B5.e r11, B5.f r12, int r13, kotlin.jvm.internal.f r14) {
        if ((r13 & 2) == 0) goto L5;
        Value r32 = null;
    L7:
        if ((r13 & 4) == 0) goto L9;
        Double r42 = null;
    L10:
        this(r8, r32, r42, r11, r12);
        return;
    L9:
        r42 = r10;
        goto L10
    L5:
        r32 = r9;
        goto L7
    }

    public static final MapInteraction featureset(String r12, String r22, B5.e r32) {
        return Companion.featureset(r12, r22, r32);
    }

    public static final MapInteraction layer(String r12, Value r22, B5.e r32) {
        return Companion.layer(r12, r22, r32);
    }

    public LongClickInteraction(FeaturesetDescriptor r8, Value r9, Double r10, final B5.e r11, final B5.f r12) {
        kotlin.jvm.internal.l.g(r8, "featureset");
        kotlin.jvm.internal.l.g(r11, "onLongClick");
        kotlin.jvm.internal.l.g(r12, "featuresetFeatureBuilder");
        this.coreInteraction = new Interaction(r8, r9, InteractionType.LONG_CLICK, new AnonymousClass1(r11, r12), r10);
    }

    public static final MapInteraction featureset(String r12, String r22, Value r32, B5.e r42) {
        return Companion.featureset(r12, r22, r32, r42);
    }

    public static final MapInteraction layer(String r12, Value r22, Double r32, B5.e r42) {
        return Companion.layer(r12, r22, r32, r42);
    }

    public static final MapInteraction featureset(String r6, String r7, Value r8, Double r9, B5.e r10) {
        return Companion.featureset(r6, r7, r8, r9, r10);
    }

    private LongClickInteraction(final B5.c r8) {
        this.coreInteraction = new Interaction(null, null, InteractionType.LONG_CLICK, new AnonymousClass2(r8), null);
    }
}
