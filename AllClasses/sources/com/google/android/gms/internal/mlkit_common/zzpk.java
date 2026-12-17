package com.google.android.gms.internal.mlkit_common;

/* loaded from: classes.dex */
final class zzpk extends zzps {
    private String zza;
    private boolean zzb;
    private int zzc;
    private byte zzd;

    public zzpk() {
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzps
    public final zzps zza(boolean r22) {
        this.zzb = true;
        this.zzd = (byte) (1 | this.zzd);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzps
    public final zzps zzb(int r12) {
        this.zzc = 1;
        this.zzd = (byte) (this.zzd | 2);
        return this;
    }

    public final zzps zzc(String r12) {
        this.zza = "common";
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzps
    public final zzpt zzd() {
        if (this.zzd != 3) goto L9;
        String r02 = this.zza;
        if (r02 == null) goto L9;
        return new zzpm(r02, this.zzb, this.zzc, null);
    L9:
        StringBuilder r03 = new StringBuilder();
        if (this.zza != null) goto L13;
        r03.append(" libraryName");
    L13:
        if ((this.zzd & 1) != 0) goto L16;
        r03.append(" enableFirelog");
    L16:
        if ((this.zzd & 2) != 0) goto L19;
        r03.append(" firelogEventType");
    L19:
        throw new IllegalStateException("Missing required properties:".concat(r03.toString()));
    }
}
