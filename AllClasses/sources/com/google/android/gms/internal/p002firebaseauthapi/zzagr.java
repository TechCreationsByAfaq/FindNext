package com.google.android.gms.internal.p002firebaseauthapi;

/* loaded from: classes.dex */
final class zzagr extends zzaih {
    private String zza;
    private String zzb;
    private String zzc;
    private zzahg zzd;
    private String zze;

    public zzagr() {
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaih
    public final zzaih zza(String r22) {
        if (r22 == null) goto L6;
        this.zze = r22;
        return this;
    L6:
        throw new NullPointerException("Null idToken");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaih
    public final zzaih zzb(String r22) {
        if (r22 == null) goto L6;
        this.zza = r22;
        return this;
    L6:
        throw new NullPointerException("Null providerId");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaih
    public final zzaih zzc(String r12) {
        this.zzb = r12;
        return this;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaih
    public final zzaih zzd(String r22) {
        if (r22 == null) goto L6;
        this.zzc = r22;
        return this;
    L6:
        throw new NullPointerException("Null token");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaih
    public final zzaih zza(zzahg r22) {
        if (r22 == null) goto L6;
        this.zzd = r22;
        return this;
    L6:
        throw new NullPointerException("Null tokenType");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaih
    public final zzaie zza() {
        String r12 = this.zza;
        if (r12 == null) goto L13;
        String r32 = this.zzc;
        if (r32 == null) goto L13;
        zzahg r42 = this.zzd;
        if (r42 == null) goto L13;
        String r52 = this.zze;
        if (r52 == null) goto L13;
        return new zzago(r12, this.zzb, r32, r42, r52, null);
    L13:
        StringBuilder r02 = new StringBuilder();
        if (this.zza != null) goto L17;
        r02.append(" providerId");
    L17:
        if (this.zzc != null) goto L20;
        r02.append(" token");
    L20:
        if (this.zzd != null) goto L23;
        r02.append(" tokenType");
    L23:
        if (this.zze != null) goto L26;
        r02.append(" idToken");
    L26:
        throw new IllegalStateException("Missing required properties:".concat(String.valueOf(r02)));
    }
}
