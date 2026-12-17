package com.google.android.gms.internal.mlkit_common;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class zzz {
    private final String zza;
    private final zzx zzb;
    private zzx zzc;

    public /* synthetic */ zzz(String r22, zzy r32) {
        zzx r33 = new zzx(null);
        this.zzb = r33;
        this.zzc = r33;
        r22.getClass();
        this.zza = r22;
    }

    public final String toString() {
        StringBuilder r12 = new StringBuilder(32);
        r12.append(this.zza);
        r12.append('{');
        zzx r22 = this.zzb.zzc;
        String r32 = "";
    L3:
        if (r22 == null) goto L13;
        Object r42 = r22.zzb;
        r12.append(r32);
        String r33 = r22.zza;
        if (r33 == null) goto L7;
        r12.append(r33);
        r12.append('=');
    L7:
        if (r42 != null) goto L9;
    L11:
        r12.append(r42);
    L12:
        r22 = r22.zzc;
        r32 = ", ";
        goto L3
    L9:
        if (r42.getClass().isArray() == false) goto L11;
        r12.append(Arrays.deepToString(new Object[]{r42}), 1, r3.length() - 1);
        goto L12
    L13:
        r12.append('}');
        return r12.toString();
    }

    public final zzz zza(String r32, Object r42) {
        zzx r02 = new zzx(null);
        this.zzc.zzc = r02;
        this.zzc = r02;
        r02.zzb = r42;
        r02.zza = r32;
        return this;
    }

    public final zzz zzb(String r22, boolean r32) {
        String r23 = String.valueOf(r32);
        zzv r33 = new zzv(null);
        this.zzc.zzc = r33;
        this.zzc = r33;
        r33.zzb = r23;
        r33.zza = "isManifestFile";
        return this;
    }
}
