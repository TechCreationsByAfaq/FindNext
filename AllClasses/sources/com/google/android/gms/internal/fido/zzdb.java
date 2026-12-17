package com.google.android.gms.internal.fido;

import com.google.android.gms.common.api.f;

/* loaded from: classes.dex */
final class zzdb extends zzdd {
    private final byte[] zzb;
    private int zzc;
    private int zzd;
    private int zze;

    public /* synthetic */ zzdb(byte[] r12, int r22, int r32, boolean r42, zzda r52) {
        super(null);
        this.zze = f.API_PRIORITY_OTHER;
        this.zzb = r12;
        this.zzc = 0;
    }

    public final int zza(int r42) {
        int r43 = this.zze;
        this.zze = 0;
        int r12 = this.zzc + this.zzd;
        this.zzc = r12;
        if (r12 <= 0) goto L5;
        this.zzd = r12;
        this.zzc = 0;
    L6:
        return r43;
    L5:
        this.zzd = 0;
        goto L6
    }
}
