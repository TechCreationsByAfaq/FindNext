package com.mapbox.maps.coroutine;

import B5.e;
import K2.h;
import L5.C0309n;
import L5.P;
import N5.r;
import N5.s;
import O5.C0377c;
import O5.H;
import O5.InterfaceC0382h;
import Q5.m;
import T3.A;
import com.mapbox.bindgen.Value;
import com.mapbox.common.Cancelable;
import com.mapbox.geojson.Feature;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.EdgeInsets;
import com.mapbox.maps.GenericEvent;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.NativeObserver;
import com.mapbox.maps.ScreenCoordinate;
import com.mapbox.maps.UtilsKt$suspendMapboxCancellableCoroutine$2$1;
import java.util.List;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.l;
import o5.C1514n;
import o5.InterfaceC1501a;
import r4.InterfaceC1668a;
import s5.AbstractC1693g;
import s5.C1698l;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;
import u5.InterfaceC1785e;

/* loaded from: classes.dex */
public final class MapboxMapExtKt {

    @InterfaceC1785e(c = "com.mapbox.maps.coroutine.MapboxMapExtKt$genericEvents$1", f = "MapboxMapExt.kt", l = {424}, m = "invokeSuspend")
    /* renamed from: com.mapbox.maps.coroutine.MapboxMapExtKt$genericEvents$1, reason: invalid class name */
    public static final class AnonymousClass1 extends AbstractC1789i implements e {
        final /* synthetic */ String $eventName;
        final /* synthetic */ MapboxMap $this_genericEvents;
        private /* synthetic */ Object L$0;
        int label;

        /* renamed from: com.mapbox.maps.coroutine.MapboxMapExtKt$genericEvents$1$1, reason: invalid class name and collision with other inner class name */
        public /* synthetic */ class C00021 extends j implements B5.a {
            public C00021(Object r8) {
                super(0, 0, Cancelable.class, r8, "cancel", "cancel()V");
            }

            @Override // B5.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m41invoke();
                return C1514n.f14137a;
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final void m41invoke() {
                ((Cancelable) this.receiver).cancel();
            }
        }

        public AnonymousClass1(MapboxMap r12, String r22, InterfaceC1690d r32) {
            this.$this_genericEvents = r12;
            this.$eventName = r22;
            super(2, r32);
        }

        public static /* synthetic */ void c(s r02, GenericEvent r12) {
            invokeSuspend$trySendBlocking(r02, r12);
        }

        private static final /* synthetic */ void invokeSuspend$trySendBlocking(s r02, GenericEvent r12) {
            h.S(r02, r12);
        }

        @Override // u5.AbstractC1781a
        public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
            AnonymousClass1 r02 = new AnonymousClass1(this.$this_genericEvents, this.$eventName, r52);
            r02.L$0 = r42;
            return r02;
        }

        public final Object invoke(s r12, InterfaceC1690d r22) {
            return ((AnonymousClass1) create(r12, r22)).invokeSuspend(C1514n.f14137a);
        }

        @Override // u5.AbstractC1781a
        public final Object invokeSuspend(Object r8) {
            EnumC1740a r02 = EnumC1740a.f15587a;
            int r12 = this.label;
            if (r12 == 0) goto L8;
            if (r12 != 1) goto L7;
            h.R(r8);
        L12:
            return C1514n.f14137a;
        L7:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L8:
            h.R(r8);
            s r82 = (s) this.L$0;
            NativeObserver r13 = this.$this_genericEvents.getNativeObserver$maps_sdk_release();
            String r32 = this.$eventName;
            a r42 = new a(r82);
            r r6 = (r) r82;
            r6.getClass();
            C00021 r33 = new C00021(r13.subscribeGenericEvent(r32, r42, new MapboxMapExtKt$genericEvents$1$cancelable$2(r6)));
            this.label = 1;
            if (A.n(r82, r33, this) != r02) goto L12;
            return r02;
        }

