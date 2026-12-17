package com.google.android.gms.internal.auth;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import r2.a;
import r2.b;
import r2.f;

/* loaded from: classes.dex */
public abstract class zzas extends zzb implements zzat {
    public zzas() {
        super("com.google.android.gms.auth.api.accounttransfer.internal.IAccountTransferCallbacks");
    }

    @Override // com.google.android.gms.internal.auth.zzb
    public final boolean zza(int r12, Parcel r22, Parcel r32, int r42) {
        switch(r12) {
            case 1: goto L11;
            case 2: goto L10;
            case 3: goto L9;
            case 4: goto L8;
            case 5: goto L7;
            case 6: goto L6;
            case 7: goto L5;
            default: goto L3;
        };
    L3:
        return false;
    L5:
        a r13 = (a) zzc.zza(r22, a.CREATOR);
        zzc.zzb(r22);
        zzc(r13);
        return true;
    L6:
        byte[] r14 = r22.createByteArray();
        zzc.zzb(r22);
        zzb(r14);
        return true;
    L7:
        Status r15 = (Status) zzc.zza(r22, Status.CREATOR);
        zzc.zzb(r22);
        zzd(r15);
        return true;
    L8:
        zze();
        return true;
    L9:
        Status r16 = (Status) zzc.zza(r22, Status.CREATOR);
        b r33 = (b) zzc.zza(r22, b.CREATOR);
        zzc.zzb(r22);
        zzg(r16, r33);
        return true;
    L10:
        Status r17 = (Status) zzc.zza(r22, Status.CREATOR);
        f r34 = (f) zzc.zza(r22, f.CREATOR);
        zzc.zzb(r22);
        zzf(r17, r34);
        return true;
    L11:
        Status r18 = (Status) zzc.zza(r22, Status.CREATOR);
        zzc.zzb(r22);
        zzh(r18);
        return true;
    }
}
