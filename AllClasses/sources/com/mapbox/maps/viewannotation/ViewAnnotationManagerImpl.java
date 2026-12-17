package com.mapbox.maps.viewannotation;

import A.AbstractC0028w;
import android.graphics.Rect;
import android.os.Looper;
import android.view.Choreographer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.asynclayoutinflater.view.AsyncLayoutInflater;
import com.mapbox.bindgen.Expected;
import com.mapbox.geojson.Geometry;
import com.mapbox.geojson.Point;
import com.mapbox.maps.AnnotatedFeature;
import com.mapbox.maps.AnnotatedLayerFeature;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.CoordinateBounds;
import com.mapbox.maps.DelegatingViewAnnotationPositionDescriptor;
import com.mapbox.maps.DelegatingViewAnnotationPositionsUpdateListener;
import com.mapbox.maps.EdgeInsets;
import com.mapbox.maps.MapView;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.MapboxViewAnnotationException;
import com.mapbox.maps.ProjectedMeters;
import com.mapbox.maps.R;
import com.mapbox.maps.ScreenCoordinate;
import com.mapbox.maps.ViewAnnotationAnchor;
import com.mapbox.maps.ViewAnnotationAnchorConfig;
import com.mapbox.maps.ViewAnnotationOptions;
import com.mapbox.maps.renderer.MapboxRenderThread;
import com.mapbox.maps.util.CameraOptionsUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import o5.C1507g;
import o5.C1512l;
import o5.C1514n;
import p5.AbstractC1546l;
import p5.AbstractC1557w;
import p5.C1553s;

/* loaded from: classes.dex */
public final class ViewAnnotationManagerImpl extends DelegatingViewAnnotationPositionsUpdateListener implements ViewAnnotationManager {
    public static final Companion Companion = null;
    private static final String EXCEPTION_TEXT_FEATURE_IS_NULL = "Annotated feature can not be null!";
    private static final int MAX_ADJUST_BOUNDS_COUNTER = 2;
    private static final String TAG = "ViewAnnotationImpl";
    private static final int USER_FIXED_DIMENSION = -1;
    private List<DelegatingViewAnnotationPositionDescriptor> currentPositionDescriptors;
    private final MapboxMap mapboxMap;
    private final float pixelRatio;
    private final MapboxRenderThread renderThread;
    private volatile List<DelegatingViewAnnotationPositionDescriptor> updatedPositionDescriptors;
    private final Map<String, ViewAnnotation> viewAnnotations;
    private final FrameLayout viewAnnotationsLayout;
    private final CopyOnWriteArraySet<OnViewAnnotationUpdatedListener> viewUpdatedListenerSet;

    public static final class Companion {
        public /* synthetic */ Companion(f r12) {
            this();
        }

        public final boolean needToReorderZ$maps_sdk_release(List<DelegatingViewAnnotationPositionDescriptor> r8, List<DelegatingViewAnnotationPositionDescriptor> r9) {
            l.g(r8, "currentPositionDescriptors");
            l.g(r9, "updatedPositionDescriptors");
            if (r8.size() >= r9.size()) goto L6;
            return true;
        L6:
            if (r8.isEmpty() == false) goto L8;
        L32:
            return false;
        L8:
            if (r9.isEmpty() == true) goto L32;
            LinkedHashSet r02 = new LinkedHashSet();
            int r32 = 0;
            int r42 = 0;
        L12:
            if (r32 >= r8.size()) goto L27;
            if (r42 >= r9.size()) goto L27;
            if (l.c(r8.get(r32).getIdentifier(), r9.get(r42).getIdentifier()) == true) goto L17;
            if (r02.contains(r9.get(r42).getIdentifier()) == true) goto L20;
        L22:
            if (r32 >= r8.size()) goto L12;
            if (l.c(r8.get(r32).getIdentifier(), r9.get(r42).getIdentifier()) == true) goto L12;
            String r52 = r8.get(r32).getIdentifier();
            l.f(r52, "currentPositionDescripto…[currentIndex].identifier");
            r02.add(r52);
            r32 = r32 + 1;
            goto L22
        L20:
            return true;
        L17:
            r32 = r32 + 1;
            r42 = r42 + 1;
        L27:
            if (r42 >= r9.size()) goto L32;
            if (r02.contains(r9.get(r42).getIdentifier()) == true) goto L30;
            r42 = r42 + 1;
            goto L27
        L30:
            return true;
        }

        private Companion() {
        }
    }

    public static final class ViewAnnotation {
        private View.OnAttachStateChangeListener attachStateListener;
        private boolean handleVisibilityAutomatically;
        private final String id;
        private boolean isPositioned;
        private int measuredHeight;
        private int measuredWidth;
        private DelegatingViewAnnotationPositionDescriptor positionDescriptor;
        private final View view;
        private ViewGroup.LayoutParams viewLayoutParams;
        private ViewAnnotationVisibility visibility;

        public ViewAnnotation(View r22, ViewGroup.LayoutParams r32, View.OnAttachStateChangeListener r42, boolean r52, ViewAnnotationVisibility r6, int r7, int r8, DelegatingViewAnnotationPositionDescriptor r9, boolean r10, String r11) {
            l.g(r22, "view");
            l.g(r32, "viewLayoutParams");
            l.g(r6, "visibility");
            l.g(r11, "id");
            this.view = r22;
            this.viewLayoutParams = r32;
            this.attachStateListener = r42;
            this.handleVisibilityAutomatically = r52;
            this.visibility = r6;
            this.measuredWidth = r7;
            this.measuredHeight = r8;
            this.positionDescriptor = r9;
            this.isPositioned = r10;
            this.id = r11;
        }

        public static /* synthetic */ ViewAnnotation copy$default(ViewAnnotation r11, View r12, ViewGroup.LayoutParams r13, View.OnAttachStateChangeListener r14, boolean r15, ViewAnnotationVisibility r16, int r17, int r18, DelegatingViewAnnotationPositionDescriptor r19, boolean r20, String r21, int r22, Object r23) {
            if ((r22 & 1) == 0) goto L5;
            View r24 = r11.view;
        L7:
            if ((r22 & 2) == 0) goto L9;
            ViewGroup.LayoutParams r32 = r11.viewLayoutParams;
        L11:
            if ((r22 & 4) == 0) goto L13;
            View.OnAttachStateChangeListener r42 = r11.attachStateListener;
        L15:
            if ((r22 & 8) == 0) goto L17;
            boolean r52 = r11.handleVisibilityAutomatically;
        L19:
            if ((r22 & 16) == 0) goto L21;
            ViewAnnotationVisibility r6 = r11.visibility;
        L23:
            if ((r22 & 32) == 0) goto L25;
            int r7 = r11.measuredWidth;
        L27:
            if ((r22 & 64) == 0) goto L29;
            int r8 = r11.measuredHeight;
        L31:
            if ((r22 & 128) == 0) goto L33;
            DelegatingViewAnnotationPositionDescriptor r9 = r11.positionDescriptor;
        L35:
            if ((r22 & 256) == 0) goto L37;
            boolean r10 = r11.isPositioned;
        L39:
            if ((r22 & 512) == 0) goto L41;
            String r110 = r11.id;
        L43:
            return r11.copy(r24, r32, r42, r52, r6, r7, r8, r9, r10, r110);
        L41:
            r110 = r21;
            goto L43
        L37:
            r10 = r20;
            goto L39
        L33:
            r9 = r19;
            goto L35
        L29:
            r8 = r18;
            goto L31
        L25:
            r7 = r17;
            goto L27
        L21:
            r6 = r16;
            goto L23
        L17:
            r52 = r15;
            goto L19
        L13:
            r42 = r14;
            goto L15
        L9:
            r32 = r13;
            goto L11
        L5:
            r24 = r12;
            goto L7
        }

        public final View component1() {
            return this.view;
        }

        public final String component10() {
            return this.id;
        }

        public final ViewGroup.LayoutParams component2() {
            return this.viewLayoutParams;
        }

        public final View.OnAttachStateChangeListener component3() {
            return this.attachStateListener;
        }

        public final boolean component4() {
            return this.handleVisibilityAutomatically;
        }

        public final ViewAnnotationVisibility component5() {
            return this.visibility;
        }

        public final int component6() {
            return this.measuredWidth;
        }

        public final int component7() {
            return this.measuredHeight;
        }

        public final DelegatingViewAnnotationPositionDescriptor component8() {
            return this.positionDescriptor;
        }

