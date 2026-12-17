package com.google.android.gms.internal.location;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* loaded from: classes.dex */
public abstract class zzn extends zzb implements zzo {
    public zzn() {
        super("com.google.android.gms.location.internal.IBooleanStatusCallback");
    }

    @Override // com.google.android.gms.internal.location.zzb
    public final boolean zza(int r22, Parcel r32, Parcel r42, int r52) {
        boolean r43 = false;
        if (r22 != 1) goto L9;
        Status r23 = (Status) zzc.zza(r32, Status.CREATOR);
        if (r32.readInt() == 0) goto L7;
        r43 = true;
    L7:
        zzc.zzd(r32);
        zzb(r23, r43);
        return true;
    L9:
        return false;
    }
}
