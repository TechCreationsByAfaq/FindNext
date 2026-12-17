package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
final class zzou implements zzof {
    private final zzoi zza;
    private final String zzb;
    private final Object[] zzc;
    private final int zzd;

    public zzou(zzoi r42, String r52, Object[] r6) {
        this.zza = r42;
        this.zzb = r52;
        this.zzc = r6;
        char r43 = r52.charAt(0);
        if (r43 >= 55296) goto L6;
        this.zzd = r43;
        return;
    L6:
        int r44 = r43 & 8191;
        int r02 = 1;
        int r12 = 13;
    L7:
        int r22 = r02 + 1;
        char r03 = r52.charAt(r02);
        if (r03 < 55296) goto L10;
        r44 = r44 | ((r03 & 8191) << r12);
        r12 = r12 + 13;
        r02 = r22;
        goto L7
    L10:
        this.zzd = r44 | (r03 << r12);
    }

    @Override // com.google.android.recaptcha.internal.zzof
    public final zzoi zza() {
        return this.zza;
    }

    @Override // com.google.android.recaptcha.internal.zzof
    public final boolean zzb() {
        if ((this.zzd & 2) != 2) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.google.android.recaptcha.internal.zzof
    public final int zzc() {
        int r02 = this.zzd;
        if ((r02 & 1) == 0) goto L7;
        return 1;
    L7:
        if ((r02 & 4) != 4) goto L10;
        return 3;
    L10:
        return 2;
    }

    public final String zzd() {
        return this.zzb;
    }

    public final Object[] zze() {
        return this.zzc;
    }
}