        @Override // B5.e
        public /* bridge */ /* synthetic */ Object invoke(Object r12, Object r22) {
            return invoke((s) r12, (InterfaceC1690d) r22);
        }
    }

    public static final Object awaitLoadStyle(MapboxMap r12, InterfaceC1668a r22, InterfaceC1690d r32) {
        C1698l r02 = new C1698l(AbstractC1693g.H(r32));
        r12.loadStyle(r22, new MapboxMapExtKt$awaitLoadStyle$2$1(r02));
        Object r13 = r02.a();
        EnumC1740a r23 = EnumC1740a.f15587a;
        return r13;
    }

    public static final Object awaitStyle(MapboxMap r12, InterfaceC1690d r22) {
        C1698l r02 = new C1698l(AbstractC1693g.H(r22));
        r12.getStyle(new MapboxMapExtKt$awaitStyle$2$1(r02));
        Object r13 = r02.a();
        EnumC1740a r23 = EnumC1740a.f15587a;
        return r13;
    }

    @InterfaceC1501a
    public static final Object cameraForCoordinates(MapboxMap r8, List r9, CameraOptions r10, EdgeInsets r11, Double r12, ScreenCoordinate r13, InterfaceC1690d r14) {
        C1698l r02 = new C1698l(AbstractC1693g.H(r14));
        r8.cameraForCoordinates(r9, r10, r11, r12, r13, new MapboxMapExtKt$cameraForCoordinates$2$1(r02));
        Object r82 = r02.a();
        EnumC1740a r92 = EnumC1740a.f15587a;
        return r82;
    }

    public static /* synthetic */ Object cameraForCoordinates$default(MapboxMap r9, List r10, CameraOptions r11, EdgeInsets r12, Double r13, ScreenCoordinate r14, InterfaceC1690d r15, int r16, Object r17) {
        if ((r16 & 4) == 0) goto L5;
        EdgeInsets r52 = null;
    L7:
        if ((r16 & 8) == 0) goto L9;
        Double r6 = null;
    L11:
        if ((r16 & 16) == 0) goto L13;
        ScreenCoordinate r7 = null;
    L15:
        return cameraForCoordinates(r9, r10, r11, r52, r6, r7, r15);
    L13:
        r7 = r14;
        goto L15
    L9:
        r6 = r13;
        goto L11
    L5:
        r52 = r12;
        goto L7
    }

    public static final InterfaceC0382h genericEvents(MapboxMap r22, String r32) {
        l.g(r22, "<this>");
        l.g(r32, "eventName");
        C0377c r23 = H.f(new AnonymousClass1(r22, r32, null));
        S5.e r33 = P.f3565a;
        return H.e(H.l(r23, m.f5990a.f4068d), -1);
    }

    public static final InterfaceC0382h getCameraChangedCoalescedEvents(MapboxMap r22) {
        l.g(r22, "<this>");
        C0377c r23 = H.f(new MapboxMapExtKt$cameraChangedCoalescedEvents$1(r22, null));
        S5.e r02 = P.f3565a;
        return H.e(H.l(r23, m.f5990a.f4068d), -1);
    }

    public static /* synthetic */ void getCameraChangedCoalescedEvents$annotations(MapboxMap r02) {
    }

    public static final InterfaceC0382h getCameraChangedEvents(MapboxMap r22) {
        l.g(r22, "<this>");
        C0377c r23 = H.f(new MapboxMapExtKt$cameraChangedEvents$1(r22, null));
        S5.e r02 = P.f3565a;
        return H.e(H.l(r23, m.f5990a.f4068d), -1);
    }

    public static final Object getFeatureState(MapboxMap r22, String r32, String r42, String r52, InterfaceC1690d r6) {
        final C0309n r02 = new C0309n(1, AbstractC1693g.H(r6));
        r02.s();
        r02.u(new UtilsKt$suspendMapboxCancellableCoroutine$2$1(r22.getFeatureState(r32, r42, r52, new MapboxMapExtKt$getFeatureState$2$1(r02))));
        Object r23 = r02.r();
        EnumC1740a r33 = EnumC1740a.f15587a;
        return r23;
    }

    public static /* synthetic */ Object getFeatureState$default(MapboxMap r02, String r12, String r22, String r32, InterfaceC1690d r42, int r52, Object r6) {
        if ((r52 & 2) == 0) goto L6;
        r22 = null;
    L6:
        return getFeatureState(r02, r12, r22, r32, r42);
    }

    public static final Object getGeoJsonClusterChildren(MapboxMap r22, String r32, Feature r42, InterfaceC1690d r52) {
        final C0309n r02 = new C0309n(1, AbstractC1693g.H(r52));
        r02.s();
        r02.u(new UtilsKt$suspendMapboxCancellableCoroutine$2$1(r22.getGeoJsonClusterChildren(r32, r42, new MapboxMapExtKt$getGeoJsonClusterChildren$2$1(r02))));
        Object r23 = r02.r();
        EnumC1740a r33 = EnumC1740a.f15587a;
        return r23;
    }

    public static final Object getGeoJsonClusterExpansionZoom(MapboxMap r22, String r32, Feature r42, InterfaceC1690d r52) {
        final C0309n r02 = new C0309n(1, AbstractC1693g.H(r52));
        r02.s();
        r02.u(new UtilsKt$suspendMapboxCancellableCoroutine$2$1(r22.getGeoJsonClusterExpansionZoom(r32, r42, new MapboxMapExtKt$getGeoJsonClusterExpansionZoom$2$1(r02))));
        Object r23 = r02.r();
        EnumC1740a r33 = EnumC1740a.f15587a;
        return r23;
    }

    public static final Object getGeoJsonClusterLeaves(MapboxMap r11, String r12, Feature r13, long r14, long r16, InterfaceC1690d r18) {
        final C0309n r02 = new C0309n(1, AbstractC1693g.H(r18));
        r02.s();
        r02.u(new UtilsKt$suspendMapboxCancellableCoroutine$2$1(r11.getGeoJsonClusterLeaves(r12, r13, r14, r16, new MapboxMapExtKt$getGeoJsonClusterLeaves$2$1(r02))));
        Object r03 = r02.r();
        EnumC1740a r15 = EnumC1740a.f15587a;
        return r03;
    }

    public static final InterfaceC0382h getMapIdleEvents(MapboxMap r22) {
        l.g(r22, "<this>");
        C0377c r23 = H.f(new MapboxMapExtKt$mapIdleEvents$1(r22, null));
        S5.e r02 = P.f3565a;
        return H.e(H.l(r23, m.f5990a.f4068d), -1);
    }

    public static final InterfaceC0382h getMapLoadedEvents(MapboxMap r22) {
        l.g(r22, "<this>");
        C0377c r23 = H.f(new MapboxMapExtKt$mapLoadedEvents$1(r22, null));
        S5.e r02 = P.f3565a;
        return H.e(H.l(r23, m.f5990a.f4068d), -1);
    }

    public static final InterfaceC0382h getMapLoadingErrorEvents(MapboxMap r22) {
        l.g(r22, "<this>");
        C0377c r23 = H.f(new MapboxMapExtKt$mapLoadingErrorEvents$1(r22, null));
        S5.e r02 = P.f3565a;
        return H.e(H.l(r23, m.f5990a.f4068d), -1);
    }

    public static final InterfaceC0382h getRenderFrameFinishedEvents(MapboxMap r22) {
        l.g(r22, "<this>");
        C0377c r23 = H.f(new MapboxMapExtKt$renderFrameFinishedEvents$1(r22, null));
        S5.e r02 = P.f3565a;
        return H.e(H.l(r23, m.f5990a.f4068d), -1);
    }

    public static final InterfaceC0382h getRenderFrameStartedEvents(MapboxMap r22) {
        l.g(r22, "<this>");
        C0377c r23 = H.f(new MapboxMapExtKt$renderFrameStartedEvents$1(r22, null));
        S5.e r02 = P.f3565a;
        return H.e(H.l(r23, m.f5990a.f4068d), -1);
    }

    public static final InterfaceC0382h getResourceRequestEvents(MapboxMap r22) {
        l.g(r22, "<this>");
        C0377c r23 = H.f(new MapboxMapExtKt$resourceRequestEvents$1(r22, null));
        S5.e r02 = P.f3565a;
        return H.e(H.l(r23, m.f5990a.f4068d), -1);
    }

    public static final InterfaceC0382h getSourceAddedEvents(MapboxMap r22) {
        l.g(r22, "<this>");
        C0377c r23 = H.f(new MapboxMapExtKt$sourceAddedEvents$1(r22, null));
        S5.e r02 = P.f3565a;
        return H.e(H.l(r23, m.f5990a.f4068d), -1);
    }

    public static final InterfaceC0382h getSourceDataLoadedEvents(MapboxMap r22) {
        l.g(r22, "<this>");
        C0377c r23 = H.f(new MapboxMapExtKt$sourceDataLoadedEvents$1(r22, null));
        S5.e r02 = P.f3565a;
        return H.e(H.l(r23, m.f5990a.f4068d), -1);
    }

    public static final InterfaceC0382h getSourceRemovedEvents(MapboxMap r22) {
        l.g(r22, "<this>");
        C0377c r23 = H.f(new MapboxMapExtKt$sourceRemovedEvents$1(r22, null));
        S5.e r02 = P.f3565a;
        return H.e(H.l(r23, m.f5990a.f4068d), -1);
    }

    public static final InterfaceC0382h getStyleDataLoadedEvents(MapboxMap r22) {
        l.g(r22, "<this>");
        C0377c r23 = H.f(new MapboxMapExtKt$styleDataLoadedEvents$1(r22, null));
        S5.e r02 = P.f3565a;
        return H.e(H.l(r23, m.f5990a.f4068d), -1);
    }

    public static final InterfaceC0382h getStyleImageMissingEvents(MapboxMap r22) {
        l.g(r22, "<this>");
        C0377c r23 = H.f(new MapboxMapExtKt$styleImageMissingEvents$1(r22, null));
        S5.e r02 = P.f3565a;
        return H.e(H.l(r23, m.f5990a.f4068d), -1);
    }

    public static final InterfaceC0382h getStyleImageRemoveUnusedEvents(MapboxMap r22) {
        l.g(r22, "<this>");
        C0377c r23 = H.f(new MapboxMapExtKt$styleImageRemoveUnusedEvents$1(r22, null));
        S5.e r02 = P.f3565a;
        return H.e(H.l(r23, m.f5990a.f4068d), -1);
    }

    public static final InterfaceC0382h getStyleLoadedEvents(MapboxMap r22) {
        l.g(r22, "<this>");
        C0377c r23 = H.f(new MapboxMapExtKt$styleLoadedEvents$1(r22, null));
        S5.e r02 = P.f3565a;
        return H.e(H.l(r23, m.f5990a.f4068d), -1);
    }

    public static final Object removeFeatureState(MapboxMap r8, String r9, String r10, String r11, String r12, InterfaceC1690d r13) {
        final C0309n r02 = new C0309n(1, AbstractC1693g.H(r13));
        r02.s();
        r02.u(new UtilsKt$suspendMapboxCancellableCoroutine$2$1(r8.removeFeatureState(r9, r10, r11, r12, new MapboxMapExtKt$removeFeatureState$2$1(r02))));
        Object r82 = r02.r();
        EnumC1740a r92 = EnumC1740a.f15587a;
        return r82;
    }

    public static /* synthetic */ Object removeFeatureState$default(MapboxMap r7, String r8, String r9, String r10, String r11, InterfaceC1690d r12, int r13, Object r14) {
        if ((r13 & 2) == 0) goto L5;
        String r32 = null;
    L7:
        if ((r13 & 8) == 0) goto L9;
        String r52 = null;
    L11:
        return removeFeatureState(r7, r8, r32, r10, r52, r12);
    L9:
        r52 = r11;
        goto L11
    L5:
        r32 = r9;
        goto L7
    }

    public static final Object resetFeatureStates(MapboxMap r22, String r32, String r42, InterfaceC1690d r52) {
        final C0309n r02 = new C0309n(1, AbstractC1693g.H(r52));
        r02.s();
        r02.u(new UtilsKt$suspendMapboxCancellableCoroutine$2$1(r22.resetFeatureStates(r32, r42, new MapboxMapExtKt$resetFeatureStates$2$1(r02))));
        Object r23 = r02.r();
        EnumC1740a r33 = EnumC1740a.f15587a;
        return r23;
    }

    public static /* synthetic */ Object resetFeatureStates$default(MapboxMap r02, String r12, String r22, InterfaceC1690d r32, int r42, Object r52) {
        if ((r42 & 2) == 0) goto L6;
        r22 = null;
    L6:
        return resetFeatureStates(r02, r12, r22, r32);
    }

    public static final Object setFeatureState(MapboxMap r8, String r9, String r10, String r11, Value r12, InterfaceC1690d r13) {
        final C0309n r02 = new C0309n(1, AbstractC1693g.H(r13));
        r02.s();
        r02.u(new UtilsKt$suspendMapboxCancellableCoroutine$2$1(r8.setFeatureState(r9, r10, r11, r12, new MapboxMapExtKt$setFeatureState$2$1(r02))));
        Object r82 = r02.r();
        EnumC1740a r92 = EnumC1740a.f15587a;
        return r82;
    }

    public static /* synthetic */ Object setFeatureState$default(MapboxMap r6, String r7, String r8, String r9, Value r10, InterfaceC1690d r11, int r12, Object r13) {
        if ((r12 & 2) == 0) goto L6;
        r8 = null;
    L6:
        return setFeatureState(r6, r7, r8, r9, r10, r11);
    }

    public static final Object awaitLoadStyle(MapboxMap r12, String r22, InterfaceC1690d r32) {
        C1698l r02 = new C1698l(AbstractC1693g.H(r32));
        r12.loadStyle(r22, new MapboxMapExtKt$awaitLoadStyle$4$1(r02));
        Object r13 = r02.a();
        EnumC1740a r23 = EnumC1740a.f15587a;
        return r13;
    }
}
