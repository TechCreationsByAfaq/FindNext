package com.mapbox.maps;

import B3.C0091p;
import B3.ComponentCallbacks2C0085j;
import C.C0110l;
import C4.o;
import C4.p;
import C4.q;
import C4.r;
import C4.t;
import D0.Y;
import L5.C;
import L5.D;
import L5.E0;
import L5.F;
import L5.P;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.mapbox.common.Cancelable;
import com.mapbox.common.MapboxOptions;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.MapView;
import com.mapbox.maps.renderer.MapboxRenderer;
import com.mapbox.maps.renderer.OnFpsChangedListener;
import com.mapbox.maps.renderer.RenderThreadStatsRecorder;
import com.mapbox.maps.renderer.RendererSetupErrorListener;
import com.mapbox.maps.renderer.widget.Widget;
import com.mapbox.maps.threading.AnimationThreadController;
import com.mapbox.maps.util.CoreGesturesHandler;
import d4.AbstractC0984a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import l4.AbstractC1302a;
import o5.C1507g;
import o5.C1514n;
import o5.InterfaceC1501a;
import p5.AbstractC1545k;

/* loaded from: classes.dex */
public final class MapController implements L4.e, MapControllable {
    public static final Companion Companion = null;
    private static final String PLUGIN_MISSING_TEMPLATE = "Add %s plugin dependency to the classpath take automatically load the plugin implementation.";
    public static final String TAG = "MapController";
    private static final String VIEW_HIERARCHY_MISSING_TEMPLATE = "%s plugin requires a View hierarchy to be injected, plugin is ignored.";
    private final MapboxMap _mapboxMap;
    private final CameraChangedCoalescedCallback cameraChangedCoalescedCallback;
    private final CopyOnWriteArraySet<Cancelable> cancelableSubscriberSet;
    private ContextMode contextMode;
    private final D lifecycleScope;
    private LifecycleState lifecycleState;
    private final MapInitOptions mapInitOptions;
    private final NativeMapImpl nativeMap;
    private final NativeObserver nativeObserver;
    private final C4.m pluginRegistry;
    private final MapboxRenderer renderer;
    private Style style;
    private final StyleDataLoadedCallback styleDataLoadedCallback;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f r12) {
            this();
        }

        private Companion() {
        }
    }

    public enum LifecycleState extends Enum<LifecycleState> {
        private static final /* synthetic */ LifecycleState[] $VALUES = null;
        public static final LifecycleState STATE_DESTROYED = null;
        public static final LifecycleState STATE_STARTED = null;
        public static final LifecycleState STATE_STOPPED = null;

        private static final /* synthetic */ LifecycleState[] $values() {
            return new LifecycleState[]{STATE_STOPPED, STATE_STARTED, STATE_DESTROYED};
        }

        static {
            STATE_STOPPED = new LifecycleState("STATE_STOPPED", 0);
            STATE_STARTED = new LifecycleState("STATE_STARTED", 1);
            STATE_DESTROYED = new LifecycleState("STATE_DESTROYED", 2);
            $VALUES = $values();
        }

        LifecycleState(String r12, int r22) {
        }

        public static LifecycleState valueOf(String r12) {
            return (LifecycleState) Enum.valueOf(LifecycleState.class, r12);
        }

        public static LifecycleState[] values() {
            return (LifecycleState[]) $VALUES.clone();
        }
    }

    /* renamed from: com.mapbox.maps.MapController$addWidget$1, reason: invalid class name */
    public static final class AnonymousClass1 extends kotlin.jvm.internal.m implements B5.a {
        final /* synthetic */ MapController this$0;

        public AnonymousClass1(MapController r12) {
            this.this$0 = r12;
            super(0);
        }

        @Override // B5.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m33invoke();
            return C1514n.f14137a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m33invoke() {
            this.this$0.getRenderer$maps_sdk_release().scheduleRepaint();
        }
    }

    static {
        Companion = new Companion(null);
    }

    public MapController(MapboxRenderer r6, MapInitOptions r7) {
        kotlin.jvm.internal.l.g(r6, "renderer");
        kotlin.jvm.internal.l.g(r7, "mapInitOptions");
        this.cancelableSubscriberSet = new CopyOnWriteArraySet();
        E0 r02 = F.c();
        S5.e r12 = P.f3565a;
        Q5.c r03 = F.b(AbstractC0984a.M(r02, Q5.m.f5990a.f4068d));
        C r13 = new C("MapControllerLifecycleScope");
        this.lifecycleScope = new Q5.c(r03.f5963a.plus(r13));
        this.lifecycleState = LifecycleState.STATE_STOPPED;
        if (K5.f.t0(MapboxOptions.getAccessToken()) == true) goto L9;
        this.renderer = r6;
        this.mapInitOptions = r7;
        this.contextMode = r7.getMapOptions().getContextMode();
        MapProvider r04 = MapProvider.INSTANCE;
        NativeMapImpl r14 = r04.getNativeMapWrapper(r7, r6);
        this.nativeMap = r14;
        NativeObserver r22 = new NativeObserver(r14);
        this.nativeObserver = r22;
        this._mapboxMap = r04.getMapboxMap(r14, r22, r7.getMapOptions().getPixelRatio());
        getMapboxMap().setRenderHandler$maps_sdk_release(r6.getRenderThread$maps_sdk_release().getRenderHandlerThread$maps_sdk_release().getHandler$maps_sdk_release());
        this.pluginRegistry = r04.getMapPluginRegistry(getMapboxMap(), this, r04.getMapTelemetryInstance(r7.getContext()), r04.getMapGeofencingConsent());
        this.cameraChangedCoalescedCallback = new b(this);
        this.styleDataLoadedCallback = new b(this);
        r6.setMap(r14);
        CameraOptions r62 = r7.getCameraOptions();
        if (r62 == null) goto L10;
        getMapboxMap().setCamera(r62);
        return;
    L10:
        return;
    L9:
        throw new MapboxConfigurationException();
    }

    private static final void _init_$lambda$0(MapController r12, CameraChangedCoalesced r22) {
        kotlin.jvm.internal.l.g(r12, "this$0");
        kotlin.jvm.internal.l.g(r22, "it");
        C4.m r13 = r12.pluginRegistry;
        CameraState r23 = r22.getCameraState();
        kotlin.jvm.internal.l.f(r23, "it.cameraState");
        r13.a(r23);
    }

    private static final void _init_$lambda$2(MapController r22, StyleDataLoaded r32) {
        kotlin.jvm.internal.l.g(r22, "this$0");
        kotlin.jvm.internal.l.g(r32, "eventData");
        if (r32.getType() != StyleDataLoadedType.STYLE) goto L6;
        r22.getMapboxMap().getStyle(new C4.j(r22, 1));
        return;
    }

    private static final void _init_$lambda$2$lambda$1(MapController r12, Style r22) {
        kotlin.jvm.internal.l.g(r12, "this$0");
        kotlin.jvm.internal.l.g(r22, "style");
        r12.style = r22;
        Iterator r13 = r12.pluginRegistry.g.iterator();
    L4:
        if (r13.hasNext() == false) goto L6;
        ((o) r13.next()).a(r22);
        goto L4
    }

    private static final void _init_$lambda$4(C4.m r12, CameraChangedCoalesced r22) {
        kotlin.jvm.internal.l.g(r12, "$pluginRegistry");
        kotlin.jvm.internal.l.g(r22, "it");
        CameraState r23 = r22.getCameraState();
        kotlin.jvm.internal.l.f(r23, "it.cameraState");
        r12.a(r23);
    }

    public static /* synthetic */ void a(MapController r02, RendererSetupErrorListener r12) {
        addRendererSetupErrorListener$lambda$10(r02, r12);
    }

    private static final void addRendererSetupErrorListener$lambda$10(MapController r12, RendererSetupErrorListener r22) {
        kotlin.jvm.internal.l.g(r12, "this$0");
        kotlin.jvm.internal.l.g(r22, "$rendererSetupErrorListener");
        r12.renderer.getRenderThread$maps_sdk_release().getEglCore$maps_sdk_release().addRendererStateListener$maps_sdk_release(r22);
    }

    public static /* synthetic */ void b(C4.m r02, CameraChangedCoalesced r12) {
        _init_$lambda$4(r02, r12);
    }

    public static /* synthetic */ void c(MapController r02, int r12, int r22) {
        onSizeChanged$lambda$9(r02, r12, r22);
    }

    public static /* synthetic */ void d(MapController r02, RendererSetupErrorListener r12) {
        removeRendererSetupErrorListener$lambda$11(r02, r12);
    }

    public static /* synthetic */ void e(MapController r02, Style r12) {
        _init_$lambda$2$lambda$1(r02, r12);
    }

    public static /* synthetic */ void f(MapController r02, CameraChangedCoalesced r12) {
        _init_$lambda$0(r02, r12);
    }

    public static /* synthetic */ void g(MapController r02, StyleDataLoaded r12) {
        _init_$lambda$2(r02, r12);
    }

    private static /* synthetic */ void getCameraChangedCoalescedCallback$annotations() {
    }

    public static /* synthetic */ void getLifecycleState$maps_sdk_release$annotations() {
    }

    public static /* synthetic */ void initializePlugins$default(MapController r02, MapInitOptions r12, MapView r22, int r32, Object r42) {
        if ((r32 & 2) == 0) goto L5;
        r22 = null;
    L5:
        r02.initializePlugins(r12, r22);
    }

    private static final void onSizeChanged$lambda$9(MapController r12, int r22, int r32) {
        kotlin.jvm.internal.l.g(r12, "this$0");
        r12.renderer.onSurfaceChanged(r22, r32);
        r12.nativeMap.setSizeSet$maps_sdk_release(true);
    }

    private static final void removeRendererSetupErrorListener$lambda$11(MapController r12, RendererSetupErrorListener r22) {
        kotlin.jvm.internal.l.g(r12, "this$0");
        kotlin.jvm.internal.l.g(r22, "$rendererSetupErrorListener");
        r12.renderer.getRenderThread$maps_sdk_release().getEglCore$maps_sdk_release().removeRendererStateListener$maps_sdk_release(r22);
    }

    @Override // com.mapbox.maps.MapControllable
    public void addRendererSetupErrorListener(RendererSetupErrorListener r42) {
        kotlin.jvm.internal.l.g(r42, "rendererSetupErrorListener");
        this.renderer.getRenderThread$maps_sdk_release().getRenderHandlerThread$maps_sdk_release().post(new c(this, r42, 0));
    }

    @Override // com.mapbox.maps.MapControllable
    public void addWidget(Widget r32) {
        kotlin.jvm.internal.l.g(r32, "widget");
        if (this.contextMode != ContextMode.SHARED) goto L7;
        r32.setTriggerRepaintAction$maps_sdk_release(new AnonymousClass1(this));
        this.renderer.getRenderThread$maps_sdk_release().addWidget(r32);
        this.renderer.scheduleRepaint();
        return;
    L7:
        throw new RuntimeException("Map view or map surface must be init with MapInitOptions.mapOptions.contextMode = ContextMode.SHARED when using widgets!");
    }

    public final void createPlugin(MapView r6, r r7) {
        kotlin.jvm.internal.l.g(r7, "plugin");
        C4.m r02 = this.pluginRegistry;
        MapInitOptions r12 = this.mapInitOptions;
        r02.getClass();
        kotlin.jvm.internal.l.g(r12, "mapInitOptions");
        String r22 = r7.f1010a;
        C4.l r72 = r7.f1011b;
        if (r72 == null) goto L45;
        LinkedHashMap r32 = r02.f1005d;
        if (r32.containsKey(r22) == true) goto L40;
        boolean r42 = r72 instanceof t;
        if (r42 == false) goto L12;
        if (r6 != null) goto L12;
        String r73 = "Cause: " + r72.getClass();
        kotlin.jvm.internal.l.g(r73, "message");
        throw new C4.c(r73);
    L12:
        r32.put(r22, r72);
        r72.e(r02.f1002a);
        if (r42 == false) goto L16;
        t r23 = (t) r72;
        kotlin.jvm.internal.l.d(r6);
        View r33 = r23.f(r6, r12.getAttrs(), r12.getMapOptions().getPixelRatio());
        r6.addView(r33);
        r23.c(r33);
    L16:
        if ((r72 instanceof C4.a) == false) goto L19;
        ((C4.a) r72).d(r12.getContext(), r12.getAttrs(), r12.getMapOptions().getPixelRatio());
    L19:
        if ((r72 instanceof C4.n) == false) goto L24;
        r02.f1008h.add(r72);
        C1507g r62 = r02.f1004c;
        if (r62 == null) goto L24;
        ((C4.n) r72).onSizeChanged(((Number) r62.f14126a).intValue(), ((Number) r62.f14127b).intValue());
    L24:
        if ((r72 instanceof C4.i) == false) goto L27;
        r02.f1006e.add(r72);
    L27:
        if ((r72 instanceof N4.c) == false) goto L30;
        r02.f1007f.add(r72);
    L30:
        if ((r72 instanceof o) == false) goto L33;
        r02.g.add(r72);
    L33:
        if ((r72 instanceof P4.b) == false) goto L35;
        r02.f1009i = (P4.b) r72;
    L35:
        r72.initialize();
        if (r02.f1003b == 1) goto L38;
        return;
    L38:
        if ((r72 instanceof C4.d) == false) goto L47;
        ((C4.d) r72).onStart();
        return;
    L47:
        return;
    L40:
        C4.l r63 = (C4.l) r32.get(r22);
        if (r63 == null) goto L49;
        r63.initialize();
        return;
    L49:
        return;
    L45:
        throw new MapboxConfigurationException("MapPlugin instance is missing for " + r22 + '!');
    }

    public final D getLifecycleScope$maps_sdk_release() {
        return this.lifecycleScope;
    }

    public final LifecycleState getLifecycleState$maps_sdk_release() {
        return this.lifecycleState;
    }

    @Override // com.mapbox.maps.MapControllable
    public MapboxMap getMapboxMap() {
        return this._mapboxMap;
    }

    @InterfaceC1501a
    public final /* synthetic */ MapboxMap getMapboxMapDeprecated() {
        return getMapboxMap();
    }

    public final NativeMapImpl getNativeMap() {
        return this.nativeMap;
    }

    @Override // L4.e
    public <T extends C4.l> T getPlugin(String r22) {
        kotlin.jvm.internal.l.g(r22, "id");
        C4.m r02 = this.pluginRegistry;
        r02.getClass();
        return (T) r02.f1005d.get(r22);
    }

    public final MapboxRenderer getRenderer$maps_sdk_release() {
        return this.renderer;
    }

    public final void initializePlugins(MapInitOptions r10, MapView r11) {
        kotlin.jvm.internal.l.g(r10, "options");
        Iterator<r> r32 = r10.getPlugins().iterator();
    L4:
        if (r32.hasNext() == false) goto L71;
        r r42 = r32.next();
        String r52 = r42.f1010a;     // Catch: C4.c -> L69 NoClassDefFoundError -> L70
        switch(r52.hashCode()) {
            case -2043316830: goto L53;
            case -1778826934: goto L49;
            case -1553017881: goto L45;
            case -245209278: goto L38;
            case -229667997: goto L34;
            case 571477697: goto L30;
            case 876236958: goto L26;
            case 962011255: goto L22;
            case 1272100549: goto L18;
            case 1380638813: goto L14;
            case 1896827019: goto L10;
            default: goto L54;
        };     // Catch: C4.c -> L69 NoClassDefFoundError -> L70
    L54:
        C4.l r53 = r42.f1011b;     // Catch: C4.c -> L69 NoClassDefFoundError -> L70
        if (r53 != null) goto L60;
        throw new MapboxConfigurationException("Custom non Mapbox plugins must have non-null `instance` parameter!");     // Catch: C4.c -> L69 NoClassDefFoundError -> L70
    L60:
        createPlugin(r11, new p(r42.f1010a, r53));     // Catch: C4.c -> L69 NoClassDefFoundError -> L70
        if ((r42 instanceof q) == false) goto L4;
        if ((r53 instanceof D4.a) == true) goto L64;
        if ((r53 instanceof N4.c) == false) goto L4;
        getMapboxMap().setGesturesPlugin$maps_sdk_release((N4.c) r53);     // Catch: C4.c -> L69 NoClassDefFoundError -> L70
        goto L4
    L64:
        getMapboxMap().setCameraAnimationsPlugin$maps_sdk_release((D4.a) r53);     // Catch: C4.c -> L69 NoClassDefFoundError -> L70
        goto L4
    L10:
        if (r52.equals("MAPBOX_LOCATION_COMPONENT_PLUGIN_ID") == false) goto L54;
        r53 = new Q4.r();     // Catch: C4.c -> L69 NoClassDefFoundError -> L70
        goto L60
    L14:
        if (r52.equals("MAPBOX_CAMERA_PLUGIN_ID") == false) goto L54;
        r53 = new D4.m();     // Catch: C4.c -> L69 NoClassDefFoundError -> L70
        goto L60
    L18:
        if (r52.equals("MAPBOX_MAP_OVERLAY_PLUGIN_ID") == false) goto L54;
        r53 = new V4.a();     // Catch: C4.c -> L69 NoClassDefFoundError -> L70
        goto L60
    L22:
        if (r52.equals("MAPBOX_ATTRIBUTION_PLUGIN_ID") == false) goto L54;
        r53 = new H4.g();     // Catch: C4.c -> L69 NoClassDefFoundError -> L70
        goto L60
    L26:
        if (r52.equals("MAPBOX_VIEWPORT_PLUGIN_ID") == false) goto L54;
        r53 = new Y4.b();     // Catch: C4.c -> L69 NoClassDefFoundError -> L70
        goto L60
    L30:
        if (r52.equals("MAPBOX_SCALEBAR_PLUGIN_ID") == false) goto L54;
        r53 = new W4.h();     // Catch: C4.c -> L69 NoClassDefFoundError -> L70
        goto L60
    L34:
        if (r52.equals("MAPBOX_LOGO_PLUGIN_ID") == false) goto L54;
        r53 = new T4.d();     // Catch: C4.c -> L69 NoClassDefFoundError -> L70
        goto L60
    L38:
        if (r52.equals("MAPBOX_GESTURES_PLUGIN_ID") == false) goto L54;
        Context r54 = r10.getContext();     // Catch: C4.c -> L69 NoClassDefFoundError -> L70
        AttributeSet r6 = r10.getAttrs();     // Catch: C4.c -> L69 NoClassDefFoundError -> L70
        float r7 = r10.getMapOptions().getPixelRatio();     // Catch: C4.c -> L69 NoClassDefFoundError -> L70
        kotlin.jvm.internal.l.g(r54, "context");     // Catch: C4.c -> L69 NoClassDefFoundError -> L70
        if (r6 == null) goto L43;
        r53 = new N4.o(r54, r6, r7);     // Catch: C4.c -> L69 NoClassDefFoundError -> L70
        goto L60
    L43:
        r53 = new N4.o(r54, r7);     // Catch: C4.c -> L69 NoClassDefFoundError -> L70
        goto L60
    L45:
        if (r52.equals("MAPBOX_ANNOTATION_PLUGIN_ID") == false) goto L54;
        r53 = new F4.g();     // Catch: C4.c -> L69 NoClassDefFoundError -> L70
        goto L60
    L49:
        if (r52.equals("MAPBOX_COMPASS_PLUGIN_ID") == false) goto L54;
        r53 = new J4.e();     // Catch: C4.c -> L69 NoClassDefFoundError -> L70
        goto L60
    L53:
        if (r52.equals("MAPBOX_LIFECYCLE_PLUGIN_ID") == false) goto L54;
        r53 = new P4.b();     // Catch: C4.c -> L69 NoClassDefFoundError -> L70
    L69:
        MapboxLogger.logI(TAG, String.format(VIEW_HIERARCHY_MISSING_TEMPLATE, Arrays.copyOf(new Object[]{r42}, 1)));
    L70:
        MapboxLogger.logI(TAG, String.format(PLUGIN_MISSING_TEMPLATE, Arrays.copyOf(new Object[]{r42.f1010a}, 1)));
        goto L4
    }

    public final void onAttachedToWindow$maps_sdk_release(MapView r42) {
        kotlin.jvm.internal.l.g(r42, "mapView");
        C4.m r02 = this.pluginRegistry;
        r02.getClass();
        if (r02.f1009i == null) goto L6;
        P4.d r03 = new P4.d(r42);
        MapboxLogger.logI("MapboxLifecyclePlugin", "registerLifecycleObserver is called");
        ComponentCallbacks2C0085j r12 = new ComponentCallbacks2C0085j(r42, 1);
        r42.getContext().registerComponentCallbacks(r12);
        P4.a r22 = new P4.a(r42, r03, r42, r12);
        r03.f5597b.a(r22);
        return;
    }

    @Override // com.mapbox.maps.MapboxLifecycleObserver
    public void onDestroy() {
        LifecycleState r02 = this.lifecycleState;
        LifecycleState r12 = LifecycleState.STATE_DESTROYED;
        if (r02 != r12) goto L5;
        return;
    L5:
        this.lifecycleState = r12;
        F.f(this.lifecycleScope, null);
        Iterator r03 = this.pluginRegistry.f1005d.entrySet().iterator();
    L7:
        if (r03.hasNext() == false) goto L9;
        ((C4.l) ((Map.Entry) r03.next()).getValue()).g();
        goto L7
    L9:
        this.nativeObserver.onDestroy();
        this.renderer.onDestroy();
        getMapboxMap().onDestroy$maps_sdk_release();
        this.style = null;
    }

    @Override // com.mapbox.maps.MapControllable
    public boolean onGenericMotionEvent(MotionEvent r15) {
        kotlin.jvm.internal.l.g(r15, "event");
        C4.m r02 = this.pluginRegistry;
        r02.getClass();
        Iterator r03 = r02.f1007f.iterator();
    L3:
        boolean r22 = false;
    L5:
        if (r03.hasNext() == false) goto L40;
        N4.o r32 = (N4.o) ((N4.c) r03.next());
        r32.getClass();
        if ((r15.getSource() & 2) != 2) goto L38;
        if (r15.getActionMasked() != 8) goto L38;
        if (r32.f4272Z.f4611b == false) goto L38;
        D4.a r23 = r32.f4283p;
        if (r23 == null) goto L36;
        ((D4.m) r23).a(AbstractC1545k.J0(r32.f4284q));
        float r24 = r15.getAxisValue(9);
        MapboxMap r6 = r32.f4281n;
        if (r6 == null) goto L34;
        double r62 = r6.getCameraState().getZoom();
        D4.a r8 = r32.f4283p;
        if (r8 == null) goto L32;
        ScreenCoordinate r82 = ((D4.m) r8).h();
        ScreenCoordinate r9 = D5.b.h(r15);
        if (r32.f4283p == null) goto L30;
        double r10 = (Math.log(r24) / D5.a.f1688a) + r62;
        D4.a r25 = r32.f4283p;
        if (r25 == null) goto L28;
        CameraOptions r63 = new CameraOptions.Builder().anchor(r9).zoom(Double.valueOf(r10)).build();
        kotlin.jvm.internal.l.f(r63, "Builder().anchor(anchor).zoom(zoom).build()");
        ((D4.m) r25).d(r63, N4.o.f4249a0, null);
        D4.a r26 = r32.f4283p;
        if (r26 == null) goto L26;
        ((D4.m) r26).j(r82);
    L39:
        r22 = true;
        goto L5
    L26:
        kotlin.jvm.internal.l.l("cameraAnimationsPlugin");
        throw null;
    L28:
        kotlin.jvm.internal.l.l("cameraAnimationsPlugin");
        throw null;
    L30:
        kotlin.jvm.internal.l.l("cameraAnimationsPlugin");
        throw null;
    L32:
        kotlin.jvm.internal.l.l("cameraAnimationsPlugin");
        throw null;
    L34:
        kotlin.jvm.internal.l.l("mapCameraManagerDelegate");
        throw null;
    L36:
        kotlin.jvm.internal.l.l("cameraAnimationsPlugin");
        throw null;
    L38:
        if (r22 == false) goto L3;
    L40:
        return r22;
    }

    @Override // com.mapbox.maps.MapboxLifecycleObserver
    public void onLowMemory() {
        getMapboxMap().reduceMemoryUse();
    }

    @Override // com.mapbox.maps.MapboxLifecycleObserver
    public void onResume() {
        this.renderer.onResume();
    }

    @Override // com.mapbox.maps.MapControllable
    public void onSizeChanged(int r52, int r6) {
        this.nativeMap.setSizeSet$maps_sdk_release(false);
        this.renderer.queueRenderEvent(new d(this, r52, r6, 0));
        C4.m r02 = this.pluginRegistry;
        r02.getClass();
        r02.f1004c = new C1507g(Integer.valueOf(r52), Integer.valueOf(r6));
        Iterator r03 = r02.f1008h.iterator();
    L4:
        if (r03.hasNext() == false) goto L6;
        ((C4.n) r03.next()).onSizeChanged(r52, r6);
        goto L4
    }

    @Override // com.mapbox.maps.MapboxLifecycleObserver
    public void onStart() {
        LifecycleState r02 = this.lifecycleState;
        LifecycleState r12 = LifecycleState.STATE_STARTED;
        if (r02 != r12) goto L5;
        return;
    L5:
        this.lifecycleState = r12;
        Style r03 = getMapboxMap().getStyle();
        if (r03 != null) goto L8;
    L13:
        NativeObserver r32 = this.nativeObserver;
        this.cancelableSubscriberSet.add(NativeObserver.subscribeCameraChangedCoalesced$default(r32, this.cameraChangedCoalescedCallback, null, 2, null));
        this.cancelableSubscriberSet.add(NativeObserver.subscribeStyleDataLoaded$default(r32, this.styleDataLoadedCallback, null, null, 6, null));
        this.renderer.onStart();
        if (getMapboxMap().isStyleLoadInitiated$maps_sdk_release() == true) goto L18;
        String r04 = this.mapInitOptions.getStyleUri();
        if (r04 == null) goto L18;
        MapboxMap.loadStyle$default(getMapboxMap(), r04, null, 2, null);
    L18:
        this.pluginRegistry.b(1);
        return;
    L8:
        if (r03.equals(this.style) == true) goto L13;
        this.style = r03;
        Iterator r13 = this.pluginRegistry.g.iterator();
    L11:
        if (r13.hasNext() == false) goto L13;
        ((o) r13.next()).a(r03);
        goto L11
    }

    @Override // com.mapbox.maps.MapboxLifecycleObserver
    public void onStop() {
        LifecycleState r02 = this.lifecycleState;
        LifecycleState r12 = LifecycleState.STATE_STOPPED;
        if (r02 != r12) goto L5;
        return;
    L5:
        this.lifecycleState = r12;
        Iterator<T> r03 = this.cancelableSubscriberSet.iterator();
    L7:
        if (r03.hasNext() == false) goto L9;
        ((Cancelable) r03.next()).cancel();
        goto L7
    L9:
        this.cancelableSubscriberSet.clear();
        this.renderer.onStop();
        this.pluginRegistry.b(2);
        MapProvider.INSTANCE.flushPendingEvents();
    }

    @Override // com.mapbox.maps.MapControllable
    public boolean onTouchEvent(MotionEvent r18) {
        kotlin.jvm.internal.l.g(r18, "event");
        Iterator r22 = this.pluginRegistry.f1007f.iterator();
    L3:
        boolean r42 = false;
    L5:
        if (r22.hasNext() == false) goto L61;
        N4.o r52 = (N4.o) ((N4.c) r22.next());
        r52.getClass();
        if (r18.getButtonState() != 0) goto L9;
    L11:
        int r6 = r18.getActionMasked();
        ArrayList r9 = r52.f4267U;
        Handler r10 = r52.f4270X;
        if (r6 != 0) goto L14;
        r10.removeCallbacksAndMessages(null);
        r9.clear();
        r52.o(r52.f4265S);
        r52.o(r52.f4266T);
    L14:
        Y r62 = r52.f4275c;
        if (r62 == null) goto L59;
        Iterator r63 = ((CopyOnWriteArrayList) r62.f1202c).iterator();
        boolean r11 = false;
    L18:
        if (r63.hasNext() == false) goto L28;
        AbstractC1302a r12 = (AbstractC1302a) r63.next();
        MotionEvent r13 = r12.f13122e;
        if (r13 == null) goto L22;
        r13.recycle();
        r12.f13122e = null;
    L22:
        MotionEvent r132 = r12.f13121d;
        if (r132 == null) goto L25;
        r12.f13122e = MotionEvent.obtain(r132);
        r12.f13121d.recycle();
        r12.f13121d = null;
    L25:
        MotionEvent r133 = MotionEvent.obtain(r18);
        r12.f13121d = r133;
        r12.f13123f = r133.getEventTime() - r12.f13121d.getDownTime();
        if (r12.a(r18) == false) goto L18;
        r11 = true;
        goto L18
    L28:
        int r64 = r18.getActionMasked();
        if (r64 != 1) goto L31;
        r52.j();
        CoreGesturesHandler r65 = r52.f4269W;
        if (r65 == null) goto L57;
        r65.notifyCoreTouchEnded();
        if (r9.isEmpty() == true) goto L54;
        r10.removeCallbacksAndMessages(null);
        D4.a r53 = r52.f4283p;
        if (r53 == null) goto L52;
        Object[] r66 = r9.toArray(new ValueAnimator[0]);
        kotlin.jvm.internal.l.e(r66, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        ValueAnimator[] r67 = (ValueAnimator[]) r66;
        ValueAnimator[] r68 = (ValueAnimator[]) Arrays.copyOf(r67, r67.length);
        kotlin.jvm.internal.l.g(r68, "cameraAnimators");
        AnimationThreadController.INSTANCE.postOnMainThread(new C0110l(5, r68, (D4.m) r53));
        Iterator r54 = r9.iterator();
    L49:
        if (r54.hasNext() == false) goto L51;
        ((ValueAnimator) r54.next()).start();
        goto L49
    L51:
        r9.clear();
        goto L54
    L52:
        kotlin.jvm.internal.l.l("cameraAnimationsPlugin");
        throw null;
    L54:
        if (r11 == true) goto L56;
        if (r42 == false) goto L3;
    L56:
        r42 = true;
        goto L5
    L57:
        kotlin.jvm.internal.l.l("coreGesturesHandler");
        throw null;
    L31:
        if (r64 != 3) goto L33;
        r9.clear();
        CoreGesturesHandler r69 = r52.f4269W;
        if (r69 == null) goto L39;
        r69.notifyCoreTouchEnded();
        r52.j();
        goto L54
    L39:
        kotlin.jvm.internal.l.l("coreGesturesHandler");
        throw null;
    L33:
        if (r64 != 5) goto L54;
        r52.j();
        goto L54
    L59:
        kotlin.jvm.internal.l.l("gesturesManager");
        throw null;
    L9:
        if (r18.getButtonState() == 1) goto L11;
        r11 = false;
        goto L54
    L61:
        return r42;
    }

    @Override // com.mapbox.maps.MapControllable
    public void queueEvent(Runnable r22, boolean r32) {
        kotlin.jvm.internal.l.g(r22, "event");
        if (r32 == false) goto L5;
        this.renderer.queueRenderEvent(r22);
        return;
    L5:
        this.renderer.queueNonRenderEvent(r22);
    }

    public final void removePlugin(String r52) {
        kotlin.jvm.internal.l.g(r52, "id");
        C4.m r02 = this.pluginRegistry;
        r02.getClass();
        LinkedHashMap r12 = r02.f1005d;
        C4.l r22 = (C4.l) r12.get(r52);
        if ((r22 instanceof C4.i) == false) goto L6;
        r02.f1006e.remove(r22);
    L17:
        if (r22 == null) goto L19;
        r22.g();
    L19:
        r12.remove(r52);
        MapboxLogger.logI("MapPluginRegistry", "Removed plugin: " + r52 + " from the Map.");
        return;
    L6:
        if ((r22 instanceof N4.c) == false) goto L9;
        r02.f1007f.remove(r22);
        goto L17
    L9:
        if ((r22 instanceof o) == false) goto L12;
        r02.g.remove(r22);
        goto L17
    L12:
        if ((r22 instanceof C4.n) == false) goto L15;
        r02.f1008h.remove(r22);
        goto L17
    L15:
        if ((r22 instanceof P4.b) == false) goto L17;
        r02.f1009i = null;
        goto L17
    }

    @Override // com.mapbox.maps.MapControllable
    public void removeRendererSetupErrorListener(RendererSetupErrorListener r42) {
        kotlin.jvm.internal.l.g(r42, "rendererSetupErrorListener");
        this.renderer.getRenderThread$maps_sdk_release().getRenderHandlerThread$maps_sdk_release().post(new c(this, r42, 1));
    }

    @Override // com.mapbox.maps.MapControllable
    public boolean removeWidget(Widget r22) {
        kotlin.jvm.internal.l.g(r22, "widget");
        boolean r23 = this.renderer.getRenderThread$maps_sdk_release().removeWidget(r22);
        if (r23 == false) goto L5;
        this.renderer.scheduleRepaint();
    L5:
        return r23;
    }

    public final void setLifecycleState$maps_sdk_release(LifecycleState r22) {
        kotlin.jvm.internal.l.g(r22, "<set-?>");
        this.lifecycleState = r22;
    }

    @Override // com.mapbox.maps.MapControllable
    public void setMaximumFps(int r22) {
        this.renderer.setMaximumFps(r22);
    }

    @Override // com.mapbox.maps.MapControllable
    public void setOnFpsChangedListener(OnFpsChangedListener r22) {
        kotlin.jvm.internal.l.g(r22, "listener");
        this.renderer.setOnFpsChangedListener(r22);
    }

    @Override // com.mapbox.maps.MapControllable
    public void setRenderThreadStatsRecorder(RenderThreadStatsRecorder r22) {
        kotlin.jvm.internal.l.g(r22, "renderThreadStatsRecorder");
        this.renderer.getRenderThread$maps_sdk_release().setRenderThreadStatsRecorder$maps_sdk_release(r22);
    }

    public final void setScreenRefreshRate$maps_sdk_release(int r22) {
        if (r22 > 0) goto L5;
        MapboxLogger.logE(TAG, "Screen refresh rate could not be <= 0! Setting max fps and fps counter will not work properly.");
        return;
    L5:
        this.renderer.getRenderThread$maps_sdk_release().setScreenRefreshRate(r22);
    }

    @Override // com.mapbox.maps.MapControllable
    public Bitmap snapshot() {
        return this.renderer.snapshot();
    }

    @Override // com.mapbox.maps.MapControllable
    public void snapshot(MapView.OnSnapshotReady r22) {
        kotlin.jvm.internal.l.g(r22, "listener");
        this.renderer.snapshot(r22);
    }

    public MapController(MapboxRenderer r42, NativeObserver r52, MapInitOptions r6, ContextMode r7, NativeMapImpl r8, MapboxMap r9, C4.m r10, StyleDataLoadedCallback r11) {
        kotlin.jvm.internal.l.g(r42, "renderer");
        kotlin.jvm.internal.l.g(r52, "nativeObserver");
        kotlin.jvm.internal.l.g(r6, "mapInitOptions");
        kotlin.jvm.internal.l.g(r8, "nativeMap");
        kotlin.jvm.internal.l.g(r9, "mapboxMap");
        kotlin.jvm.internal.l.g(r10, "pluginRegistry");
        kotlin.jvm.internal.l.g(r11, "onStyleLoadingFinishedListener");
        this.cancelableSubscriberSet = new CopyOnWriteArraySet();
        E0 r02 = F.c();
        S5.e r12 = P.f3565a;
        Q5.c r03 = F.b(AbstractC0984a.M(r02, Q5.m.f5990a.f4068d));
        C r13 = new C("MapControllerLifecycleScope");
        this.lifecycleScope = new Q5.c(r03.f5963a.plus(r13));
        this.lifecycleState = LifecycleState.STATE_STOPPED;
        this.renderer = r42;
        this.nativeObserver = r52;
        this.mapInitOptions = r6;
        this.contextMode = r7;
        this.nativeMap = r8;
        this._mapboxMap = r9;
        this.pluginRegistry = r10;
        this.cameraChangedCoalescedCallback = new C0091p(r10, 12);
        this.styleDataLoadedCallback = r11;
    }
}
