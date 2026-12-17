package com.mapbox.maps.coroutine;

import N5.s;
import com.mapbox.maps.CameraChanged;
import com.mapbox.maps.CameraChangedCallback;
import com.mapbox.maps.CameraChangedCoalesced;
import com.mapbox.maps.CameraChangedCoalescedCallback;
import com.mapbox.maps.GenericEvent;
import com.mapbox.maps.GenericEventCallback;
import com.mapbox.maps.MapIdle;
import com.mapbox.maps.MapIdleCallback;
import com.mapbox.maps.MapLoaded;
import com.mapbox.maps.MapLoadedCallback;
import com.mapbox.maps.RenderFrameFinished;
import com.mapbox.maps.RenderFrameFinishedCallback;
import com.mapbox.maps.RenderFrameStarted;
import com.mapbox.maps.RenderFrameStartedCallback;
import com.mapbox.maps.ResourceRequest;
import com.mapbox.maps.ResourceRequestCallback;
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
import com.mapbox.maps.coroutine.MapboxMapExtKt;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements CameraChangedCoalescedCallback, CameraChangedCallback, GenericEventCallback, MapIdleCallback, MapLoadedCallback, RenderFrameFinishedCallback, RenderFrameStartedCallback, ResourceRequestCallback, SourceAddedCallback, SourceDataLoadedCallback, SourceRemovedCallback, StyleDataLoadedCallback, StyleImageMissingCallback, StyleImageRemoveUnusedCallback, StyleLoadedCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f10963a;

    public /* synthetic */ a(s r12) {
        this.f10963a = r12;
    }

    @Override // com.mapbox.maps.CameraChangedCallback
    public void run(CameraChanged r22) {
        MapboxMapExtKt$cameraChangedEvents$1.c(this.f10963a, r22);
    }

    @Override // com.mapbox.maps.CameraChangedCoalescedCallback
    public void run(CameraChangedCoalesced r22) {
        MapboxMapExtKt$cameraChangedCoalescedEvents$1.c(this.f10963a, r22);
    }

    @Override // com.mapbox.maps.GenericEventCallback
    public void run(GenericEvent r22) {
        MapboxMapExtKt.AnonymousClass1.c(this.f10963a, r22);
    }

    @Override // com.mapbox.maps.MapIdleCallback
    public void run(MapIdle r22) {
        MapboxMapExtKt$mapIdleEvents$1.c(this.f10963a, r22);
    }

    @Override // com.mapbox.maps.MapLoadedCallback
    public void run(MapLoaded r22) {
        MapboxMapExtKt$mapLoadedEvents$1.c(this.f10963a, r22);
    }

    @Override // com.mapbox.maps.RenderFrameFinishedCallback
    public void run(RenderFrameFinished r22) {
        MapboxMapExtKt$renderFrameFinishedEvents$1.c(this.f10963a, r22);
    }

    @Override // com.mapbox.maps.RenderFrameStartedCallback
    public void run(RenderFrameStarted r22) {
        MapboxMapExtKt$renderFrameStartedEvents$1.c(this.f10963a, r22);
    }

    @Override // com.mapbox.maps.ResourceRequestCallback
    public void run(ResourceRequest r22) {
        MapboxMapExtKt$resourceRequestEvents$1.c(this.f10963a, r22);
    }

    @Override // com.mapbox.maps.SourceAddedCallback
    public void run(SourceAdded r22) {
        MapboxMapExtKt$sourceAddedEvents$1.c(this.f10963a, r22);
    }

    @Override // com.mapbox.maps.SourceDataLoadedCallback
    public void run(SourceDataLoaded r22) {
        MapboxMapExtKt$sourceDataLoadedEvents$1.c(this.f10963a, r22);
    }

    @Override // com.mapbox.maps.SourceRemovedCallback
    public void run(SourceRemoved r22) {
        MapboxMapExtKt$sourceRemovedEvents$1.c(this.f10963a, r22);
    }

    @Override // com.mapbox.maps.StyleDataLoadedCallback
    public void run(StyleDataLoaded r22) {
        MapboxMapExtKt$styleDataLoadedEvents$1.c(this.f10963a, r22);
    }

    @Override // com.mapbox.maps.StyleImageMissingCallback
    public void run(StyleImageMissing r22) {
        MapboxMapExtKt$styleImageMissingEvents$1.c(this.f10963a, r22);
    }

    @Override // com.mapbox.maps.StyleImageRemoveUnusedCallback
    public void run(StyleImageRemoveUnused r22) {
        MapboxMapExtKt$styleImageRemoveUnusedEvents$1.c(this.f10963a, r22);
    }

    @Override // com.mapbox.maps.StyleLoadedCallback
    public void run(StyleLoaded r22) {
        MapboxMapExtKt$styleLoadedEvents$1.c(this.f10963a, r22);
    }
}
