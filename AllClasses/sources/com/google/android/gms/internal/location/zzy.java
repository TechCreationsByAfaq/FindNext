package com.google.android.gms.internal.location;

import android.location.Location;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* loaded from: classes.dex */
public abstract class zzy extends zzb implements zzz {
    public zzy() {
        super("com.google.android.gms.location.internal.ILocationStatusCallback");
    }

    @Override // com.google.android.gms.internal.location.zzb
    public final boolean zza(int r12, Parcel r22, Parcel r32, int r42) {
        if (r12 != 1) goto L6;
        Status r13 = (Status) zzc.zza(r22, Status.CREATOR);
        Location r43 = (Location) zzc.zza(r22, Location.CREATOR);
        zzc.zzd(r22);
        zzb(r13, r43);
        return true;
    L6:
        return false;
    }
}
