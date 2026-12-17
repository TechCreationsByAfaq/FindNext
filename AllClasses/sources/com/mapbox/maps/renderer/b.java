package com.mapbox.maps.renderer;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10991a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MapboxRenderThread f10992b;

    public /* synthetic */ b(MapboxRenderThread r12, int r22) {
        this.f10991a = r22;
        this.f10992b = r12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch(this.f10991a) {
            case 0: goto L10;
            case 1: goto L8;
            case 2: goto L6;
            default: goto L4;
        };
    L4:
        MapboxRenderThread.b(this.f10992b);
        return;
    L6:
        MapboxRenderThread.d(this.f10992b);
        return;
    L8:
        MapboxRenderThread.g(this.f10992b);
        return;
    L10:
        MapboxRenderThread.a(this.f10992b);
    }
}
