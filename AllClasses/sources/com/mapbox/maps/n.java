package com.mapbox.maps;

import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final /* synthetic */ class n implements StyleDataLoadedCallback, StyleLoadedCallback, StyleImageMissingCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WeakReference f10987a;

    public /* synthetic */ n(WeakReference r12) {
        this.f10987a = r12;
    }

    @Override // com.mapbox.maps.StyleDataLoadedCallback
    public void run(StyleDataLoaded r22) {
        Snapshotter.f(this.f10987a, r22);
    }

    @Override // com.mapbox.maps.StyleImageMissingCallback
    public void run(StyleImageMissing r22) {
        Snapshotter.d(this.f10987a, r22);
    }

    @Override // com.mapbox.maps.StyleLoadedCallback
    public void run(StyleLoaded r22) {
        Snapshotter.h(this.f10987a, r22);
    }
}
