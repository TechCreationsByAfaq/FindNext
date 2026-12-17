package com.google.android.gms.internal.p002firebaseauthapi;

import S0.r;

/* loaded from: classes.dex */
final class zzago extends zzaie {
    private final String zza;
    private final String zzb;
    private final String zzc;
    private final zzahg zzd;
    private final String zze;

    public /* synthetic */ zzago(String r12, String r22, String r32, zzahg r42, String r52, zzagq r6) {
        this(r12, r22, r32, r42, r52);
    }

    public final boolean equals(Object r52) {
        if (r52 != this) goto L6;
        return true;
    L6:
        if ((r52 instanceof zzaie) == false) goto L23;
        zzaie r53 = (zzaie) r52;
        if (this.zza.equals(r53.zzd()) == false) goto L23;
        String r12 = this.zzb;
        if (r12 != null) goto L15;
        if (r53.zze() != null) goto L23;
    L17:
        if (this.zzc.equals(r53.zzf()) == false) goto L23;
        if (this.zzd.equals(r53.zzb()) == false) goto L23;
        if (this.zze.equals(r53.zzc()) == false) goto L23;
        return true;
    L15:
        if (r12.equals(r53.zze()) == true) goto L17;
    L23:
        return false;
    }

    public final int hashCode() {
        int r02 = (this.zza.hashCode() ^ 1000003) * 1000003;
        String r22 = this.zzb;
        if (r22 != null) goto L5;
        int r23 = 0;
    L7:
        return ((((((r02 ^ r23) * 1000003) ^ this.zzc.hashCode()) * 1000003) ^ this.zzd.hashCode()) * 1000003) ^ this.zze.hashCode();
    L5:
        r23 = r22.hashCode();
        goto L7
    }

    public final String toString() {
        String r02 = this.zza;
        String r12 = this.zzb;
        String r22 = this.zzc;
        String r32 = String.valueOf(this.zzd);
        String r42 = this.zze;
        StringBuilder r52 = new StringBuilder("RevokeTokenRequest{providerId=");
        r52.append(r02);
        r52.append(", tenantId=");
        r52.append(r12);
        r52.append(", token=");
        r52.append(r22);
        r52.append(", tokenType=");
        r52.append(r32);
        r52.append(", idToken=");
        return r.u(r52, r42, "}");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaie
    public final zzahg zzb() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaie
    public final String zzc() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaie
    public final String zzd() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaie
    public final String zze() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaie
    public final String zzf() {
        return this.zzc;
    }

    private zzago(String r12, String r22, String r32, zzahg r42, String r52) {
        this.zza = r12;
        this.zzb = r22;
        this.zzc = r32;
        this.zzd = r42;
        this.zze = r52;
    }
}
