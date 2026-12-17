package d5;

import B3.AbstractC0083h;
import B3.C;
import B3.C0086k;
import B3.C0087l;
import C.G;
import L5.C0;
import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.os.Build;
import android.util.Log;
import c5.AbstractC0817e;
import c5.C0815c;
import c5.EnumC0823k;
import c5.P;

/* renamed from: d5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0986a extends P {

    /* renamed from: d, reason: collision with root package name */
    public final P f11127d;

    /* renamed from: e, reason: collision with root package name */
    public final Context f11128e;

    /* renamed from: f, reason: collision with root package name */
    public final ConnectivityManager f11129f;
    public final Object g;

    /* renamed from: h, reason: collision with root package name */
    public Runnable f11130h;

    public C0986a(P r22, Context r32) {
        this.g = new Object();
        this.f11127d = r22;
        this.f11128e = r32;
        if (r32 == null) goto L9;
        this.f11129f = (ConnectivityManager) r32.getSystemService("connectivity");
        y();     // Catch: SecurityException -> L7
        return;
    L7:
        e = move-exception;
        Log.w("AndroidChannelBuilder", "Failed to configure network monitoring. Does app have ACCESS_NETWORK_STATE permission?", e);
        return;
    L9:
        this.f11129f = null;
    }

    @Override // c5.AbstractC0816d
    public final AbstractC0817e o(G r22, C0815c r32) {
        return this.f11127d.o(r22, r32);
    }

    @Override // c5.P
    public final void u() {
        this.f11127d.u();
    }

    @Override // c5.P
    public final EnumC0823k v() {
        return this.f11127d.v();
    }

    @Override // c5.P
    public final void w(EnumC0823k r22, C r32) {
        this.f11127d.w(r22, r32);
    }

    @Override // c5.P
    public final P x() {
        Object r02 = this.g;
        monitor-enter(r02);
        Runnable r12 = this.f11130h;     // Catch: Throwable -> L7
        if (r12 == null) goto L9;
        r12.run();     // Catch: Throwable -> L7
        this.f11130h = null;     // Catch: Throwable -> L7
    L9:
        monitor-exit(r02);     // Catch: Throwable -> L7
        return this.f11127d.x();
    L7:
        th = move-exception;
        throw th;
    }

    public final void y() {
        if (Build.VERSION.SDK_INT < 24) goto L7;
        ConnectivityManager r02 = this.f11129f;
        if (r02 == null) goto L7;
        C0086k r12 = new C0086k(this, 1);
        AbstractC0083h.D(r02, r12);
        this.f11130h = new C0(5, this, r12, false);
        return;
    L7:
        C0087l r03 = new C0087l(this, 1);
        IntentFilter r13 = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
        this.f11128e.registerReceiver(r03, r13);
        this.f11130h = new C0(6, this, r03, false);
    }
}