        public final boolean component9() {
            return this.isPositioned;
        }

        public final ViewAnnotation copy(View r13, ViewGroup.LayoutParams r14, View.OnAttachStateChangeListener r15, boolean r16, ViewAnnotationVisibility r17, int r18, int r19, DelegatingViewAnnotationPositionDescriptor r20, boolean r21, String r22) {
            l.g(r13, "view");
            l.g(r14, "viewLayoutParams");
            l.g(r17, "visibility");
            l.g(r22, "id");
            return new ViewAnnotation(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22);
        }

        public boolean equals(Object r52) {
            if (this != r52) goto L6;
            return true;
        L6:
            if ((r52 instanceof ViewAnnotation) == true) goto L8;
            return false;
        L8:
            ViewAnnotation r53 = (ViewAnnotation) r52;
            if (l.c(this.view, r53.view) == true) goto L12;
            return false;
        L12:
            if (l.c(this.viewLayoutParams, r53.viewLayoutParams) == true) goto L15;
            return false;
        L15:
            if (l.c(this.attachStateListener, r53.attachStateListener) == true) goto L18;
            return false;
        L18:
            if (this.handleVisibilityAutomatically == r53.handleVisibilityAutomatically) goto L21;
            return false;
        L21:
            if (this.visibility == r53.visibility) goto L24;
            return false;
        L24:
            if (this.measuredWidth == r53.measuredWidth) goto L27;
            return false;
        L27:
            if (this.measuredHeight == r53.measuredHeight) goto L30;
            return false;
        L30:
            if (l.c(this.positionDescriptor, r53.positionDescriptor) == true) goto L33;
            return false;
        L33:
            if (this.isPositioned == r53.isPositioned) goto L36;
            return false;
        L36:
            if (l.c(this.id, r53.id) == true) goto L38;
            return false;
        L38:
            return true;
        }

        public final View.OnAttachStateChangeListener getAttachStateListener() {
            return this.attachStateListener;
        }

        public final boolean getHandleVisibilityAutomatically() {
            return this.handleVisibilityAutomatically;
        }

        public final String getId() {
            return this.id;
        }

        public final int getMeasuredHeight() {
            return this.measuredHeight;
        }

        public final int getMeasuredWidth() {
            return this.measuredWidth;
        }

        public final DelegatingViewAnnotationPositionDescriptor getPositionDescriptor() {
            return this.positionDescriptor;
        }

        public final View getView() {
            return this.view;
        }

        public final ViewGroup.LayoutParams getViewLayoutParams() {
            return this.viewLayoutParams;
        }

        public final ViewAnnotationVisibility getVisibility() {
            return this.visibility;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public int hashCode() {
            int r12 = (this.viewLayoutParams.hashCode() + (this.view.hashCode() * 31)) * 31;
            View.OnAttachStateChangeListener r02 = this.attachStateListener;
            int r22 = 0;
            if (r02 != null) goto L5;
            int r03 = 0;
        L6:
            int r13 = (r12 + r03) * 31;
            boolean r04 = this.handleVisibilityAutomatically;
            int r32 = 1;
            int r05 = r04;
            if (r04 == 0) goto L9;
            r05 = 1;
        L9:
            int r06 = (((((this.visibility.hashCode() + ((r13 + r05) * 31)) * 31) + this.measuredWidth) * 31) + this.measuredHeight) * 31;
            DelegatingViewAnnotationPositionDescriptor r14 = this.positionDescriptor;
            if (r14 == null) goto L13;
            r22 = r14.hashCode();
        L13:
            int r07 = (r06 + r22) * 31;
            boolean r15 = this.isPositioned;
            if (r15 == true) goto L18;
            r32 = r15 ? 1 : 0;
        L18:
            return this.id.hashCode() + ((r07 + r32) * 31);
        L5:
            r03 = r02.hashCode();
            goto L6
        }

        public final boolean isPositioned() {
            return this.isPositioned;
        }

        public final boolean isVisible() {
            ViewAnnotationVisibility r02 = this.visibility;
            if (r02 != ViewAnnotationVisibility.VISIBLE_AND_POSITIONED) goto L5;
        L8:
            return true;
        L5:
            if (r02 == ViewAnnotationVisibility.VISIBLE_AND_NOT_POSITIONED) goto L8;
            return false;
        }

        public final void setAttachStateListener(View.OnAttachStateChangeListener r12) {
            this.attachStateListener = r12;
        }

        public final void setHandleVisibilityAutomatically(boolean r12) {
            this.handleVisibilityAutomatically = r12;
        }

        public final void setMeasuredHeight(int r12) {
            this.measuredHeight = r12;
        }

        public final void setMeasuredWidth(int r12) {
            this.measuredWidth = r12;
        }

        public final void setPositionDescriptor(DelegatingViewAnnotationPositionDescriptor r12) {
            this.positionDescriptor = r12;
        }

        public final void setPositioned(boolean r12) {
            this.isPositioned = r12;
        }

        public final void setViewLayoutParams(ViewGroup.LayoutParams r22) {
            l.g(r22, "<set-?>");
            this.viewLayoutParams = r22;
        }

        public final void setVisibility(ViewAnnotationVisibility r22) {
            l.g(r22, "<set-?>");
            this.visibility = r22;
        }

        public String toString() {
            StringBuilder r02 = new StringBuilder("ViewAnnotation(view=");
            r02.append(this.view);
            r02.append(", viewLayoutParams=");
            r02.append(this.viewLayoutParams);
            r02.append(", attachStateListener=");
            r02.append(this.attachStateListener);
            r02.append(", handleVisibilityAutomatically=");
            r02.append(this.handleVisibilityAutomatically);
            r02.append(", visibility=");
            r02.append(this.visibility);
            r02.append(", measuredWidth=");
            r02.append(this.measuredWidth);
            r02.append(", measuredHeight=");
            r02.append(this.measuredHeight);
            r02.append(", positionDescriptor=");
            r02.append(this.positionDescriptor);
            r02.append(", isPositioned=");
            r02.append(this.isPositioned);
            r02.append(", id=");
            return AbstractC0028w.q(r02, this.id, ')');
        }

        public /* synthetic */ ViewAnnotation(View r14, ViewGroup.LayoutParams r15, View.OnAttachStateChangeListener r16, boolean r17, ViewAnnotationVisibility r18, int r19, int r20, DelegatingViewAnnotationPositionDescriptor r21, boolean r22, String r23, int r24, f r25) {
            if ((r24 & 4) == 0) goto L5;
            View.OnAttachStateChangeListener r52 = null;
        L7:
            if ((r24 & 512) == 0) goto L9;
            String r02 = UUID.randomUUID().toString();
            l.f(r02, "randomUUID().toString()");
            String r12 = r02;
        L10:
            this(r14, r15, r52, r17, r18, r19, r20, r21, r22, r12);
            return;
        L9:
            r12 = r23;
            goto L10
        L5:
            r52 = r16;
            goto L7
        }
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
            int[] r02 = new int[ViewAnnotationAnchor.values().length];
            r02[ViewAnnotationAnchor.TOP.ordinal()] = 1;     // Catch: NoSuchFieldError -> L13
        L23:
            r02[ViewAnnotationAnchor.TOP_LEFT.ordinal()] = 2;     // Catch: NoSuchFieldError -> L14
        L35:
            r02[ViewAnnotationAnchor.TOP_RIGHT.ordinal()] = 3;     // Catch: NoSuchFieldError -> L15
        L25:
            r02[ViewAnnotationAnchor.BOTTOM.ordinal()] = 4;     // Catch: NoSuchFieldError -> L16
        L27:
            r02[ViewAnnotationAnchor.BOTTOM_LEFT.ordinal()] = 5;     // Catch: NoSuchFieldError -> L17
        L21:
            r02[ViewAnnotationAnchor.BOTTOM_RIGHT.ordinal()] = 6;     // Catch: NoSuchFieldError -> L18
        L29:
            r02[ViewAnnotationAnchor.LEFT.ordinal()] = 7;     // Catch: NoSuchFieldError -> L19
        L31:
            r02[ViewAnnotationAnchor.RIGHT.ordinal()] = 8;     // Catch: NoSuchFieldError -> L20
        L11:
            $EnumSwitchMapping$0 = r02;
        }
    }

