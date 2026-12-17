package com.google.android.gms.internal.auth;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.internal.InterfaceC0851k;
import o2.C1496b;

/* loaded from: classes.dex */
public final class zzp extends zza implements IInterface {
    public zzp(IBinder r22) {
        super(r22, "com.google.android.gms.auth.account.data.IGoogleAuthService");
    }

    public final void zzd(InterfaceC0851k r22, zzbw r32) {
        Parcel r02 = zza();
        zzc.zze(r02, r22);
        zzc.zzd(r02, r32);
        zzc(2, r02);
    }

    public final void zze(zzm r22, C1496b r32) {
        Parcel r02 = zza();
        zzc.zze(r02, r22);
        zzc.zzd(r02, r32);
        zzc(4, r02);
    }

    public final void zzf(zzo r22, Account r32, String r42, Bundle r52) {
        Parcel r02 = zza();
        zzc.zze(r02, r22);
        zzc.zzd(r02, r32);
        r02.writeString(r42);
        zzc.zzd(r02, r52);
        zzc(1, r02);
    }

    public final void zzg(zzk r22, Account r32) {
        Parcel r02 = zza();
        zzc.zze(r02, r22);
        zzc.zzd(r02, r32);
        zzc(6, r02);
    }

    public final void zzh(zzk r22, String r32) {
        Parcel r02 = zza();
        zzc.zze(r02, r22);
        r02.writeString(r32);
        zzc(3, r02);
    }
}
