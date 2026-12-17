package com.mapbox.maps;

import L5.C;
import L5.D;
import L5.F;
import L5.P;
import android.content.Context;
import com.mapbox.bindgen.Expected;
import com.mapbox.common.EventsServerOptions;
import com.mapbox.common.EventsService;
import com.mapbox.common.SdkInformation;
import com.mapbox.common.TelemetryService;
import com.mapbox.common.module.provider.MapboxModuleProvider;
import com.mapbox.common.module.provider.ModuleProviderArgument;
import com.mapbox.maps.geofencing.MapGeofencingConsent;
import com.mapbox.maps.module.MapTelemetry;
import m4.EnumC1377b;
import o5.C1514n;
import s5.InterfaceC1690d;
import s5.InterfaceC1696j;
import t5.EnumC1740a;
import u5.AbstractC1789i;
import u5.InterfaceC1785e;

/* loaded from: classes.dex */
public final class MapProvider {
    public static final MapProvider INSTANCE = null;
    private static final D mainScope = null;
    private static MapTelemetry mapTelemetry;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
            int[] r02 = new int[EnumC1377b.values().length];
            r02[2] = 1;     // Catch: NoSuchFieldError -> L6
        L4:
            $EnumSwitchMapping$0 = r02;
        }
    }

    /* renamed from: com.mapbox.maps.MapProvider$getMapTelemetryInstance$2, reason: invalid class name */
    public static final class AnonymousClass2 extends kotlin.jvm.internal.m implements B5.c {
        final /* synthetic */ Context $context;

        public AnonymousClass2(Context r12) {
            this.$context = r12;
            super(1);
        }

        @Override // B5.c
        public /* bridge */ /* synthetic */ Object invoke(Object r12) {
            return invoke((EnumC1377b) r12);
        }

        public final ModuleProviderArgument[] invoke(EnumC1377b r32) {
            kotlin.jvm.internal.l.g(r32, "it");
            return MapProvider.access$paramsProvider(MapProvider.INSTANCE, this.$context, EnumC1377b.f13429f);
        }
    }

    @InterfaceC1785e(c = "com.mapbox.maps.MapProvider$getMapTelemetryInstance$3", f = "MapProvider.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.mapbox.maps.MapProvider$getMapTelemetryInstance$3, reason: invalid class name */
    public static final class AnonymousClass3 extends AbstractC1789i implements B5.e {
        int label;

        public AnonymousClass3(InterfaceC1690d r22) {
            super(2, r22);
        }

        @Override // u5.AbstractC1781a
        public final InterfaceC1690d create(Object r12, InterfaceC1690d r22) {
            return new AnonymousClass3(r22);
        }

        public final Object invoke(D r12, InterfaceC1690d r22) {
            return ((AnonymousClass3) create(r12, r22)).invokeSuspend(C1514n.f14137a);
        }

        @Override // u5.AbstractC1781a
        public final Object invokeSuspend(Object r22) {
            EnumC1740a r02 = EnumC1740a.f15587a;
            if (this.label != 0) goto L11;
            K2.h.R(r22);
            MapTelemetry r23 = MapProvider.access$getMapTelemetry$p();
            if (r23 == null) goto L8;
            r23.onAppUserTurnstileEvent();
            return C1514n.f14137a;
        L8:
            kotlin.jvm.internal.l.l("mapTelemetry");
            throw null;
        L11:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        @Override // B5.e
        public /* bridge */ /* synthetic */ Object invoke(Object r12, Object r22) {
            return invoke((D) r12, (InterfaceC1690d) r22);
        }
    }

    static {
        INSTANCE = new MapProvider();
        InterfaceC1696j r02 = new C(MapController.TAG).plus(F.c());
        S5.e r12 = P.f3565a;
        mainScope = F.b(r02.plus(Q5.m.f5990a));
    }

    private MapProvider() {
    }

    public static /* synthetic */ void a(Expected r02) {
        flushPendingEvents$lambda$1(r02);
    }

    public static final /* synthetic */ MapTelemetry access$getMapTelemetry$p() {
        return mapTelemetry;
    }

    public static final /* synthetic */ ModuleProviderArgument[] access$paramsProvider(MapProvider r02, Context r12, EnumC1377b r22) {
        return r02.paramsProvider(r12, r22);
    }

    public static /* synthetic */ void b(Expected r02) {
        flushPendingEvents$lambda$3(r02);
    }

    private static final void flushPendingEvents$lambda$1(Expected r12) {
        kotlin.jvm.internal.l.g(r12, "expected");
        String r13 = (String) r12.getError();
        if (r13 == null) goto L6;
        MapboxLogger.logE(MapController.TAG, "EventsService flush error: ".concat(r13));
        return;
    }

    private static final void flushPendingEvents$lambda$3(Expected r12) {
        kotlin.jvm.internal.l.g(r12, "expected");
        String r13 = (String) r12.getError();
        if (r13 == null) goto L6;
        MapboxLogger.logE(MapController.TAG, "TelemetryService flush error: ".concat(r13));
        return;
    }

    private final MapController getController(MapView r12) {
        return r12.getMapController$maps_sdk_release();
    }

    private final ModuleProviderArgument[] paramsProvider(Context r32, EnumC1377b r42) {
        if (WhenMappings.$EnumSwitchMapping$0[r42.ordinal()] != 1) goto L7;
        return new ModuleProviderArgument[]{new ModuleProviderArgument(Context.class, r32.getApplicationContext())};
    L7:
        throw new IllegalArgumentException(r42.name() + " module is not supported by the Maps SDK");
    }

    public final void flushPendingEvents() {
        EventsService.getOrCreate(new EventsServerOptions(new SdkInformation(com.mapbox.maps.base.BuildConfig.MAPBOX_SDK_IDENTIFIER, com.mapbox.maps.base.BuildConfig.MAPBOX_SDK_VERSION, null), null)).flush(new com.mapbox.common.module.cronet.a(2));
        TelemetryService.getOrCreate().flush(new com.mapbox.common.module.cronet.a(3));
    }

    public final MapGeofencingConsent getMapGeofencingConsent() {
        return new MapGeofencingConsentImpl();
    }

    public final C4.m getMapPluginRegistry(MapboxMap r32, MapController r42, MapTelemetry r52, MapGeofencingConsent r6) {
        kotlin.jvm.internal.l.g(r32, "mapboxMap");
        kotlin.jvm.internal.l.g(r42, "mapController");
        kotlin.jvm.internal.l.g(r52, "telemetry");
        kotlin.jvm.internal.l.g(r6, "mapGeofencingConsent");
        return new C4.m(new C4.k(r32, r42, r52, r6));
    }

    public final MapTelemetry getMapTelemetryInstance(Context r42) {
        kotlin.jvm.internal.l.g(r42, "context");
        if (mapTelemetry != null) goto L5;
        mapTelemetry = (MapTelemetry) MapboxModuleProvider.INSTANCE.createModule(EnumC1377b.f13429f, new AnonymousClass2(r42));
    L5:
        F.x(mainScope, null, new AnonymousClass3(null), 3);
        MapTelemetry r43 = mapTelemetry;
        if (r43 == null) goto L8;
        return r43;
    L8:
        kotlin.jvm.internal.l.l("mapTelemetry");
        throw null;
    }

    public final MapboxMap getMapboxMap(NativeMapImpl r22, NativeObserver r32, float r42) {
        kotlin.jvm.internal.l.g(r22, "nativeMap");
        kotlin.jvm.internal.l.g(r32, "nativeObserver");
        return MapboxMap.Companion.invoke$maps_sdk_release(r22, r32, r42);
    }

    public final Map getNativeMapCore(MapView r22) {
        kotlin.jvm.internal.l.g(r22, "mapView");
        return getController(r22).getNativeMap().getMap();
    }

    public final NativeMapImpl getNativeMapWrapper(MapInitOptions r32, MapClient r42) {
        kotlin.jvm.internal.l.g(r32, "mapInitOptions");
        kotlin.jvm.internal.l.g(r42, "mapClient");
        return new NativeMapImpl(new Map(r42, r32.getMapOptions()));
    }
}
