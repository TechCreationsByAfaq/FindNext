package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzwx;
import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
public final class zzqb implements zzqf {
    private final String zza;
    private final zzaaj zzb;
    private final zzajv zzc;
    private final zzwx.zzb zzd;
    private final zzxz zze;
    private final Integer zzf;

    private zzqb(String r12, zzaaj r22, zzajv r32, zzwx.zzb r42, zzxz r52, Integer r6) {
        this.zza = r12;
        this.zzb = r22;
        this.zzc = r32;
        this.zzd = r42;
        this.zze = r52;
        this.zzf = r6;
    }

    public static zzqb zza(String r8, zzajv r9, zzwx.zzb r10, zzxz r11, Integer r12) {
        if (r11 != zzxz.zzd) goto L8;
        if (r12 == null) goto L10;
        throw new GeneralSecurityException("Keys with output prefix type raw should not have an id requirement.");
    L10:
        return new zzqb(r8, zzqn.zza(r8), r9, r10, r11, r12);
    L8:
        if (r12 != null) goto L10;
        throw new GeneralSecurityException("Keys with output prefix type different from raw should have an id requirement.");
    }

    public final zzxz zzb() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzqf
    public final zzaaj zzc() {
        return this.zzb;
    }

    public final zzajv zzd() {
        return this.zzc;
    }

    public final Integer zze() {
        return this.zzf;
    }

    public final String zzf() {
        return this.zza;
    }

    public final zzwx.zzb zza() {
        return this.zzd;
    }
}
