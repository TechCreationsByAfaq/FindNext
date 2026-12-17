package com.google.android.gms.internal.fido;

import O2.C0363n;
import O2.C0364o;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes.dex */
public final class zzn extends zza implements IInterface {
    public zzn(IBinder r22) {
        super(r22, "com.google.android.gms.fido.fido2.internal.privileged.IFido2PrivilegedService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zzc(zzg r32, String r42) {
        Parcel r02 = zza();
        int r12 = zzc.zza;
        r02.writeStrongBinder(r32);
        r02.writeString(r42);
        zzb(4, r02);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zzd(zzm r32, C0363n r42) {
        Parcel r02 = zza();
        int r12 = zzc.zza;
        r02.writeStrongBinder(r32);
        zzc.zzd(r02, r42);
        zzb(1, r02);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zze(zzm r32, C0364o r42) {
        Parcel r02 = zza();
        int r12 = zzc.zza;
        r02.writeStrongBinder(r32);
        zzc.zzd(r02, r42);
        zzb(2, r02);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zzf(zze r32) {
        Parcel r02 = zza();
        int r12 = zzc.zza;
        r02.writeStrongBinder(r32);
        zzb(3, r02);
    }
}
