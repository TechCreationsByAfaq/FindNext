package com.google.android.gms.common.api.internal;

import android.os.Looper;
import com.google.android.gms.common.api.Status;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class b0 extends com.google.android.gms.common.api.y implements com.google.android.gms.common.api.w {

    /* renamed from: a, reason: collision with root package name */
    public b0 f10238a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f10239b;

    /* renamed from: c, reason: collision with root package name */
    public final WeakReference f10240c;

    public b0(WeakReference r22) {
        this.f10238a = null;
        this.f10239b = new Object();
        com.google.android.gms.common.internal.I.h(r22, "GoogleApiClient reference must not be null");
        this.f10240c = r22;
        com.google.android.gms.common.api.p r23 = (com.google.android.gms.common.api.p) r22.get();
        if (r23 == null) goto L5;
        Looper r24 = ((K) r23).f10202b.getLooper();
    L6:
        new a0(this, r24);
        return;
    L5:
        r24 = Looper.getMainLooper();
        goto L6
    }

    public final b0 a() {
        Object r02 = this.f10239b;
        monitor-enter(r02);
        b0 r12 = new b0(this.f10240c);     // Catch: Throwable -> L7
        this.f10238a = r12;     // Catch: Throwable -> L7
        monitor-exit(r02);     // Catch: Throwable -> L7
        return r12;
    L7:
        th = move-exception;
        throw th;
    }

    public final void b(com.google.android.gms.common.api.t r22) {
        Object r23 = this.f10239b;
        monitor-enter(r23);
        monitor-exit(r23);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final void c(Status r22) {
        Object r23 = this.f10239b;
        monitor-enter(r23);
        d();     // Catch: Throwable -> L7
        monitor-exit(r23);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final void d() {
        Object r02 = this.f10239b;
        monitor-enter(r02);
        com.google.android.gms.common.api.p r12 = (com.google.android.gms.common.api.p) this.f10240c.get();     // Catch: Throwable -> L7
        monitor-exit(r02);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
