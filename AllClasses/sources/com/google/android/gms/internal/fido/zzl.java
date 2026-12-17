package com.google.android.gms.internal.fido;

import android.app.PendingIntent;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* loaded from: classes.dex */
public abstract class zzl extends zzb implements zzm {
    public zzl() {
        super("com.google.android.gms.fido.fido2.internal.privileged.IFido2PrivilegedCallbacks");
    }

    @Override // com.google.android.gms.internal.fido.zzb
    public final boolean zza(int r12, Parcel r22, Parcel r32, int r42) {
        if (r12 != 1) goto L6;
        Status r13 = (Status) zzc.zza(r22, Status.CREATOR);
        PendingIntent r43 = (PendingIntent) zzc.zza(r22, PendingIntent.CREATOR);
        zzc.zzc(r22);
        zzb(r13, r43);
        return true;
    L6:
        return false;
    }
}
