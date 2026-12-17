package com.google.android.recaptcha.internal;

import java.util.HashMap;

/* loaded from: classes.dex */
public final class zzgf {
    private final zzge zza;
    private final HashMap zzb;
    private final zzfw zzc;
    private final zzcg zzd;

    public zzgf(zzfw r12, zzcg r22, zzbo r32) {
        this.zzc = r12;
        this.zzd = r22;
        zzge r13 = new zzge();
        this.zza = r13;
        HashMap r23 = new HashMap();
        this.zzb = r23;
        r13.zzd(173, r23);
    }

    public final zzge zza() {
        return this.zza;
    }

    public final void zzb() {
        this.zza.zzc();
        HashMap r02 = this.zzb;
        this.zza.zzd(173, r02);
    }

    public final zzcg zzc() {
        return this.zzd;
    }

    public final zzfw zzd() {
        return this.zzc;
    }

    public final void zze(int r22, Object r32) {
        this.zzb.put(Integer.valueOf(r22 - 2), r32);
    }
}
