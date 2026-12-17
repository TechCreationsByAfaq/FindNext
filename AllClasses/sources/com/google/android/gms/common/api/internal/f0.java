package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Map;

/* loaded from: classes.dex */
public final class f0 extends O {

    /* renamed from: b, reason: collision with root package name */
    public final B f10250b;

    /* renamed from: c, reason: collision with root package name */
    public final TaskCompletionSource f10251c;

    /* renamed from: d, reason: collision with root package name */
    public final InterfaceC0864y f10252d;

    public f0(int r12, B r22, TaskCompletionSource r32, InterfaceC0864y r42) {
        super(r12);
        this.f10251c = r32;
        this.f10250b = r22;
        this.f10252d = r42;
        if (r12 == 2) goto L5;
        return;
    L5:
        if (r22.f10175b == true) goto L8;
        return;
    L8:
        throw new IllegalArgumentException("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
    }

    @Override // com.google.android.gms.common.api.internal.g0
    public final void a(Status r22) {
        ((C0841a) this.f10252d).getClass();
        com.google.android.gms.common.api.j r23 = com.google.android.gms.common.internal.I.k(r22);
        this.f10251c.trySetException(r23);
    }

    @Override // com.google.android.gms.common.api.internal.g0
    public final void b(RuntimeException r22) {
        this.f10251c.trySetException(r22);
    }

    @Override // com.google.android.gms.common.api.internal.g0
    public final void c(I r32) {
        TaskCompletionSource r02 = this.f10251c;
        B r12 = this.f10250b;     // Catch: RuntimeException -> L5 RemoteException -> L8 DeadObjectException -> L11
        com.google.android.gms.common.api.g r33 = r32.f10189b;     // Catch: RuntimeException -> L5 RemoteException -> L8 DeadObjectException -> L11
        ((Z) r12).f10232d.f10170a.accept(r33, r02);     // Catch: RuntimeException -> L5 RemoteException -> L8 DeadObjectException -> L11
        return;
    L11:
        e = move-exception;
        throw e;
    L8:
        e = move-exception;
        a(g0.e(e));
        return;
    L5:
        e = move-exception;
        r02.trySetException(e);
    }

    @Override // com.google.android.gms.common.api.internal.g0
    public final void d(E r32, boolean r42) {
        Boolean r43 = Boolean.valueOf(r42);
        Map r02 = (Map) r32.f10181b;
        TaskCompletionSource r12 = this.f10251c;
        r02.put(r12, r43);
        r12.getTask().addOnCompleteListener(new E(r32, r12));
    }

    @Override // com.google.android.gms.common.api.internal.O
    public final boolean f(I r12) {
        return this.f10250b.f10175b;
    }

    @Override // com.google.android.gms.common.api.internal.O
    public final com.google.android.gms.common.c[] g(I r12) {
        return this.f10250b.f10174a;
    }
}
