package com.google.android.gms.internal.location;

import android.os.Parcel;

/* loaded from: classes.dex */
public abstract class zzq extends zzb implements zzr {
    public zzq() {
        super("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
    }

    @Override // com.google.android.gms.internal.location.zzb
    public final boolean zza(int r12, Parcel r22, Parcel r32, int r42) {
        if (r12 != 1) goto L5;
        zzl r13 = (zzl) zzc.zza(r22, zzl.CREATOR);
        zzc.zzd(r22);
        zzd(r13);
    L10:
        return true;
    L5:
        if (r12 == 2) goto L8;
        return false;
    L8:
        zze();
        goto L10
    }
}
