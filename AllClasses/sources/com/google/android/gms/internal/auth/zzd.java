package com.google.android.gms.internal.auth;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import o2.C1496b;
import o2.C1497c;

/* loaded from: classes.dex */
public final class zzd extends zza implements zzf {
    public zzd(IBinder r22) {
        super(r22, "com.google.android.auth.IAuthManagerService");
    }

    @Override // com.google.android.gms.internal.auth.zzf
    public final Bundle zzd(String r22, Bundle r32) {
        Parcel r02 = zza();
        r02.writeString(r22);
        zzc.zzd(r02, r32);
        Parcel r23 = zzb(2, r02);
        Bundle r33 = (Bundle) zzc.zza(r23, Bundle.CREATOR);
        r23.recycle();
        return r33;
    }

    @Override // com.google.android.gms.internal.auth.zzf
    public final Bundle zze(Account r22, String r32, Bundle r42) {
        Parcel r02 = zza();
        zzc.zzd(r02, r22);
        r02.writeString(r32);
        zzc.zzd(r02, r42);
        Parcel r23 = zzb(5, r02);
        Bundle r33 = (Bundle) zzc.zza(r23, Bundle.CREATOR);
        r23.recycle();
        return r33;
    }

    @Override // com.google.android.gms.internal.auth.zzf
    public final Bundle zzf(Account r22) {
        Parcel r02 = zza();
        zzc.zzd(r02, r22);
        Parcel r23 = zzb(7, r02);
        Bundle r03 = (Bundle) zzc.zza(r23, Bundle.CREATOR);
        r23.recycle();
        return r03;
    }

    @Override // com.google.android.gms.internal.auth.zzf
    public final Bundle zzg(String r22) {
        Parcel r02 = zza();
        r02.writeString(r22);
        Parcel r23 = zzb(8, r02);
        Bundle r03 = (Bundle) zzc.zza(r23, Bundle.CREATOR);
        r23.recycle();
        return r03;
    }

    @Override // com.google.android.gms.internal.auth.zzf
    public final C1497c zzh(C1496b r22) {
        Parcel r02 = zza();
        zzc.zzd(r02, r22);
        Parcel r23 = zzb(3, r02);
        C1497c r03 = (C1497c) zzc.zza(r23, C1497c.CREATOR);
        r23.recycle();
        return r03;
    }
}