    /* renamed from: com.mapbox.maps.viewannotation.ViewAnnotationManagerImpl$cameraForAnnotationsImpl$1, reason: invalid class name and case insensitive filesystem */
    public static final class C09581 extends m implements B5.c {
        final /* synthetic */ CameraOptions $cameraOptionsWithNoZoom;
        final /* synthetic */ EdgeInsets $edgeInsets;
        final /* synthetic */ B5.c $resultCallback;
        final /* synthetic */ List<ViewAnnotation> $viewAnnotations;
        final /* synthetic */ ViewAnnotationManagerImpl this$0;

        public C09581(ViewAnnotationManagerImpl r12, EdgeInsets r22, List<ViewAnnotation> r32, CameraOptions r42, B5.c r52) {
            this.this$0 = r12;
            this.$edgeInsets = r22;
            this.$viewAnnotations = r32;
            this.$cameraOptionsWithNoZoom = r42;
            this.$resultCallback = r52;
            super(1);
        }

        @Override // B5.c
        public /* bridge */ /* synthetic */ Object invoke(Object r12) {
            invoke((CameraOptions) r12);
            return C1514n.f14137a;
        }

        public final void invoke(CameraOptions r8) {
            l.g(r8, "cameraForViewAnnotationPoints");
            ViewAnnotationManagerImpl.access$adjustCameraForAnnotations(this.this$0, r8, this.$edgeInsets, this.$viewAnnotations, this.$cameraOptionsWithNoZoom, this.$resultCallback);
        }
    }

    static {
        Companion = new Companion(null);
    }

    public /* synthetic */ ViewAnnotationManagerImpl(MapView r12, FrameLayout r22, int r32, f r42) {
        if ((r32 & 2) == 0) goto L5;
        r22 = new FrameLayout(r12.getContext());
    L5:
        this(r12, r22);
    }

    public static /* synthetic */ void a(ViewAnnotation r02, ViewAnnotationManagerImpl r12) {
        buildDrawListener$lambda$21(r02, r12);
    }

    public static final /* synthetic */ CameraOptions access$adjustCameraForAnnotations(ViewAnnotationManagerImpl r02, CameraOptions r12, EdgeInsets r22, List r32, CameraOptions r42, B5.c r52) {
        return r02.adjustCameraForAnnotations(r12, r22, r32, r42, r52);
    }

    private static final void addViewAnnotation$lambda$0(ViewAnnotationManagerImpl r02, ViewAnnotationOptions r12, B5.c r22, View r32, int r42, ViewGroup r52) {
        l.g(r02, "this$0");
        l.g(r12, "$options");
        l.g(r22, "$asyncInflateCallback");
        l.g(r32, "view");
        r02.prepareViewAnnotation(r32, r12);
        r22.invoke(r32);
    }

    private final CameraOptions adjustCameraForAnnotations(CameraOptions r29, EdgeInsets r30, List<ViewAnnotation> r31, CameraOptions r32, B5.c r33) {
        CameraOptions r6 = null;
        if (CameraOptionsUtils.isEmpty(r29) == true) goto L5;
        CameraOptions r52 = r29;
        boolean r7 = false;
        int r8 = 1;
        C1512l r9 = null;
        C1512l r10 = null;
        C1512l r11 = null;
        C1512l r12 = null;
    L7:
        if (r7 == true) goto L75;
        if (r8 > 2) goto L75;
        Double r53 = r52.getZoom();
        r8 = r8 + 1;
        Iterator<T> r72 = r31.iterator();
        C1512l r13 = r12;
        C1512l r122 = r11;
        C1512l r112 = r10;
        C1512l r102 = r9;
        boolean r92 = true;
    L11:
        if (r72.hasNext() == false) goto L35;
        ViewAnnotation r14 = (ViewAnnotation) r72.next();
        Rect r15 = getViewAnnotationOptionsFrame(r14, r14.getPositionDescriptor());
        if (r15 != null) goto L15;
        r15 = new Rect(0, 0, 0, 0);
    L15:
        CoordinateBounds r16 = calculateCoordinateBoundForAnnotation(r14, r15, r53);
        if (r16 == null) goto L11;
        if (r102 != null) goto L20;
    L21:
        r102 = new C1512l(r14, r15, Double.valueOf(r16.north()));
        r92 = false;
    L22:
        if (r112 != null) goto L24;
    L25:
        r112 = new C1512l(r14, r15, Double.valueOf(r16.east()));
        r92 = false;
    L26:
        if (r13 != null) goto L28;
    L29:
        r13 = new C1512l(r14, r15, Double.valueOf(r16.south()));
        r92 = false;
    L30:
        if (r122 != null) goto L32;
    L33:
        r122 = new C1512l(r14, r15, Double.valueOf(r16.west()));
        r92 = false;
        goto L11
    L32:
        if (((Number) r122.f14135c).doubleValue() <= r16.west()) goto L11;
    L28:
        if (((Number) r13.f14135c).doubleValue() <= r16.south()) goto L30;
    L24:
        if (((Number) r112.f14135c).doubleValue() >= r16.east()) goto L26;
    L20:
        if (((Number) r102.f14135c).doubleValue() >= r16.north()) goto L22;
    L35:
        if (r102 == null) goto L73;
        if (r112 == null) goto L73;
        if (r13 == null) goto L73;
        if (r122 == null) goto L73;
        Object r54 = r122.f14133a;
        Point r55 = coordinate((ViewAnnotation) r54, ((ViewAnnotation) r54).getPositionDescriptor());
        l.d(r55);
        double r56 = r55.longitude();
        Object r73 = r13.f14133a;
        Point r74 = coordinate((ViewAnnotation) r73, ((ViewAnnotation) r73).getPositionDescriptor());
        l.d(r74);
        Point r57 = Point.fromLngLat(r56, r74.latitude());
        Object r62 = r112.f14133a;
        Point r63 = coordinate((ViewAnnotation) r62, ((ViewAnnotation) r62).getPositionDescriptor());
        l.d(r63);
        double r64 = r63.longitude();
        Object r142 = r102.f14133a;
        Point r143 = coordinate((ViewAnnotation) r142, ((ViewAnnotation) r142).getPositionDescriptor());
        l.d(r143);
        List<Point> r18 = AbstractC1546l.e0(new Point[]{r57, Point.fromLngLat(r64, r143.latitude())});
        if (r30 == null) goto L43;
        Number r65 = Double.valueOf(r30.getTop());
    L44:
        double r66 = r65.doubleValue();
        Rect r144 = (Rect) r102.f14134b;
        if (r144 == null) goto L47;
        Number r145 = Integer.valueOf(r144.top);
    L48:
        double r20 = Math.abs(r145.doubleValue()) + r66;
        if (r30 == null) goto L51;
        Number r67 = Double.valueOf(r30.getLeft());
    L52:
        double r68 = r67.doubleValue();
        Rect r146 = (Rect) r122.f14134b;
        if (r146 == null) goto L55;
        Number r147 = Integer.valueOf(r146.left);
    L56:
        double r22 = Math.abs(r147.doubleValue()) + r68;
        if (r30 == null) goto L59;
        Number r69 = Double.valueOf(r30.getBottom());
    L60:
        double r610 = r69.doubleValue();
        Rect r148 = (Rect) r13.f14134b;
        if (r148 == null) goto L63;
        Number r149 = Integer.valueOf(r148.bottom);
    L64:
        double r24 = Math.abs(r149.doubleValue()) + r610;
        if (r30 == null) goto L67;
        Number r611 = Double.valueOf(r30.getRight());
    L68:
        double r612 = r611.doubleValue();
        Rect r1410 = (Rect) r112.f14134b;
        if (r1410 == null) goto L71;
        Number r1411 = Integer.valueOf(r1410.right);
    L72:
        r52 = this.mapboxMap.cameraForCoordinates(r18, r32, new EdgeInsets(r20, r22, r24, Math.abs(r1411.doubleValue()) + r612), null, null);
        r7 = r92;
        r9 = r102;
        r10 = r112;
        r11 = r122;
        r12 = r13;
        r6 = null;
        goto L7
    L71:
        r1411 = Double.valueOf(0.0d);
        goto L72
    L67:
        r611 = 0;
        goto L68
    L63:
        r149 = Double.valueOf(0.0d);
        goto L64
    L59:
        r69 = 0;
        goto L60
    L55:
        r147 = Double.valueOf(0.0d);
        goto L56
    L51:
        r67 = 0;
        goto L52
    L47:
        r145 = Double.valueOf(0.0d);
        goto L48
    L43:
        r65 = 0;
    L73:
        MapboxLogger.logW(TAG, "ViewAnnotation options framing is null. Returning empty camera");
        return invokeCallbackAndReturn(null, r33);
    L75:
        CameraOptions r23 = r6;
        if (CameraOptionsUtils.isEmpty(r52) == true) goto L78;
        CameraOptions r613 = r52;
    L80:
        return invokeCallbackAndReturn(r613, r33);
    L78:
        r613 = r23;
        goto L80
    L5:
        return invokeCallbackAndReturn(null, r33);
    }

