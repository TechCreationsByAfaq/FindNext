package com.google.android.gms.internal.mlkit_vision_common;

/* loaded from: classes.dex */
final class zzjj extends zzjm {
    private String zza;
    private boolean zzb;
    private int zzc;
    private byte zzd;

    public zzjj() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzjm
    public final zzjm zza(boolean r22) {
        this.zzb = true;
        this.zzd = (byte) (1 | this.zzd);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzjm
    public final zzjm zzb(int r12) {
        this.zzc = 1;
        this.zzd = (byte) (this.zzd | 2);
        return this;
    }

    public final zzjm zzc(String r12) {
        this.zza = "vision-common";
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzjm
    public final zzjn zzd() {
        if (this.zzd != 3) goto L9;
        String r02 = this.zza;
        if (r02 == null) goto L9;
        return new zzjl(r02, this.zzb, this.zzc, null);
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
