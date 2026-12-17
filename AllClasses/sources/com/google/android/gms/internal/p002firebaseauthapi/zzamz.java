package com.google.android.gms.internal.p002firebaseauthapi;

/* loaded from: classes.dex */
final class zzamz implements zzamk {
    private final zzamm zza;
    private final String zzb;
    private final Object[] zzc;
    private final int zzd;

    public zzamz(zzamm r42, String r52, Object[] r6) {
        this.zza = r42;
        this.zzb = r52;
        this.zzc = r6;
        char r43 = r52.charAt(0);
        if (r43 >= 55296) goto L6;
        this.zzd = r43;
        return;
    L6:
        int r44 = r43 & 8191;
        int r02 = 13;
        int r12 = 1;
    L7:
        int r22 = r12 + 1;
        char r13 = r52.charAt(r12);
        if (r13 < 55296) goto L10;
        r44 = r44 | ((r13 & 8191) << r02);
        r02 = r02 + 13;
        r12 = r22;
        goto L7
    L10:
        this.zzd = r44 | (r13 << r02);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzamk
    public final zzamm zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzamk
    public final zzamy zzb() {
        int r02 = this.zzd;
        if ((r02 & 1) == 0) goto L7;
        return zzamy.zza;
    L7:
        if ((r02 & 4) != 4) goto L11;
        return zzamy.zzc;
    L11:
        return zzamy.zzb;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzamk
    public final boolean zzc() {
        if ((this.zzd & 2) != 2) goto L6;
        return true;
    L6:
        return false;
    }

    public final String zzd() {
        return this.zzb;
    }

    public final Object[] zze() {
        return this.zzc;
    }
}