    public static /* synthetic */ void b(ViewAnnotation r02, ViewAnnotationManagerImpl r12) {
        buildGlobalLayoutListener$lambda$22(r02, r12);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.mapbox.maps.viewannotation.ViewAnnotationManagerImpl$buildAttachStateListener$1] */
    private final AnonymousClass1 buildAttachStateListener(final View r22, final ViewTreeObserver.OnGlobalLayoutListener r32, final ViewTreeObserver.OnDrawListener r42) {
        return new AnonymousClass1(r22, r42, r32);
    }

    private final ViewTreeObserver.OnDrawListener buildDrawListener(final ViewAnnotation r22) {
        return new c(r22, this);
    }

    private static final void buildDrawListener$lambda$21(ViewAnnotation r42, ViewAnnotationManagerImpl r52) {
        l.g(r42, "$viewAnnotation");
        l.g(r52, "this$0");
        if (r42.getHandleVisibilityAutomatically() == false) goto L40;
        boolean r12 = false;
        if (r42.getView().getVisibility() != 0) goto L7;
        boolean r02 = true;
    L8:
        if (r02 == true) goto L10;
    L11:
        if (r02 == false) goto L13;
    L14:
        if (r02 == false) goto L16;
    L18:
        if (r02 == false) goto L24;
        ViewAnnotation r22 = r52.viewAnnotations.get(r42.getId());
        if (r22 == null) goto L23;
        r22.setPositioned(false);
    L23:
        r42.getView().setVisibility(4);
    L24:
        if (r02 == false) goto L26;
        ViewAnnotationVisibility r23 = ViewAnnotationVisibility.VISIBLE_AND_NOT_POSITIONED;
    L27:
        r52.updateVisibilityAndNotifyUpdateListeners(r42, r23);
        Expected r24 = r52.mapboxMap.getViewAnnotationOptions$maps_sdk_release(r42.getId());
        if (r24.isError() == true) goto L39;
        ViewAnnotationOptions r25 = (ViewAnnotationOptions) r24.getValue();
        if (r25 == null) goto L32;
        r12 = l.c(r25.getVisible(), Boolean.valueOf(r02));
    L32:
        if (r12 == true) goto L43;
        MapboxMap r53 = r52.mapboxMap;
        String r43 = r42.getId();
        ViewAnnotationOptions r03 = new ViewAnnotationOptions.Builder().visible(Boolean.valueOf(r02)).build();
        l.f(r03, "Builder()\n              …e)\n              .build()");
        Expected r44 = r53.updateViewAnnotation$maps_sdk_release(r43, r03);
        if (r44.isError() == true) goto L37;
        r44.getValue();
        return;
    L37:
        throw new MapboxViewAnnotationException((String) r44.getError());
    L43:
        return;
    L39:
        throw new MapboxViewAnnotationException((String) r24.getError());
    L26:
        r23 = ViewAnnotationVisibility.INVISIBLE;
        goto L27
    L16:
        if (r42.getVisibility() != ViewAnnotationVisibility.VISIBLE_AND_NOT_POSITIONED) goto L18;
        return;
    L13:
        if (r42.getVisibility() != ViewAnnotationVisibility.INVISIBLE) goto L14;
        return;
    L10:
        if (r42.isVisible() == false) goto L11;
        return;
    L7:
        r02 = false;
        goto L8
    }

    private final ViewTreeObserver.OnGlobalLayoutListener buildGlobalLayoutListener(final ViewAnnotation r22) {
        return new d(r22, this);
    }

    private static final void buildGlobalLayoutListener$lambda$22(ViewAnnotation r7, ViewAnnotationManagerImpl r8) {
        l.g(r7, "$viewAnnotation");
        l.g(r8, "this$0");
        if (r7.getMeasuredWidth() == (-1)) goto L14;
        if (r7.getView().getMeasuredWidth() <= 0) goto L14;
        if (r7.getView().getMeasuredWidth() == r7.getMeasuredWidth()) goto L14;
        r7.setMeasuredWidth(r7.getView().getMeasuredWidth());
        MapboxMap r02 = r8.mapboxMap;
        String r32 = r7.getId();
        ViewAnnotationOptions r42 = new ViewAnnotationOptions.Builder().width(Double.valueOf(r7.getView().getMeasuredWidth())).build();
        l.f(r42, "Builder()\n              …))\n              .build()");
        Expected r03 = r02.updateViewAnnotation$maps_sdk_release(r32, r42);
        if (r03.isError() == true) goto L12;
        r03.getValue();
        goto L14
    L12:
        throw new MapboxViewAnnotationException((String) r03.getError());
    L14:
        if (r7.getMeasuredHeight() != (-1)) goto L16;
        return;
    L16:
        if (r7.getView().getMeasuredHeight() > 0) goto L18;
        return;
    L18:
        if (r7.getView().getMeasuredHeight() == r7.getMeasuredHeight()) goto L26;
        r7.setMeasuredHeight(r7.getView().getMeasuredHeight());
        MapboxMap r82 = r8.mapboxMap;
        String r04 = r7.getId();
        ViewAnnotationOptions r72 = new ViewAnnotationOptions.Builder().height(Double.valueOf(r7.getView().getMeasuredHeight())).build();
        l.f(r72, "Builder()\n              …))\n              .build()");
        Expected r73 = r82.updateViewAnnotation$maps_sdk_release(r04, r72);
        if (r73.isError() == true) goto L23;
        r73.getValue();
        return;
    L23:
        throw new MapboxViewAnnotationException((String) r73.getError());
    }

    public static /* synthetic */ void c(ViewAnnotationManagerImpl r02, List r12, long r22) {
        onDelegatingViewAnnotationPositionsUpdate$lambda$20(r02, r12, r22);
    }

    private final CoordinateBounds calculateCoordinateBoundForAnnotation(ViewAnnotation r11, Rect r12, Double r13) {
        Point r112 = coordinate(r11, r11.getPositionDescriptor());
        if (r112 != null) goto L6;
        return null;
    L6:
        if (r13 != null) goto L8;
        double r02 = this.mapboxMap.getMetersPerPixelAtLatitude(r112.latitude());
    L9:
        ProjectedMeters r113 = this.mapboxMap.projectedMetersForCoordinate(r112);
        double r03 = r02 / this.pixelRatio;
        double r42 = (Math.abs(r12.top) * r03) + r113.getNorthing();
        double r6 = (Math.abs(r12.right) * r03) + r113.getEasting();
        double r22 = r113.getNorthing() - (Math.abs(r12.bottom) * r03);
        double r8 = r113.getEasting() - (Math.abs(r12.left) * r03);
        ProjectedMeters r114 = new ProjectedMeters(r42, r6);
        ProjectedMeters r122 = new ProjectedMeters(r22, r8);
        return new CoordinateBounds(this.mapboxMap.coordinateForProjectedMeters(r122), this.mapboxMap.coordinateForProjectedMeters(r114));
    L8:
        r02 = this.mapboxMap.getMetersPerPixelAtLatitude(r112.latitude(), r13.doubleValue());
        goto L9
    }

