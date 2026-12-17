package com.google.android.gms.internal.base;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes.dex */
public class zaa implements IInterface {
    private final IBinder zaa;
    private final String zab;

    public zaa(IBinder r12, String r22) {
        this.zaa = r12;
        this.zab = r22;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.zaa;
    }

    public final Parcel zaa() {
        Parcel r02 = Parcel.obtain();
        r02.writeInterfaceToken(this.zab);
        return r02;
    }

    public final Parcel zab(int r42, Parcel r52) {
        Parcel r43 = Parcel.obtain();
        this.zaa.transact(2, r52, r43, 0);     // Catch: Throwable -> L6 RuntimeException -> L8
        r43.readException();     // Catch: Throwable -> L6 RuntimeException -> L8
        r52.recycle();
        return r43;
    L6:
        th = move-exception;
        r52.recycle();
        throw th;
    L8:
        e = move-exception;
        r43.recycle();     // Catch: Throwable -> L6
        throw e;     // Catch: Throwable -> L6
    }

    public final void zac(int r42, Parcel r52) {
        Parcel r02 = Parcel.obtain();
        this.zaa.transact(r42, r52, r02, 0);     // Catch: Throwable -> L6
        r02.readException();     // Catch: Throwable -> L6
        r52.recycle();
        r02.recycle();
        return;
    L6:
        th = move-exception;
        r52.recycle();
        r02.recycle();
        throw th;
    }

    public final void zad(int r32, Parcel r42) {
        this.zaa.transact(1, r42, null, 1);     // Catch: Throwable -> L5
        r42.recycle();
        return;
    L5:
        th = move-exception;
        r42.recycle();
        throw th;
    }
}
