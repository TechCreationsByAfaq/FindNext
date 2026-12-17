package com.google.android.gms.internal.fido;

import O2.B;
import O2.C0373y;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes.dex */
public final class zzs extends zza implements IInterface {
    public zzs(IBinder r22) {
        super(r22, "com.google.android.gms.fido.fido2.internal.regular.IFido2AppService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zzc(zzr r32, C0373y r42) {
        Parcel r02 = zza();
        int r12 = zzc.zza;
        r02.writeStrongBinder(r32);
        zzc.zzd(r02, r42);
        zzb(1, r02);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zzd(zzr r32, B r42) {
        Parcel r02 = zza();
        int r12 = zzc.zza;
        r02.writeStrongBinder(r32);
        zzc.zzd(r02, r42);
        zzb(2, r02);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zze(zze r32) {
        Parcel r02 = zza();
        int r12 = zzc.zza;
        r02.writeStrongBinder(r32);
        zzb(3, r02);
    }
}