    private final CameraOptions cameraForAnnotationsImpl(List<? extends View> r24, EdgeInsets r25, Double r26, Double r27, B5.c r28) {
        ArrayList r02 = new ArrayList();
        Iterator<T> r12 = r24.iterator();
    L4:
        if (r12.hasNext() == false) goto L8;
        Object r22 = r12.next();
        if (((View) r22).getVisibility() != 0) goto L4;
        r02.add(r22);
        goto L4
    L8:
        ArrayList r32 = new ArrayList();
        Iterator r03 = r02.iterator();
    L9:
        Object r7 = null;
        if (r03.hasNext() == false) goto L21;
        View r13 = (View) r03.next();
        Iterator<T> r23 = this.viewAnnotations.values().iterator();
    L13:
        if (r23.hasNext() == false) goto L17;
        Object r42 = r23.next();
        if (l.c(((ViewAnnotation) r42).getView(), r13) == false) goto L13;
        r7 = r42;
    L17:
        ViewAnnotation r72 = (ViewAnnotation) r7;
        if (r72 == null) goto L9;
        r32.add(r72);
        goto L9
    L21:
        if (r32.isEmpty() == true) goto L23;
        ArrayList r9 = new ArrayList();
        Iterator r04 = r32.iterator();
    L26:
        if (r04.hasNext() == false) goto L30;
        ViewAnnotation r14 = (ViewAnnotation) r04.next();
        Point r15 = coordinate(r14, r14.getPositionDescriptor());
        if (r15 == null) goto L26;
        r9.add(r15);
        goto L26
    L30:
        CameraOptions.Builder r05 = new CameraOptions.Builder();
        r05.pitch(r27);
        r05.bearing(r26);
        CameraOptions r132 = r05.build();
        l.f(r132, "Builder().apply(block).build()");
        if (r28 == null) goto L33;
        this.mapboxMap.cameraForCoordinates(r9, r132, new EdgeInsets(0.0d, 0.0d, 0.0d, 0.0d), null, null, new C09581(this, r25, r32, r132, r28));
        return null;
    L33:
        return adjustCameraForAnnotations(this.mapboxMap.cameraForCoordinates(r9, r132, new EdgeInsets(0.0d, 0.0d, 0.0d, 0.0d), null, null), r25, r32, r132, null);
    L23:
        return invokeCallbackAndReturn(null, r28);
    }

    private final Point coordinate(ViewAnnotation r32, DelegatingViewAnnotationPositionDescriptor r42) {
        Expected r33 = this.mapboxMap.getViewAnnotationOptions$maps_sdk_release(r32.getId());
        if (r33.isError() == true) goto L16;
        ViewAnnotationOptions r34 = (ViewAnnotationOptions) r33.getValue();
        if (r34 != null) goto L7;
        return null;
    L7:
        AnnotatedFeature r12 = r34.getAnnotatedFeature();
        l.d(r12);
        if (r12.isGeometry() == false) goto L12;
        AnnotatedFeature r35 = r34.getAnnotatedFeature();
        l.d(r35);
        Geometry r36 = r35.getGeometry();
        if ((r36 instanceof Point) == true) goto L18;
        return null;
    L18:
        return (Point) r36;
    L12:
        if (r42 != null) goto L14;
        return null;
    L14:
        return r42.getAnchorCoordinate();
    L16:
        throw new MapboxViewAnnotationException((String) r33.getError());
    }

    private final C1507g findByAnnotatedLayerFeature(AnnotatedLayerFeature r7) {
        Map<String, ViewAnnotation> r02 = this.viewAnnotations;
        ArrayList r12 = new ArrayList(r02.size());
        Iterator<Map.Entry<String, ViewAnnotation>> r03 = r02.entrySet().iterator();
    L4:
        if (r03.hasNext() == false) goto L10;
        Map.Entry<String, ViewAnnotation> r22 = r03.next();
        String r32 = r22.getKey();
        View r23 = r22.getValue().getView();
        Expected r33 = this.mapboxMap.getViewAnnotationOptions$maps_sdk_release(r32);
        if (r33.isError() == true) goto L9;
        r12.add(new C1507g(r23, r33.getValue()));
        goto L4
    L9:
        throw new MapboxViewAnnotationException((String) r33.getError());
    L10:
        Iterator r04 = r12.iterator();
    L12:
        if (r04.hasNext() == false) goto L26;
        Object r13 = r04.next();
        ViewAnnotationOptions r34 = (ViewAnnotationOptions) ((C1507g) r13).f14127b;
        if (r34 == null) goto L12;
        AnnotatedFeature r42 = r34.getAnnotatedFeature();
        if (r42 == null) goto L12;
        if (r42.isAnnotatedLayerFeature() != true) goto L12;
        AnnotatedFeature r35 = r34.getAnnotatedFeature();
        if (r35 == null) goto L22;
        AnnotatedLayerFeature r36 = r35.getAnnotatedLayerFeature();
    L24:
        if (l.c(r36, r7) == false) goto L12;
    L27:
        C1507g r14 = (C1507g) r13;
        if (r14 == null) goto L30;
        return r14;
    L30:
        return new C1507g(null, null);
    L22:
        r36 = null;
        goto L24
    L26:
        r13 = null;
        goto L27
    }

    private final /* synthetic */ <V> V getValue(Expected<String, V> r22) {
        if (r22.isError() == true) goto L7;
        return r22.getValue();
    L7:
        throw new MapboxViewAnnotationException(r22.getError());
    }

    public static /* synthetic */ void getViewAnnotationAvoidLayers$annotations() {
    }

    private final Rect getViewAnnotationOptionsFrame(ViewAnnotation r9, DelegatingViewAnnotationPositionDescriptor r10) {
        Expected r92 = this.mapboxMap.getViewAnnotationOptions$maps_sdk_release(r9.getId());
        if (r92.isError() == true) goto L39;
        ViewAnnotationOptions r93 = (ViewAnnotationOptions) r92.getValue();
        if (r93 != null) goto L7;
        return null;
    L7:
        if (r93.getWidth() != null) goto L9;
        return null;
    L9:
        if (r93.getHeight() == null) goto L41;
        Double r02 = r93.getWidth();
        l.d(r02);
        if (r02.doubleValue() <= 0.0d) goto L13;
        Double r03 = r93.getWidth();
        l.d(r03);
        int r04 = (int) (r03.doubleValue() * 0.5d);
    L14:
        Double r6 = r93.getHeight();
        l.d(r6);
        if (r6.doubleValue() <= 0.0d) goto L17;
        Double r94 = r93.getHeight();
        l.d(r94);
        int r95 = (int) (r94.doubleValue() * 0.5d);
    L18:
        int r32 = -r04;
        int r42 = -r95;
        Rect r22 = new Rect(r32, r42, r04, r95);
        if (r10 == null) goto L22;
        ViewAnnotationAnchorConfig r102 = r10.getAnchorConfig();
        if (r102 == null) goto L22;
    L24:
        switch(WhenMappings.$EnumSwitchMapping$0[r102.getAnchor().ordinal()]) {
            case 1: goto L33;
            case 2: goto L32;
            case 3: goto L31;
            case 4: goto L30;
            case 5: goto L29;
            case 6: goto L28;
            case 7: goto L27;
            case 8: goto L26;
            default: goto L25;
        };
    L25:
        r22.offset(0, 0);
    L34:
        r22.offset((int) r102.getOffsetX(), (int) r102.getOffsetY());
        return r22;
    L26:
        r22.offset(r32, 0);
        goto L34
    L27:
        r22.offset(r04, 0);
        goto L34
    L28:
        r22.offset(r32, r42);
        goto L34
    L29:
        r22.offset(r04, r42);
        goto L34
    L30:
        r22.offset(0, r42);
        goto L34
    L31:
        r22.offset(r32, r95);
        goto L34
    L32:
        r22.offset(r04, r95);
        goto L34
    L33:
        r22.offset(0, r95);
    L22:
        r102 = new ViewAnnotationAnchorConfig.Builder().anchor(ViewAnnotationAnchor.CENTER).build();
        goto L24
    L17:
        r95 = 0;
        goto L18
    L13:
        r04 = 0;
        goto L14
    L41:
        return null;
    L39:
        throw new MapboxViewAnnotationException((String) r92.getError());
    }

    public static /* synthetic */ void getViewUpdatedListenerSet$maps_sdk_release$annotations() {
    }

    private final CameraOptions invokeCallbackAndReturn(CameraOptions r32, B5.c r42) {
        if (r42 == null) goto L7;
        if (r32 != null) goto L5;
        CameraOptions r02 = new CameraOptions.Builder().build();
        l.f(r02, "Builder().apply(block).build()");
    L6:
        r42.invoke(r02);
        goto L7
    L5:
        r02 = r32;
    L7:
        return r32;
    }

    private final void measureView(View r52) {
        int r12 = View.MeasureSpec.makeMeasureSpec(0, 0);
        if (r52.getTag(R.id.composeView) == null) goto L5;
        boolean r22 = true;
    L6:
        if (r22 == false) goto L8;
        this.viewAnnotationsLayout.addView(r52);
    L8:
        r52.measure(r12, r12);
        if (r22 == false) goto L11;
        this.viewAnnotationsLayout.removeView(r52);
    L11:
        r52.layout(0, 0, r52.getMeasuredWidth(), r52.getMeasuredHeight());
        return;
    L5:
        r22 = false;
        goto L6
    }

