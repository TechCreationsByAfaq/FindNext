package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
public final class e0 extends O {

    /* renamed from: b, reason: collision with root package name */
    public final TaskCompletionSource f10247b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f10248c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f10249d;

    public e0(int r12, TaskCompletionSource r22) {
        super(r12);
        this.f10247b = r22;
    }

    @Override // com.google.android.gms.common.api.internal.g0
    public final void a(Status r22) {
        com.google.android.gms.common.api.j r02 = new com.google.android.gms.common.api.j(r22);
        this.f10247b.trySetException(r02);
    }

    @Override // com.google.android.gms.common.api.internal.g0
    public final void b(RuntimeException r22) {
        this.f10247b.trySetException(r22);
    }

    @Override // com.google.android.gms.common.api.internal.g0
    public final void c(I r22) {
        h(r22);     // Catch: RuntimeException -> L4 RemoteException -> L7 DeadObjectException -> L10
        return;
    L10:
        e = move-exception;
        a(g0.e(e));
        throw e;
    L7:
        e = move-exception;
        a(g0.e(e));
        return;
    L4:
        e = move-exception;
        this.f10247b.trySetException(e);
    }

    @Override // com.google.android.gms.common.api.internal.g0
    public final /* bridge */ /* synthetic */ void d(E r12, boolean r22) {
        int r13 = this.f10248c;
    }

    @Override // com.google.android.gms.common.api.internal.O
    public final boolean f(I r22) {
        switch(this.f10248c) {
            case 0: goto L12;
            default: goto L4;
        };
    L4:
        U r23 = (U) r22.f10193f.get((C0855o) this.f10249d);
        if (r23 != null) goto L7;
    L9:
        return false;
    L7:
        if (r23.f10218a.f10298b == false) goto L9;
        return true;
    L12:
        return ((U) this.f10249d).f10218a.f10298b;
    }

    @Override // com.google.android.gms.common.api.internal.O
    public final com.google.android.gms.common.c[] g(I r22) {
        switch(this.f10248c) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        U r23 = (U) r22.f10193f.get((C0855o) this.f10249d);
        return null;
    L6:
        return null;
    }

    public final void h(I r42) {
        switch(this.f10248c) {
            case 0: goto L9;
            default: goto L4;
        };
    L4:
        U r02 = (U) r42.f10193f.remove((C0855o) this.f10249d);
        TaskCompletionSource r12 = this.f10247b;
        if (r02 == null) goto L7;
        ((X) r02.f10219b).f10223b.f10301b.accept(r42.f10189b, r12);
        r02.f10218a.f10297a.a();
        return;
    L7:
        r12.trySetResult(Boolean.FALSE);
        return;
    L9:
        AbstractC0859t r03 = ((U) this.f10249d).f10218a;
        com.google.android.gms.common.api.g r13 = r42.f10189b;
        TaskCompletionSource r22 = this.f10247b;
        ((W) r03).f10222d.f10300a.accept(r13, r22);
        C0855o r04 = ((U) this.f10249d).f10218a.f10297a.f10296c;
        if (r04 == null) goto L14;
        r42.f10193f.put(r04, (U) this.f10249d);
        return;
    }

    public e0(C0855o r22, TaskCompletionSource r32) {
        this.f10248c = 1;
        this(4, r32);
        this.f10249d = r22;
    }

    public e0(U r22, TaskCompletionSource r32) {
        this.f10248c = 0;
        this(3, r32);
        this.f10249d = r22;
    }

    private final /* bridge */ /* synthetic */ void i(E r12, boolean r22) {
    }

    private final /* bridge */ /* synthetic */ void j(E r12, boolean r22) {
    }
}
