package com.google.android.gms.internal.auth;

import android.os.Parcel;
import v2.C1823b;

/* loaded from: classes.dex */
public abstract class zzbf extends zzb implements zzbg {
    public zzbf() {
        super("com.google.android.gms.auth.api.internal.IAuthCallbacks");
    }

    @Override // com.google.android.gms.internal.auth.zzb
    public final boolean zza(int r22, Parcel r32, Parcel r42, int r52) {
        if (r22 != 1) goto L5;
        C1823b r23 = (C1823b) zzc.zza(r32, C1823b.CREATOR);
        zzc.zzb(r32);
        zzb(r23);
    L10:
        r42.writeNoException();
        return true;
    L5:
        if (r22 == 2) goto L8;
        return false;
    L8:
        String r24 = r32.readString();
        zzc.zzb(r32);
        zzc(r24);
        goto L10
    }
}
