package com.google.android.gms.internal.p001authapiphone;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* loaded from: classes.dex */
public abstract class zzf extends zzb implements zzg {
    public zzf() {
        super("com.google.android.gms.auth.api.phone.internal.IOngoingSmsRequestCallback");
    }

    @Override // com.google.android.gms.internal.p001authapiphone.zzb
    public final boolean zza(int r22, Parcel r32, Parcel r42, int r52) {
        boolean r43 = false;
        if (r22 != 1) goto L9;
        Status r23 = (Status) zzc.zza(r32, Status.CREATOR);
        if (r32.readInt() == 0) goto L7;
        r43 = true;
    L7:
        zzc.zzb(r32);
        zzb(r23, r43);
        return true;
    L9:
        return false;
    }
}
