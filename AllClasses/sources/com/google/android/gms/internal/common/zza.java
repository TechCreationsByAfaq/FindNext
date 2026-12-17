package com.google.android.gms.internal.common;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes.dex */
public class zza implements IInterface {
    private final IBinder zza;
    private final String zzb;

    public zza(IBinder r12, String r22) {
        this.zza = r12;
        this.zzb = r22;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.zza;
    }

    public final Parcel zzB(int r42, Parcel r52) {
        Parcel r02 = Parcel.obtain();
        this.zza.transact(r42, r52, r02, 0);     // Catch: Throwable -> L6 RuntimeException -> L8
        r02.readException();     // Catch: Throwable -> L6 RuntimeException -> L8
        r52.recycle();
        return r02;
    L6:
        th = move-exception;
        r52.recycle();
        throw th;
    L8:
        e = move-exception;
        r02.recycle();     // Catch: Throwable -> L6
        throw e;     // Catch: Throwable -> L6
    }

    public final void zzC(int r42, Parcel r52) {
        this.zza.transact(2, r52, null, 1);     // Catch: Throwable -> L5
        r52.recycle();
        return;
    L5:
        th = move-exception;
        r52.recycle();
        throw th;
    }

    public final void zzD(int r42, Parcel r52) {
        Parcel r43 = Parcel.obtain();
        this.zza.transact(1, r52, r43, 0);     // Catch: Throwable -> L6
        r43.readException();     // Catch: Throwable -> L6
        r52.recycle();
        r43.recycle();
        return;
    L6:
        th = move-exception;
        r52.recycle();
        r43.recycle();
        throw th;
    }

    public final Parcel zza() {
        Parcel r02 = Parcel.obtain();
        r02.writeInterfaceToken(this.zzb);
        return r02;
    }
}
