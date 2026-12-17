package com.google.android.gms.internal.p000authapi;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes.dex */
public class zba implements IInterface {
    private final IBinder zba;
    private final String zbb;

    public zba(IBinder r12, String r22) {
        this.zba = r12;
        this.zbb = r22;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.zba;
    }

    public final Parcel zba() {
        Parcel r02 = Parcel.obtain();
        r02.writeInterfaceToken(this.zbb);
        return r02;
    }

    public final void zbb(int r42, Parcel r52) {
        Parcel r02 = Parcel.obtain();
        this.zba.transact(r42, r52, r02, 0);     // Catch: Throwable -> L6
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
}
