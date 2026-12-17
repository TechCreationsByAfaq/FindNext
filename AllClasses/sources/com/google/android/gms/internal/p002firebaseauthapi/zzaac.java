package com.google.android.gms.internal.p002firebaseauthapi;

/* loaded from: classes.dex */
final class zzaac implements zzsq {
    private final zzsq zza;
    private final zzsq zzb;

    public /* synthetic */ zzaac(zzsq r12, zzsq r22, zzaab r32) {
        this(r12, r22);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzsq
    public final byte[] zza(byte[] r32, int r42) {
        if (r32.length > 64) goto L7;
        return this.zza.zza(r32, r42);
    L7:
        return this.zzb.zza(r32, r42);
    }

    private zzaac(zzsq r12, zzsq r22) {
        this.zza = r12;
        this.zzb = r22;
    }
}
