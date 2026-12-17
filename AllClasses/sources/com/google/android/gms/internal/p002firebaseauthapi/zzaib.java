package com.google.android.gms.internal.p002firebaseauthapi;

import android.net.Uri;
import android.text.TextUtils;

/* loaded from: classes.dex */
public final class zzaib {
    private String zza;
    private String zzb;
    private String zzc;
    private String zzd;
    private String zze;
    private String zzf;
    private String zzg;

    public zzaib() {
    }

    public final Uri zza() {
        if (TextUtils.isEmpty(this.zzc) == false) goto L5;
        return null;
    L5:
        return Uri.parse(this.zzc);
    }

    public final String zzb() {
        return this.zzb;
    }

    public final String zzc() {
        return this.zzg;
    }

    public final String zzd() {
        return this.zza;
    }

    public final String zze() {
        return this.zzf;
    }

    public final String zzf() {
        return this.zzd;
    }

    public final String zzg() {
        return this.zze;
    }

    public zzaib(String r12, String r22, String r32, String r42, String r52, String r6, String r7) {
        this.zza = r12;
        this.zzb = r22;
        this.zzc = r32;
        this.zzd = r42;
        this.zze = null;
        this.zzf = r6;
        this.zzg = r7;
    }

    public final void zza(String r12) {
        this.zze = r12;
    }
}
