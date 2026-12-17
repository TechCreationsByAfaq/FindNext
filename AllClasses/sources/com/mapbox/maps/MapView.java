package com.mapbox.maps;

import C4.r;
import L5.D;
import L5.F;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.opengl.EGLContext;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.util.AttributeSet;
import android.view.Display;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import com.mapbox.maps.debugoptions.DebugOptionsController;
import com.mapbox.maps.debugoptions.MapViewDebugOptions;
import com.mapbox.maps.renderer.MapboxRenderer;
import com.mapbox.maps.renderer.MapboxSurfaceHolderRenderer;
import com.mapbox.maps.renderer.MapboxTextureViewRenderer;
import com.mapbox.maps.renderer.OnFpsChangedListener;
import com.mapbox.maps.renderer.RenderThreadStatsRecorder;
import com.mapbox.maps.renderer.RendererSetupErrorListener;
import com.mapbox.maps.renderer.egl.EGLCore;
import com.mapbox.maps.renderer.widget.Widget;
import com.mapbox.maps.viewannotation.ViewAnnotationManager;
import com.mapbox.maps.viewannotation.ViewAnnotationManagerImpl;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import o5.C1514n;
import o5.InterfaceC1501a;
import o5.InterfaceC1505e;
import p5.AbstractC1551q;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;
import u5.InterfaceC1785e;

