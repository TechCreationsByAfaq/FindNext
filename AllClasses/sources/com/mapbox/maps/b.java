package com.mapbox.maps;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements CameraChangedCoalescedCallback, StyleDataLoadedCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MapController f10959a;

    public /* synthetic */ b(MapController r12) {
        this.f10959a = r12;
    }

    @Override // com.mapbox.maps.CameraChangedCoalescedCallback
    public void run(CameraChangedCoalesced r22) {
        MapController.f(this.f10959a, r22);
    }

    @Override // com.mapbox.maps.StyleDataLoadedCallback
    public void run(StyleDataLoaded r22) {
        MapController.g(this.f10959a, r22);
    }
}
