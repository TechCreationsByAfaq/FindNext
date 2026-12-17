package com.google.android.gms.internal.location;

import Q2.t;
import android.os.Parcel;

/* loaded from: classes.dex */
public abstract class zzaa extends zzb implements zzab {
    public zzaa() {
        super("com.google.android.gms.location.internal.ISettingsCallbacks");
    }

    @Override // com.google.android.gms.internal.location.zzb
    public final boolean zza(int r12, Parcel r22, Parcel r32, int r42) {
        if (r12 != 1) goto L6;
        t r13 = (t) zzc.zza(r22, t.CREATOR);
        zzc.zzd(r22);
        zzb(r13);
        return true;
    L6:
        return false;
    }
}