    private final void notifyAnchorCoordinateListeners(ViewAnnotation r6, DelegatingViewAnnotationPositionDescriptor r7) {
        DelegatingViewAnnotationPositionDescriptor r02 = r6.getPositionDescriptor();
        if (r02 == null) goto L5;
        Point r03 = r02.getAnchorCoordinate();
    L7:
        if (l.c(r03, r7.getAnchorCoordinate()) == true) goto L12;
        Iterator<T> r04 = this.viewUpdatedListenerSet.iterator();
    L10:
        if (r04.hasNext() == false) goto L14;
        OnViewAnnotationUpdatedListener r12 = (OnViewAnnotationUpdatedListener) r04.next();
        View r22 = r6.getView();
        Point r32 = r7.getAnchorCoordinate();
        l.f(r32, "newPositionDescriptor.anchorCoordinate");
        r12.onViewAnnotationAnchorCoordinateUpdated(r22, r32);
        goto L10
    L14:
        return;
    L12:
        return;
    L5:
        r03 = null;
        goto L7
    }

    private final void notifyAnchorListeners(ViewAnnotation r6, DelegatingViewAnnotationPositionDescriptor r7) {
        DelegatingViewAnnotationPositionDescriptor r02 = r6.getPositionDescriptor();
        if (r02 == null) goto L5;
        ViewAnnotationAnchorConfig r03 = r02.getAnchorConfig();
    L7:
        if (l.c(r03, r7.getAnchorConfig()) == true) goto L12;
        Iterator<T> r04 = this.viewUpdatedListenerSet.iterator();
    L10:
        if (r04.hasNext() == false) goto L14;
        OnViewAnnotationUpdatedListener r12 = (OnViewAnnotationUpdatedListener) r04.next();
        View r22 = r6.getView();
        ViewAnnotationAnchorConfig r32 = r7.getAnchorConfig();
        l.f(r32, "newPositionDescriptor.anchorConfig");
        r12.onViewAnnotationAnchorUpdated(r22, r32);
        goto L10
    L14:
        return;
    L12:
        return;
    L5:
        r03 = null;
        goto L7
    }

    private final void notifyPositionListeners(ViewAnnotation r9, DelegatingViewAnnotationPositionDescriptor r10, boolean r11) {
        if (r11 == true) goto L20;
        DelegatingViewAnnotationPositionDescriptor r112 = r9.getPositionDescriptor();
        Double r02 = null;
        if (r112 == null) goto L6;
        ScreenCoordinate r113 = r112.getLeftTopCoordinate();
    L8:
        if (l.c(r113, r10.getLeftTopCoordinate()) == false) goto L20;
        DelegatingViewAnnotationPositionDescriptor r114 = r9.getPositionDescriptor();
        if (r114 == null) goto L12;
        Double r115 = Double.valueOf(r114.getWidth());
    L14:
        if (l.a(r115, r10.getWidth()) == false) goto L20;
        DelegatingViewAnnotationPositionDescriptor r116 = r9.getPositionDescriptor();
        if (r116 == null) goto L19;
        r02 = Double.valueOf(r116.getHeight());
    L19:
        if (l.a(r02, r10.getHeight()) == false) goto L20;
        return;
    L12:
        r115 = null;
        goto L14
    L6:
        r113 = null;
    L20:
        Iterator<T> r117 = this.viewUpdatedListenerSet.iterator();
    L22:
        if (r117.hasNext() == false) goto L26;
        OnViewAnnotationUpdatedListener r12 = (OnViewAnnotationUpdatedListener) r117.next();
        View r22 = r9.getView();
        ScreenCoordinate r32 = r10.getLeftTopCoordinate();
        l.f(r32, "newPositionDescriptor.leftTopCoordinate");
        r12.onViewAnnotationPositionUpdated(r22, r32, r10.getWidth(), r10.getHeight());
        goto L22
    }

    public static /* synthetic */ void notifyPositionListeners$default(ViewAnnotationManagerImpl r02, ViewAnnotation r12, DelegatingViewAnnotationPositionDescriptor r22, boolean r32, int r42, Object r52) {
        if ((r42 & 4) == 0) goto L5;
        r32 = false;
    L5:
        r02.notifyPositionListeners(r12, r22, r32);
    }

    private static final void onDelegatingViewAnnotationPositionsUpdate$lambda$20(ViewAnnotationManagerImpl r02, List r12, long r22) {
        l.g(r02, "this$0");
        l.g(r12, "$immutableUpdatedPositionDescriptorsCopy");
        r02.positionAnnotationViews(r12);
    }

    private final void positionAnnotationViews(List<DelegatingViewAnnotationPositionDescriptor> r10) {
        boolean r02 = Companion.needToReorderZ$maps_sdk_release(this.currentPositionDescriptors, r10);
        this.currentPositionDescriptors = r10;
        Iterator<T> r102 = r10.iterator();
    L4:
        if (r102.hasNext() == false) goto L29;
        DelegatingViewAnnotationPositionDescriptor r12 = (DelegatingViewAnnotationPositionDescriptor) r102.next();
        ViewAnnotation r8 = this.viewAnnotations.get(r12.getIdentifier());
        if (r8 == null) goto L4;
        View r22 = r8.getView();
        r22.setTranslationX((float) r12.getLeftTopCoordinate().getX());
        r22.setTranslationY((float) r12.getLeftTopCoordinate().getY());
        ViewGroup.LayoutParams r23 = r8.getViewLayoutParams();
        if (r8.getMeasuredWidth() != (-1)) goto L11;
        r23.width = (int) r12.getWidth();
    L11:
        if (r8.getMeasuredHeight() != (-1)) goto L14;
        r23.height = (int) r12.getHeight();
    L14:
        if (r8.isVisible() == true) goto L23;
        if (this.viewAnnotationsLayout.indexOfChild(r8.getView()) != (-1)) goto L23;
        r8.setPositioned(true);
        this.viewAnnotationsLayout.addView(r8.getView(), r8.getViewLayoutParams());
        if (r8.getView().getVisibility() != 0) goto L20;
        ViewAnnotationVisibility r24 = ViewAnnotationVisibility.VISIBLE_AND_POSITIONED;
    L21:
        updateVisibilityAndNotifyUpdateListeners(r8, r24);
        goto L23
    L20:
        r24 = ViewAnnotationVisibility.INVISIBLE;
    L23:
        if (r8.isPositioned() == true) goto L25;
        r8.setPositioned(true);
        r8.getView().setVisibility(0);
        updateVisibilityAndNotifyUpdateListeners(r8, ViewAnnotationVisibility.VISIBLE_AND_POSITIONED);
        notifyPositionListeners(r8, r12, true);
    L26:
        notifyAnchorListeners(r8, r12);
        notifyAnchorCoordinateListeners(r8, r12);
        r8.setPositionDescriptor(r12);
        if (r02 == false) goto L4;
        r8.getView().bringToFront();
        goto L4
    L25:
        notifyPositionListeners$default(this, r8, r12, false, 4, null);
        goto L26
    L29:
        Map<String, ViewAnnotation> r103 = this.viewAnnotations;
        LinkedHashMap r03 = new LinkedHashMap();
        Iterator<Map.Entry<String, ViewAnnotation>> r104 = r103.entrySet().iterator();
    L31:
        if (r104.hasNext() == false) goto L35;
        Map.Entry<String, ViewAnnotation> r13 = r104.next();
        if (r13.getValue().getView().getVisibility() != 0) goto L31;
        r03.put(r13.getKey(), r13.getValue());
        goto L31
    L35:
        LinkedHashMap r105 = new LinkedHashMap();
        Iterator r04 = r03.entrySet().iterator();
    L37:
        if (r04.hasNext() == false) goto L50;
        Map.Entry r14 = (Map.Entry) r04.next();
        List<DelegatingViewAnnotationPositionDescriptor> r25 = this.currentPositionDescriptors;
        if ((r25 instanceof Collection) == true) goto L41;
    L43:
        Iterator<T> r26 = r25.iterator();
    L45:
        if (r26.hasNext() == false) goto L49;
        if (l.c(((DelegatingViewAnnotationPositionDescriptor) r26.next()).getIdentifier(), r14.getKey()) == false) goto L45;
    L49:
        r105.put(r14.getKey(), r14.getValue());
        goto L37
    L41:
        if (r25.isEmpty() == false) goto L43;
    L50:
        Iterator r106 = r105.entrySet().iterator();
    L52:
        if (r106.hasNext() == false) goto L54;
        ViewAnnotation r05 = (ViewAnnotation) ((Map.Entry) r106.next()).getValue();
        this.viewAnnotationsLayout.removeView(r05.getView());
        updateVisibilityAndNotifyUpdateListeners(r05, ViewAnnotationVisibility.INVISIBLE);
        goto L52
    }

