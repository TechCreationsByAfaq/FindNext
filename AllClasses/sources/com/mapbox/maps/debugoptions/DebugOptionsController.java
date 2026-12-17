package com.mapbox.maps.debugoptions;

import B3.C0091p;
import B5.c;
import I5.j;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.mapbox.common.Cancelable;
import com.mapbox.maps.CameraChangedCoalesced;
import com.mapbox.maps.CameraState;
import com.mapbox.maps.EdgeInsets;
import com.mapbox.maps.MapboxMap;
import java.util.Set;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.n;
import kotlin.jvm.internal.y;
import p5.C1555u;

/* loaded from: classes.dex */
public final class DebugOptionsController {
    static final /* synthetic */ j[] $$delegatedProperties = null;
    private CameraDebugView cameraDebugView;
    private final c cameraDebugViewProvider;
    private Cancelable cameraSubscriptionCancelable;
    private final FrameLayout mapView;
    private final MapboxMap mapboxMap;
    private Set<MapViewDebugOptions> options;
    private PaddingDebugView paddingDebugView;
    private final c paddingDebugViewProvider;
    private final E5.c started$delegate;

    /* renamed from: com.mapbox.maps.debugoptions.DebugOptionsController$1, reason: invalid class name */
    public static final class AnonymousClass1 extends m implements c {
        public static final AnonymousClass1 INSTANCE = null;

        static {
            INSTANCE = new AnonymousClass1();
        }

        public AnonymousClass1() {
            super(1);
        }

        public final CameraDebugView invoke(Context r8) {
            l.g(r8, "it");
            AttributeSet r32 = null;
            int r42 = 0;
            return new CameraDebugView(r8, r32, r42, 6, null);
        }

        @Override // B5.c
        public /* bridge */ /* synthetic */ Object invoke(Object r12) {
            return invoke((Context) r12);
        }
    }

    /* renamed from: com.mapbox.maps.debugoptions.DebugOptionsController$2, reason: invalid class name */
    public static final class AnonymousClass2 extends m implements c {
        public static final AnonymousClass2 INSTANCE = null;

        static {
            INSTANCE = new AnonymousClass2();
        }

        public AnonymousClass2() {
            super(1);
        }

        public final PaddingDebugView invoke(Context r8) {
            l.g(r8, "it");
            return new PaddingDebugView(r8, null, 0, 6, null);
        }

        @Override // B5.c
        public /* bridge */ /* synthetic */ Object invoke(Object r12) {
            return invoke((Context) r12);
        }
    }

    static {
        n r02 = new n(DebugOptionsController.class, "started", "getStarted()Z", 0);
        y.f12982a.getClass();
        $$delegatedProperties = new j[]{r02};
    }

    public DebugOptionsController(FrameLayout r32, MapboxMap r42) {
        l.g(r32, "mapView");
        l.g(r42, "mapboxMap");
        this(r32, r42, AnonymousClass1.INSTANCE, AnonymousClass2.INSTANCE);
    }

    public static /* synthetic */ void a(DebugOptionsController r02, CameraChangedCoalesced r12) {
        updateCameraSubscriptionIfNeeded$lambda$1(r02, r12);
    }

    public static final /* synthetic */ void access$updateCameraSubscriptionIfNeeded(DebugOptionsController r02) {
        r02.updateCameraSubscriptionIfNeeded();
    }

