package com.google.android.gms.internal.mlkit_vision_common;

/* loaded from: classes.dex */
final class zzjl extends zzjn {
    private final String zza;
    private final boolean zzb;
    private final int zzc;

    public /* synthetic */ zzjl(String r12, boolean r22, int r32, zzjk r42) {
        this.zza = r12;
        this.zzb = r22;
        this.zzc = r32;
    }

    public final boolean equals(Object r52) {
        if (r52 != this) goto L6;
        return true;
    L6:
        if ((r52 instanceof zzjn) == false) goto L14;
        zzjn r53 = (zzjn) r52;
        if (this.zza.equals(r53.zzb()) == false) goto L14;
        if (this.zzb != r53.zzc()) goto L14;
        if (this.zzc != r53.zza()) goto L14;
        return true;
    L14:
        return false;
    }

    public final int hashCode() {
        int r02 = (this.zza.hashCode() ^ 1000003) * 1000003;
        if (true == this.zzb) goto L5;
        int r22 = 1237;
    L7:
        return ((r02 ^ r22) * 1000003) ^ this.zzc;
    L5:
        r22 = 1231;
        goto L7
    }

    public final String toString() {
        String r02 = this.zza;
        boolean r12 = this.zzb;
        int r22 = this.zzc;
        StringBuilder r32 = new StringBuilder(r02.length() + 84);
        r32.append("MLKitLoggingOptions{libraryName=");
        r32.append(r02);
        r32.append(", enableFirelog=");
        r32.append(r12);
        r32.append(", firelogEventType=");
        r32.append(r22);
        r32.append("}");
        return r32.toString();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzjn
    public final int zza() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzjn
    public final String zzb() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzjn
    public final boolean zzc() {
        return this.zzb;
    }
}
