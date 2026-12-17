package com.google.android.recaptcha.internal;

import android.content.Context;
import kotlin.jvm.internal.f;

/* loaded from: classes.dex */
public final class zzek {
    private final String zza;
    private String zzb;
    private String zzc;
    private final Context zzd;
    private final zzeo zze;
    private String zzf;
    private Integer zzg;
    private final int zzh;

    private zzek(String r12, String r22, String r32, int r42, Context r52, zzeo r6) {
        this.zza = r12;
        this.zzb = r22;
        this.zzc = r32;
        this.zzh = r42;
        this.zzd = r52;
        this.zze = r6;
    }

    public final zzek zza() {
        return new zzek(this);
    }

    public final zzek zzb(int r12) {
        this.zzg = Integer.valueOf(r12);
        return this;
    }

    public final zzek zzc(String r12) {
        this.zzf = r12;
        return this;
    }

    public final String zzd() {
        return this.zzc;
    }

    public final void zze(zztx r22) {
        this.zze.zza(r22);
    }

    public final zzen zzf(int r14) {
        String r42 = this.zzb;
        String r52 = this.zzc;
        String r6 = this.zzf;
        zzcc r9 = new zzcc();
        Context r10 = this.zzd;
        Integer r11 = this.zzg;
        zzeo r8 = this.zze;
        return new zzen(r14, this.zza, this.zzh, r42, r52, r6, null, r8, r9, r10, r11);
    }

    public /* synthetic */ zzek(String r12, String r22, String r32, int r42, Context r52, zzeo r6, f r7) {
        this(r12, r22, r32, r42, r52, r6);
    }

    private zzek(zzek r8) {
        this(r8.zza, r8.zzb, r8.zzc, r8.zzh, r8.zzd, r8.zze);
        this.zzf = r8.zzf;
        this.zzg = r8.zzg;
    }
}
