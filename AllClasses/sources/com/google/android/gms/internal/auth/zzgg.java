package com.google.android.gms.internal.auth;

/* loaded from: classes.dex */
final class zzgg implements zzft {
    private final zzfw zza;
    private final String zzb;
    private final Object[] zzc;
    private final int zzd;

    public zzgg(zzfw r42, String r52, Object[] r6) {
        this.zza = r42;
        this.zzb = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a";
        this.zzc = r6;
        char r53 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(0);
        if (r53 >= 55296) goto L6;
        this.zzd = r53;
        return;
    L6:
        int r54 = r53 & 8191;
        int r02 = 13;
        int r12 = 1;
    L7:
        int r22 = r12 + 1;
        char r13 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(r12);
        if (r13 < 55296) goto L10;
        r54 = r54 | ((r13 & 8191) << r02);
        r02 = r02 + 13;
        r12 = r22;
        goto L7
    L10:
        this.zzd = (r13 << r02) | r54;
    }

    @Override // com.google.android.gms.internal.auth.zzft
    public final zzfw zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.auth.zzft
    public final boolean zzb() {
        if ((this.zzd & 2) != 2) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.google.android.gms.internal.auth.zzft
    public final int zzc() {
        if ((this.zzd & 1) != 1) goto L5;
        return 1;
    L5:
        return 2;
    }

    public final String zzd() {
        return this.zzb;
    }

    public final Object[] zze() {
        return this.zzc;
    }
}
