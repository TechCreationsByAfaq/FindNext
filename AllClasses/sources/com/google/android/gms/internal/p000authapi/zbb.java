package com.google.android.gms.internal.p000authapi;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes.dex */
public class zbb extends Binder implements IInterface {
    public zbb(String r12) {
        attachInterface(this, r12);
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int r22, Parcel r32, Parcel r42, int r52) {
        if (r22 > 16777215) goto L5;
        r32.enforceInterface(getInterfaceDescriptor());
    L10:
        return zba(r22, r32, r42, r52);
    L5:
        if (super.onTransact(r22, r32, r42, r52) == false) goto L10;
        return true;
    }

    public boolean zba(int r12, Parcel r22, Parcel r32, int r42) {
        throw null;
    }
}
