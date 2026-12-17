package com.google.android.gms.common.internal;

import com.google.android.gms.common.api.internal.InterfaceC0858s;

/* renamed from: com.google.android.gms.common.internal.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0885u implements InterfaceC0869d, InterfaceC0867b, InterfaceC0868c {

    /* renamed from: b, reason: collision with root package name */
    public static C0885u f10439b;

    /* renamed from: c, reason: collision with root package name */
    public static final C0886v f10440c = null;

    /* renamed from: a, reason: collision with root package name */
    public Object f10441a;

    static {
        f10440c = new C0886v(0, false, false, 0, 0);
    }

    public /* synthetic */ C0885u(Object r12) {
        this.f10441a = r12;
    }

    public static synchronized C0885u b() {
        monitor-enter(C0885u.class);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (f10439b != null) goto L9;
        f10439b = new C0885u();     // Catch: Throwable -> L7
    L9:
        C0885u r12 = f10439b;     // Catch: Throwable -> L7
        monitor-exit(C0885u.class);
        return r12;
    }

    @Override // com.google.android.gms.common.internal.InterfaceC0869d
    public void a(com.google.android.gms.common.a r32) {
        boolean r02 = r32.b();
        AbstractC0871f r12 = (AbstractC0871f) this.f10441a;
        if (r02 == false) goto L7;
        r12.getRemoteService(null, r12.getScopes());
        return;
    L7:
        if (r12.zzl() == null) goto L10;
        ((InterfaceC0858s) ((C0885u) r12.zzl()).f10441a).e(r32);
        return;
    }
}