/* loaded from: classes.dex */
public class MapView extends FrameLayout implements L4.e, MapControllable {
    public static final Companion Companion = null;
    public static final /* synthetic */ int DEFAULT_ANTIALIASING_SAMPLE_COUNT = 1;
    public static final /* synthetic */ int DEFAULT_FPS = 60;
    private static final String TAG = "MapView";
    private final InterfaceC1505e debugOptionsControllerDelegate;
    private List<MotionEvent> interceptedViewAnnotationEvents;
    private MapController mapController;
    private final InterfaceC1505e touchSlop$delegate;
    private final InterfaceC1505e viewAnnotationManagerDelegate;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f r12) {
            this();
        }

        public final /* synthetic */ MapView invoke$maps_sdk_release(Context r32, AttributeSet r42, MapController r52) {
            kotlin.jvm.internal.l.g(r32, "context");
            kotlin.jvm.internal.l.g(r52, "mapController");
            return new MapView(r32, r42, r52, null);
        }

        public final boolean isRenderingSupported() {
            boolean r12 = false;
            int r22 = 1;
            EGLContext r32 = null;
            String r42 = "";
            EGLCore r7 = new EGLCore(r12, r22, r32, r42, 4, null);
            boolean r02 = r7.prepareEgl();
            r7.release();
            return r02;
        }

        public final boolean isTerrainRenderingSupported() {
            EGLCore r7 = new EGLCore(false, 1, null, "", 4, null);
            boolean r02 = r7.prepareEgl();
            EGLSurface r22 = r7.createOffscreenSurface(1, 1);
            r7.makeCurrent(r22);
            IntBuffer r32 = IntBuffer.allocate(1);
            GLES20.glGetIntegerv(35660, r32);
            r32.rewind();
            if (r32.get() <= 0) goto L5;
            boolean r33 = true;
        L6:
            r7.releaseSurface(r22);
            r7.release();
            if (r02 == false) goto L11;
            if (r33 == false) goto L11;
            return true;
        L11:
            return false;
        L5:
            r33 = false;
            goto L6
        }

        private Companion() {
        }
    }

    public interface OnSnapshotReady {
        void onSnapshotReady(Bitmap r12);
    }

    /* renamed from: com.mapbox.maps.MapView$onInterceptTouchEvent$2, reason: invalid class name */
    public static final class AnonymousClass2 extends kotlin.jvm.internal.m implements B5.c {
        final /* synthetic */ int $upPointerId;

        public AnonymousClass2(int r12) {
            this.$upPointerId = r12;
            super(1);
        }

        @Override // B5.c
        public /* bridge */ /* synthetic */ Object invoke(Object r12) {
            return invoke((MotionEvent) r12);
        }

        public final Boolean invoke(MotionEvent r32) {
            kotlin.jvm.internal.l.g(r32, "it");
            if (this.$upPointerId != r32.getPointerId(r32.getActionIndex())) goto L5;
            boolean r33 = true;
        L7:
            return Boolean.valueOf(r33);
        L5:
            r33 = false;
            goto L7
        }
    }

    @InterfaceC1785e(c = "com.mapbox.maps.MapView$onStart$1", f = "MapView.kt", l = {236}, m = "invokeSuspend")
    /* renamed from: com.mapbox.maps.MapView$onStart$1, reason: invalid class name */
    public static final class AnonymousClass1 extends AbstractC1789i implements B5.e {
        int label;
        final /* synthetic */ MapView this$0;

        @InterfaceC1785e(c = "com.mapbox.maps.MapView$onStart$1$1", f = "MapView.kt", l = {}, m = "invokeSuspend")
        /* renamed from: com.mapbox.maps.MapView$onStart$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C00011 extends AbstractC1789i implements B5.c {
            int label;
            final /* synthetic */ MapView this$0;

            public C00011(MapView r12, InterfaceC1690d r22) {
                this.this$0 = r12;
                super(1, r22);
            }

            @Override // u5.AbstractC1781a
            public final InterfaceC1690d create(InterfaceC1690d r32) {
                return new C00011(this.this$0, r32);
            }

            @Override // B5.c
            public /* bridge */ /* synthetic */ Object invoke(Object r12) {
                return invoke((InterfaceC1690d) r12);
            }

            @Override // u5.AbstractC1781a
            public final Object invokeSuspend(Object r22) {
                EnumC1740a r02 = EnumC1740a.f15587a;
                if (this.label != 0) goto L11;
                K2.h.R(r22);
                Display r23 = this.this$0.getDisplay();
                if (r23 == null) goto L7;
                int r24 = (int) r23.getRefreshRate();
            L9:
                return new Integer(r24);
            L7:
                r24 = 60;
                goto L9
            L11:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(InterfaceC1690d r22) {
                return ((C00011) create(r22)).invokeSuspend(C1514n.f14137a);
            }
        }

        /* renamed from: com.mapbox.maps.MapView$onStart$1$2, reason: invalid class name */
        public static final class AnonymousClass2 extends kotlin.jvm.internal.m implements B5.c {
            final /* synthetic */ MapView this$0;

            public AnonymousClass2(MapView r12) {
                this.this$0 = r12;
                super(1);
            }

            @Override // B5.c
            public /* bridge */ /* synthetic */ Object invoke(Object r12) {
                invoke(((Number) r12).intValue());
                return C1514n.f14137a;
            }

            public final void invoke(int r22) {
                this.this$0.getMapController$maps_sdk_release().setScreenRefreshRate$maps_sdk_release(r22);
            }
        }

        public AnonymousClass1(MapView r12, InterfaceC1690d r22) {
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
            C00011 r7 = new C00011(this.this$0, null);
            AnonymousClass2 r8 = new AnonymousClass2(this.this$0);
            this.label = 1;
            if (UtilsKt.safeSystemCallWithCallback$default(0, r32, MapView.TAG, null, null, r7, r8, this, 25, null) != r02) goto L12;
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

    /* JADX WARN: Multi-variable type inference failed */
    public MapView(Context r32) {
        kotlin.jvm.internal.l.g(r32, "context");
        this(r32, null, 2, 0 == true ? 1 : 0);
    }

    private final DebugOptionsController getDebugOptionsController() {
        return (DebugOptionsController) this.debugOptionsControllerDelegate.getValue();
    }

    private static Object getDebugOptionsController$delegate(MapView r02) {
        return r02.debugOptionsControllerDelegate;
    }

    private final int getTouchSlop() {
        return ((Number) this.touchSlop$delegate.getValue()).intValue();
    }

    private static Object getViewAnnotationManager$delegate(MapView r02) {
        return r02.viewAnnotationManagerDelegate;
    }

    private final boolean hypot(MotionEvent r8, MotionEvent r9, int r10) {
        int r02 = r9.getPointerCount();
        int r22 = 0;
    L3:
        if (r22 >= r02) goto L13;
        int r32 = r9.getPointerId(r22);
        int r42 = r8.findPointerIndex(r32);
        int r33 = r9.findPointerIndex(r32);
        if (r42 == (-1)) goto L12;
        if (r33 == (-1)) goto L12;
        if (((float) Math.hypot(r8.getX(r42) - r9.getX(r33), r8.getY(r42) - r9.getY(r33))) <= r10) goto L12;
        return true;
    L12:
        r22 = r22 + 1;
        goto L3
    L13:
        return false;
    }

    public static final boolean isRenderingSupported() {
        return Companion.isRenderingSupported();
    }

    public static final boolean isTerrainRenderingSupported() {
        return Companion.isTerrainRenderingSupported();
    }

    @Override // com.mapbox.maps.MapControllable
    public void addRendererSetupErrorListener(RendererSetupErrorListener r22) {
        kotlin.jvm.internal.l.g(r22, "rendererSetupErrorListener");
        getMapController$maps_sdk_release().addRendererSetupErrorListener(r22);
    }

    @Override // com.mapbox.maps.MapControllable
    public void addWidget(Widget r22) {
        kotlin.jvm.internal.l.g(r22, "widget");
        getMapController$maps_sdk_release().addWidget(r22);
    }

    public final void createPlugin(r r22) {
        kotlin.jvm.internal.l.g(r22, "plugin");
        getMapController$maps_sdk_release().createPlugin(this, r22);
    }

    public final Set<MapViewDebugOptions> getDebugOptions() {
        return getDebugOptionsController().getOptions();
    }

    public final /* synthetic */ MapController getMapController$maps_sdk_release() {
        MapController r02 = this.mapController;
        if (r02 == null) goto L5;
        return r02;
    L5:
        kotlin.jvm.internal.l.l("mapController");
        throw null;
    }

    @Override // com.mapbox.maps.MapControllable
    public MapboxMap getMapboxMap() {
        return getMapController$maps_sdk_release().getMapboxMap();
    }

    @InterfaceC1501a
    public final /* synthetic */ MapboxMap getMapboxMapDeprecated() {
        return getMapboxMap();
    }

    @Override // L4.e
    public <T extends C4.l> T getPlugin(String r22) {
        kotlin.jvm.internal.l.g(r22, "id");
        return (T) getMapController$maps_sdk_release().getPlugin(r22);
    }

    public final ViewAnnotationManager getViewAnnotationManager() {
        return (ViewAnnotationManager) this.viewAnnotationManagerDelegate.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isInEditMode() == true) goto L6;
        getMapController$maps_sdk_release().onAttachedToWindow$maps_sdk_release(this);
        return;
    }

    @Override // com.mapbox.maps.MapboxLifecycleObserver
    public void onDestroy() {
        if (this.viewAnnotationManagerDelegate.a() == false) goto L5;
        ViewAnnotationManager r02 = getViewAnnotationManager();
        kotlin.jvm.internal.l.e(r02, "null cannot be cast to non-null type com.mapbox.maps.viewannotation.ViewAnnotationManagerImpl");
        ((ViewAnnotationManagerImpl) r02).destroy();
    L5:
        getMapController$maps_sdk_release().onDestroy();
    }

    @Override // android.view.View, com.mapbox.maps.MapControllable
    public boolean onGenericMotionEvent(MotionEvent r22) {
        kotlin.jvm.internal.l.g(r22, "event");
        if (getMapController$maps_sdk_release().onGenericMotionEvent(r22) == false) goto L5;
    L8:
        return true;
    L5:
        if (super.onGenericMotionEvent(r22) == true) goto L8;
        return false;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent r6) {
        kotlin.jvm.internal.l.g(r6, "event");
        int r02 = r6.getActionMasked();
        if (r02 != 0) goto L5;
    L30:
        List<MotionEvent> r03 = this.interceptedViewAnnotationEvents;
        MotionEvent r62 = MotionEvent.obtain(r6);
        kotlin.jvm.internal.l.f(r62, "obtain(event)");
        r03.add(r62);
        return false;
    L5:
        if (r02 != 1) goto L7;
    L28:
        this.interceptedViewAnnotationEvents.clear();
        return false;
    L7:
        if (r02 != 2) goto L9;
        List<MotionEvent> r04 = this.interceptedViewAnnotationEvents;
        if ((r04 instanceof Collection) == true) goto L20;
    L22:
        Iterator<T> r05 = r04.iterator();
    L24:
        if (r05.hasNext() == false) goto L38;
        if (hypot((MotionEvent) r05.next(), r6, getTouchSlop()) == false) goto L24;
        return true;
    L38:
        return false;
    L20:
        if (r04.isEmpty() == false) goto L22;
        return false;
    L9:
        if (r02 == 3) goto L28;
        if (r02 == 5) goto L30;
        if (r02 != 6) goto L36;
        int r63 = r6.getPointerId(r6.getActionIndex());
        AbstractC1551q.n0(this.interceptedViewAnnotationEvents, new AnonymousClass2(r63));
        return false;
    L36:
        return false;
    }

    @Override // com.mapbox.maps.MapboxLifecycleObserver
    public void onLowMemory() {
        getMapController$maps_sdk_release().onLowMemory();
    }

    @Override // com.mapbox.maps.MapboxLifecycleObserver
    public void onResume() {
        getMapController$maps_sdk_release().onResume();
    }

    @Override // android.view.View
    public void onSizeChanged(int r12, int r22, int r32, int r42) {
        super.onSizeChanged(r12, r22, r32, r42);
        if (r12 != r32) goto L5;
        if (r22 != r42) goto L5;
        return;
    L5:
        onSizeChanged(r12, r22);
    }

    @Override // com.mapbox.maps.MapboxLifecycleObserver
    public void onStart() {
        getMapController$maps_sdk_release().setScreenRefreshRate$maps_sdk_release(60);
        F.x(getMapController$maps_sdk_release().getLifecycleScope$maps_sdk_release(), null, new AnonymousClass1(this, null), 3);
        getMapController$maps_sdk_release().onStart();
        if (this.debugOptionsControllerDelegate.a() == false) goto L6;
        getDebugOptionsController().setStarted(true);
        return;
    }

    @Override // com.mapbox.maps.MapboxLifecycleObserver
    public void onStop() {
        getMapController$maps_sdk_release().onStop();
        if (this.debugOptionsControllerDelegate.a() == false) goto L6;
        getDebugOptionsController().setStarted(false);
        return;
    }

    @Override // android.view.View, com.mapbox.maps.MapControllable
    public boolean onTouchEvent(MotionEvent r8) {
        kotlin.jvm.internal.l.g(r8, "event");
        if (this.interceptedViewAnnotationEvents.isEmpty() == true) goto L25;
        List<MotionEvent> r02 = this.interceptedViewAnnotationEvents;
        if ((r02 instanceof Collection) == true) goto L7;
    L9:
        Iterator<T> r03 = r02.iterator();
    L11:
        if (r03.hasNext() == false) goto L15;
        if (((MotionEvent) r03.next()).getEventTime() != r8.getEventTime()) goto L11;
    L15:
        Iterator<T> r04 = this.interceptedViewAnnotationEvents.iterator();
        boolean r32 = false;
    L17:
        if (r04.hasNext() == false) goto L26;
        MotionEvent r42 = (MotionEvent) r04.next();
        if (getMapController$maps_sdk_release().onTouchEvent(r42) == true) goto L23;
        if (r32 == true) goto L23;
        r32 = false;
    L24:
        r42.recycle();
    L23:
        r32 = true;
    L26:
        this.interceptedViewAnnotationEvents.clear();
        if (getMapController$maps_sdk_release().onTouchEvent(r8) == true) goto L38;
        if (r32 == false) goto L31;
        return true;
    L31:
        return false;
    L38:
        return true;
    L7:
        if (r02.isEmpty() == false) goto L9;
    L25:
        r32 = false;
        goto L26
    }

    public final /* synthetic */ MapInitOptions parseTypedArray$maps_sdk_release(Context r18, AttributeSet r19) {
        kotlin.jvm.internal.l.g(r18, "context");
        TypedArray r13 = r18.obtainStyledAttributes(r19, R.styleable.mapbox_MapView, 0, 0);
        kotlin.jvm.internal.l.f(r13, "context.obtainStyledAttr…ble.mapbox_MapView, 0, 0)");
        MapOptions r32 = MapAttributeParser.INSTANCE.parseMapOptions(r13, r18.getResources().getDisplayMetrics().density);     // Catch: Throwable -> L10
        CameraOptions r14 = CameraAttributeParser.parseCameraOptions$default(CameraAttributeParser.INSTANCE, r13, 0.0f, 2, null);     // Catch: Throwable -> L10
        if (r13.getInt(R.styleable.mapbox_MapView_mapbox_mapSurface, 0) == 0) goto L6;
        boolean r15 = true;
    L7:
        String r12 = r13.getString(R.styleable.mapbox_MapView_mapbox_styleUri);     // Catch: Throwable -> L10
        if (r12 != null) goto L12;
        r12 = Style.STANDARD;
    L12:
        int r9 = r13.getInteger(R.styleable.mapbox_MapView_mapbox_mapAntialiasingSampleCount, 1);     // Catch: Throwable -> L10
        String r22 = r13.getString(R.styleable.mapbox_MapView_mapbox_mapName);     // Catch: Throwable -> L10
        if (r22 != null) goto L15;
        r22 = "";
    L15:
        String r10 = r22;
        if (r12.length() != 0) goto L18;
        String r7 = null;
    L19:
        MapInitOptions r122 = new MapInitOptions(r18, r32, null, null, false, r7, r19, r9, r10, 28, null);     // Catch: Throwable -> L10
        r122.setCameraOptions(r14);     // Catch: Throwable -> L10
        r122.setTextureView(r15);     // Catch: Throwable -> L10
        r13.recycle();
        return r122;
    L18:
        r7 = r12;
        goto L19
    L6:
        r15 = false;
    L10:
        th = move-exception;
        r13.recycle();
        throw th;
    }

    @Override // com.mapbox.maps.MapControllable
    public void queueEvent(Runnable r22, boolean r32) {
        kotlin.jvm.internal.l.g(r22, "event");
        getMapController$maps_sdk_release().queueEvent(r22, r32);
    }

    public final void removePlugin(String r22) {
        kotlin.jvm.internal.l.g(r22, "id");
        getMapController$maps_sdk_release().removePlugin(r22);
    }

    @Override // com.mapbox.maps.MapControllable
    public void removeRendererSetupErrorListener(RendererSetupErrorListener r22) {
        kotlin.jvm.internal.l.g(r22, "rendererSetupErrorListener");
        getMapController$maps_sdk_release().removeRendererSetupErrorListener(r22);
    }

    @Override // com.mapbox.maps.MapControllable
    public boolean removeWidget(Widget r22) {
        kotlin.jvm.internal.l.g(r22, "widget");
        return getMapController$maps_sdk_release().removeWidget(r22);
    }

    public final void scheduleThreadServiceTypeReset() {
        getMapController$maps_sdk_release().getRenderer$maps_sdk_release().getRenderThread$maps_sdk_release().scheduleThreadServiceTypeReset();
    }

    public final void setDebugOptions(Set<MapViewDebugOptions> r22) {
        kotlin.jvm.internal.l.g(r22, "value");
        getDebugOptionsController().setOptions(r22);
    }

    @Override // com.mapbox.maps.MapControllable
    public void setMaximumFps(int r22) {
        getMapController$maps_sdk_release().setMaximumFps(r22);
    }

    @Override // com.mapbox.maps.MapControllable
    public void setOnFpsChangedListener(OnFpsChangedListener r22) {
        kotlin.jvm.internal.l.g(r22, "listener");
        getMapController$maps_sdk_release().setOnFpsChangedListener(r22);
    }

    @Override // com.mapbox.maps.MapControllable
    public void setRenderThreadStatsRecorder(RenderThreadStatsRecorder r22) {
        kotlin.jvm.internal.l.g(r22, "renderThreadStatsRecorder");
        getMapController$maps_sdk_release().setRenderThreadStatsRecorder(r22);
    }

    public final void setSnapshotLegacyMode(boolean r22) {
        getMapController$maps_sdk_release().getRenderer$maps_sdk_release().setSnapshotLegacyModeEnabled$maps_sdk_release(r22);
    }

    @Override // com.mapbox.maps.MapControllable
    public Bitmap snapshot() {
        return getMapController$maps_sdk_release().snapshot();
    }

    public /* synthetic */ MapView(Context r12, AttributeSet r22, MapController r32, kotlin.jvm.internal.f r42) {
        this(r12, r22, r32);
    }

    @Override // com.mapbox.maps.MapControllable
    public void snapshot(OnSnapshotReady r22) {
        kotlin.jvm.internal.l.g(r22, "listener");
        getMapController$maps_sdk_release().snapshot(r22);
    }

    public MapView(Context r8, MapInitOptions r9) {
        kotlin.jvm.internal.l.g(r8, "context");
        kotlin.jvm.internal.l.g(r9, "mapInitOptions");
        this(r8, null, 0, 0, r9);
    }

    @Override // com.mapbox.maps.MapControllable
    public void onSizeChanged(int r22, int r32) {
        if (isInEditMode() == true) goto L6;
        getMapController$maps_sdk_release().onSizeChanged(r22, r32);
        return;
    }

    public /* synthetic */ MapView(Context r14, MapInitOptions r15, int r16, kotlin.jvm.internal.f r17) {
        if ((r16 & 2) == 0) goto L5;
        MapOptions r32 = null;
        List r42 = null;
        CameraOptions r52 = null;
        boolean r6 = false;
        String r7 = null;
        AttributeSet r8 = null;
        int r9 = 0;
        String r10 = null;
        MapInitOptions r02 = new MapInitOptions(r14, r32, r42, r52, r6, r7, r8, r9, r10, 510, null);
    L6:
        this(r14, r02);
        return;
    L5:
        r02 = r15;
        goto L6
    }

    public MapView(Context r22, AttributeSet r32) {
        kotlin.jvm.internal.l.g(r22, "context");
        this(r22, r32, 0);
    }

    public MapView(Context r8, AttributeSet r9, int r10) {
        kotlin.jvm.internal.l.g(r8, "context");
        this(r8, r9, r10, 0, null);
    }

    private MapView(Context r17, AttributeSet r18, int r19, int r20, MapInitOptions r21) {
        super(r17, r18, r19, r20);
        this.debugOptionsControllerDelegate = I2.b.L(new MapView$debugOptionsControllerDelegate$1(this));
        this.interceptedViewAnnotationEvents = new ArrayList();
        this.touchSlop$delegate = I2.b.L(new MapView$touchSlop$2(this));
        this.viewAnnotationManagerDelegate = I2.b.L(new MapView$viewAnnotationManagerDelegate$1(this));
        if (r18 == null) goto L5;
        MapInitOptions r15 = parseTypedArray$maps_sdk_release(r17, r18);
    L9:
        if (isInEditMode() == false) goto L12;
        return;
    L12:
        if (r15.getTextureView() == false) goto L14;
        View r12 = new TextureView(r17, r18);
    L15:
        ContextMode r22 = r15.getMapOptions().getContextMode();
        if (r22 != null) goto L18;
        r22 = ContextMode.UNIQUE;
    L18:
        kotlin.jvm.internal.l.f(r22, "resolvedMapInitOptions.m…ode ?: ContextMode.UNIQUE");
        if ((r12 instanceof SurfaceView) == false) goto L22;
        SurfaceHolder r52 = ((SurfaceView) r12).getHolder();
        kotlin.jvm.internal.l.f(r52, "view.holder");
        MapboxRenderer r42 = new MapboxSurfaceHolderRenderer(r52, r15.getAntialiasingSampleCount(), r22, r15.getMapName());
    L24:
        this.mapController = new MapController(r42, r15);
        addView(r12, 0);
        getMapController$maps_sdk_release().initializePlugins(r15, this);
        return;
    L22:
        if ((r12 instanceof TextureView) == false) goto L27;
        r42 = new MapboxTextureViewRenderer((TextureView) r12, r15.getAntialiasingSampleCount(), r22, r15.getMapName());
        goto L24
    L27:
        throw new IllegalArgumentException("Provided view has to be a texture or a surface.");
    L14:
        r12 = new SurfaceView(r17, r18);
        goto L15
    L5:
        if (r21 != null) goto L7;
        MapOptions r32 = null;
        List r43 = null;
        CameraOptions r53 = null;
        boolean r6 = false;
        String r7 = null;
        AttributeSet r8 = null;
        r15 = new MapInitOptions(r17, r32, r43, r53, r6, r7, r8, 0, null, 510, null);
        goto L9
    L7:
        r15 = r21;
        goto L9
    }

    private MapView(Context r22, AttributeSet r32, MapController r42) {
        super(r22, r32, 0, 0);
        this.debugOptionsControllerDelegate = I2.b.L(new MapView$debugOptionsControllerDelegate$1(this));
        this.interceptedViewAnnotationEvents = new ArrayList();
        this.touchSlop$delegate = I2.b.L(new MapView$touchSlop$2(this));
        this.viewAnnotationManagerDelegate = I2.b.L(new MapView$viewAnnotationManagerDelegate$1(this));
        this.mapController = r42;
    }
}
