package j2;

import B.K;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import e2.C1011b;
import k2.C1262h;
import k2.InterfaceC1257c;
import l2.C1297a;

/* loaded from: classes.dex */
public final /* synthetic */ class f implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final h f12704a;

    /* renamed from: b, reason: collision with root package name */
    public final C1011b f12705b;

    /* renamed from: c, reason: collision with root package name */
    public final int f12706c;

    /* renamed from: d, reason: collision with root package name */
    public final Runnable f12707d;

    public f(h r12, C1011b r22, int r32, Runnable r42) {
        this.f12704a = r12;
        this.f12705b = r22;
        this.f12706c = r32;
        this.f12707d = r42;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h r02 = this.f12704a;
        C1011b r12 = this.f12705b;
        int r22 = this.f12706c;
        Runnable r32 = this.f12707d;
        l2.c r42 = r02.f12718f;     // Catch: Throwable -> L8 C1297a -> L12
        InterfaceC1257c r52 = r02.f12715c;     // Catch: Throwable -> L8 C1297a -> L12
        r52.getClass();     // Catch: Throwable -> L8 C1297a -> L12
        C1262h r43 = (C1262h) r42;     // Catch: Throwable -> L8 C1297a -> L12
        r43.e(new x2.i(r52, 19));     // Catch: Throwable -> L8 C1297a -> L12
        NetworkInfo r44 = ((ConnectivityManager) r02.f12713a.getSystemService("connectivity")).getActiveNetworkInfo();     // Catch: Throwable -> L8 C1297a -> L12
        if (r44 != null) goto L6;
    L10:
        l2.c r45 = r02.f12718f;     // Catch: Throwable -> L8 C1297a -> L12
        C1262h r46 = (C1262h) r45;     // Catch: Throwable -> L8 C1297a -> L12
        r46.e(new K(r02, r22, 9, r12));     // Catch: Throwable -> L8 C1297a -> L12
    L19:
    L11:
        r32.run();
        return;
    L6:
        if (r44.isConnected() == false) goto L10;
        r02.a(r12, r22);     // Catch: Throwable -> L8 C1297a -> L12
    L8:
        th = move-exception;
        r32.run();
        throw th;
    L12:
        r02.f12716d.a(r12, r22 + 1, false);     // Catch: Throwable -> L8
        goto L11
    }
}
