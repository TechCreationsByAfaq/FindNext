package com.google.android.gms.internal.mlkit_common;

import Y3.i;

/* loaded from: classes.dex */
final class zzpn extends zzqa {
    private zzlm zza;
    private String zzb;
    private boolean zzc;
    private boolean zzd;
    private i zze;
    private zzls zzf;
    private int zzg;
    private byte zzh;

    public zzpn() {
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzqa
    public final zzqa zza(zzls r22) {
        if (r22 == null) goto L6;
        this.zzf = r22;
        return this;
    L6:
        throw new NullPointerException("Null downloadStatus");
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzqa
    public final zzqa zzb(zzlm r22) {
        if (r22 == null) goto L6;
        this.zza = r22;
        return this;
    L6:
        throw new NullPointerException("Null errorCode");
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzqa
    public final zzqa zzc(int r12) {
        this.zzg = r12;
        this.zzh = (byte) (this.zzh | 4);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzqa
    public final zzqa zzd(i r22) {
        if (r22 == null) goto L6;
        this.zze = r22;
        return this;
    L6:
        throw new NullPointerException("Null modelType");
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzqa
    public final zzqa zze(boolean r12) {
        this.zzd = r12;
        this.zzh = (byte) (this.zzh | 2);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzqa
    public final zzqa zzf(boolean r12) {
        this.zzc = r12;
        this.zzh = (byte) (this.zzh | 1);
        return this;
    }

    public final zzqa zzg(String r12) {
        this.zzb = "NA";
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzqa
    public final zzqb zzh() {
        if (this.zzh != 7) goto L15;
        zzlm r32 = this.zza;
        if (r32 == null) goto L15;
        String r42 = this.zzb;
        if (r42 == null) goto L15;
        i r7 = this.zze;
        if (r7 == null) goto L15;
        zzls r8 = this.zzf;
        if (r8 == null) goto L15;
        return new zzpp(r32, r42, this.zzc, this.zzd, r7, r8, this.zzg, null);
    L15:
        StringBuilder r02 = new StringBuilder();
        if (this.zza != null) goto L19;
        r02.append(" errorCode");
    L19:
        if (this.zzb != null) goto L22;
        r02.append(" tfliteSchemaVersion");
    L22:
        if ((this.zzh & 1) != 0) goto L25;
        r02.append(" shouldLogRoughDownloadTime");
    L25:
        if ((this.zzh & 2) != 0) goto L28;
        r02.append(" shouldLogExactDownloadTime");
    L28:
        if (this.zze != null) goto L31;
        r02.append(" modelType");
    L31:
        if (this.zzf != null) goto L34;
        r02.append(" downloadStatus");
    L34:
        if ((this.zzh & 4) != 0) goto L37;
        r02.append(" failureStatusCode");
    L37:
        throw new IllegalStateException("Missing required properties:".concat(r02.toString()));
    }
}
