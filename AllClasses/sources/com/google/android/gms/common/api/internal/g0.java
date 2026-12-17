package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* loaded from: classes.dex */
public abstract class g0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f10253a;

    public g0(int r12) {
        this.f10253a = r12;
    }

    public static Status e(RemoteException r32) {
        return new Status(19, r32.getClass().getSimpleName() + ": " + r32.getLocalizedMessage(), null, null);
    }

    public abstract void a(Status r12);

    public abstract void b(RuntimeException r12);

    public abstract void c(I r12);

    public abstract void d(E r12, boolean r22);
}
