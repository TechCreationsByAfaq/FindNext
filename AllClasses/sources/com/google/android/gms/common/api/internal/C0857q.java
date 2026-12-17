package com.google.android.gms.common.api.internal;

import android.os.Looper;
import java.util.concurrent.Executor;

/* renamed from: com.google.android.gms.common.api.internal.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0857q {

    /* renamed from: a, reason: collision with root package name */
    public final Executor f10294a;

    /* renamed from: b, reason: collision with root package name */
    public volatile Object f10295b;

    /* renamed from: c, reason: collision with root package name */
    public volatile C0855o f10296c;

    public C0857q(Looper r22, Object r32, String r42) {
        this.f10294a = new H2.a(r22);
        com.google.android.gms.common.internal.I.h(r32, "Listener must not be null");
        this.f10295b = r32;
        com.google.android.gms.common.internal.I.e(r42);
        this.f10296c = new C0855o(r32, r42);
    }

    public final void a() {
        this.f10295b = null;
        this.f10296c = null;
    }

    public final void b(InterfaceC0856p r22) {
        k0 r02 = new k0(this, r22);
        this.f10294a.execute(r02);
    }

    public C0857q(Object r22, String r32, Executor r42) {
        com.google.android.gms.common.internal.I.h(r42, "Executor must not be null");
        this.f10294a = r42;
        com.google.android.gms.common.internal.I.h(r22, "Listener must not be null");
        this.f10295b = r22;
        com.google.android.gms.common.internal.I.e(r32);
        this.f10296c = new C0855o(r22, r32);
    }
}
