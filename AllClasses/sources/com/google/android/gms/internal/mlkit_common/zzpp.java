package com.google.android.gms.internal.mlkit_common;

import A.AbstractC0028w;
import Y3.i;

/* loaded from: classes.dex */
final class zzpp extends zzqb {
    private final zzlm zza;
    private final String zzb;
    private final boolean zzc;
    private final boolean zzd;
    private final i zze;
    private final zzls zzf;
    private final int zzg;

    public /* synthetic */ zzpp(zzlm r12, String r22, boolean r32, boolean r42, i r52, zzls r6, int r7, zzpo r8) {
        this.zza = r12;
        this.zzb = r22;
        this.zzc = r32;
        this.zzd = r42;
        this.zze = r52;
        this.zzf = r6;
        this.zzg = r7;
    }

    public final boolean equals(Object r52) {
        if (r52 != this) goto L6;
        return true;
    L6:
        if ((r52 instanceof zzqb) == false) goto L22;
        zzqb r53 = (zzqb) r52;
        if (this.zza.equals(r53.zzc()) == false) goto L22;
        if (this.zzb.equals(r53.zze()) == false) goto L22;
        if (this.zzc != r53.zzg()) goto L22;
        if (this.zzd != r53.zzf()) goto L22;
        if (this.zze.equals(r53.zzb()) == false) goto L22;
        if (this.zzf.equals(r53.zzd()) == false) goto L22;
        if (this.zzg != r53.zza()) goto L22;
        return true;
    L22:
        return false;
    }

    public final int hashCode() {
        int r02 = ((this.zza.hashCode() ^ 1000003) * 1000003) ^ this.zzb.hashCode();
        int r32 = 1231;
        if (true == this.zzc) goto L5;
        int r22 = 1237;
    L7:
        if (true == this.zzd) goto L10;
        r32 = 1237;
    L10:
        return (((((((((r02 * 1000003) ^ r22) * 1000003) ^ r32) * 1000003) ^ this.zze.hashCode()) * 1000003) ^ this.zzf.hashCode()) * 1000003) ^ this.zzg;
    L5:
        r22 = 1231;
        goto L7
    }

    public final String toString() {
        String r02 = this.zza.toString();
        String r12 = this.zzb;
        boolean r22 = this.zzc;
        boolean r32 = this.zzd;
        String r42 = this.zze.toString();
        String r52 = this.zzf.toString();
        int r6 = this.zzg;
        StringBuilder r7 = new StringBuilder("RemoteModelLoggingOptions{errorCode=");
        r7.append(r02);
        r7.append(", tfliteSchemaVersion=");
        r7.append(r12);
        r7.append(", shouldLogRoughDownloadTime=");
        r7.append(r22);
        r7.append(", shouldLogExactDownloadTime=");
        r7.append(r32);
        r7.append(", modelType=");
        r7.append(r42);
        r7.append(", downloadStatus=");
        r7.append(r52);
        r7.append(", failureStatusCode=");
        return AbstractC0028w.p(r7, r6, "}");
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzqb
    public final int zza() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzqb
    public final i zzb() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzqb
    public final zzlm zzc() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzqb
    public final zzls zzd() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzqb
    public final String zze() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzqb
    public final boolean zzf() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzqb
    public final boolean zzg() {
        return this.zzc;
    }
}
