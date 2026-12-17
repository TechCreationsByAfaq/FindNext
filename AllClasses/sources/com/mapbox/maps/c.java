package com.mapbox.maps;

import com.mapbox.maps.renderer.RendererSetupErrorListener;

/* loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10960a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MapController f10961b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ RendererSetupErrorListener f10962c;

    public /* synthetic */ c(MapController r12, RendererSetupErrorListener r22, int r32) {
        this.f10960a = r32;
        this.f10961b = r12;
        this.f10962c = r22;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch(this.f10960a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        MapController.d(this.f10961b, this.f10962c);
        return;
    L6:
        MapController.a(this.f10961b, this.f10962c);
    }
}
