package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.os.Parcel;

/* loaded from: classes.dex */
public abstract class zzs extends zzb implements zzt {
    public zzs() {
        super("com.google.android.gms.location.internal.IGeofencerCallbacks");
    }

    @Override // com.google.android.gms.internal.location.zzb
    public final boolean zza(int r12, Parcel r22, Parcel r32, int r42) {
        if (r12 != 1) goto L5;
        int r13 = r22.readInt();
        String[] r43 = r22.createStringArray();
        zzc.zzd(r22);
        zzb(r13, r43);
    L13:
        return true;
    L5:
        if (r12 != 2) goto L7;
        int r14 = r22.readInt();
        String[] r44 = r22.createStringArray();
        zzc.zzd(r22);
        zzc(r14, r44);
        goto L13
    L7:
        if (r12 == 3) goto L10;
        return false;
    L10:
        int r15 = r22.readInt();
        PendingIntent r45 = (PendingIntent) zzc.zza(r22, PendingIntent.CREATOR);
        zzc.zzd(r22);
        zzd(r15, r45);
        goto L13
    }
}
