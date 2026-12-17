package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.internal.base.zau;
import r.C1597f;

/* loaded from: classes.dex */
public final class F extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public final C1597f f10182e;

    /* renamed from: f, reason: collision with root package name */
    public final C0849i f10183f;

    public F(InterfaceC0854n r12, C0849i r22, GoogleApiAvailability r32) {
        super(r12, r32);
        this.f10182e = new C1597f(0);
        this.f10183f = r22;
        this.mLifecycleFragment.c("ConnectionlessLifecycleHelper", this);
    }

    @Override // com.google.android.gms.common.api.internal.l0
    public final void a(com.google.android.gms.common.a r22, int r32) {
        this.f10183f.i(r22, r32);
    }

    @Override // com.google.android.gms.common.api.internal.l0
    public final void b() {
        zau r02 = this.f10183f.f10274n;
        r02.sendMessage(r02.obtainMessage(3));
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC0853m
    public final void onResume() {
        super.onResume();
        if (this.f10182e.isEmpty() == true) goto L6;
        this.f10183f.b(this);
        return;
    }

    @Override // com.google.android.gms.common.api.internal.l0, com.google.android.gms.common.api.internal.AbstractC0853m
    public final void onStart() {
        super.onStart();
        if (this.f10182e.isEmpty() == true) goto L6;
        this.f10183f.b(this);
        return;
    }

    @Override // com.google.android.gms.common.api.internal.l0, com.google.android.gms.common.api.internal.AbstractC0853m
    public final void onStop() {
        this.f10284a = false;
        C0849i r02 = this.f10183f;
        r02.getClass();
        Object r12 = C0849i.f10261r;
        monitor-enter(r12);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (r02.f10271k != this) goto L9;
        r02.f10271k = null;     // Catch: Throwable -> L7
        r02.f10272l.clear();     // Catch: Throwable -> L7
    L9:
        monitor-exit(r12);     // Catch: Throwable -> L7
    }
}
