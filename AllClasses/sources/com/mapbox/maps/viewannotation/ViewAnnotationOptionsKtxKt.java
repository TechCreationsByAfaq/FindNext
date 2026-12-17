package com.mapbox.maps.viewannotation;

import com.mapbox.geojson.Geometry;
import com.mapbox.maps.AnnotatedFeature;
import com.mapbox.maps.AnnotatedLayerFeature;
import com.mapbox.maps.ViewAnnotationAnchorConfig;
import com.mapbox.maps.ViewAnnotationOptions;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import o5.C1514n;
import p5.AbstractC1546l;

/* loaded from: classes.dex */
public final class ViewAnnotationOptionsKtxKt {

    /* renamed from: com.mapbox.maps.viewannotation.ViewAnnotationOptionsKtxKt$annotatedLayerFeature$1, reason: invalid class name */
    public static final class AnonymousClass1 extends m implements B5.c {
        public static final AnonymousClass1 INSTANCE = null;

        static {
            INSTANCE = new AnonymousClass1();
        }

        public AnonymousClass1() {
            super(1);
        }

        public final void invoke(AnnotatedLayerFeature.Builder r22) {
            l.g(r22, "$this$null");
        }

        @Override // B5.c
        public /* bridge */ /* synthetic */ Object invoke(Object r12) {
            invoke((AnnotatedLayerFeature.Builder) r12);
            return C1514n.f14137a;
        }
    }

    public static final ViewAnnotationOptions.Builder annotatedLayerFeature(ViewAnnotationOptions.Builder r12, String r22, B5.c r32) {
        l.g(r12, "<this>");
        l.g(r22, "layerId");
        l.g(r32, "block");
        AnnotatedLayerFeature.Builder r23 = new AnnotatedLayerFeature.Builder().layerId(r22);
        r32.invoke(r23);
        ViewAnnotationOptions.Builder r13 = r12.annotatedFeature(AnnotatedFeature.valueOf(r23.build()));
        l.f(r13, "annotatedFeature(\n    An…(block).build()\n    )\n  )");
        return r13;
    }

    public static /* synthetic */ ViewAnnotationOptions.Builder annotatedLayerFeature$default(ViewAnnotationOptions.Builder r02, String r12, B5.c r22, int r32, Object r42) {
        if ((r32 & 2) == 0) goto L5;
        r22 = AnonymousClass1.INSTANCE;
    L5:
        l.g(r02, "<this>");
        l.g(r12, "layerId");
        l.g(r22, "block");
        AnnotatedLayerFeature.Builder r13 = new AnnotatedLayerFeature.Builder().layerId(r12);
        r22.invoke(r13);
        ViewAnnotationOptions.Builder r03 = r02.annotatedFeature(AnnotatedFeature.valueOf(r13.build()));
        l.f(r03, "annotatedFeature(\n    An…(block).build()\n    )\n  )");
        return r03;
    }

    public static final ViewAnnotationOptions.Builder annotationAnchor(ViewAnnotationOptions.Builder r12, B5.c r22) {
        l.g(r12, "<this>");
        l.g(r22, "block");
        ViewAnnotationAnchorConfig.Builder r02 = new ViewAnnotationAnchorConfig.Builder();
        r22.invoke(r02);
        ViewAnnotationOptions.Builder r13 = r12.variableAnchors(v0.c.W(r02.build()));
        l.f(r13, "variableAnchors(listOf(V…().apply(block).build()))");
        return r13;
    }

    public static final ViewAnnotationOptions.Builder annotationAnchors(ViewAnnotationOptions.Builder r6, B5.c... r7) {
        l.g(r6, "<this>");
        l.g(r7, "blocks");
        ArrayList r02 = new ArrayList(r7.length);
        int r12 = r7.length;
        int r32 = 0;
    L3:
        if (r32 >= r12) goto L5;
        B5.c r42 = r7[r32];
        ViewAnnotationAnchorConfig.Builder r52 = new ViewAnnotationAnchorConfig.Builder();
        r42.invoke(r52);
        r02.add(r52.build());
        r32 = r32 + 1;
        goto L3
    L5:
        Object[] r72 = r02.toArray(new ViewAnnotationAnchorConfig[0]);
        l.e(r72, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        ViewAnnotationAnchorConfig[] r73 = (ViewAnnotationAnchorConfig[]) r72;
        ViewAnnotationOptions.Builder r62 = r6.variableAnchors(AbstractC1546l.e0(Arrays.copyOf(r73, r73.length)));
        l.f(r62, "variableAnchors(\n    lis…d() }.toTypedArray())\n  )");
        return r62;
    }

    public static final ViewAnnotationOptions.Builder geometry(ViewAnnotationOptions.Builder r12, Geometry r22) {
        l.g(r12, "<this>");
        l.g(r22, "geometry");
        ViewAnnotationOptions.Builder r13 = r12.annotatedFeature(AnnotatedFeature.valueOf(r22));
        l.f(r13, "geometry");
        return r13;
    }

    public static final ViewAnnotationOptions viewAnnotationOptions(B5.c r12) {
        l.g(r12, "block");
        ViewAnnotationOptions.Builder r02 = new ViewAnnotationOptions.Builder();
        r12.invoke(r02);
        ViewAnnotationOptions r13 = r02.build();
        l.f(r13, "Builder().apply(block).build()");
        return r13;
    }
}
