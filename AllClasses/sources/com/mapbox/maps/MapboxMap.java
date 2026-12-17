package com.mapbox.maps;

import B3.C0091p;
import B3.E;
import S0.r;
import android.graphics.RectF;
import android.os.Handler;
import android.webkit.URLUtil;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.None;
import com.mapbox.bindgen.Value;
import com.mapbox.common.Cancelable;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.Geometry;
import com.mapbox.geojson.Point;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.Style;
import com.mapbox.maps.TransitionOptions;
import com.mapbox.maps.interactions.FeatureState;
import com.mapbox.maps.interactions.FeatureStateCallback;
import com.mapbox.maps.interactions.FeatureStateKey;
import com.mapbox.maps.interactions.FeaturesetFeature;
import com.mapbox.maps.interactions.QueryRenderedFeaturesetFeaturesCallback;
import com.mapbox.maps.interactions.TypedFeaturesetDescriptor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import o5.C1507g;
import o5.C1514n;
import o5.InterfaceC1501a;
import p5.AbstractC1545k;
import p5.AbstractC1546l;
import p5.AbstractC1547m;
import p5.AbstractC1557w;
import r4.C1669b;
import r4.InterfaceC1668a;
import t4.AbstractC1739a;
import u4.AbstractC1780b;

/* loaded from: classes.dex */
public final class MapboxMap extends MapboxStyleManager implements L4.g, L4.f, L4.b, L4.d, L4.a, L4.c {
    public static final Companion Companion = null;
    public static final /* synthetic */ String QFE_CHILDREN = "children";
    public static final /* synthetic */ long QFE_DEFAULT_LIMIT = 10;
    public static final /* synthetic */ long QFE_DEFAULT_OFFSET = 0;
    public static final /* synthetic */ String QFE_EXPANSION_ZOOM = "expansion-zoom";
    public static final /* synthetic */ String QFE_LEAVES = "leaves";
    public static final /* synthetic */ String QFE_LIMIT = "limit";
    public static final /* synthetic */ String QFE_OFFSET = "offset";
    public static final /* synthetic */ String QFE_SUPER_CLUSTER = "supercluster";
    private static final String TAG = "Mbgl-MapboxMap";
    private D4.a cameraAnimationsPlugin;
    private N4.c gesturesPlugin;
    private final List<Cancelable> interactions;
    private boolean isMapValid;
    private boolean isStyleLoadInitiated;
    private final NativeMapImpl nativeMap;
    private final NativeObserver nativeObserver;
    private boolean performanceCollectionStatisticsStarted;
    private Handler renderHandler;
    private Style style;
    private final StyleObserver styleObserver;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f r12) {
            this();
        }

        public static final /* synthetic */ List access$calculateBoundingBox(Companion r02, List r12) {
            return r02.calculateBoundingBox(r12);
        }

        private final List<Point> calculateBoundingBox(List<Point> r15) {
            if (r15.size() > 2) goto L5;
            return r15;
        L5:
            Iterator<Point> r152 = r15.iterator();
            double r22 = Double.NEGATIVE_INFINITY;
            double r6 = Double.POSITIVE_INFINITY;
            double r8 = Double.POSITIVE_INFINITY;
            double r42 = Double.NEGATIVE_INFINITY;
        L7:
            if (r152.hasNext() == false) goto L21;
            Point r02 = r152.next();
            double r10 = r02.longitude();
            double r12 = r02.latitude();
            if (r6 <= r10) goto L12;
            r6 = r10;
        L12:
            if (r8 <= r12) goto L15;
            r8 = r12;
        L15:
            if (r22 >= r10) goto L18;
            r22 = r10;
        L18:
            if (r42 >= r12) goto L7;
            r42 = r12;
            goto L7
        L21:
            return AbstractC1546l.e0(new Point[]{Point.fromLngLat(r6, r8), Point.fromLngLat(r22, r42)});
        }

        public final void clearData(AsyncOperationResultCallback r22) {
            kotlin.jvm.internal.l.g(r22, "callback");
            MapsResourceOptions.clearData(r22);
        }

        public final /* synthetic */ MapboxMap invoke$maps_sdk_release(NativeMapImpl r32, NativeObserver r42, StyleObserver r52) {
            kotlin.jvm.internal.l.g(r32, "nativeMap");
            kotlin.jvm.internal.l.g(r42, "nativeObserver");
            kotlin.jvm.internal.l.g(r52, "styleObserver");
            return new MapboxMap(r32, r42, r52, null);
        }

        private Companion() {
        }

        public final /* synthetic */ MapboxMap invoke$maps_sdk_release(NativeMapImpl r32, NativeObserver r42, float r52) {
            kotlin.jvm.internal.l.g(r32, "nativeMap");
            kotlin.jvm.internal.l.g(r42, "nativeObserver");
            return new MapboxMap(r32, r42, r52, null);
        }
    }

    /* renamed from: com.mapbox.maps.MapboxMap$cameraForCoordinates$3, reason: invalid class name */
    public static final class AnonymousClass3 extends kotlin.jvm.internal.m implements B5.a {
        final /* synthetic */ CameraOptions $camera;
        final /* synthetic */ List<Point> $coordinates;
        final /* synthetic */ EdgeInsets $coordinatesPadding;
        final /* synthetic */ Double $maxZoom;
        final /* synthetic */ ScreenCoordinate $offset;
        final /* synthetic */ B5.c $result;
        final /* synthetic */ MapboxMap this$0;

        public AnonymousClass3(B5.c r12, MapboxMap r22, List<Point> r32, CameraOptions r42, EdgeInsets r52, Double r6, ScreenCoordinate r7) {
            this.$result = r12;
            this.this$0 = r22;
            this.$coordinates = r32;
            this.$camera = r42;
            this.$coordinatesPadding = r52;
            this.$maxZoom = r6;
            this.$offset = r7;
            super(0);
        }

        public static /* synthetic */ CameraOptions b(List r02, CameraOptions r12, EdgeInsets r22, Double r32, ScreenCoordinate r42, MapboxMap r52, String r6) {
            return invoke$lambda$1(r02, r12, r22, r32, r42, r52, r6);
        }

        private static final CameraOptions invoke$lambda$1(List r22, CameraOptions r32, EdgeInsets r42, Double r52, ScreenCoordinate r6, MapboxMap r7, String r8) {
            kotlin.jvm.internal.l.g(r22, "$coordinates");
            kotlin.jvm.internal.l.g(r32, "$camera");
            kotlin.jvm.internal.l.g(r7, "this$0");
            kotlin.jvm.internal.l.g(r8, "it");
            MapboxLogger.logE(MapboxMap.TAG, "Error occurred in asynchronous cameraForCoordinates(coordinates: " + r22 + ", camera: " + r32 + ", coordinatesPadding: " + r42 + ", maxZoom: " + r52 + ", offset: " + r6 + ", mapSize: " + MapboxMap.access$getNativeMap$p(r7).getSize() + "): " + r8 + ", empty cameraState will be returned");
            CameraOptions r23 = new CameraOptions.Builder().build();
            kotlin.jvm.internal.l.f(r23, "Builder().apply(block).build()");
            return r23;
        }

        @Override // B5.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m34invoke();
            return C1514n.f14137a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m34invoke() {
            B5.c r02 = this.$result;
            CameraOptions r12 = MapboxMap.access$getNativeMap$p(this.this$0).cameraForCoordinates(Companion.access$calculateBoundingBox(MapboxMap.Companion, this.$coordinates), this.$camera, this.$coordinatesPadding, this.$maxZoom, this.$offset).getValueOrElse(new k(this.$coordinates, this.$camera, this.$coordinatesPadding, this.$maxZoom, this.$offset, this.this$0, 0));
            kotlin.jvm.internal.l.f(r12, "nativeMap.cameraForCoord…meraOptions { }\n        }");
            r02.invoke(r12);
        }
    }

    /* renamed from: com.mapbox.maps.MapboxMap$loadStyleUri$1, reason: invalid class name */
    public static final class AnonymousClass1 extends kotlin.jvm.internal.m implements B5.c {
        final /* synthetic */ TransitionOptions $styleTransitionOptions;

        public AnonymousClass1(TransitionOptions r12) {
            this.$styleTransitionOptions = r12;
            super(1);
        }

        @Override // B5.c
        public /* bridge */ /* synthetic */ Object invoke(Object r12) {
            invoke((C1669b) r12);
            return C1514n.f14137a;
        }

        public final void invoke(C1669b r32) {
            kotlin.jvm.internal.l.g(r32, "$this$style");
            TransitionOptions r02 = this.$styleTransitionOptions;
            if (r02 == null) goto L6;
            TransitionOptions.Builder r12 = new TransitionOptions.Builder();
            r02.toBuilder();
            TransitionOptions r03 = r12.build();
            kotlin.jvm.internal.l.f(r03, "transition");
            r32.f15416f = r03;
            return;
        }
    }

    static {
        Companion = new Companion(null);
    }

    public /* synthetic */ MapboxMap(NativeMapImpl r12, NativeObserver r22, float r32, kotlin.jvm.internal.f r42) {
        this(r12, r22, r32);
    }

    private static final void _init_$lambda$0(MapLoadingError r12) {
        kotlin.jvm.internal.l.g(r12, "it");
    }

    private static final void _init_$lambda$1(NativeObserver r12, MapLoadingError r22) {
        kotlin.jvm.internal.l.g(r12, "$nativeObserver");
        kotlin.jvm.internal.l.g(r22, "error");
        r12.sendMapLoadingError(r22);
    }

    private static final void _init_$lambda$2(MapboxMap r12, MapLoadingError r22) {
        kotlin.jvm.internal.l.g(r12, "this$0");
        kotlin.jvm.internal.l.g(r22, "error");
        r12.nativeObserver.sendMapLoadingError(r22);
    }

    private static final void _init_$lambda$3(MapboxMap r12, Style r22) {
        kotlin.jvm.internal.l.g(r12, "this$0");
        kotlin.jvm.internal.l.g(r22, "style");
        r12.style = r22;
    }

    public static /* synthetic */ void a(InterfaceC1668a r02, Style r12) {
        loadStyle$lambda$10(r02, r12);
    }

    public static final /* synthetic */ NativeMapImpl access$getNativeMap$p(MapboxMap r02) {
        return r02.nativeMap;
    }

    private static final void addInteraction$lambda$22(MapboxMap r12, Cancelable r22) {
        kotlin.jvm.internal.l.g(r12, "this$0");
        kotlin.jvm.internal.l.g(r22, "$cancelable");
        r12.interactions.remove(r22);
        r22.cancel();
    }

    private final void applyStyle(String r32) {
        if (isValidUri(r32) == false) goto L5;
        this.nativeMap.setStyleURI(r32);
        return;
    L5:
        NativeMapImpl r02 = this.nativeMap;
        if (K5.f.t0(r32) == false) goto L8;
        r32 = "{}";
    L8:
        r02.setStyleJSON(r32);
    }

    public static /* synthetic */ void b(FeatureStateCallback r02, TypedFeaturesetDescriptor r12, Expected r22) {
        getFeatureState$lambda$34(r02, r12, r22);
    }

    public static /* synthetic */ void c(MapboxMap r02, Style r12) {
        _init_$lambda$3(r02, r12);
    }

    private static final CameraOptions cameraForCoordinates$lambda$17(List r22, CameraOptions r32, EdgeInsets r42, Double r52, ScreenCoordinate r6, MapboxMap r7, String r8) {
        kotlin.jvm.internal.l.g(r22, "$coordinates");
        kotlin.jvm.internal.l.g(r32, "$camera");
        kotlin.jvm.internal.l.g(r7, "this$0");
        kotlin.jvm.internal.l.g(r8, "it");
        MapboxLogger.logE(TAG, "Error occurred in synchronous cameraForCoordinates(coordinates: " + r22 + ", camera: " + r32 + ", coordinatesPadding: " + r42 + ", maxZoom: " + r52 + ", offset: " + r6 + ", mapSize: " + r7.nativeMap.getSize() + "): " + r8 + ", empty cameraState will be returned");
        CameraOptions r23 = new CameraOptions.Builder().build();
        kotlin.jvm.internal.l.f(r23, "Builder().apply(block).build()");
        return r23;
    }

    private final void checkNativeMap(String r22, boolean r32) {
        if (r32 == false) goto L5;
        ThreadChecker.INSTANCE.throwIfNotMainThread();
    L5:
        if (this.isMapValid == true) goto L8;
        MapboxLogger.logW(TAG, "MapboxMap object (accessing " + r22 + ") should not be stored and used after MapView is destroyed.");
        return;
    }

    public static /* synthetic */ void checkNativeMap$default(MapboxMap r02, String r12, boolean r22, int r32, Object r42) {
        if ((r32 & 2) == 0) goto L5;
        r22 = true;
    L5:
        r02.checkNativeMap(r12, r22);
    }

    private final ScreenCoordinate clampScreenCoordinate(ScreenCoordinate r12) {
        Size r02 = this.nativeMap.getSize();
        double r13 = r12.getX();
        double r32 = r12.getY();
        if (r12.getX() >= 0.0d) goto L5;
    L6:
        r13 = D5.b.L(r12.getX());
    L8:
        if (r12.getY() >= 0.0d) goto L10;
    L11:
        r32 = D5.b.L(r12.getY());
    L13:
        if (0.0d > r13) goto L22;
        if (r13 > r02.getWidth()) goto L22;
        if (0.0d > r32) goto L22;
        if (r32 > r02.getHeight()) goto L22;
        return new ScreenCoordinate(r13, r32);
    L22:
        return new ScreenCoordinate(-1.0d, -1.0d);
    L10:
        if (r12.getY() <= r02.getHeight()) goto L13;
    L5:
        if (r12.getX() <= r02.getWidth()) goto L8;
        goto L6
    }

    public static final void clearData(AsyncOperationResultCallback r12) {
        Companion.clearData(r12);
    }

    public static /* synthetic */ void d() {
        removeFeatureState$lambda$37();
    }

    public static /* synthetic */ CameraOptions e(List r02, CameraOptions r12, EdgeInsets r22, Double r32, ScreenCoordinate r42, MapboxMap r52, String r6) {
        return cameraForCoordinates$lambda$17(r02, r12, r22, r32, r42, r52, r6);
    }

    public static /* synthetic */ void f(Expected r02) {
        setFeatureState$lambda$27(r02);
    }

    public static /* synthetic */ void g(InterfaceC1668a r02, Style r12) {
        loadStyle$lambda$13(r02, r12);
    }

    private static final void getFeatureState$lambda$30$lambda$29(FeatureStateCallback r12, FeaturesetFeature r22, Expected r32) {
        kotlin.jvm.internal.l.g(r12, "$callback");
        kotlin.jvm.internal.l.g(r22, "$featuresetFeature");
        kotlin.jvm.internal.l.g(r32, "it");
        r32.onValue(new f(r22, r12));
    }

    private static final void getFeatureState$lambda$30$lambda$29$lambda$28(FeatureStateCallback r12, FeaturesetFeature r22, Value r32) {
        kotlin.jvm.internal.l.g(r12, "$callback");
        kotlin.jvm.internal.l.g(r22, "$featuresetFeature");
        kotlin.jvm.internal.l.g(r32, "stateAsValue");
        r12.onFeatureState(r22.getDescriptor().getFeatureState(r32));
    }

    private static final void getFeatureState$lambda$31() {
    }

    private static final void getFeatureState$lambda$34(FeatureStateCallback r12, TypedFeaturesetDescriptor r22, Expected r32) {
        kotlin.jvm.internal.l.g(r12, "$callback");
        kotlin.jvm.internal.l.g(r22, "$descriptor");
        kotlin.jvm.internal.l.g(r32, "it");
        r32.onValue(new e(r12, r22));
    }

    private static final void getFeatureState$lambda$34$lambda$33(FeatureStateCallback r12, TypedFeaturesetDescriptor r22, Value r32) {
        kotlin.jvm.internal.l.g(r12, "$callback");
        kotlin.jvm.internal.l.g(r22, "$descriptor");
        kotlin.jvm.internal.l.g(r32, "stateAsValue");
        r12.onFeatureState(r22.getFeatureState(r32));
    }

    public static /* synthetic */ Cancelable getGeoJsonClusterLeaves$default(MapboxMap r10, String r11, Feature r12, long r13, long r15, QueryFeatureExtensionCallback r17, int r18, Object r19) {
        if ((r18 & 4) == 0) goto L5;
        long r52 = 10;
    L7:
        if ((r18 & 8) == 0) goto L9;
        long r7 = 0;
    L11:
        return r10.getGeoJsonClusterLeaves(r11, r12, r52, r7, r17);
    L9:
        r7 = r15;
        goto L11
    L5:
        r52 = r13;
        goto L7
    }

    public static /* synthetic */ void h(FeatureStateCallback r02, TypedFeaturesetDescriptor r12, Value r22) {
        getFeatureState$lambda$34$lambda$33(r02, r12, r22);
    }

    public static /* synthetic */ void i(Style r02) {
        loadStyle$lambda$5(r02);
    }

    private final void initializeStyleLoad(Style.OnStyleLoaded r22, Style.OnStyleLoaded r32, Style.OnStyleLoaded r42, Style.OnStyleLoaded r52) {
        this.style = null;
        this.styleObserver.setLoadStyleListener(r22, r32, r42, r52);
        this.isStyleLoadInitiated = true;
    }

    public static /* synthetic */ void initializeStyleLoad$default(MapboxMap r12, Style.OnStyleLoaded r22, Style.OnStyleLoaded r32, Style.OnStyleLoaded r42, Style.OnStyleLoaded r52, int r6, Object r7) {
        if ((r6 & 1) == 0) goto L6;
        r22 = null;
    L6:
        if ((r6 & 4) == 0) goto L9;
        r42 = null;
    L9:
        if ((r6 & 8) == 0) goto L11;
        r52 = null;
    L11:
        r12.initializeStyleLoad(r22, r32, r42, r52);
    }

    private final boolean isValidUri(String r52) {
        boolean r02 = K5.m.i0(r52, "mapbox://", true);
        boolean r22 = K5.m.i0(r52, "asset://", true);
        boolean r32 = K5.m.i0(r52, "file://", true);
        if (r02 == true) goto L11;
        if (r22 == true) goto L12;
        if (r32 == false) goto L7;
        return true;
    L7:
        if (URLUtil.isValidUrl(r52) == true) goto L14;
        return false;
    L14:
        return true;
    L12:
        return true;
    L11:
        return true;
    }

    public static /* synthetic */ void j(FeatureStateCallback r02, FeaturesetFeature r12, Expected r22) {
        getFeatureState$lambda$30$lambda$29(r02, r12, r22);
    }

    public static /* synthetic */ void k() {
        setFeatureState$lambda$25();
    }

    public static /* synthetic */ void l() {
        getFeatureState$lambda$31();
    }

    public static /* synthetic */ void loadStyle$default(MapboxMap r02, String r12, Style.OnStyleLoaded r22, int r32, Object r42) {
        if ((r32 & 2) == 0) goto L5;
        r22 = null;
    L5:
        r02.loadStyle(r12, r22);
    }

    private static final void loadStyle$lambda$10(InterfaceC1668a r22, Style r32) {
        kotlin.jvm.internal.l.g(r22, "$styleExtension");
        kotlin.jvm.internal.l.g(r32, "style");
        E r23 = (E) r22;
        Iterator r02 = ((List) r23.f525b).iterator();
    L4:
        if (r02.hasNext() == false) goto L6;
        ((y4.d) ((x4.c) r02.next())).b(r32);
        goto L4
    L6:
        Iterator r24 = ((List) r23.f528e).iterator();
    L8:
        if (r24.hasNext() == false) goto L14;
        C1507g r03 = (C1507g) r24.next();
        AbstractC1780b r12 = (AbstractC1780b) r03.f14126a;
        LayerPosition r04 = (LayerPosition) r03.f14127b;
        r12.getClass();
        r12.f15877b = r32;
        String r05 = r32.addStyleLayer(r12.a(), r04).getError();
        if (r05 == null) goto L8;
        throw new MapboxStyleException("Add layer failed: ".concat(r05));
    }

    private static final void loadStyle$lambda$13(InterfaceC1668a r12, Style r22) {
        kotlin.jvm.internal.l.g(r12, "$styleExtension");
        kotlin.jvm.internal.l.g(r22, "style");
        E r13 = (E) r12;
        Iterator r23 = ((List) r13.f526c).iterator();
        if (r23.hasNext() == true) goto L9;
        Iterator r14 = ((List) r13.f527d).iterator();
        if (r14.hasNext() == true) goto L8;
        return;
    L8:
        throw r.o(r14);
    L9:
        ((AbstractC1739a) r23.next()).getClass();
        throw null;
    }

    private static final void loadStyle$lambda$5(Style r12) {
        kotlin.jvm.internal.l.g(r12, "it");
    }

    private static final void loadStyle$lambda$7(InterfaceC1668a r12, Style r22) {
        kotlin.jvm.internal.l.g(r12, "$styleExtension");
        kotlin.jvm.internal.l.g(r22, "style");
        TransitionOptions r13 = (TransitionOptions) ((E) r12).f529f;
        if (r13 == null) goto L6;
        r22.setStyleTransition(r13);
        return;
    }

    public static /* synthetic */ void loadStyleJson$default(MapboxMap r12, String r22, TransitionOptions r32, Style.OnStyleLoaded r42, M4.c r52, int r6, Object r7) {
        if ((r6 & 2) == 0) goto L6;
        r32 = null;
    L6:
        if ((r6 & 4) == 0) goto L9;
        r42 = null;
    L9:
        if ((r6 & 8) == 0) goto L11;
        r52 = null;
    L11:
        r12.loadStyleJson(r22, r32, r42, r52);
    }

    public static /* synthetic */ void loadStyleUri$default(MapboxMap r12, String r22, TransitionOptions r32, Style.OnStyleLoaded r42, M4.c r52, int r6, Object r7) {
        if ((r6 & 2) == 0) goto L6;
        r32 = null;
    L6:
        if ((r6 & 4) == 0) goto L9;
        r42 = null;
    L9:
        if ((r6 & 8) == 0) goto L11;
        r52 = null;
    L11:
        r12.loadStyleUri(r22, r32, r42, r52);
    }

    public static /* synthetic */ void m(Expected r02) {
        setFeatureState$lambda$23(r02);
    }

    public static /* synthetic */ void n(Expected r02) {
        removeFeatureState$lambda$39(r02);
    }

    public static /* synthetic */ void o(Expected r02) {
        removeFeatureState$lambda$35(r02);
    }

    public static /* synthetic */ void p(Expected r02) {
        resetFeatureStates$lambda$40(r02);
    }

    public static /* synthetic */ void q(FeatureStateCallback r02, FeaturesetFeature r12, Value r22) {
        getFeatureState$lambda$30$lambda$29$lambda$28(r02, r12, r22);
    }

    public static /* synthetic */ Cancelable queryRenderedFeatures$default(MapboxMap r12, TypedFeaturesetDescriptor r22, RenderedQueryGeometry r32, Value r42, QueryRenderedFeaturesetFeaturesCallback r52, int r6, Object r7) {
        if ((r6 & 2) == 0) goto L6;
        r32 = null;
    L6:
        if ((r6 & 4) == 0) goto L9;
        r42 = null;
    L9:
        return r12.queryRenderedFeatures(r22, r32, r42, r52);
    }

    private static final void queryRenderedFeatures$lambda$44(QueryRenderedFeaturesetFeaturesCallback r12, TypedFeaturesetDescriptor r22, Expected r32) {
        kotlin.jvm.internal.l.g(r12, "$callback");
        kotlin.jvm.internal.l.g(r22, "$descriptor");
        kotlin.jvm.internal.l.g(r32, "expected");
        r32.onValue(new g(r22, r12));
    }

    private static final void queryRenderedFeatures$lambda$44$lambda$43(QueryRenderedFeaturesetFeaturesCallback r52, TypedFeaturesetDescriptor r6, List r7) {
        kotlin.jvm.internal.l.g(r52, "$callback");
        kotlin.jvm.internal.l.g(r6, "$descriptor");
        kotlin.jvm.internal.l.g(r7, "listQueriedRenderedFeatureAsValue");
        ArrayList r02 = new ArrayList();
        Iterator r72 = r7.iterator();
    L4:
        if (r72.hasNext() == false) goto L8;
        Object r12 = r72.next();
        if (((QueriedRenderedFeature) r12).getQueriedFeature().getFeature().geometry() == null) goto L4;
        r02.add(r12);
        goto L4
    L8:
        ArrayList r73 = new ArrayList(AbstractC1547m.i0(r02));
        Iterator r03 = r02.iterator();
    L10:
        if (r03.hasNext() == false) goto L16;
        QueriedRenderedFeature r13 = (QueriedRenderedFeature) r03.next();
        Feature r22 = r13.getQueriedFeature().getFeature();
        kotlin.jvm.internal.l.f(r22, "it.queriedFeature.feature");
        FeaturesetFeatureId r32 = r13.getQueriedFeature().getFeaturesetFeatureId();
        if (r32 == null) goto L14;
        String r33 = r32.getFeatureNamespace();
    L15:
        Value r14 = r13.getQueriedFeature().getState();
        kotlin.jvm.internal.l.f(r14, "it.queriedFeature.state");
        r73.add(r6.getFeaturesetFeature(r22, r33, r14));
        goto L10
    L14:
        r33 = null;
        goto L15
    L16:
        r52.onQueryRenderedFeatures(r73);
    }

    public static /* synthetic */ void r(InterfaceC1668a r02, Style r12) {
        loadStyle$lambda$7(r02, r12);
    }

    public static /* synthetic */ Cancelable removeFeatureState$default(MapboxMap r02, FeaturesetFeature r12, FeatureStateKey r22, FeatureStateOperationCallback r32, int r42, Object r52) {
        if ((r42 & 2) == 0) goto L6;
        r22 = null;
    L6:
        if ((r42 & 4) == 0) goto L9;
        r32 = new com.mapbox.common.module.cronet.a(4);
    L9:
        return r02.removeFeatureState(r12, r22, r32);
    }

    private static final void removeFeatureState$lambda$35(Expected r12) {
        kotlin.jvm.internal.l.g(r12, "it");
    }

    private static final void removeFeatureState$lambda$37() {
    }

    private static final void removeFeatureState$lambda$39(Expected r12) {
        kotlin.jvm.internal.l.g(r12, "it");
    }

    public static /* synthetic */ Cancelable resetFeatureStates$default(MapboxMap r02, TypedFeaturesetDescriptor r12, FeatureStateOperationCallback r22, int r32, Object r42) {
        if ((r32 & 2) == 0) goto L6;
        r22 = new com.mapbox.common.module.cronet.a(9);
    L6:
        return r02.resetFeatureStates(r12, r22);
    }

    private static final void resetFeatureStates$lambda$40(Expected r12) {
        kotlin.jvm.internal.l.g(r12, "it");
    }

    public static /* synthetic */ void s(NativeObserver r02, MapLoadingError r12) {
        _init_$lambda$1(r02, r12);
    }

    public static /* synthetic */ Cancelable setFeatureState$default(MapboxMap r02, FeaturesetFeature r12, FeatureState r22, FeatureStateOperationCallback r32, int r42, Object r52) {
        if ((r42 & 4) == 0) goto L6;
        r32 = new com.mapbox.common.module.cronet.a(6);
    L6:
        return r02.setFeatureState(r12, r22, r32);
    }

    private static final void setFeatureState$lambda$23(Expected r12) {
        kotlin.jvm.internal.l.g(r12, "it");
    }

    private static final void setFeatureState$lambda$25() {
    }

    private static final void setFeatureState$lambda$27(Expected r12) {
        kotlin.jvm.internal.l.g(r12, "it");
    }

    public static /* synthetic */ void t(QueryRenderedFeaturesetFeaturesCallback r02, TypedFeaturesetDescriptor r12, List r22) {
        queryRenderedFeatures$lambda$44$lambda$43(r02, r12, r22);
    }

    public static /* synthetic */ void u(MapLoadingError r02) {
        _init_$lambda$0(r02);
    }

    public static /* synthetic */ void v(MapboxMap r02, MapLoadingError r12) {
        _init_$lambda$2(r02, r12);
    }

    public static /* synthetic */ void w(MapboxMap r02, Cancelable r12) {
        addInteraction$lambda$22(r02, r12);
    }

    public static /* synthetic */ void x(QueryRenderedFeaturesetFeaturesCallback r02, TypedFeaturesetDescriptor r12, Expected r22) {
        queryRenderedFeatures$lambda$44(r02, r12, r22);
    }

    @Override // L4.c
    public Cancelable addInteraction(MapInteraction r52) {
        kotlin.jvm.internal.l.g(r52, "interaction");
        checkNativeMap$default(this, "addInteraction", false, 2, null);
        NativeMapImpl r02 = this.nativeMap;
        Interaction r53 = r52.coreInteraction;
        kotlin.jvm.internal.l.f(r53, "interaction.coreInteraction");
        final Cancelable r54 = r02.addInteraction(r53);
        this.interactions.add(r54);
        return new h(this, r54);
    }

    @InterfaceC1501a
    public void addOnCameraChangeListener(M4.a r52) {
        kotlin.jvm.internal.l.g(r52, "onCameraChangeListener");
        checkNativeMap$default(this, "addOnCameraChangeListener", false, 2, null);
        this.nativeObserver.addOnCameraChangeListener(r52);
    }

    @InterfaceC1501a
    public void addOnMapIdleListener(M4.b r52) {
        kotlin.jvm.internal.l.g(r52, "onMapIdleListener");
        checkNativeMap$default(this, "addOnMapIdleListener", false, 2, null);
        this.nativeObserver.addOnMapIdleListener(r52);
    }

    @InterfaceC1501a
    public void addOnMapLoadErrorListener(M4.c r52) {
        kotlin.jvm.internal.l.g(r52, "onMapLoadErrorListener");
        checkNativeMap$default(this, "addOnMapLoadErrorListener", false, 2, null);
        this.nativeObserver.addOnMapLoadErrorListener(r52);
    }

    @InterfaceC1501a
    public void addOnMapLoadedListener(M4.d r52) {
        kotlin.jvm.internal.l.g(r52, "onMapLoadedListener");
        checkNativeMap$default(this, "addOnMapLoadedListener", false, 2, null);
        this.nativeObserver.addOnMapLoadedListener(r52);
    }

    @InterfaceC1501a
    public void addOnRenderFrameFinishedListener(M4.e r52) {
        kotlin.jvm.internal.l.g(r52, "onRenderFrameFinishedListener");
        checkNativeMap$default(this, "addOnRenderFrameFinishedListener", false, 2, null);
        this.nativeObserver.addOnRenderFrameFinishedListener(r52);
    }

    @InterfaceC1501a
    public void addOnRenderFrameStartedListener(M4.f r52) {
        kotlin.jvm.internal.l.g(r52, "onRenderFrameStartedListener");
        checkNativeMap$default(this, "addOnRenderFrameStartedListener", false, 2, null);
        this.nativeObserver.addOnRenderFrameStartedListener(r52);
    }

    @InterfaceC1501a
    public void addOnSourceAddedListener(M4.g r52) {
        kotlin.jvm.internal.l.g(r52, "onSourceAddedListener");
        checkNativeMap$default(this, "addOnSourceAddedListener", false, 2, null);
        this.nativeObserver.addOnSourceAddedListener(r52);
    }

    @InterfaceC1501a
    public void addOnSourceDataLoadedListener(M4.h r52) {
        kotlin.jvm.internal.l.g(r52, "onSourceDataLoadedListener");
        checkNativeMap$default(this, "addOnSourceDataLoadedListener", false, 2, null);
        this.nativeObserver.addOnSourceDataLoadedListener(r52);
    }

    @InterfaceC1501a
    public void addOnSourceRemovedListener(M4.i r52) {
        kotlin.jvm.internal.l.g(r52, "onSourceRemovedListener");
        checkNativeMap$default(this, "addOnSourceRemovedListener", false, 2, null);
        this.nativeObserver.addOnSourceRemovedListener(r52);
    }

    @InterfaceC1501a
    public void addOnStyleDataLoadedListener(M4.j r52) {
        kotlin.jvm.internal.l.g(r52, "onStyleDataLoadedListener");
        checkNativeMap$default(this, "addOnStyleDataLoadedListener", false, 2, null);
        this.nativeObserver.addOnStyleDataLoadedListener(r52);
    }

    @InterfaceC1501a
    public void addOnStyleImageMissingListener(M4.k r52) {
        kotlin.jvm.internal.l.g(r52, "onStyleImageMissingListener");
        checkNativeMap$default(this, "addOnStyleImageMissingListener", false, 2, null);
        this.nativeObserver.addOnStyleImageMissingListener(r52);
    }

    @InterfaceC1501a
    public void addOnStyleImageUnusedListener(M4.l r52) {
        kotlin.jvm.internal.l.g(r52, "onStyleImageUnusedListener");
        checkNativeMap$default(this, "addOnStyleImageUnusedListener", false, 2, null);
        this.nativeObserver.addOnStyleImageUnusedListener(r52);
    }

    @InterfaceC1501a
    public void addOnStyleLoadedListener(M4.m r52) {
        kotlin.jvm.internal.l.g(r52, "onStyleLoadedListener");
        checkNativeMap$default(this, "addOnStyleLoadedListener", false, 2, null);
        this.nativeObserver.addOnStyleLoadedListener(r52);
    }

    public final /* synthetic */ Expected addViewAnnotation$maps_sdk_release(String r52, ViewAnnotationOptions r6) {
        kotlin.jvm.internal.l.g(r52, "viewId");
        kotlin.jvm.internal.l.g(r6, "options");
        checkNativeMap$default(this, "addViewAnnotation", false, 2, null);
        return this.nativeMap.addViewAnnotation(r52, r6);
    }

    public Object cameraAnimationsPlugin(B5.c r22) {
        kotlin.jvm.internal.l.g(r22, "function");
        D4.a r02 = this.cameraAnimationsPlugin;
        if (r02 != null) goto L5;
        MapboxLogger.logW(TAG, "Either camera plugin is not added to the MapView or MapView has already been destroyed; MapboxMap camera extension functions are no-op.");
        return null;
    L5:
        return r22.invoke(r02);
    }

    @InterfaceC1501a
    public CameraOptions cameraForCoordinateBounds(CoordinateBounds r9, EdgeInsets r10, Double r11, Double r12, Double r13, ScreenCoordinate r14) {
        kotlin.jvm.internal.l.g(r9, "bounds");
        checkNativeMap$default(this, "cameraForCoordinateBounds", false, 2, null);
        return this.nativeMap.cameraForCoordinateBounds(r9, r10, r11, r12, r13, r14);
    }

    @InterfaceC1501a
    public CameraOptions cameraForCoordinates(List<Point> r52, EdgeInsets r6, Double r7, Double r8) {
        kotlin.jvm.internal.l.g(r52, "coordinates");
        checkNativeMap$default(this, "cameraForCoordinates", false, 2, null);
        return this.nativeMap.cameraForCoordinates(Companion.access$calculateBoundingBox(Companion, r52), r6, r7, r8);
    }

    @Override // L4.a
    public CameraOptions cameraForDrag(ScreenCoordinate r52, ScreenCoordinate r6) {
        kotlin.jvm.internal.l.g(r52, "fromPoint");
        kotlin.jvm.internal.l.g(r6, "toPoint");
        checkNativeMap$default(this, "cameraForDrag", false, 2, null);
        return this.nativeMap.cameraForDrag(r52, r6);
    }

    @InterfaceC1501a
    public CameraOptions cameraForGeometry(Geometry r52, EdgeInsets r6, Double r7, Double r8) {
        kotlin.jvm.internal.l.g(r52, "geometry");
        checkNativeMap$default(this, "cameraForGeometry", false, 2, null);
        return this.nativeMap.cameraForGeometry(r52, r6, r7, r8);
    }

    public CoordinateBounds coordinateBoundsForCamera(CameraOptions r52) {
        kotlin.jvm.internal.l.g(r52, "camera");
        checkNativeMap$default(this, "coordinateBoundsForCamera", false, 2, null);
        return this.nativeMap.coordinateBoundsForCamera(r52);
    }

    public CoordinateBounds coordinateBoundsForCameraUnwrapped(CameraOptions r52) {
        kotlin.jvm.internal.l.g(r52, "camera");
        checkNativeMap$default(this, "coordinateBoundsForCameraUnwrapped", false, 2, null);
        return this.nativeMap.coordinateBoundsForCameraUnwrapped(r52);
    }

    public CoordinateBounds coordinateBoundsForRect(RectF r11) {
        kotlin.jvm.internal.l.g(r11, "rectF");
        checkNativeMap$default(this, "coordinateBoundsForRect", false, 2, null);
        if (r11.isEmpty() == true) goto L7;
        List<Point> r112 = this.nativeMap.coordinatesForPixels(AbstractC1546l.f0(new ScreenCoordinate[]{new ScreenCoordinate(r11.bottom, r11.left), new ScreenCoordinate(r11.top, r11.right)}));
        return new CoordinateBounds(r112.get(0), r112.get(1));
    L7:
        throw new IllegalArgumentException("RectF must not be empty");
    }

    public CoordinateBoundsZoom coordinateBoundsZoomForCamera(CameraOptions r52) {
        kotlin.jvm.internal.l.g(r52, "camera");
        checkNativeMap$default(this, "coordinateBoundsZoomForCamera", false, 2, null);
        return this.nativeMap.coordinateBoundsZoomForCamera(r52);
    }

    public CoordinateBoundsZoom coordinateBoundsZoomForCameraUnwrapped(CameraOptions r52) {
        kotlin.jvm.internal.l.g(r52, "camera");
        checkNativeMap$default(this, "coordinateBoundsZoomForCameraUnwrapped", false, 2, null);
        return this.nativeMap.coordinateBoundsZoomForCameraUnwrapped(r52);
    }

    @Override // L4.a
    public Point coordinateForPixel(ScreenCoordinate r52) {
        kotlin.jvm.internal.l.g(r52, "pixel");
        checkNativeMap$default(this, "coordinateForPixel", false, 2, null);
        return this.nativeMap.coordinateForPixel(r52);
    }

    public Point coordinateForProjectedMeters(ProjectedMeters r22) {
        kotlin.jvm.internal.l.g(r22, "projectedMeters");
        Point r23 = Projection.coordinateForProjectedMeters(r22);
        kotlin.jvm.internal.l.f(r23, "coordinateForProjectedMeters(projectedMeters)");
        return r23;
    }

    public CoordinateInfo coordinateInfoForPixel(ScreenCoordinate r52) {
        kotlin.jvm.internal.l.g(r52, "pixel");
        checkNativeMap$default(this, "coordinateInfoForPixel", false, 2, null);
        return this.nativeMap.coordinateInfoForPixel(r52);
    }

    public List<Point> coordinatesForPixels(List<ScreenCoordinate> r52) {
        kotlin.jvm.internal.l.g(r52, "pixels");
        checkNativeMap$default(this, "coordinatesForPixels", false, 2, null);
        return this.nativeMap.coordinatesForPixels(AbstractC1545k.L0(r52));
    }

    public List<CoordinateInfo> coordinatesInfoForPixels(List<ScreenCoordinate> r52) {
        kotlin.jvm.internal.l.g(r52, "pixels");
        checkNativeMap$default(this, "coordinatesInfoForPixels", false, 2, null);
        return this.nativeMap.coordinatesInfoForPixels(r52);
    }

    public final MapboxMapRecorder createRecorder() {
        Expected<String, MapRecorder> r02 = MapRecorder.createInstance(this.nativeMap.getMap());
        if (r02.isValue() == false) goto L6;
        MapRecorder r03 = r02.getValue();
        kotlin.jvm.internal.l.d(r03);
        return new MapboxMapRecorder(r03);
    L6:
        String r04 = r02.getError();
        if (r04 != null) goto L10;
        r04 = "Error occurred in MapboxMap.createRecorder!";
    L10:
        throw new RuntimeException(r04);
    }

    @Override // L4.c
    public void dispatch(PlatformEventInfo r52) {
        kotlin.jvm.internal.l.g(r52, "platformEventInfo");
        checkNativeMap$default(this, "dispatch", false, 2, null);
        this.nativeMap.dispatch(r52);
    }

    public void executeOnRenderThread(Runnable r52) {
        kotlin.jvm.internal.l.g(r52, "runnable");
        checkNativeMap$default(this, "executeOnRenderThread", false, 2, null);
        Handler r02 = this.renderHandler;
        if (r02 == null) goto L6;
        r02.post(r52);
        return;
    }

    public Object gesturesPlugin(B5.c r22) {
        kotlin.jvm.internal.l.g(r22, "function");
        N4.c r02 = this.gesturesPlugin;
        if (r02 != null) goto L5;
        MapboxLogger.logW(TAG, "Either gestures plugin is not added to the MapView or MapView has already been destroyed; MapboxMap gestures extension functions are no-op.");
        return null;
    L5:
        return r22.invoke(r02);
    }

    public final List<String> getAttributions() {
        checkNativeMap$default(this, "getAttributions", false, 2, null);
        return this.nativeMap.getAttributions();
    }

    @Override // L4.a
    public CameraBounds getBounds() {
        checkNativeMap$default(this, "getBounds", false, 2, null);
        return this.nativeMap.getBounds();
    }

    public final /* synthetic */ D4.a getCameraAnimationsPlugin$maps_sdk_release() {
        return this.cameraAnimationsPlugin;
    }

    @Override // L4.a
    public CameraState getCameraState() {
        checkNativeMap$default(this, "cameraState", false, 2, null);
        return this.nativeMap.getCameraState();
    }

    @Override // L4.a
    public MapCenterAltitudeMode getCenterAltitudeMode() {
        checkNativeMap$default(this, "getCenterAltitudeMode", false, 2, null);
        return this.nativeMap.getCenterAltitudeMode();
    }

    @InterfaceC1501a
    public final List<MapDebugOptions> getDebug() {
        checkNativeMap$default(this, "getDebug", false, 2, null);
        return this.nativeMap.getDebug();
    }

    public final Set<MapDebugOptions> getDebugOptions$maps_sdk_release() {
        checkNativeMap$default(this, "getDebug", false, 2, null);
        return AbstractC1545k.N0(this.nativeMap.getDebug());
    }

    public final Double getElevation(Point r52) {
        kotlin.jvm.internal.l.g(r52, "coordinate");
        checkNativeMap$default(this, "getElevation", false, 2, null);
        return this.nativeMap.getElevation(r52);
    }

    public Cancelable getFeatureState(String r52, String r6, String r7, QueryFeatureStateCallback r8) {
        kotlin.jvm.internal.l.g(r52, "sourceId");
        kotlin.jvm.internal.l.g(r7, "featureId");
        kotlin.jvm.internal.l.g(r8, "callback");
        checkNativeMap$default(this, "getFeatureState", false, 2, null);
        return this.nativeMap.getFeatureState(r52, r6, r7, r8);
    }

    public FreeCameraOptions getFreeCameraOptions() {
        checkNativeMap$default(this, "getFreeCameraOptions", false, 2, null);
        return this.nativeMap.getFreeCameraOptions();
    }

    public final Cancelable getGeoJsonClusterChildren(String r9, Feature r10, QueryFeatureExtensionCallback r11) {
        kotlin.jvm.internal.l.g(r9, "sourceIdentifier");
        kotlin.jvm.internal.l.g(r10, "cluster");
        kotlin.jvm.internal.l.g(r11, "callback");
        return this.nativeMap.queryFeatureExtensions(r9, r10, QFE_SUPER_CLUSTER, QFE_CHILDREN, null, r11);
    }

    public final Cancelable getGeoJsonClusterExpansionZoom(String r9, Feature r10, QueryFeatureExtensionCallback r11) {
        kotlin.jvm.internal.l.g(r9, "sourceIdentifier");
        kotlin.jvm.internal.l.g(r10, "cluster");
        kotlin.jvm.internal.l.g(r11, "callback");
        return this.nativeMap.queryFeatureExtensions(r9, r10, QFE_SUPER_CLUSTER, QFE_EXPANSION_ZOOM, null, r11);
    }

    public final Cancelable getGeoJsonClusterLeaves(String r12, Feature r13, long r14, QueryFeatureExtensionCallback r16) {
        kotlin.jvm.internal.l.g(r12, "sourceIdentifier");
        kotlin.jvm.internal.l.g(r13, "cluster");
        kotlin.jvm.internal.l.g(r16, "callback");
        return getGeoJsonClusterLeaves$default(this, r12, r13, r14, 0, r16, 8, null);
    }

    public final /* synthetic */ N4.c getGesturesPlugin$maps_sdk_release() {
        return this.gesturesPlugin;
    }

    @Override // L4.g
    public MapOptions getMapOptions() {
        checkNativeMap$default(this, "getMapOptions", false, 2, null);
        return this.nativeMap.getMapOptions();
    }

    @Override // L4.f
    public double getMetersPerPixelAtLatitude(double r12, double r32) {
        return Projection.getMetersPerPixelAtLatitude(r12, r32);
    }

    public final Map getNativeMap() {
        return this.nativeMap.getMap();
    }

    public final /* synthetic */ NativeObserver getNativeObserver$maps_sdk_release() {
        return this.nativeObserver;
    }

    public final byte getPrefetchZoomDelta() {
        checkNativeMap$default(this, "getPrefetchZoomDelta", false, 2, null);
        return this.nativeMap.getPrefetchZoomDelta();
    }

    public final /* synthetic */ Handler getRenderHandler$maps_sdk_release() {
        return this.renderHandler;
    }

    public final boolean getRenderWorldCopies() {
        checkNativeMap$default(this, "getRenderWorldCopies", false, 2, null);
        return this.nativeMap.getRenderWorldCopies();
    }

    public final List<Vec2> getScreenCullingShape() {
        checkNativeMap$default(this, "getScreenCullingShape", false, 2, null);
        return this.nativeMap.getScreenCullingShape();
    }

    @Override // L4.g
    public Size getSize() {
        checkNativeMap$default(this, "getSize", false, 2, null);
        return this.nativeMap.getSize();
    }

    public final Style getStyle() {
        checkNativeMap$default(this, "getStyle", false, 2, null);
        return this.style;
    }

    @InterfaceC1501a
    public final /* synthetic */ Style getStyleDeprecated() {
        return getStyle();
    }

    public final HashSet<String> getViewAnnotationAvoidLayers$maps_sdk_release() {
        checkNativeMap$default(this, "getViewAnnotationAvoidLayers", false, 2, null);
        return this.nativeMap.getViewAnnotationAvoidLayers();
    }

    public final /* synthetic */ Expected getViewAnnotationOptions$maps_sdk_release(String r52) {
        kotlin.jvm.internal.l.g(r52, "identifier");
        checkNativeMap$default(this, "getViewAnnotationOptions", false, 2, null);
        return this.nativeMap.getViewAnnotationOptions(r52);
    }

    public boolean isGestureInProgress() {
        checkNativeMap$default(this, "isGestureInProgress", false, 2, null);
        return this.nativeMap.isGestureInProgress();
    }

    public final /* synthetic */ boolean isStyleLoadInitiated$maps_sdk_release() {
        return this.isStyleLoadInitiated;
    }

    public boolean isUserAnimationInProgress() {
        checkNativeMap$default(this, "isUserAnimationInProgress", false, 2, null);
        return this.nativeMap.isUserAnimationInProgress();
    }

    public final boolean isValid() {
        return this.isMapValid;
    }

    public final void loadStyle(String r32) {
        kotlin.jvm.internal.l.g(r32, "style");
        loadStyle$default(this, r32, null, 2, null);
    }

    @InterfaceC1501a
    public final void loadStyleJson(String r22, TransitionOptions r32, Style.OnStyleLoaded r42, M4.c r52) {
        kotlin.jvm.internal.l.g(r22, "styleJson");
        loadStyleUri(r22, r32, r42, r52);
    }

    @InterfaceC1501a
    public final void loadStyleUri(String r12, TransitionOptions r22, Style.OnStyleLoaded r32, M4.c r42) {
        kotlin.jvm.internal.l.g(r12, "styleUri");
        AnonymousClass1 r43 = new AnonymousClass1(r22);
        C1669b r23 = new C1669b(r12);
        r43.invoke(r23);
        A4.b.f265a.increment();
        E r13 = new E();
        r13.f524a = r23.f15411a;
        r13.f525b = AbstractC1545k.J0(r23.f15413c);
        r13.f526c = AbstractC1545k.J0(r23.f15414d);
        r13.f527d = AbstractC1545k.J0(r23.f15415e);
        r13.f528e = AbstractC1545k.J0(r23.f15412b);
        r13.f529f = r23.f15416f;
        loadStyle(r13, r32);
    }

    public final /* synthetic */ void onDestroy$maps_sdk_release() {
        if (this.performanceCollectionStatisticsStarted == false) goto L5;
        stopPerformanceStatisticsCollection();
    L5:
        this.cameraAnimationsPlugin = null;
        this.gesturesPlugin = null;
        Iterator<T> r02 = this.interactions.iterator();
    L7:
        if (r02.hasNext() == false) goto L9;
        ((Cancelable) r02.next()).cancel();
        goto L7
    L9:
        this.interactions.clear();
        this.styleObserver.onDestroy();
        this.isMapValid = false;
    }

    @Override // L4.a
    public ScreenCoordinate pixelForCoordinate(Point r52) {
        kotlin.jvm.internal.l.g(r52, "coordinate");
        checkNativeMap$default(this, "pixelForCoordinate", false, 2, null);
        return clampScreenCoordinate(this.nativeMap.pixelForCoordinate(r52));
    }

    public List<ScreenCoordinate> pixelsForCoordinates(List<Point> r52) {
        kotlin.jvm.internal.l.g(r52, "coordinates");
        checkNativeMap$default(this, "pixelsForCoordinates", false, 2, null);
        List<ScreenCoordinate> r53 = this.nativeMap.pixelsForCoordinates(AbstractC1545k.L0(r52));
        ArrayList r02 = new ArrayList(AbstractC1547m.i0(r53));
        Iterator<T> r54 = r53.iterator();
    L4:
        if (r54.hasNext() == false) goto L6;
        r02.add(clampScreenCoordinate((ScreenCoordinate) r54.next()));
        goto L4
    L6:
        return r02;
    }

    @Override // L4.f
    public MercatorCoordinate project(Point r22, double r32) {
        kotlin.jvm.internal.l.g(r22, "point");
        MercatorCoordinate r23 = Projection.project(r22, r32);
        kotlin.jvm.internal.l.f(r23, "project(point, zoomScale)");
        return r23;
    }

    public ProjectedMeters projectedMetersForCoordinate(Point r22) {
        kotlin.jvm.internal.l.g(r22, "point");
        ProjectedMeters r23 = Projection.projectedMetersForCoordinate(r22);
        kotlin.jvm.internal.l.f(r23, "projectedMetersForCoordinate(point)");
        return r23;
    }

    public final <FF extends FeaturesetFeature<?>> Cancelable queryRenderedFeatures(TypedFeaturesetDescriptor<?, FF> r9, RenderedQueryGeometry r10, QueryRenderedFeaturesetFeaturesCallback<FF> r11) {
        kotlin.jvm.internal.l.g(r9, "descriptor");
        kotlin.jvm.internal.l.g(r11, "callback");
        return queryRenderedFeatures$default(this, r9, r10, null, r11, 4, null);
    }

    @Override // L4.b
    public Cancelable querySourceFeatures(String r32, SourceQueryOptions r42, QuerySourceFeaturesCallback r52) {
        kotlin.jvm.internal.l.g(r32, "sourceId");
        kotlin.jvm.internal.l.g(r42, "options");
        kotlin.jvm.internal.l.g(r52, "callback");
        checkNativeMap("querySourceFeatures", false);
        return this.nativeMap.querySourceFeatures(r32, r42, r52);
    }

    public final void reduceMemoryUse() {
        checkNativeMap$default(this, "reduceMemoryUse", false, 2, null);
        this.nativeMap.reduceMemoryUse();
    }

    public final <FS extends FeatureState, FSK extends FeatureStateKey<FS>> Cancelable removeFeatureState(FeaturesetFeature<FS> r8) {
        kotlin.jvm.internal.l.g(r8, "featuresetFeature");
        return removeFeatureState$default(this, r8, null, null, 6, null);
    }

    @InterfaceC1501a
    public void removeOnCameraChangeListener(M4.a r52) {
        kotlin.jvm.internal.l.g(r52, "onCameraChangeListener");
        checkNativeMap$default(this, "removeOnCameraChangeListener", false, 2, null);
        this.nativeObserver.removeOnCameraChangeListener(r52);
    }

    @InterfaceC1501a
    public void removeOnMapIdleListener(M4.b r52) {
        kotlin.jvm.internal.l.g(r52, "onMapIdleListener");
        checkNativeMap$default(this, "removeOnMapIdleListener", false, 2, null);
        this.nativeObserver.removeOnMapIdleListener(r52);
    }

    @InterfaceC1501a
    public void removeOnMapLoadErrorListener(M4.c r52) {
        kotlin.jvm.internal.l.g(r52, "onMapLoadErrorListener");
        checkNativeMap$default(this, "removeOnMapLoadErrorListener", false, 2, null);
        this.nativeObserver.removeOnMapLoadErrorListener(r52);
    }

    @InterfaceC1501a
    public void removeOnMapLoadedListener(M4.d r52) {
        kotlin.jvm.internal.l.g(r52, "onMapLoadedListener");
        checkNativeMap$default(this, "removeOnMapLoadedListener", false, 2, null);
        this.nativeObserver.removeOnMapLoadedListener(r52);
    }

    @InterfaceC1501a
    public void removeOnRenderFrameFinishedListener(M4.e r52) {
        kotlin.jvm.internal.l.g(r52, "onRenderFrameFinishedListener");
        checkNativeMap$default(this, "removeOnRenderFrameFinishedListener", false, 2, null);
        this.nativeObserver.removeOnRenderFrameFinishedListener(r52);
    }

    @InterfaceC1501a
    public void removeOnRenderFrameStartedListener(M4.f r52) {
        kotlin.jvm.internal.l.g(r52, "onRenderFrameStartedListener");
        checkNativeMap$default(this, "removeOnRenderFrameStartedListener", false, 2, null);
        this.nativeObserver.removeOnRenderFrameStartedListener(r52);
    }

    @InterfaceC1501a
    public void removeOnSourceAddedListener(M4.g r52) {
        kotlin.jvm.internal.l.g(r52, "onSourceAddedListener");
        checkNativeMap$default(this, "removeOnSourceAddedListener", false, 2, null);
        this.nativeObserver.removeOnSourceAddedListener(r52);
    }

    @InterfaceC1501a
    public void removeOnSourceDataLoadedListener(M4.h r52) {
        kotlin.jvm.internal.l.g(r52, "onSourceDataLoadedListener");
        checkNativeMap$default(this, "removeOnSourceDataLoadedListener", false, 2, null);
        this.nativeObserver.removeOnSourceDataLoadedListener(r52);
    }

    @InterfaceC1501a
    public void removeOnSourceRemovedListener(M4.i r52) {
        kotlin.jvm.internal.l.g(r52, "onSourceRemovedListener");
        checkNativeMap$default(this, "removeOnSourceRemovedListener", false, 2, null);
        this.nativeObserver.removeOnSourceRemovedListener(r52);
    }

    @InterfaceC1501a
    public void removeOnStyleDataLoadedListener(M4.j r52) {
        kotlin.jvm.internal.l.g(r52, "onStyleDataLoadedListener");
        checkNativeMap$default(this, "removeOnStyleDataLoadedListener", false, 2, null);
        this.nativeObserver.removeOnStyleDataLoadedListener(r52);
    }

    @InterfaceC1501a
    public void removeOnStyleImageMissingListener(M4.k r52) {
        kotlin.jvm.internal.l.g(r52, "onStyleImageMissingListener");
        checkNativeMap$default(this, "removeOnStyleImageMissingListener", false, 2, null);
        this.nativeObserver.removeOnStyleImageMissingListener(r52);
    }

    @InterfaceC1501a
    public void removeOnStyleImageUnusedListener(M4.l r52) {
        kotlin.jvm.internal.l.g(r52, "onStyleImageUnusedListener");
        checkNativeMap$default(this, "removeOnStyleImageUnusedListener", false, 2, null);
        this.nativeObserver.removeOnStyleImageUnusedListener(r52);
    }

    @InterfaceC1501a
    public void removeOnStyleLoadedListener(M4.m r52) {
        kotlin.jvm.internal.l.g(r52, "onStyleLoadedListener");
        checkNativeMap$default(this, "removeOnStyleLoadedListener", false, 2, null);
        this.nativeObserver.removeOnStyleLoadedListener(r52);
    }

    public final /* synthetic */ Expected removeViewAnnotation$maps_sdk_release(String r52) {
        kotlin.jvm.internal.l.g(r52, "viewId");
        checkNativeMap$default(this, "removeViewAnnotation", false, 2, null);
        return this.nativeMap.removeViewAnnotation(r52);
    }

    public final Cancelable resetFeatureStates(TypedFeaturesetDescriptor<?, ?> r32) {
        kotlin.jvm.internal.l.g(r32, "descriptor");
        return resetFeatureStates$default(this, r32, null, 2, null);
    }

    public Expected<String, None> setBounds(CameraBoundsOptions r52) {
        kotlin.jvm.internal.l.g(r52, "options");
        checkNativeMap$default(this, "setBounds", false, 2, null);
        return this.nativeMap.setBounds(r52);
    }

    @Override // L4.a
    public void setCamera(CameraOptions r52) {
        kotlin.jvm.internal.l.g(r52, "cameraOptions");
        checkNativeMap$default(this, "setCamera", false, 2, null);
        this.nativeMap.setCamera(r52);
    }

    @Override // L4.g
    public void setCameraAnimationHint(CameraAnimationHint r52) {
        kotlin.jvm.internal.l.g(r52, "cameraAnimationHint");
        checkNativeMap$default(this, "setCameraAnimationHint", false, 2, null);
        this.nativeMap.setCameraAnimationHint(r52);
    }

    public final /* synthetic */ void setCameraAnimationsPlugin$maps_sdk_release(D4.a r12) {
        this.cameraAnimationsPlugin = r12;
    }

    @Override // L4.a
    public void setCenterAltitudeMode(MapCenterAltitudeMode r52) {
        kotlin.jvm.internal.l.g(r52, "mode");
        checkNativeMap$default(this, "setCenterAltitudeMode", false, 2, null);
        this.nativeMap.setCenterAltitudeMode(r52);
    }

    public void setConstrainMode(ConstrainMode r52) {
        kotlin.jvm.internal.l.g(r52, "constrainMode");
        checkNativeMap$default(this, "setConstrainMode", false, 2, null);
        this.nativeMap.setConstrainMode(r52);
    }

    @InterfaceC1501a
    public final void setDebug(List<? extends MapDebugOptions> r52, boolean r6) {
        kotlin.jvm.internal.l.g(r52, "debugOptions");
        checkNativeMap$default(this, "setDebug", false, 2, null);
        this.nativeMap.setDebug(r52, r6);
    }

    public final void setDebugOptions$maps_sdk_release(Set<? extends MapDebugOptions> r52) {
        kotlin.jvm.internal.l.g(r52, "value");
        checkNativeMap$default(this, "setDebug", false, 2, null);
        NativeMapImpl r02 = this.nativeMap;
        r02.setDebug(r02.getDebug(), false);
        this.nativeMap.setDebug(AbstractC1545k.J0(r52), true);
    }

    public final <FS extends FeatureState> Cancelable setFeatureState(FeaturesetFeature<FS> r8, FS r9) {
        kotlin.jvm.internal.l.g(r8, "featuresetFeature");
        kotlin.jvm.internal.l.g(r9, "state");
        return setFeatureState$default(this, r8, r9, null, 4, null);
    }

    @Override // L4.g
    public void setGestureInProgress(boolean r52) {
        checkNativeMap$default(this, "setGestureInProgress", false, 2, null);
        this.nativeMap.setGestureInProgress(r52);
    }

    public final /* synthetic */ void setGesturesPlugin$maps_sdk_release(N4.c r12) {
        this.gesturesPlugin = r12;
    }

    public void setNorthOrientation(NorthOrientation r52) {
        kotlin.jvm.internal.l.g(r52, "northOrientation");
        checkNativeMap$default(this, "setNorthOrientation", false, 2, null);
        this.nativeMap.setNorthOrientation(r52);
    }

    public final void setPrefetchZoomDelta(byte r52) {
        checkNativeMap$default(this, "setPrefetchZoomDelta", false, 2, null);
        this.nativeMap.setPrefetchZoomDelta(r52);
    }

    public final /* synthetic */ void setRenderHandler$maps_sdk_release(Handler r12) {
        this.renderHandler = r12;
    }

    public final void setRenderWorldCopies(boolean r52) {
        checkNativeMap$default(this, "setRenderWorldCopies", false, 2, null);
        this.nativeMap.setRenderWorldCopies(r52);
    }

    public final void setScreenCullingShape(List<Vec2> r52) {
        kotlin.jvm.internal.l.g(r52, "shape");
        checkNativeMap$default(this, "setScreenCullingShape", false, 2, null);
        this.nativeMap.setScreenCullingShape(r52);
    }

    public final /* synthetic */ void setStyle$maps_sdk_release(Style r12) {
        this.style = r12;
    }

    public final /* synthetic */ void setStyleLoadInitiated$maps_sdk_release(boolean r12) {
        this.isStyleLoadInitiated = r12;
    }

    public final void setTileCacheBudget(TileCacheBudget r52) {
        checkNativeMap$default(this, "setTileCacheBudget", false, 2, null);
        this.nativeMap.setTileCacheBudget(r52);
    }

    @Override // L4.g
    public void setUserAnimationInProgress(boolean r52) {
        checkNativeMap$default(this, "setUserAnimationInProgress", false, 2, null);
        this.nativeMap.setUserAnimationInProgress(r52);
    }

    public final Expected<String, None> setViewAnnotationAvoidLayers$maps_sdk_release(HashSet<String> r52) {
        checkNativeMap$default(this, "setViewAnnotationAvoidLayers", false, 2, null);
        return this.nativeMap.setViewAnnotationAvoidLayers(r52);
    }

    public final /* synthetic */ void setViewAnnotationPositionsUpdateListener$maps_sdk_release(DelegatingViewAnnotationPositionsUpdateListener r52) {
        checkNativeMap$default(this, "setViewAnnotationPositionsUpdateListener", false, 2, null);
        this.nativeMap.setViewAnnotationPositionsUpdateListener(r52);
    }

    public void setViewportMode(ViewportMode r52) {
        kotlin.jvm.internal.l.g(r52, "viewportMode");
        checkNativeMap$default(this, "setViewportMode", false, 2, null);
        this.nativeMap.setViewportMode(r52);
    }

    public final void startPerformanceStatisticsCollection(PerformanceStatisticsOptions r52, PerformanceStatisticsCallback r6) {
        kotlin.jvm.internal.l.g(r52, "options");
        kotlin.jvm.internal.l.g(r6, "callback");
        checkNativeMap$default(this, "startPerformanceStatisticsCollection", false, 2, null);
        this.nativeMap.startPerformanceStatisticsCollection(r52, r6);
        this.performanceCollectionStatisticsStarted = true;
    }

    public final void stopPerformanceStatisticsCollection() {
        checkNativeMap$default(this, "stopPerformanceStatisticsCollection", false, 2, null);
        this.nativeMap.stopPerformanceStatisticsCollection();
        this.performanceCollectionStatisticsStarted = false;
    }

    public Cancelable subscribeCameraChanged(CameraChangedCallback r11) {
        kotlin.jvm.internal.l.g(r11, "cameraChangedCallback");
        checkNativeMap$default(this, "subscribeCameraChanged", false, 2, null);
        return NativeObserver.subscribeCameraChanged$default(this.nativeObserver, r11, null, null, 6, null);
    }

    @Override // L4.d
    public Cancelable subscribeCameraChangedCoalesced(CameraChangedCoalescedCallback r52) {
        kotlin.jvm.internal.l.g(r52, "cameraChangedCoalescedCallback");
        checkNativeMap$default(this, "subscribeCameraChangedCoalesced", false, 2, null);
        return NativeObserver.subscribeCameraChangedCoalesced$default(this.nativeObserver, r52, null, 2, null);
    }

    public Cancelable subscribeGenericEvent(String r11, GenericEventCallback r12) {
        kotlin.jvm.internal.l.g(r11, "eventName");
        kotlin.jvm.internal.l.g(r12, "genericEventCallback");
        checkNativeMap$default(this, "subscribeGenericEvent", false, 2, null);
        return NativeObserver.subscribeGenericEvent$default(this.nativeObserver, r11, r12, null, 4, null);
    }

    public Cancelable subscribeMapIdle(MapIdleCallback r11) {
        kotlin.jvm.internal.l.g(r11, "mapIdleCallback");
        checkNativeMap$default(this, "subscribeMapIdle", false, 2, null);
        return NativeObserver.subscribeMapIdle$default(this.nativeObserver, r11, null, null, 6, null);
    }

    public Cancelable subscribeMapLoaded(MapLoadedCallback r11) {
        kotlin.jvm.internal.l.g(r11, "mapLoadedCallback");
        checkNativeMap$default(this, "subscribeMapLoaded", false, 2, null);
        return NativeObserver.subscribeMapLoaded$default(this.nativeObserver, r11, null, null, 6, null);
    }

    public Cancelable subscribeMapLoadingError(MapLoadingErrorCallback r11) {
        kotlin.jvm.internal.l.g(r11, "mapLoadingErrorCallback");
        checkNativeMap$default(this, "subscribeMapLoadingError", false, 2, null);
        return NativeObserver.subscribeMapLoadingError$default(this.nativeObserver, r11, null, null, 6, null);
    }

    public Cancelable subscribeRenderFrameFinished(RenderFrameFinishedCallback r11) {
        kotlin.jvm.internal.l.g(r11, "renderFrameFinishedCallback");
        checkNativeMap$default(this, "subscribeRenderFrameFinished", false, 2, null);
        return NativeObserver.subscribeRenderFrameFinished$default(this.nativeObserver, r11, null, null, 6, null);
    }

    public Cancelable subscribeRenderFrameStarted(RenderFrameStartedCallback r11) {
        kotlin.jvm.internal.l.g(r11, "renderFrameStartedCallback");
        checkNativeMap$default(this, "subscribeRenderFrameStarted", false, 2, null);
        return NativeObserver.subscribeRenderFrameStarted$default(this.nativeObserver, r11, null, null, 6, null);
    }

    public Cancelable subscribeResourceRequest(ResourceRequestCallback r52) {
        kotlin.jvm.internal.l.g(r52, "resourceRequestCallback");
        checkNativeMap$default(this, "subscribeResourceRequest", false, 2, null);
        return NativeObserver.subscribeResourceRequest$default(this.nativeObserver, r52, null, 2, null);
    }

    public Cancelable subscribeSourceAdded(SourceAddedCallback r11) {
        kotlin.jvm.internal.l.g(r11, "sourceAddedCallback");
        checkNativeMap$default(this, "subscribeSourceAdded", false, 2, null);
        return NativeObserver.subscribeSourceAdded$default(this.nativeObserver, r11, null, null, 6, null);
    }

    public Cancelable subscribeSourceDataLoaded(SourceDataLoadedCallback r11) {
        kotlin.jvm.internal.l.g(r11, "sourceDataLoadedCallback");
        checkNativeMap$default(this, "subscribeSourceDataLoaded", false, 2, null);
        return NativeObserver.subscribeSourceDataLoaded$default(this.nativeObserver, r11, null, null, 6, null);
    }

    public Cancelable subscribeSourceRemoved(SourceRemovedCallback r11) {
        kotlin.jvm.internal.l.g(r11, "sourceRemovedCallback");
        checkNativeMap$default(this, "subscribeSourceRemoved", false, 2, null);
        return NativeObserver.subscribeSourceRemoved$default(this.nativeObserver, r11, null, null, 6, null);
    }

    public Cancelable subscribeStyleDataLoaded(StyleDataLoadedCallback r11) {
        kotlin.jvm.internal.l.g(r11, "styleDataLoadedCallback");
        checkNativeMap$default(this, "subscribeStyleDataLoaded", false, 2, null);
        return NativeObserver.subscribeStyleDataLoaded$default(this.nativeObserver, r11, null, null, 6, null);
    }

    public Cancelable subscribeStyleImageMissing(StyleImageMissingCallback r11) {
        kotlin.jvm.internal.l.g(r11, "styleImageMissingCallback");
        checkNativeMap$default(this, "subscribeStyleImageMissing", false, 2, null);
        return NativeObserver.subscribeStyleImageMissing$default(this.nativeObserver, r11, null, null, 6, null);
    }

    public Cancelable subscribeStyleImageRemoveUnused(StyleImageRemoveUnusedCallback r11) {
        kotlin.jvm.internal.l.g(r11, "styleImageRemoveUnusedCallback");
        checkNativeMap$default(this, "subscribeStyleImageRemoveUnused", false, 2, null);
        return NativeObserver.subscribeStyleImageRemoveUnused$default(this.nativeObserver, r11, null, null, 6, null);
    }

    public Cancelable subscribeStyleLoaded(StyleLoadedCallback r11) {
        kotlin.jvm.internal.l.g(r11, "styleLoadedCallback");
        checkNativeMap$default(this, "subscribeStyleLoaded", false, 2, null);
        return NativeObserver.subscribeStyleLoaded$default(this.nativeObserver, r11, null, null, 6, null);
    }

    public final List<CanonicalTileID> tileCover(TileCoverOptions r52, CameraOptions r6) {
        kotlin.jvm.internal.l.g(r52, "tileCoverOptions");
        checkNativeMap$default(this, "tileCover", false, 2, null);
        return this.nativeMap.tileCover(r52, r6);
    }

    public final void triggerRepaint() {
        checkNativeMap$default(this, "triggerRepaint", false, 2, null);
        this.nativeMap.triggerRepaint();
    }

    @Override // L4.f
    public Point unproject(MercatorCoordinate r22, double r32) {
        kotlin.jvm.internal.l.g(r22, "coordinate");
        Point r23 = Projection.unproject(r22, r32);
        kotlin.jvm.internal.l.f(r23, "unproject(coordinate, zoomScale)");
        return r23;
    }

    public final /* synthetic */ Expected updateViewAnnotation$maps_sdk_release(String r52, ViewAnnotationOptions r6) {
        kotlin.jvm.internal.l.g(r52, "viewId");
        kotlin.jvm.internal.l.g(r6, "options");
        checkNativeMap$default(this, "updateViewAnnotation", false, 2, null);
        return this.nativeMap.updateViewAnnotation(r52, r6);
    }

    public final void whenSizeReady(B5.a r52) {
        kotlin.jvm.internal.l.g(r52, "action");
        checkNativeMap$default(this, "whenSizeReady", false, 2, null);
        this.nativeMap.whenMapSizeReady(r52);
    }

    public /* synthetic */ MapboxMap(NativeMapImpl r12, NativeObserver r22, StyleObserver r32, kotlin.jvm.internal.f r42) {
        this(r12, r22, r32);
    }

    public static /* synthetic */ void loadStyle$default(MapboxMap r02, InterfaceC1668a r12, Style.OnStyleLoaded r22, int r32, Object r42) {
        if ((r32 & 2) == 0) goto L5;
        r22 = null;
    L5:
        r02.loadStyle(r12, r22);
    }

    public static /* synthetic */ void loadStyleJson$default(MapboxMap r12, String r22, Style.OnStyleLoaded r32, M4.c r42, int r52, Object r6) {
        if ((r52 & 2) == 0) goto L6;
        r32 = null;
    L6:
        if ((r52 & 4) == 0) goto L8;
        r42 = null;
    L8:
        r12.loadStyleJson(r22, r32, r42);
    }

    public static /* synthetic */ void loadStyleUri$default(MapboxMap r12, String r22, Style.OnStyleLoaded r32, M4.c r42, int r52, Object r6) {
        if ((r52 & 2) == 0) goto L6;
        r32 = null;
    L6:
        if ((r52 & 4) == 0) goto L8;
        r42 = null;
    L8:
        r12.loadStyleUri(r22, r32, r42);
    }

    public final Cancelable getGeoJsonClusterLeaves(String r12, Feature r13, QueryFeatureExtensionCallback r14) {
        kotlin.jvm.internal.l.g(r12, "sourceIdentifier");
        kotlin.jvm.internal.l.g(r13, "cluster");
        kotlin.jvm.internal.l.g(r14, "callback");
        return getGeoJsonClusterLeaves$default(this, r12, r13, 0, 0, r14, 12, null);
    }

    public double getMetersPerPixelAtLatitude(double r32) {
        return Projection.getMetersPerPixelAtLatitude(r32, getCameraState().getZoom());
    }

    public final void loadStyle(InterfaceC1668a r32) {
        kotlin.jvm.internal.l.g(r32, "styleExtension");
        loadStyle$default(this, r32, null, 2, null);
    }

    @InterfaceC1501a
    public final void loadStyleJson(String r22, Style.OnStyleLoaded r32, M4.c r42) {
        kotlin.jvm.internal.l.g(r22, "styleJson");
        loadStyleUri(r22, null, r32, r42);
    }

    public final <FF extends FeaturesetFeature<?>> Cancelable queryRenderedFeatures(TypedFeaturesetDescriptor<?, FF> r9, QueryRenderedFeaturesetFeaturesCallback<FF> r10) {
        kotlin.jvm.internal.l.g(r9, "descriptor");
        kotlin.jvm.internal.l.g(r10, "callback");
        return queryRenderedFeatures$default(this, r9, null, null, r10, 6, null);
    }

    public final <FS extends FeatureState, FSK extends FeatureStateKey<FS>> Cancelable removeFeatureState(FeaturesetFeature<FS> r8, FSK r9) {
        kotlin.jvm.internal.l.g(r8, "featuresetFeature");
        return removeFeatureState$default(this, r8, r9, null, 4, null);
    }

    public Cancelable resetFeatureStates(String r52, String r6, FeatureStateOperationCallback r7) {
        kotlin.jvm.internal.l.g(r52, "sourceId");
        kotlin.jvm.internal.l.g(r7, "callback");
        checkNativeMap$default(this, "resetFeatureState", false, 2, null);
        return this.nativeMap.resetFeatureStates(r52, r6, r7);
    }

    public final <FS extends FeatureState> Cancelable setFeatureState(TypedFeaturesetDescriptor<FS, ?> r9, FeaturesetFeatureId r10, FS r11) {
        kotlin.jvm.internal.l.g(r9, "descriptor");
        kotlin.jvm.internal.l.g(r10, "id");
        kotlin.jvm.internal.l.g(r11, "state");
        return setFeatureState$default(this, r9, r10, r11, null, 8, null);
    }

    private MapboxMap(NativeMapImpl r42, NativeObserver r52, StyleObserver r6) {
        super(r42.getMap(), 1.0f, new com.mapbox.common.module.cronet.a(5));
        this.isMapValid = true;
        this.interactions = new ArrayList();
        this.nativeMap = r42;
        this.nativeObserver = r52;
        this.styleObserver = r6;
    }

    public static /* synthetic */ void loadStyle$default(MapboxMap r12, InterfaceC1668a r22, TransitionOptions r32, Style.OnStyleLoaded r42, M4.c r52, int r6, Object r7) {
        if ((r6 & 2) == 0) goto L6;
        r32 = null;
    L6:
        if ((r6 & 4) == 0) goto L9;
        r42 = null;
    L9:
        if ((r6 & 8) == 0) goto L11;
        r52 = null;
    L11:
        r12.loadStyle(r22, r32, r42, r52);
    }

    public static /* synthetic */ Cancelable removeFeatureState$default(MapboxMap r02, TypedFeaturesetDescriptor r12, FeaturesetFeatureId r22, FeatureStateKey r32, FeatureStateOperationCallback r42, int r52, Object r6) {
        if ((r52 & 4) == 0) goto L6;
        r32 = null;
    L6:
        if ((r52 & 8) == 0) goto L9;
        r42 = new com.mapbox.common.module.cronet.a(8);
    L9:
        return r02.removeFeatureState(r12, r22, r32, r42);
    }

    public static /* synthetic */ Cancelable setFeatureState$default(MapboxMap r02, TypedFeaturesetDescriptor r12, FeaturesetFeatureId r22, FeatureState r32, FeatureStateOperationCallback r42, int r52, Object r6) {
        if ((r52 & 8) == 0) goto L6;
        r42 = new com.mapbox.common.module.cronet.a(7);
    L6:
        return r02.setFeatureState(r12, r22, r32, r42);
    }

    public final Cancelable getFeatureState(String r22, String r32, QueryFeatureStateCallback r42) {
        kotlin.jvm.internal.l.g(r22, "sourceId");
        kotlin.jvm.internal.l.g(r32, "featureId");
        kotlin.jvm.internal.l.g(r42, "callback");
        return getFeatureState(r22, null, r32, r42);
    }

    public final Cancelable getGeoJsonClusterLeaves(String r9, Feature r10, long r11, long r13, QueryFeatureExtensionCallback r15) {
        kotlin.jvm.internal.l.g(r9, "sourceIdentifier");
        kotlin.jvm.internal.l.g(r10, "cluster");
        kotlin.jvm.internal.l.g(r15, "callback");
        return this.nativeMap.queryFeatureExtensions(r9, r10, QFE_SUPER_CLUSTER, QFE_LEAVES, AbstractC1557w.W(new C1507g[]{new C1507g(QFE_LIMIT, new Value(r11)), new C1507g(QFE_OFFSET, new Value(r13))}), r15);
    }

    public final void getStyle(Style.OnStyleLoaded r52) {
        kotlin.jvm.internal.l.g(r52, "onStyleLoaded");
        C1514n r32 = null;
        checkNativeMap$default(this, "getStyle", false, 2, null);
        Style r02 = getStyle();
        if (r02 == null) goto L5;
        r52.onStyleLoaded(r02);
        r32 = C1514n.f14137a;
    L5:
        if (r32 != null) goto L8;
        this.styleObserver.addGetStyleListener(r52);
        return;
    }

    public final void loadStyle(String r12, Style.OnStyleLoaded r13) {
        kotlin.jvm.internal.l.g(r12, "style");
        checkNativeMap$default(this, "loadStyle", false, 2, null);
        initializeStyleLoad$default(this, r13, new j(), null, null, 12, null);
        applyStyle(r12);
    }

    @InterfaceC1501a
    public final void loadStyleJson(String r22, Style.OnStyleLoaded r32) {
        kotlin.jvm.internal.l.g(r22, "styleJson");
        kotlin.jvm.internal.l.g(r32, "onStyleLoaded");
        loadStyleUri(r22, null, r32, null);
    }

    @Override // L4.b
    public Cancelable queryRenderedFeatures(RenderedQueryGeometry r32, RenderedQueryOptions r42, QueryRenderedFeaturesCallback r52) {
        kotlin.jvm.internal.l.g(r32, "geometry");
        kotlin.jvm.internal.l.g(r42, "options");
        kotlin.jvm.internal.l.g(r52, "callback");
        checkNativeMap("queryRenderedFeatures", false);
        return this.nativeMap.queryRenderedFeatures(r32, r42, r52);
    }

    public final <FS extends FeatureState, FSK extends FeatureStateKey<FS>> Cancelable removeFeatureState(TypedFeaturesetDescriptor<FS, ?> r9, FeaturesetFeatureId r10) {
        kotlin.jvm.internal.l.g(r9, "descriptor");
        kotlin.jvm.internal.l.g(r10, "id");
        return removeFeatureState$default(this, r9, r10, null, null, 12, null);
    }

    public void setCamera(FreeCameraOptions r52) {
        kotlin.jvm.internal.l.g(r52, "freeCameraOptions");
        checkNativeMap$default(this, "setCamera", false, 2, null);
        this.nativeMap.setCamera(r52);
    }

    public Cancelable setFeatureState(String r11, String r12, String r13, Value r14, FeatureStateOperationCallback r15) {
        kotlin.jvm.internal.l.g(r11, "sourceId");
        kotlin.jvm.internal.l.g(r13, "featureId");
        kotlin.jvm.internal.l.g(r14, "state");
        kotlin.jvm.internal.l.g(r15, "callback");
        checkNativeMap$default(this, "setFeatureState", false, 2, null);
        return this.nativeMap.setFeatureState(r11, r12, r13, r14, r15);
    }

    public static /* synthetic */ void loadStyle$default(MapboxMap r12, InterfaceC1668a r22, Style.OnStyleLoaded r32, M4.c r42, int r52, Object r6) {
        if ((r52 & 2) == 0) goto L6;
        r32 = null;
    L6:
        if ((r52 & 4) == 0) goto L8;
        r42 = null;
    L8:
        r12.loadStyle(r22, r32, r42);
    }

    public final <FS extends FeatureState> Cancelable getFeatureState(FeaturesetFeature<FS> r52, FeatureStateCallback<FS> r6) {
        kotlin.jvm.internal.l.g(r52, "featuresetFeature");
        kotlin.jvm.internal.l.g(r6, "callback");
        checkNativeMap$default(this, "getFeatureState", false, 2, null);
        FeaturesetFeatureId r02 = r52.getId();
        if (r02 == null) goto L6;
        Cancelable r53 = this.nativeMap.getFeatureState(r52.getDescriptor().toFeaturesetDescriptor(), r02, new f(r52, r6));
        if (r53 == null) goto L6;
        return r53;
    L6:
        D4.c r54 = new D4.c(1);
        MapboxLogger.logE(TAG, "getFeatureState called but featuresetFeature.id is NULL!");
        return r54;
    }

    @InterfaceC1501a
    public final void loadStyleJson(String r22) {
        kotlin.jvm.internal.l.g(r22, "styleJson");
        loadStyleUri(r22, null, null, null);
    }

    public final <FS extends FeatureState, FSK extends FeatureStateKey<FS>> Cancelable removeFeatureState(TypedFeaturesetDescriptor<FS, ?> r9, FeaturesetFeatureId r10, FSK r11) {
        kotlin.jvm.internal.l.g(r9, "descriptor");
        kotlin.jvm.internal.l.g(r10, "id");
        return removeFeatureState$default(this, r9, r10, r11, null, 8, null);
    }

    public final Cancelable resetFeatureStates(String r22, FeatureStateOperationCallback r32) {
        kotlin.jvm.internal.l.g(r22, "sourceId");
        kotlin.jvm.internal.l.g(r32, "callback");
        return resetFeatureStates(r22, null, r32);
    }

    @InterfaceC1501a
    public CameraOptions cameraForCoordinates(List<Point> r52, CameraOptions r6, ScreenBox r7) {
        kotlin.jvm.internal.l.g(r52, "coordinates");
        kotlin.jvm.internal.l.g(r6, "camera");
        kotlin.jvm.internal.l.g(r7, "box");
        checkNativeMap$default(this, "cameraForCoordinates", false, 2, null);
        return this.nativeMap.cameraForCoordinates(Companion.access$calculateBoundingBox(Companion, r52), r6, r7);
    }

    public final <FF extends FeaturesetFeature<?>> Cancelable queryRenderedFeatures(TypedFeaturesetDescriptor<?, FF> r9, RenderedQueryGeometry r10, Value r11, QueryRenderedFeaturesetFeaturesCallback<FF> r12) {
        kotlin.jvm.internal.l.g(r9, "descriptor");
        kotlin.jvm.internal.l.g(r12, "callback");
        checkNativeMap$default(this, "queryRenderedFeatures", false, 2, null);
        NativeMapImpl r02 = this.nativeMap;
        if (r10 != null) goto L5;
        r10 = RenderedQueryGeometry.valueOf(new ScreenBox(new ScreenCoordinate(0.0d, 0.0d), new ScreenCoordinate(getSize().getWidth(), getSize().getHeight())));
    L5:
        kotlin.jvm.internal.l.f(r10, "geometry ?: RenderedQuer…uble())\n        )\n      )");
        return r02.queryRenderedFeatures(r10, v0.c.W(new FeaturesetQueryTarget(r9.toFeaturesetDescriptor(), r11, null)), new g(r9, r12));
    }

    public Cancelable removeFeatureState(String r11, String r12, String r13, String r14, FeatureStateOperationCallback r15) {
        kotlin.jvm.internal.l.g(r11, "sourceId");
        kotlin.jvm.internal.l.g(r13, "featureId");
        kotlin.jvm.internal.l.g(r15, "callback");
        checkNativeMap$default(this, "removeFeatureState", false, 2, null);
        return this.nativeMap.removeFeatureState(r11, r12, r13, r14, r15);
    }

    public final Cancelable resetFeatureStates(TypedFeaturesetDescriptor<?, ?> r52, FeatureStateOperationCallback r6) {
        kotlin.jvm.internal.l.g(r52, "descriptor");
        kotlin.jvm.internal.l.g(r6, "callback");
        checkNativeMap$default(this, "resetFeatureState", false, 2, null);
        return this.nativeMap.resetFeatureStates(r52.toFeaturesetDescriptor(), r6);
    }

    public final Cancelable setFeatureState(String r8, String r9, Value r10, FeatureStateOperationCallback r11) {
        kotlin.jvm.internal.l.g(r8, "sourceId");
        kotlin.jvm.internal.l.g(r9, "featureId");
        kotlin.jvm.internal.l.g(r10, "state");
        kotlin.jvm.internal.l.g(r11, "callback");
        return setFeatureState(r8, null, r9, r10, r11);
    }

    public final <FS extends FeatureState> Cancelable setFeatureState(FeaturesetFeature<FS> r52, FS r6, FeatureStateOperationCallback r7) {
        kotlin.jvm.internal.l.g(r52, "featuresetFeature");
        kotlin.jvm.internal.l.g(r6, "state");
        kotlin.jvm.internal.l.g(r7, "callback");
        checkNativeMap$default(this, "setFeatureState", false, 2, null);
        FeaturesetFeatureId r02 = r52.getId();
        if (r02 == null) goto L6;
        Cancelable r53 = this.nativeMap.setFeatureState(r52.getDescriptor().toFeaturesetDescriptor(), r02, r6.getInternalState(), r7);
        if (r53 == null) goto L6;
        return r53;
    L6:
        D4.c r54 = new D4.c(2);
        MapboxLogger.logE(TAG, "setFeatureState called but featuresetFeature.id is NULL!");
        return r54;
    }

    public CameraOptions cameraForCoordinates(List<Point> r11, CameraOptions r12, EdgeInsets r13, Double r14, ScreenCoordinate r15) {
        kotlin.jvm.internal.l.g(r11, "coordinates");
        kotlin.jvm.internal.l.g(r12, "camera");
        checkNativeMap$default(this, "cameraForCoordinates", false, 2, null);
        if (this.nativeMap.getSizeSet$maps_sdk_release() == true) goto L6;
        CameraOptions r112 = new CameraOptions.Builder().build();
        kotlin.jvm.internal.l.f(r112, "Builder().apply(block).build()");
        return r112;
    L6:
        CameraOptions r113 = this.nativeMap.cameraForCoordinates(Companion.access$calculateBoundingBox(Companion, r11), r12, r13, r14, r15).getValueOrElse(new k(r11, r12, r13, r14, r15, this, 1));
        kotlin.jvm.internal.l.f(r113, "nativeMap.cameraForCoord…e cameraOptions { }\n    }");
        return r113;
    }

    public final void loadStyle(final InterfaceC1668a r52, Style.OnStyleLoaded r6) {
        kotlin.jvm.internal.l.g(r52, "styleExtension");
        final int r12 = 0;
        checkNativeMap$default(this, "loadStyle", false, 2, null);
        Style.OnStyleLoaded r02 = new i(r52, r12);
        final int r22 = 1;
        Style.OnStyleLoaded r13 = new i(r52, r22);
        final int r32 = 2;
        initializeStyleLoad(r6, r02, new i(r52, r32), r13);
        applyStyle((String) ((E) r52).f524a);
    }

    public final Cancelable removeFeatureState(String r8, String r9, String r10, FeatureStateOperationCallback r11) {
        kotlin.jvm.internal.l.g(r8, "sourceId");
        kotlin.jvm.internal.l.g(r10, "featureId");
        kotlin.jvm.internal.l.g(r11, "callback");
        return removeFeatureState(r8, r9, r10, null, r11);
    }

    public final Cancelable removeFeatureState(String r8, String r9, FeatureStateOperationCallback r10) {
        kotlin.jvm.internal.l.g(r8, "sourceId");
        kotlin.jvm.internal.l.g(r9, "featureId");
        kotlin.jvm.internal.l.g(r10, "callback");
        return removeFeatureState(r8, null, r9, null, r10);
    }

    private MapboxMap(NativeMapImpl r8, NativeObserver r9, float r10) {
        super(r8.getMap(), r10, new C0091p(r9, 13));
        this.isMapValid = true;
        this.interactions = new ArrayList();
        this.nativeMap = r8;
        this.nativeObserver = r9;
        C0091p r6 = new C0091p(this, 14);
        this.styleObserver = new StyleObserver(r8.getMap(), new C4.j(this, 2), r9, r10, r6);
    }

    public final <FS extends FeatureState, FSK extends FeatureStateKey<FS>> Cancelable removeFeatureState(FeaturesetFeature<FS> r52, FSK r6, FeatureStateOperationCallback r7) {
        kotlin.jvm.internal.l.g(r52, "featuresetFeature");
        kotlin.jvm.internal.l.g(r7, "callback");
        String r32 = null;
        checkNativeMap$default(this, "removeFeatureState", false, 2, null);
        FeaturesetFeatureId r02 = r52.getId();
        if (r02 == null) goto L9;
        NativeMapImpl r12 = this.nativeMap;
        FeaturesetDescriptor r53 = r52.getDescriptor().toFeaturesetDescriptor();
        if (r6 == null) goto L7;
        r32 = r6.getKey();
    L7:
        Cancelable r54 = r12.removeFeatureState(r53, r02, r32, r7);
        if (r54 == null) goto L9;
        return r54;
    L9:
        D4.c r55 = new D4.c(3);
        MapboxLogger.logE(TAG, "removeFeatureState called but featuresetFeature.id is NULL!");
        return r55;
    }

    public final <FS extends FeatureState> Cancelable getFeatureState(TypedFeaturesetDescriptor<FS, ?> r52, FeaturesetFeatureId r6, FeatureStateCallback<FS> r7) {
        kotlin.jvm.internal.l.g(r52, "descriptor");
        kotlin.jvm.internal.l.g(r6, "id");
        kotlin.jvm.internal.l.g(r7, "callback");
        checkNativeMap$default(this, "getFeatureState", false, 2, null);
        return this.nativeMap.getFeatureState(r52.toFeaturesetDescriptor(), r6, new e(r7, r52));
    }

    @InterfaceC1501a
    public final void loadStyle(InterfaceC1668a r12, TransitionOptions r22, Style.OnStyleLoaded r32, M4.c r42) {
        kotlin.jvm.internal.l.g(r12, "styleExtension");
        loadStyle(r12, r32);
    }

    @Override // L4.a
    public void cameraForCoordinates(List<Point> r12, CameraOptions r13, EdgeInsets r14, Double r15, ScreenCoordinate r16, B5.c r17) {
        kotlin.jvm.internal.l.g(r12, "coordinates");
        kotlin.jvm.internal.l.g(r13, "camera");
        kotlin.jvm.internal.l.g(r17, "result");
        checkNativeMap$default(this, "cameraForCoordinates", false, 2, null);
        this.nativeMap.whenMapSizeReady(new AnonymousClass3(r17, this, r12, r13, r14, r15, r16));
    }

    @InterfaceC1501a
    public final void loadStyle(InterfaceC1668a r12, Style.OnStyleLoaded r22, M4.c r32) {
        kotlin.jvm.internal.l.g(r12, "styleExtension");
        loadStyle(r12, r22);
    }

    public final <FS extends FeatureState> Cancelable setFeatureState(TypedFeaturesetDescriptor<FS, ?> r52, FeaturesetFeatureId r6, FS r7, FeatureStateOperationCallback r8) {
        kotlin.jvm.internal.l.g(r52, "descriptor");
        kotlin.jvm.internal.l.g(r6, "id");
        kotlin.jvm.internal.l.g(r7, "state");
        kotlin.jvm.internal.l.g(r8, "callback");
        checkNativeMap$default(this, "setFeatureState", false, 2, null);
        return this.nativeMap.setFeatureState(r52.toFeaturesetDescriptor(), r6, r7.getInternalState(), r8);
    }

    public final <FS extends FeatureState, FSK extends FeatureStateKey<FS>> Cancelable removeFeatureState(TypedFeaturesetDescriptor<FS, ?> r52, FeaturesetFeatureId r6, FSK r7, FeatureStateOperationCallback r8) {
        kotlin.jvm.internal.l.g(r52, "descriptor");
        kotlin.jvm.internal.l.g(r6, "id");
        kotlin.jvm.internal.l.g(r8, "callback");
        String r32 = null;
        checkNativeMap$default(this, "removeFeatureState", false, 2, null);
        NativeMapImpl r02 = this.nativeMap;
        FeaturesetDescriptor r53 = r52.toFeaturesetDescriptor();
        if (r7 == null) goto L6;
        r32 = r7.getKey();
    L6:
        return r02.removeFeatureState(r53, r6, r32, r8);
    }

    @InterfaceC1501a
    public final void loadStyleUri(String r22, Style.OnStyleLoaded r32, M4.c r42) {
        kotlin.jvm.internal.l.g(r22, "styleUri");
        loadStyleUri(r22, null, r32, r42);
    }

    @InterfaceC1501a
    public final void loadStyleUri(String r22, Style.OnStyleLoaded r32) {
        kotlin.jvm.internal.l.g(r22, "styleUri");
        kotlin.jvm.internal.l.g(r32, "onStyleLoaded");
        loadStyleUri(r22, null, r32, null);
    }

    @InterfaceC1501a
    public final void loadStyleUri(String r22) {
        kotlin.jvm.internal.l.g(r22, "styleUri");
        loadStyleUri(r22, null, null, null);
    }
}
