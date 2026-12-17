package com.mapbox.common.module.cronet;

import B3.G;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.firebase.abt.component.AbtRegistrar;
import com.google.firebase.components.ComponentRegistrar;
import com.mapbox.bindgen.Expected;
import com.mapbox.common.EventsServiceResponseCallback;
import com.mapbox.common.FlushOperationResultCallback;
import com.mapbox.common.TelemetryUtilsResponseCallback;
import com.mapbox.common.module.okhttp.NetworkUsageListener;
import com.mapbox.maps.CameraChanged;
import com.mapbox.maps.CameraChangedCallback;
import com.mapbox.maps.FeatureStateOperationCallback;
import com.mapbox.maps.MapIdle;
import com.mapbox.maps.MapIdleCallback;
import com.mapbox.maps.MapLoaded;
import com.mapbox.maps.MapLoadedCallback;
import com.mapbox.maps.MapLoadingError;
import com.mapbox.maps.MapLoadingErrorDelegate;
import com.mapbox.maps.MapProvider;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.NativeObserver;
import com.mapbox.maps.RenderFrameFinished;
import com.mapbox.maps.RenderFrameFinishedCallback;
import com.mapbox.maps.RenderFrameStarted;
import com.mapbox.maps.RenderFrameStartedCallback;
import com.mapbox.maps.Snapshotter;
import com.mapbox.maps.SourceAdded;
import com.mapbox.maps.SourceAddedCallback;
import com.mapbox.maps.SourceDataLoaded;
import com.mapbox.maps.SourceDataLoadedCallback;
import com.mapbox.maps.SourceRemoved;
import com.mapbox.maps.SourceRemovedCallback;
import com.mapbox.maps.StyleDataLoaded;
import com.mapbox.maps.StyleDataLoadedCallback;
import com.mapbox.maps.StyleImageMissing;
import com.mapbox.maps.StyleImageMissingCallback;
import com.mapbox.maps.StyleImageRemoveUnused;
import com.mapbox.maps.StyleImageRemoveUnusedCallback;
import com.mapbox.maps.StyleLoaded;
import com.mapbox.maps.StyleLoadedCallback;
import com.mapbox.maps.module.telemetry.MapTelemetryImpl;
import java.util.List;
import k3.d;
import k3.e;
import okhttp3.EventListener;
import okhttp3.internal.connection.RealCall;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements OnFailureListener, EventListener.Factory, FlushOperationResultCallback, FeatureStateOperationCallback, MapLoadingErrorDelegate, MapIdleCallback, StyleImageMissingCallback, MapLoadedCallback, StyleImageRemoveUnusedCallback, RenderFrameFinishedCallback, SourceRemovedCallback, StyleDataLoadedCallback, CameraChangedCallback, RenderFrameStartedCallback, StyleLoadedCallback, SourceAddedCallback, SourceDataLoadedCallback, Expected.Transformer, EventsServiceResponseCallback, TelemetryUtilsResponseCallback, d, e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10942a;

    public /* synthetic */ a(int r12) {
        this.f10942a = r12;
    }

    @Override // k3.e
    public List a(ComponentRegistrar r12) {
        return r12.getComponents();
    }

    @Override // okhttp3.EventListener.Factory
    public EventListener b(RealCall r12) {
        return NetworkUsageListener.a(r12);
    }

    @Override // k3.d
    public Object e(G r12) {
        return AbtRegistrar.a(r12);
    }

    @Override // com.mapbox.bindgen.Expected.Transformer
    public Object invoke(Object r12) {
        return Snapshotter.c((String) r12);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception r12) {
        LazyEngine.b(r12);
    }

    @Override // com.mapbox.common.FlushOperationResultCallback
    public void run(Expected r22) {
        switch(this.f10942a) {
            case 2: goto L22;
            case 3: goto L20;
            case 4: goto L18;
            case 6: goto L16;
            case 7: goto L14;
            case 8: goto L12;
            case 9: goto L10;
            case 25: goto L8;
            case 26: goto L6;
            default: goto L4;
        };
    L4:
        MapTelemetryImpl.c(r22);
        return;
    L6:
        MapTelemetryImpl.a(r22);
        return;
    L8:
        MapTelemetryImpl.b(r22);
        return;
    L10:
        MapboxMap.p(r22);
        return;
    L12:
        MapboxMap.n(r22);
        return;
    L14:
        MapboxMap.f(r22);
        return;
    L16:
        MapboxMap.m(r22);
        return;
    L18:
        MapboxMap.o(r22);
        return;
    L20:
        MapProvider.b(r22);
        return;
    L22:
        MapProvider.a(r22);
    }

    @Override // com.mapbox.maps.MapLoadingErrorDelegate
    public void sendMapLoadingError(MapLoadingError r22) {
        switch(this.f10942a) {
            case 5: goto L8;
            case 22: goto L6;
            default: goto L4;
        };
    L4:
        Snapshotter.e(r22);
        return;
    L6:
        Snapshotter.g(r22);
        return;
    L8:
        MapboxMap.u(r22);
    }

    @Override // com.mapbox.maps.CameraChangedCallback
    public void run(CameraChanged r12) {
        NativeObserver.e(r12);
    }

    @Override // com.mapbox.maps.MapIdleCallback
    public void run(MapIdle r12) {
        NativeObserver.l(r12);
    }

    @Override // com.mapbox.maps.MapLoadedCallback
    public void run(MapLoaded r12) {
        NativeObserver.k(r12);
    }

    @Override // com.mapbox.maps.RenderFrameFinishedCallback
    public void run(RenderFrameFinished r12) {
        NativeObserver.j(r12);
    }

    @Override // com.mapbox.maps.RenderFrameStartedCallback
    public void run(RenderFrameStarted r12) {
        NativeObserver.h(r12);
    }

    @Override // com.mapbox.maps.SourceAddedCallback
    public void run(SourceAdded r12) {
        NativeObserver.d(r12);
    }

    @Override // com.mapbox.maps.SourceDataLoadedCallback
    public void run(SourceDataLoaded r12) {
        NativeObserver.f(r12);
    }

    @Override // com.mapbox.maps.SourceRemovedCallback
    public void run(SourceRemoved r12) {
        NativeObserver.m(r12);
    }

    @Override // com.mapbox.maps.StyleDataLoadedCallback
    public void run(StyleDataLoaded r12) {
        NativeObserver.i(r12);
    }

    @Override // com.mapbox.maps.StyleImageMissingCallback
    public void run(StyleImageMissing r12) {
        NativeObserver.a(r12);
    }

    @Override // com.mapbox.maps.StyleImageRemoveUnusedCallback
    public void run(StyleImageRemoveUnused r12) {
        NativeObserver.c(r12);
    }

    @Override // com.mapbox.maps.StyleLoadedCallback
    public void run(StyleLoaded r12) {
        NativeObserver.b(r12);
    }
}
