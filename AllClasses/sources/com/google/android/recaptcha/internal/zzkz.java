package com.google.android.recaptcha.internal;

import A.AbstractC0028w;
import f5.f;

/* loaded from: classes.dex */
final class zzkz extends zzlc {
    private final int zzc;

    public zzkz(byte[] r12, int r22, int r32) {
        super(r12);
        zzle.zzi(0, r32, r12.length);
        this.zzc = r32;
    }

    @Override // com.google.android.recaptcha.internal.zzlc, com.google.android.recaptcha.internal.zzle
    public final byte zza(int r52) {
        int r02 = this.zzc;
        if (((r02 - (r52 + 1)) | r52) >= 0) goto L10;
        if (r52 >= 0) goto L8;
        throw new ArrayIndexOutOfBoundsException(f.q(r52, "Index < 0: "));
    L8:
        throw new ArrayIndexOutOfBoundsException(AbstractC0028w.n("Index > length: ", r52, r02, ", "));
    L10:
        return this.zza[r52];
    }

    @Override // com.google.android.recaptcha.internal.zzlc, com.google.android.recaptcha.internal.zzle
    public final byte zzb(int r22) {
        return this.zza[r22];
    }

    @Override // com.google.android.recaptcha.internal.zzlc
    public final int zzc() {
        return 0;
    }

    @Override // com.google.android.recaptcha.internal.zzlc, com.google.android.recaptcha.internal.zzle
    public final int zzd() {
        return this.zzc;
    }

    @Override // com.google.android.recaptcha.internal.zzlc, com.google.android.recaptcha.internal.zzle
    public final void zze(byte[] r12, int r22, int r32, int r42) {
        System.arraycopy(this.zza, 0, r12, 0, r42);
    }
}
