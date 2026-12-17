package com.mapbox.common;

/* loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10913a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B5.c f10914b;

    public /* synthetic */ c(B5.c r12, int r22) {
        this.f10913a = r22;
        this.f10914b = r12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch(this.f10913a) {
            case 0: goto L10;
            case 1: goto L8;
            case 2: goto L6;
            default: goto L4;
        };
    L4:
        LifecycleUtils.b(this.f10914b);
        return;
    L6:
        LifecycleUtils.e(this.f10914b);
        return;
    L8:
        LifecycleService.b(this.f10914b);
        return;
    L10:
        LifecycleService.a(this.f10914b);
    }
}
