package e2;

import android.util.Log;

/* renamed from: e2.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1016g implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11210a;

    /* renamed from: b, reason: collision with root package name */
    public final Runnable f11211b;

    public /* synthetic */ RunnableC1016g(Runnable r12, int r22) {
        this.f11210a = r22;
        this.f11211b = r12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch(this.f11210a) {
            case 0: goto L11;
            default: goto L4;
        };
    L4:
        this.f11211b.run();
        return;
    L11:
        this.f11211b.run();     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        Log.e("TransportRuntime.".concat("Executor"), "Background execution failure.", e);
    }

    public String toString() {
        switch(this.f11210a) {
            case 1: goto L7;
            default: goto L5;
        };
    L5:
        return super.toString();
    L7:
        return this.f11211b.toString();
    }
}
