package com.google.android.gms.internal.auth;

import android.net.Uri;

/* loaded from: classes.dex */
public final class zzcz {
    final String zza;
    final Uri zzb;
    final String zzc;
    final String zzd;
    final boolean zze;
    final boolean zzf;
    final boolean zzg;
    final boolean zzh;
    final zzdg zzi;

    private zzcz(String r12, Uri r22, String r32, String r42, boolean r52, boolean r6, boolean r7, boolean r8, zzdg r9) {
        this.zza = null;
        this.zzb = r22;
        this.zzc = "";
        this.zzd = "";
        this.zze = r52;
        this.zzf = false;
        this.zzg = r7;
        this.zzh = false;
        this.zzi = null;
    }

    public final zzcz zza() {
        return new zzcz(null, this.zzb, this.zzc, this.zzd, this.zze, false, true, false, null);
    }

    public final zzcz zzb() {
        if (this.zzc.isEmpty() == false) goto L7;
        return new zzcz(null, this.zzb, this.zzc, this.zzd, true, false, this.zzg, false, null);
    L7:
        throw new IllegalStateException("Cannot set GServices prefix and skip GServices");
    }

    public final zzdc zzc(String r22, double r32) {
        return new zzcx(this, r22, Double.valueOf(0.0d), true);
    }

    public final zzdc zzd(String r22, long r32) {
        return new zzcv(this, r22, Long.valueOf(r32), true);
    }

    public final zzdc zze(String r32, boolean r42) {
        return new zzcw(this, r32, Boolean.valueOf(r42), true);
    }

    public final zzdc zzf(String r8, Object r9, zzhu r10) {
        return new zzcy(this, "getTokenRefactor__blocked_packages", r9, true, r10, null);
    }

    public zzcz(Uri r11) {
        this(null, r11, "", "", false, false, false, false, null);
    }
}
