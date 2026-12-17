package com.google.android.gms.internal.fido;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class zzf extends zzb implements zzg {
    public zzf() {
        super("com.google.android.gms.fido.fido2.api.ICredentialListCallback");
    }

    @Override // com.google.android.gms.internal.fido.zzb
    public final boolean zza(int r22, Parcel r32, Parcel r42, int r52) {
        if (r22 != 1) goto L5;
        ArrayList r23 = zzc.zzb(r32);
        zzc.zzc(r32);
        zzb(r23);
    L10:
        r42.writeNoException();
        return true;
    L5:
        if (r22 == 2) goto L8;
        return false;
    L8:
        Status r24 = (Status) zzc.zza(r32, Status.CREATOR);
        zzc.zzc(r32);
        zzc(r24);
        goto L10
    }
}
