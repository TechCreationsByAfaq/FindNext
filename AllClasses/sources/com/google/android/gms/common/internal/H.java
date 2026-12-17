package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes.dex */
public final class H implements r {

    /* renamed from: a, reason: collision with root package name */
    public final IBinder f10353a;

    public H(IBinder r12) {
        this.f10353a = r12;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f10353a;
    }

    public final void b(M r42, C0876k r52) {
        Parcel r02 = Parcel.obtain();
        Parcel r12 = Parcel.obtain();
        r02.writeInterfaceToken("com.google.android.gms.common.internal.IGmsServiceBroker");     // Catch: Throwable -> L6
        r02.writeStrongBinder(r42.asBinder());     // Catch: Throwable -> L6
        r02.writeInt(1);     // Catch: Throwable -> L6
        S4.c.a(r52, r02, 0);     // Catch: Throwable -> L6
        this.f10353a.transact(46, r02, r12, 0);     // Catch: Throwable -> L6
        r12.readException();     // Catch: Throwable -> L6
        r12.recycle();
        r02.recycle();
        return;
    L6:
        th = move-exception;
        r12.recycle();
        r02.recycle();
        throw th;
    }
}
