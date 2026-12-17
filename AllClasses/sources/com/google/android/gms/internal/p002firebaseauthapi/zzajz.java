package com.google.android.gms.internal.p002firebaseauthapi;

import A.AbstractC0028w;
import f5.f;

/* loaded from: classes.dex */
final class zzajz extends zzakg {
    private final int zzc;
    private final int zzd;

    public zzajz(byte[] r22, int r32, int r42) {
        super(r22);
        zzajv.zza(r32, r32 + r42, r22.length);
        this.zzc = r32;
        this.zzd = r42;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakg, com.google.android.gms.internal.p002firebaseauthapi.zzajv
    public final byte zza(int r52) {
        int r02 = zzb();
        if (((r02 - (r52 + 1)) | r52) >= 0) goto L10;
        if (r52 >= 0) goto L8;
        throw new ArrayIndexOutOfBoundsException(f.q(r52, "Index < 0: "));
    L8:
        throw new ArrayIndexOutOfBoundsException(AbstractC0028w.n("Index > length: ", r52, r02, ", "));
    L10:
        return this.zzb[this.zzc + r52];
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakg, com.google.android.gms.internal.p002firebaseauthapi.zzajv
    public final byte zzb(int r32) {
        return this.zzb[this.zzc + r32];
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakg
    public final int zze() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakg, com.google.android.gms.internal.p002firebaseauthapi.zzajv
    public final int zzb() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakg, com.google.android.gms.internal.p002firebaseauthapi.zzajv
    public final void zza(byte[] r22, int r32, int r42, int r52) {
        System.arraycopy(this.zzb, zze(), r22, 0, r52);
    }
}
