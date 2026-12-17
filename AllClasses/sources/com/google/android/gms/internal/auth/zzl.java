package com.google.android.gms.internal.auth;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import o2.C1497c;

/* loaded from: classes.dex */
public abstract class zzl extends zzb implements zzm {
    public zzl() {
        super("com.google.android.gms.auth.account.data.IGetAccountChangeEventsCallback");
    }

    @Override // com.google.android.gms.internal.auth.zzb
    public final boolean zza(int r12, Parcel r22, Parcel r32, int r42) {
        if (r12 != 2) goto L6;
        Status r13 = (Status) zzc.zza(r22, Status.CREATOR);
        C1497c r33 = (C1497c) zzc.zza(r22, C1497c.CREATOR);
        zzc.zzb(r22);
        zzb(r13, r33);
        return true;
    L6:
        return false;
    }
}
