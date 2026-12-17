package com.google.android.gms.internal.fido;

import A.AbstractC0028w;
import f5.f;

/* loaded from: classes.dex */
final class zzct extends zzcw {
    private final int zzc;
    private final int zzd;

    public zzct(byte[] r22, int r32, int r42) {
        super(r22);
        zzcz.zzj(r32, r32 + r42, r22.length);
        this.zzc = r32;
        this.zzd = r42;
    }

    @Override // com.google.android.gms.internal.fido.zzcw, com.google.android.gms.internal.fido.zzcz
    public final byte zza(int r52) {
        int r02 = this.zzd;
        if (((r02 - (r52 + 1)) | r52) >= 0) goto L10;
        if (r52 >= 0) goto L8;
        throw new ArrayIndexOutOfBoundsException(f.q(r52, "Index < 0: "));
    L8:
        throw new ArrayIndexOutOfBoundsException(AbstractC0028w.n("Index > length: ", r52, r02, ", "));
    L10:
        return this.zza[this.zzc + r52];
    }

    @Override // com.google.android.gms.internal.fido.zzcw, com.google.android.gms.internal.fido.zzcz
    public final byte zzb(int r32) {
        return this.zza[this.zzc + r32];
    }

    @Override // com.google.android.gms.internal.fido.zzcw
    public final int zzc() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.fido.zzcw, com.google.android.gms.internal.fido.zzcz
    public final int zzd() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.fido.zzcw, com.google.android.gms.internal.fido.zzcz
    public final void zze(byte[] r22, int r32, int r42, int r52) {
        System.arraycopy(this.zza, this.zzc, r22, 0, r52);
    }
}