    private final void prepareViewAnnotation(View r18, ViewAnnotationOptions r19) {
        measureView(r18);
        ViewGroup.LayoutParams r32 = r18.getLayoutParams();
        l.e(r32, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        int r12 = r32.width;
        if (r12 >= 0) goto L5;
        r12 = r18.getMeasuredWidth();
    L5:
        int r22 = r32.height;
        if (r22 >= 0) goto L8;
        r22 = r18.getMeasuredHeight();
    L8:
        ViewAnnotationOptions.Builder r42 = r19.toBuilder();
        Double r52 = r19.getWidth();
        if (r52 != null) goto L11;
        r52 = Double.valueOf(r12);
    L11:
        ViewAnnotationOptions.Builder r43 = r42.width(r52);
        Double r53 = r19.getHeight();
        if (r53 != null) goto L14;
        r53 = Double.valueOf(r22);
    L14:
        ViewAnnotationOptions r14 = r43.height(r53).build();
        if (r19.getVisible() != null) goto L18;
        boolean r44 = true;
    L17:
        boolean r54 = r44;
        ViewAnnotationVisibility r6 = ViewAnnotationVisibility.INITIAL;
        if (r19.getWidth() == null) goto L22;
        int r8 = -1;
    L24:
        if (r19.getHeight() == null) goto L26;
        int r9 = -1;
    L27:
        int r7 = r8;
        int r82 = r9;
        ViewAnnotation r15 = new ViewAnnotation(r18, r32, null, r54, r6, r7, r82, null, false, null, 516, null);
        r15.setAttachStateListener(buildAttachStateListener(r15.getView(), buildGlobalLayoutListener(r15), buildDrawListener(r15)));
        r18.addOnAttachStateChangeListener(r15.getAttachStateListener());
        this.viewAnnotations.put(r15.getId(), r15);
        MapboxMap r13 = this.mapboxMap;
        String r23 = r15.getId();
        l.f(r14, "updatedOptions");
        Expected r16 = r13.addViewAnnotation$maps_sdk_release(r23, r14);
        if (r16.isError() == true) goto L32;
        r16.getValue();
        return;
    L32:
        throw new MapboxViewAnnotationException((String) r16.getError());
    L26:
        r9 = r22;
        goto L27
    L22:
        r8 = r12;
        goto L24
    L18:
        r44 = false;
        goto L17
    }

    private final void remove(ViewAnnotation r32) {
        this.viewAnnotationsLayout.removeView(r32.getView());
        updateVisibilityAndNotifyUpdateListeners(r32, ViewAnnotationVisibility.INVISIBLE);
        View.OnAttachStateChangeListener r02 = r32.getAttachStateListener();
        if (r02 == null) goto L5;
        r02.onViewDetachedFromWindow(r32.getView());
    L5:
        r32.getView().removeOnAttachStateChangeListener(r32.getAttachStateListener());
        r32.setAttachStateListener(null);
        Expected r33 = this.mapboxMap.removeViewAnnotation$maps_sdk_release(r32.getId());
        if (r33.isError() == true) goto L10;
        r33.getValue();
        return;
    L10:
        throw new MapboxViewAnnotationException((String) r33.getError());
    }

    private final void updateVisibilityAndNotifyUpdateListeners(ViewAnnotation r42, ViewAnnotationVisibility r52) {
        if (r42.getVisibility() != r52) goto L5;
        return;
    L5:
        if (r42.getVisibility() == ViewAnnotationVisibility.INITIAL) goto L7;
    L9:
        boolean r02 = r42.isVisible();
        if (r52 != ViewAnnotationVisibility.VISIBLE_AND_POSITIONED) goto L12;
    L15:
        boolean r12 = true;
    L16:
        r42.setVisibility(r52);
        if (this.viewUpdatedListenerSet.isEmpty() == true) goto L25;
        if (r12 == r02) goto L26;
        Iterator<T> r53 = this.viewUpdatedListenerSet.iterator();
    L21:
        if (r53.hasNext() == false) goto L28;
        ((OnViewAnnotationUpdatedListener) r53.next()).onViewAnnotationVisibilityUpdated(r42.getView(), r12);
        goto L21
    L28:
        return;
    L26:
        return;
    L25:
        return;
    L12:
        if (r52 == ViewAnnotationVisibility.VISIBLE_AND_NOT_POSITIONED) goto L15;
        r12 = false;
        goto L16
    L7:
        if (r52 != ViewAnnotationVisibility.INVISIBLE) goto L9;
    }

    private final void validateOptions(ViewAnnotationOptions r22) {
        if (r22.getAnnotatedFeature() == null) goto L6;
        return;
    L6:
        throw new IllegalArgumentException(EXCEPTION_TEXT_FEATURE_IS_NULL);
    }

    @Override // com.mapbox.maps.viewannotation.ViewAnnotationManager
    public void addOnViewAnnotationUpdatedListener(OnViewAnnotationUpdatedListener r22) {
        l.g(r22, "listener");
        this.viewUpdatedListenerSet.add(r22);
    }

    @Override // com.mapbox.maps.viewannotation.ViewAnnotationManager
    public void addViewAnnotation(int r22, ViewAnnotationOptions r32, AsyncLayoutInflater r42, B5.c r52) {
        l.g(r32, "options");
        l.g(r42, "asyncInflater");
        l.g(r52, "asyncInflateCallback");
        validateOptions(r32);
        r42.inflate(r22, this.viewAnnotationsLayout, new a());
    }

    @Override // com.mapbox.maps.viewannotation.ViewAnnotationManager
    public CameraOptions cameraForAnnotations(List<? extends View> r8, EdgeInsets r9, Double r10, Double r11) {
        l.g(r8, "annotations");
        return cameraForAnnotationsImpl(r8, r9, r10, r11, null);
    }

    public final void destroy() {
        this.mapboxMap.setViewAnnotationPositionsUpdateListener$maps_sdk_release(null);
        this.viewUpdatedListenerSet.clear();
        removeAllViewAnnotations();
    }

    @Override // com.mapbox.maps.viewannotation.ViewAnnotationManager
    public Map<View, ViewAnnotationOptions> getAnnotations() {
        Map<String, ViewAnnotation> r02 = this.viewAnnotations;
        ArrayList r12 = new ArrayList();
        Iterator<Map.Entry<String, ViewAnnotation>> r03 = r02.entrySet().iterator();
    L4:
        if (r03.hasNext() == false) goto L16;
        ViewAnnotation r22 = r03.next().getValue();
        Expected r32 = this.mapboxMap.getViewAnnotationOptions$maps_sdk_release(r22.getId());
        if (r32.isError() == true) goto L14;
        ViewAnnotationOptions r33 = (ViewAnnotationOptions) r32.getValue();
        if (r33 == null) goto L10;
        C1507g r42 = new C1507g(r22.getView(), r33);
    L11:
        if (r42 == null) goto L4;
        r12.add(r42);
        goto L4
    L10:
        r42 = null;
        goto L11
    L14:
        throw new MapboxViewAnnotationException((String) r32.getError());
    L16:
        return AbstractC1557w.c0(r12);
    }

    @Override // com.mapbox.maps.viewannotation.ViewAnnotationManager
    public View getViewAnnotation(AnnotatedLayerFeature r22) {
        l.g(r22, "annotatedLayerFeature");
        return (View) findByAnnotatedLayerFeature(r22).f14126a;
    }

    @Override // com.mapbox.maps.viewannotation.ViewAnnotationManager
    public HashSet<String> getViewAnnotationAvoidLayers() {
        return this.mapboxMap.getViewAnnotationAvoidLayers$maps_sdk_release();
    }

    @Override // com.mapbox.maps.viewannotation.ViewAnnotationManager
    public ViewAnnotationOptions getViewAnnotationOptions(AnnotatedLayerFeature r22) {
        l.g(r22, "annotatedLayerFeature");
        return (ViewAnnotationOptions) findByAnnotatedLayerFeature(r22).f14127b;
    }

    @Override // com.mapbox.maps.viewannotation.ViewAnnotationManager
    public ViewAnnotationUpdateMode getViewAnnotationUpdateMode() {
        return this.renderThread.getViewAnnotationMode$maps_sdk_release();
    }

    public final CopyOnWriteArraySet<OnViewAnnotationUpdatedListener> getViewUpdatedListenerSet$maps_sdk_release() {
        return this.viewUpdatedListenerSet;
    }

    @Override // com.mapbox.maps.DelegatingViewAnnotationPositionsUpdateListener
    public void onDelegatingViewAnnotationPositionsUpdate(List<DelegatingViewAnnotationPositionDescriptor> r32) {
        l.g(r32, "positions");
        if (l.c(Looper.myLooper(), Looper.getMainLooper()) == false) goto L5;
        final List<DelegatingViewAnnotationPositionDescriptor> r33 = this.updatedPositionDescriptors;
        Choreographer.getInstance().postFrameCallback(new b(this, r33));
        return;
    L5:
        this.renderThread.setNeedViewAnnotationSync$maps_sdk_release(true);
        this.updatedPositionDescriptors = r32;
    }

    @Override // com.mapbox.maps.viewannotation.ViewAnnotationManager
    public void removeAllViewAnnotations() {
        Iterator<Map.Entry<String, ViewAnnotation>> r02 = this.viewAnnotations.entrySet().iterator();
    L4:
        if (r02.hasNext() == false) goto L6;
        remove(r02.next().getValue());
        r02.remove();
        goto L4
    }

    @Override // com.mapbox.maps.viewannotation.ViewAnnotationManager
    public void removeOnViewAnnotationUpdatedListener(OnViewAnnotationUpdatedListener r22) {
        l.g(r22, "listener");
        this.viewUpdatedListenerSet.remove(r22);
    }

    @Override // com.mapbox.maps.viewannotation.ViewAnnotationManager
    public boolean removeViewAnnotation(View r42) {
        l.g(r42, "view");
        Iterator<T> r02 = this.viewAnnotations.entrySet().iterator();
    L4:
        if (r02.hasNext() == false) goto L8;
        Object r12 = r02.next();
        if (l.c(((ViewAnnotation) ((Map.Entry) r12).getValue()).getView(), r42) == false) goto L4;
    L9:
        Map.Entry r13 = (Map.Entry) r12;
        if (r13 == null) goto L12;
        String r43 = (String) r13.getKey();
        ViewAnnotation r03 = (ViewAnnotation) r13.getValue();
        this.viewAnnotations.remove(r43);
        remove(r03);
        return true;
    L12:
        return false;
    L8:
        r12 = null;
        goto L9
    }

    @Override // com.mapbox.maps.viewannotation.ViewAnnotationManager
    public void setViewAnnotationAvoidLayers(HashSet<String> r22) {
        l.g(r22, "value");
        this.mapboxMap.setViewAnnotationAvoidLayers$maps_sdk_release(r22);
    }

    @Override // com.mapbox.maps.viewannotation.ViewAnnotationManager
    public void setViewAnnotationUpdateMode(ViewAnnotationUpdateMode r22) {
        l.g(r22, "mode");
        this.renderThread.setViewAnnotationMode$maps_sdk_release(r22);
    }

    @Override // com.mapbox.maps.viewannotation.ViewAnnotationManager
    public boolean updateViewAnnotation(View r42, ViewAnnotationOptions r52) {
        l.g(r42, "view");
        l.g(r52, "options");
        Iterator<T> r02 = this.viewAnnotations.values().iterator();
    L4:
        if (r02.hasNext() == false) goto L8;
        Object r12 = r02.next();
        if (l.c(((ViewAnnotation) r12).getView(), r42) == false) goto L4;
    L9:
        ViewAnnotation r13 = (ViewAnnotation) r12;
        boolean r43 = false;
        if (r13 != null) goto L12;
        return false;
    L12:
        if (r52.getVisible() != null) goto L14;
        r43 = true;
    L14:
        r13.setHandleVisibilityAutomatically(r43);
        if (r52.getWidth() == null) goto L18;
        r13.setMeasuredWidth(-1);
    L18:
        if (r52.getHeight() == null) goto L20;
        r13.setMeasuredHeight(-1);
    L20:
        Expected r44 = this.mapboxMap.updateViewAnnotation$maps_sdk_release(r13.getId(), r52);
        if (r44.isError() == true) goto L24;
        r44.getValue();
        return true;
    L24:
        throw new MapboxViewAnnotationException((String) r44.getError());
    L8:
        r12 = null;
        goto L9
    }

    @Override // com.mapbox.maps.viewannotation.ViewAnnotationManager
    public void cameraForAnnotations(List<? extends View> r22, EdgeInsets r32, Double r42, Double r52, B5.c r6) {
        l.g(r22, "annotations");
        l.g(r6, "result");
        cameraForAnnotationsImpl(r22, r32, r42, r52, r6);
    }

    public ViewAnnotationManagerImpl(MapView r42, FrameLayout r52) {
        l.g(r42, "mapView");
        l.g(r52, "viewAnnotationsLayout");
        this.viewAnnotationsLayout = r52;
        MapboxMap r02 = r42.getMapboxMap();
        this.mapboxMap = r02;
        this.renderThread = r42.getMapController$maps_sdk_release().getRenderer$maps_sdk_release().getRenderThread$maps_sdk_release();
        this.pixelRatio = r42.getResources().getDisplayMetrics().density;
        this.viewAnnotations = new LinkedHashMap();
        this.viewUpdatedListenerSet = new CopyOnWriteArraySet();
        C1553s r12 = C1553s.f14914a;
        this.updatedPositionDescriptors = r12;
        this.currentPositionDescriptors = r12;
        r52.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        r42.addView(r52, 1);
        r42.requestDisallowInterceptTouchEvent(false);
        r02.setViewAnnotationPositionsUpdateListener$maps_sdk_release(this);
    }

    @Override // com.mapbox.maps.viewannotation.ViewAnnotationManager
    public View addViewAnnotation(int r42, ViewAnnotationOptions r52) {
        l.g(r52, "options");
        validateOptions(r52);
        View r43 = LayoutInflater.from(this.viewAnnotationsLayout.getContext()).inflate(r42, this.viewAnnotationsLayout, false);
        l.f(r43, "view");
        prepareViewAnnotation(r43, r52);
        return r43;
    }

    @Override // com.mapbox.maps.viewannotation.ViewAnnotationManager
    public ViewAnnotationOptions getViewAnnotationOptions(View r52) {
        l.g(r52, "view");
        Iterator<T> r02 = this.viewAnnotations.values().iterator();
    L4:
        if (r02.hasNext() == false) goto L8;
        Object r12 = r02.next();
        if (l.c(((ViewAnnotation) r12).getView(), r52) == false) goto L4;
    L9:
        ViewAnnotation r13 = (ViewAnnotation) r12;
        if (r13 == null) goto L16;
        Expected r53 = this.mapboxMap.getViewAnnotationOptions$maps_sdk_release(r13.getId());
        if (r53.isError() == true) goto L15;
        return (ViewAnnotationOptions) r53.getValue();
    L15:
        throw new MapboxViewAnnotationException((String) r53.getError());
    L16:
        return null;
    L8:
        r12 = null;
        goto L9
    }

    @Override // com.mapbox.maps.viewannotation.ViewAnnotationManager
    public void addViewAnnotation(View r32, ViewAnnotationOptions r42) {
        l.g(r32, "view");
        l.g(r42, "options");
        Map<String, ViewAnnotation> r02 = this.viewAnnotations;
        if (r02.isEmpty() == true) goto L13;
        Iterator<Map.Entry<String, ViewAnnotation>> r03 = r02.entrySet().iterator();
    L7:
        if (r03.hasNext() == false) goto L13;
        if (l.c(r03.next().getValue().getView(), r32) == false) goto L7;
        throw new MapboxViewAnnotationException("Trying to add view annotation that was already added before! Please consider deleting annotation view (" + r32 + ") beforehand.");
    L13:
        validateOptions(r42);
        prepareViewAnnotation(r32, r42);
    }
}
