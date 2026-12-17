package com.google.android.gms.internal.p000authapi;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.internal.InterfaceC0851k;
import t2.f;
import t2.i;
import t2.j;

/* loaded from: classes.dex */
public final class zbam extends zba implements IInterface {
    public zbam(IBinder r22) {
        super(r22, "com.google.android.gms.auth.api.identity.internal.ISignInService");
    }

    public final void zbc(zbac r22, f r32) {
        Parcel r02 = zba();
        zbc.zbd(r02, r22);
        zbc.zbc(r02, r32);
        zbb(1, r02);
    }

    public final void zbd(zbaf r22, i r32, String r42) {
        Parcel r02 = zba();
        zbc.zbd(r02, r22);
        zbc.zbc(r02, r32);
        r02.writeString(r42);
        zbb(4, r02);
    }

    public final void zbe(zbah r22, j r32) {
        Parcel r02 = zba();
        zbc.zbd(r02, r22);
        zbc.zbc(r02, r32);
        zbb(3, r02);
    }

    public final void zbf(InterfaceC0851k r22, String r32) {
        Parcel r02 = zba();
        zbc.zbd(r02, r22);
        r02.writeString(r32);
        zbb(2, r02);
    }
}
