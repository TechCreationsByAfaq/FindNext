package com.google.android.gms.internal.auth;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import v2.C1822a;

/* loaded from: classes.dex */
public final class zzbh extends zza implements IInterface {
    public zzbh(IBinder r22) {
        super(r22, "com.google.android.gms.auth.api.internal.IAuthService");
    }

    public final void zzd(zzbg r22) {
        Parcel r02 = zza();
        zzc.zze(r02, r22);
        zzc(3, r02);
    }

    public final void zze(zzbg r22, C1822a r32) {
        Parcel r02 = zza();
        zzc.zze(r02, r22);
        zzc.zzd(r02, r32);
        zzc(1, r02);
    }
}
