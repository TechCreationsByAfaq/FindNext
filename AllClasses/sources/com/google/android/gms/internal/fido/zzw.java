package com.google.android.gms.internal.fido;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.fido.u2f.api.common.RegisterRequestParams;
import com.google.android.gms.fido.u2f.api.common.SignRequestParams;

/* loaded from: classes.dex */
public final class zzw extends zza implements IInterface {
    public zzw(IBinder r22) {
        super(r22, "com.google.android.gms.fido.u2f.internal.regular.IU2fAppService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zzc(zzv r32, RegisterRequestParams r42) {
        Parcel r02 = zza();
        int r12 = zzc.zza;
        r02.writeStrongBinder(r32);
        zzc.zzd(r02, r42);
        zzb(1, r02);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zzd(zzv r32, SignRequestParams r42) {
        Parcel r02 = zza();
        int r12 = zzc.zza;
        r02.writeStrongBinder(r32);
        zzc.zzd(r02, r42);
        zzb(2, r02);
    }
}
