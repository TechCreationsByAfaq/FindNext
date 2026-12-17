package com.google.android.gms.internal.auth;

import android.os.Bundle;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* loaded from: classes.dex */
public abstract class zzn extends zzb implements zzo {
    public zzn() {
        super("com.google.android.gms.auth.account.data.IGetTokenWithDetailsCallback");
    }

    @Override // com.google.android.gms.internal.auth.zzb
    public final boolean zza(int r12, Parcel r22, Parcel r32, int r42) {
        if (r12 != 2) goto L6;
        Status r13 = (Status) zzc.zza(r22, Status.CREATOR);
        Bundle r33 = (Bundle) zzc.zza(r22, Bundle.CREATOR);
        zzc.zzb(r22);
        zzb(r13, r33);
        return true;
    L6:
        return false;
    }
}
