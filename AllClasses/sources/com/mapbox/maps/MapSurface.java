package com.mapbox.maps;

import L5.D;
import L5.F;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.Display;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.WindowManager;
import com.mapbox.maps.MapControllable;
import com.mapbox.maps.MapView;
import com.mapbox.maps.renderer.MapboxSurfaceRenderer;
import com.mapbox.maps.renderer.OnFpsChangedListener;
import com.mapbox.maps.renderer.RenderThreadStatsRecorder;
import com.mapbox.maps.renderer.RendererSetupErrorListener;
import com.mapbox.maps.renderer.widget.Widget;
import o5.C1514n;
import o5.InterfaceC1501a;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;
import u5.InterfaceC1785e;

/* loaded from: classes.dex */
public final class MapSurface implements L4.e, MapControllable {
    private static final Companion Companion = null;

    @Deprecated
    private static final String TAG = "MapSurface";
    private final Context context;
    private final MapController mapController;
    private final MapInitOptions mapInitOptions;
    private final MapboxSurfaceRenderer renderer;
    private final Surface surface;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f r12) {
            this();
        }

        private Companion() {
        }
    }

    @InterfaceC1785e(c = "com.mapbox.maps.MapSurface$surfaceCreated$1", f = "MapSurface.kt", l = {94}, m = "invokeSuspend")
    /* renamed from: com.mapbox.maps.MapSurface$surfaceCreated$1, reason: invalid class name */
    public static final class AnonymousClass1 extends AbstractC1789i implements B5.e {
        int label;
        final /* synthetic */ MapSurface this$0;

        @InterfaceC1785e(c = "com.mapbox.maps.MapSurface$surfaceCreated$1$1", f = "MapSurface.kt", l = {}, m = "invokeSuspend")
        /* renamed from: com.mapbox.maps.MapSurface$surfaceCreated$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C00001 extends AbstractC1789i implements B5.c {
            int label;
            final /* synthetic */ MapSurface this$0;

            public C00001(MapSurface r12, InterfaceC1690d r22) {
                this.this$0 = r12;
                super(1, r22);
            }

            @Override // u5.AbstractC1781a
            public final InterfaceC1690d create(InterfaceC1690d r32) {
                return new C00001(this.this$0, r32);
            }

            @Override // B5.c
            public /* bridge */ /* synthetic */ Object invoke(Object r12) {
                return invoke((InterfaceC1690d) r12);
            }

            @Override // u5.AbstractC1781a
            public final Object invokeSuspend(Object r22) {
                EnumC1740a r02 = EnumC1740a.f15587a;
                if (this.label != 0) goto L13;
                K2.h.R(r22);
                WindowManager r23 = (WindowManager) MapSurface.access$getContext$p(this.this$0).getSystemService("window");
                if (r23 == null) goto L9;
                Display r24 = r23.getDefaultDisplay();
                if (r24 == null) goto L9;
                int r25 = (int) r24.getRefreshRate();
            L11:
                return new Integer(r25);
            L9:
                r25 = 60;
                goto L11
            L13:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(InterfaceC1690d r22) {
                return ((C00001) create(r22)).invokeSuspend(C1514n.f14137a);
            }
        }

        /* renamed from: com.mapbox.maps.MapSurface$surfaceCreated$1$2, reason: invalid class name */
        public static final class AnonymousClass2 extends kotlin.jvm.internal.m implements B5.c {
            final /* synthetic */ MapSurface this$0;

            public AnonymousClass2(MapSurface r12) {
                this.this$0 = r12;
                super(1);
            }

            @Override // B5.c
            public /* bridge */ /* synthetic */ Object invoke(Object r12) {
                invoke(((Number) r12).intValue());
                return C1514n.f14137a;
            }

            public final void invoke(int r22) {
                MapSurface.access$getMapController$p(this.this$0).setScreenRefreshRate$maps_sdk_release(r22);
            }
        }

        public AnonymousClass1(MapSurface r12, InterfaceC1690d r22) {
            this.this$0 = r12;
            super(2, r22);
        }

        @Override // u5.AbstractC1781a
        public final InterfaceC1690d create(Object r22, InterfaceC1690d r32) {
            return new AnonymousClass1(this.this$0, r32);
        }

        public final Object invoke(D r12, InterfaceC1690d r22) {
            return ((AnonymousClass1) create(r12, r22)).invokeSuspend(C1514n.f14137a);
        }

        @Override // u5.AbstractC1781a
        public final Object invokeSuspend(Object r13) {
            EnumC1740a r02 = EnumC1740a.f15587a;
            int r12 = this.label;
            if (r12 == 0) goto L8;
            if (r12 != 1) goto L7;
            K2.h.R(r13);
        L12:
            return C1514n.f14137a;
        L7:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L8:
            K2.h.R(r13);
            Integer r32 = new Integer(60);
            C00001 r7 = new C00001(this.this$0, null);
            AnonymousClass2 r8 = new AnonymousClass2(this.this$0);
            this.label = 1;
            if (UtilsKt.safeSystemCallWithCallback$default(0, r32, MapSurface.TAG, null, null, r7, r8, this, 25, null) != r02) goto L12;
            return r02;
        }

        @Override // B5.e
        public /* bridge */ /* synthetic */ Object invoke(Object r12, Object r22) {
            return invoke((D) r12, (InterfaceC1690d) r22);
        }
    }

    static {
        Companion = new Companion(null);
    }

    public MapSurface(Context r8, Surface r9) {
        kotlin.jvm.internal.l.g(r8, "context");
        kotlin.jvm.internal.l.g(r9, "surface");
        MapInitOptions r42 = null;
        this(r8, r9, r42, 4, null);
    }

    public static final /* synthetic */ Context access$getContext$p(MapSurface r02) {
        return r02.context;
    }

    public static final /* synthetic */ MapController access$getMapController$p(MapSurface r02) {
        return r02.mapController;
    }

    @Override // com.mapbox.maps.MapControllable
    public void addRendererSetupErrorListener(RendererSetupErrorListener r22) {
        kotlin.jvm.internal.l.g(r22, "rendererSetupErrorListener");
        this.mapController.addRendererSetupErrorListener(r22);
    }

    @Override // com.mapbox.maps.MapControllable
    public void addWidget(Widget r22) {
        kotlin.jvm.internal.l.g(r22, "widget");
        this.mapController.addWidget(r22);
    }

    @Override // com.mapbox.maps.MapControllable
    public MapboxMap getMapboxMap() {
        return this.mapController.getMapboxMap();
    }

    @InterfaceC1501a
    public final /* synthetic */ MapboxMap getMapboxMapDeprecated() {
        return getMapboxMap();
    }

    @Override // L4.e
    public <T extends C4.l> T getPlugin(String r22) {
        kotlin.jvm.internal.l.g(r22, "id");
        return (T) this.mapController.getPlugin(r22);
    }

    public final Surface getSurface() {
        return this.surface;
    }

    @Override // com.mapbox.maps.MapboxLifecycleObserver
    public void onDestroy() {
        this.mapController.onDestroy();
    }

    @Override // com.mapbox.maps.MapControllable
    public boolean onGenericMotionEvent(MotionEvent r22) {
        kotlin.jvm.internal.l.g(r22, "event");
        return this.mapController.onGenericMotionEvent(r22);
    }

    @Override // com.mapbox.maps.MapboxLifecycleObserver
    public void onLowMemory() {
        this.mapController.onLowMemory();
    }

    @Override // com.mapbox.maps.MapboxLifecycleObserver
    public void onResume() {
        this.mapController.onResume();
    }

    @Override // com.mapbox.maps.MapControllable
    public void onSizeChanged(int r22, int r32) {
        this.mapController.onSizeChanged(r22, r32);
    }

    @Override // com.mapbox.maps.MapboxLifecycleObserver
    public void onStart() {
        this.mapController.onStart();
    }

    @Override // com.mapbox.maps.MapboxLifecycleObserver
    public void onStop() {
        this.mapController.onStop();
    }

    @Override // com.mapbox.maps.MapControllable
    public boolean onTouchEvent(MotionEvent r22) {
        kotlin.jvm.internal.l.g(r22, "event");
        return this.mapController.onTouchEvent(r22);
    }

    @Override // com.mapbox.maps.MapControllable
    public void queueEvent(Runnable r42, boolean r52) {
        kotlin.jvm.internal.l.g(r42, "event");
        MapControllable.DefaultImpls.queueEvent$default(this.mapController, r42, false, 2, null);
    }

    @Override // com.mapbox.maps.MapControllable
    public void removeRendererSetupErrorListener(RendererSetupErrorListener r22) {
        kotlin.jvm.internal.l.g(r22, "rendererSetupErrorListener");
        this.mapController.removeRendererSetupErrorListener(r22);
    }

    @Override // com.mapbox.maps.MapControllable
    public boolean removeWidget(Widget r22) {
        kotlin.jvm.internal.l.g(r22, "widget");
        return this.mapController.removeWidget(r22);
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
        this.mapController.setRenderThreadStatsRecorder(r22);
    }

    @Override // com.mapbox.maps.MapControllable
    public Bitmap snapshot() {
        return this.mapController.snapshot();
    }

    public final void surfaceChanged(int r32, int r42) {
        this.renderer.surfaceChanged(this.surface, r32, r42);
        onSizeChanged(r32, r42);
    }

    public final void surfaceCreated() {
        this.renderer.surfaceCreated();
        this.mapController.setScreenRefreshRate$maps_sdk_release(60);
        F.x(this.mapController.getLifecycleScope$maps_sdk_release(), null, new AnonymousClass1(this, null), 3);
    }

    public final void surfaceDestroyed() {
        this.renderer.surfaceDestroyed();
    }

    public /* synthetic */ MapSurface(Context r14, Surface r15, MapInitOptions r16, int r17, kotlin.jvm.internal.f r18) {
        if ((r17 & 4) == 0) goto L5;
        MapInitOptions r02 = new MapInitOptions(r14, null, null, null, false, null, null, 0, null, 510, null);
    L6:
        this(r14, r15, r02);
        return;
    L5:
        r02 = r16;
        goto L6
    }

    @Override // com.mapbox.maps.MapControllable
    public void snapshot(MapView.OnSnapshotReady r22) {
        kotlin.jvm.internal.l.g(r22, "listener");
        this.mapController.snapshot(r22);
    }

    public MapSurface(Context r32, Surface r42, MapInitOptions r52) {
        kotlin.jvm.internal.l.g(r32, "context");
        kotlin.jvm.internal.l.g(r42, "surface");
        kotlin.jvm.internal.l.g(r52, "mapInitOptions");
        this.context = r32;
        this.surface = r42;
        this.mapInitOptions = r52;
        int r43 = r52.getAntialiasingSampleCount();
        ContextMode r02 = r52.getMapOptions().getContextMode();
        if (r02 != null) goto L5;
        r02 = ContextMode.UNIQUE;
    L5:
        kotlin.jvm.internal.l.f(r02, "mapInitOptions.mapOption…ode ?: ContextMode.UNIQUE");
        MapboxSurfaceRenderer r33 = new MapboxSurfaceRenderer(r43, r02, r52.getMapName());
        this.renderer = r33;
        MapController r44 = new MapController(r33, r52);
        MapController.initializePlugins$default(r44, r52, null, 2, null);
        this.mapController = r44;
    }

    public MapSurface(Context r22, Surface r32, MapInitOptions r42, MapboxSurfaceRenderer r52, MapController r6) {
        kotlin.jvm.internal.l.g(r22, "context");
        kotlin.jvm.internal.l.g(r32, "surface");
        kotlin.jvm.internal.l.g(r42, "mapInitOptions");
        kotlin.jvm.internal.l.g(r52, "renderer");
        kotlin.jvm.internal.l.g(r6, "mapController");
        this.context = r22;
        this.surface = r32;
        this.mapInitOptions = r42;
        this.renderer = r52;
        this.mapController = r6;
    }
}
