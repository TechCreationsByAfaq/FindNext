package com.google.android.gms.internal.fido;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* loaded from: classes.dex */
public abstract class zzd extends zzb implements zze {
    public zzd() {
        super("com.google.android.gms.fido.fido2.api.IBooleanCallback");
    }

    @Override // com.google.android.gms.internal.fido.zzb
    public final boolean zza(int r32, Parcel r42, Parcel r52, int r6) {
        boolean r62 = false;
        if (r32 != 1) goto L5;
        int r33 = zzc.zza;
        int r34 = r42.readInt();
        zzc.zzc(r42);
        if (r34 == 0) goto L11;
        r62 = true;
    L11:
        zzb(r62);
    L12:
        r52.writeNoException();
        return true;
    L5:
        if (r32 == 2) goto L7;
        return false;
    L7:
        Status r35 = (Status) zzc.zza(r42, Status.CREATOR);
        zzc.zzc(r42);
        zzc(r35);
        goto L12
    }
}
