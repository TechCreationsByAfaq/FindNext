package com.mapbox.maps;

import com.mapbox.maps.renderer.MapboxRenderThread;

/* loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10965a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f10966b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f10967c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f10968d;

    public /* synthetic */ d(Object r12, int r22, int r32, int r42) {
        this.f10965a = r42;
        this.f10968d = r12;
        this.f10966b = r22;
        this.f10967c = r32;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch(this.f10965a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        MapboxRenderThread.f((MapboxRenderThread) this.f10968d, this.f10966b, this.f10967c);
        return;
    L6:
        MapController.c((MapController) this.f10968d, this.f10966b, this.f10967c);
    }
}
