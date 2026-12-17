package com.google.android.gms.internal.p001authapiphone;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.internal.InterfaceC0851k;

/* loaded from: classes.dex */
public final class zzh extends zza implements IInterface {
    public zzh(IBinder r22) {
        super(r22, "com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
    }

    public final void zzc(zze r22) {
        Parcel r02 = zza();
        zzc.zzc(r02, r22);
        zzb(4, r02);
    }

    public final void zzd(String r22, zzg r32) {
        Parcel r02 = zza();
        r02.writeString(r22);
        zzc.zzc(r02, r32);
        zzb(5, r02);
    }

    public final void zze(InterfaceC0851k r22) {
        Parcel r02 = zza();
        zzc.zzc(r02, r22);
        zzb(3, r02);
    }

    public final void zzf(InterfaceC0851k r22) {
        Parcel r02 = zza();
        zzc.zzc(r02, r22);
        zzb(6, r02);
    }

    public final void zzg(zzj r22) {
        Parcel r02 = zza();
        zzc.zzc(r02, r22);
        zzb(1, r02);
    }

    public final void zzh(String r22, zzj r32) {
        Parcel r02 = zza();
        r02.writeString(r22);
        zzc.zzc(r02, r32);
        zzb(2, r02);
    }
}
