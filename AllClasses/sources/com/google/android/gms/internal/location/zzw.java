package com.google.android.gms.internal.location;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.location.LocationAvailability;

/* loaded from: classes.dex */
public abstract class zzw extends zzb implements zzx {
    public zzw() {
        super("com.google.android.gms.location.internal.ILocationAvailabilityStatusCallback");
    }

    @Override // com.google.android.gms.internal.location.zzb
    public final boolean zza(int r12, Parcel r22, Parcel r32, int r42) {
        if (r12 != 1) goto L6;
        Status r13 = (Status) zzc.zza(r22, Status.CREATOR);
        LocationAvailability r43 = (LocationAvailability) zzc.zza(r22, LocationAvailability.CREATOR);
        zzc.zzd(r22);
        zzb(r13, r43);
        return true;
    L6:
        return false;
    }
}