    private final void toggleMapViewDebugOptionsIfNeeded() {
        if (this.options.contains(MapViewDebugOptions.CAMERA) == true) goto L5;
        CameraDebugView r02 = this.cameraDebugView;
        if (r02 == null) goto L11;
        this.mapView.removeView(r02);
        this.cameraDebugView = null;
    L11:
        if (this.options.contains(MapViewDebugOptions.PADDING) == true) goto L13;
        PaddingDebugView r03 = this.paddingDebugView;
        if (r03 == null) goto L21;
        this.mapView.removeView(r03);
        this.paddingDebugView = null;
        return;
    L21:
        return;
    L13:
        if (this.paddingDebugView != null) goto L19;
        c r04 = this.paddingDebugViewProvider;
        Context r12 = this.mapView.getContext();
        l.f(r12, "mapView.context");
        PaddingDebugView r05 = (PaddingDebugView) r04.invoke(r12);
        this.mapView.addView(r05);
        EdgeInsets r13 = this.mapboxMap.getCameraState().getPadding();
        l.f(r13, "mapboxMap.cameraState.padding");
        r05.update(r13);
        this.paddingDebugView = r05;
        return;
    L19:
        return;
    L5:
        if (this.cameraDebugView != null) goto L11;
        c r06 = this.cameraDebugViewProvider;
        Context r32 = this.mapView.getContext();
        l.f(r32, "mapView.context");
        CameraDebugView r07 = (CameraDebugView) r06.invoke(r32);
        this.mapView.addView(r07);
        r07.update(this.mapboxMap.getCameraState());
        this.cameraDebugView = r07;
        goto L11
    }

    private final void updateCameraSubscriptionIfNeeded() {
        if (this.options.contains(MapViewDebugOptions.CAMERA) == false) goto L5;
    L8:
        boolean r02 = true;
    L10:
        if (getStarted() == false) goto L15;
        if (r02 == false) goto L15;
        if (this.cameraSubscriptionCancelable != null) goto L15;
        this.cameraSubscriptionCancelable = this.mapboxMap.subscribeCameraChangedCoalesced(new C0091p(this, 16));
        return;
    L15:
        Cancelable r03 = this.cameraSubscriptionCancelable;
        if (r03 == null) goto L18;
        r03.cancel();
    L18:
        this.cameraSubscriptionCancelable = null;
        return;
    L5:
        if (this.options.contains(MapViewDebugOptions.PADDING) == true) goto L8;
        r02 = false;
        goto L10
    }

    private static final void updateCameraSubscriptionIfNeeded$lambda$1(DebugOptionsController r32, CameraChangedCoalesced r42) {
        l.g(r32, "this$0");
        l.g(r42, "it");
        CameraDebugView r02 = r32.cameraDebugView;
        if (r02 == null) goto L5;
        CameraState r12 = r42.getCameraState();
        l.f(r12, "it.cameraState");
        r02.update(r12);
    L5:
        PaddingDebugView r33 = r32.paddingDebugView;
        if (r33 == null) goto L9;
        EdgeInsets r43 = r42.getCameraState().getPadding();
        l.f(r43, "it.cameraState.padding");
        r33.update(r43);
        return;
    }

    public final Set<MapViewDebugOptions> getOptions() {
        return this.options;
    }

    public final boolean getStarted() {
        return ((Boolean) this.started$delegate.getValue(this, $$delegatedProperties[0])).booleanValue();
    }

    public final void setOptions(Set<MapViewDebugOptions> r22) {
        l.g(r22, "newValue");
        this.options = r22;
        this.mapboxMap.setDebugOptions$maps_sdk_release(MapViewDebugOptionsKt.getNativeDebugOptions(r22));
        toggleMapViewDebugOptionsIfNeeded();
        updateCameraSubscriptionIfNeeded();
    }

    public final void setStarted(boolean r42) {
        this.started$delegate.setValue(this, $$delegatedProperties[0], Boolean.valueOf(r42));
    }

    public DebugOptionsController(FrameLayout r32, MapboxMap r42, c r52, c r6) {
        l.g(r32, "mapView");
        l.g(r42, "mapboxMap");
        l.g(r52, "cameraDebugViewProvider");
        l.g(r6, "paddingDebugViewProvider");
        final Boolean r02 = Boolean.FALSE;
        this.started$delegate = new DebugOptionsController$special$$inlined$observable$1(r02, this);
        this.options = C1555u.f14916a;
        this.mapView = r32;
        this.mapboxMap = r42;
        this.cameraDebugViewProvider = r52;
        this.paddingDebugViewProvider = r6;
    }
}
