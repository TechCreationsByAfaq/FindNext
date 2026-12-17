package com.google.android.gms.internal.p000authapi;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import s2.C1681a;

/* loaded from: classes.dex */
public final class zbt extends zba implements IInterface {
    public zbt(IBinder r22) {
        super(r22, "com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
    }

    public final void zbc(zbs r22, zbp r32) {
        Parcel r02 = zba();
        zbc.zbd(r02, r22);
        zbc.zbc(r02, r32);
        zbb(3, r02);
    }

    public final void zbd(zbs r22, C1681a r32) {
        Parcel r02 = zba();
        zbc.zbd(r02, r22);
        zbc.zbc(r02, r32);
        zbb(1, r02);
    }

    public final void zbe(zbs r22, zbu r32) {
        Parcel r02 = zba();
        zbc.zbd(r02, r22);
        zbc.zbc(r02, r32);
        zbb(2, r02);
    }

    public final void zbf(zbs r22) {
        Parcel r02 = zba();
        zbc.zbd(r02, r22);
        zbb(4, r02);
    }
}
