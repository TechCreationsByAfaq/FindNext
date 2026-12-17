package com.mapbox.maps.renderer;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10988a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MapboxRenderThread f10989b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f10990c;

    public /* synthetic */ a(MapboxRenderThread r12, int r22, int r32) {
        this.f10988a = r32;
        this.f10989b = r12;
        this.f10990c = r22;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch(this.f10988a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        MapboxRenderThread.h(this.f10989b, this.f10990c);
        return;
    L6:
        MapboxRenderThread.j(this.f10989b, this.f10990c);
    }
}
