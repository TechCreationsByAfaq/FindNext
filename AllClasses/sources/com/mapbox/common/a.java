package com.mapbox.common;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10906a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10907b;

    public /* synthetic */ a(Object r12, int r22) {
        this.f10906a = r22;
        this.f10907b = r12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch(this.f10906a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        RunloopErrorHandler.a((Throwable) this.f10907b);
        return;
    L6:
        ConnectionChangeCallback.a((ConnectionChangeCallback) this.f10907b);
    }
}
