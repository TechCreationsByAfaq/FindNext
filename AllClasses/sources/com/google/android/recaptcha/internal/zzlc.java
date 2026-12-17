package com.google.android.recaptcha.internal;

import A.AbstractC0028w;

/* loaded from: classes.dex */
class zzlc extends zzlb {
    protected final byte[] zza;

    public zzlc(byte[] r22) {
        super(null);
        r22.getClass();
        this.zza = r22;
    }

    @Override // com.google.android.recaptcha.internal.zzle
    public final boolean equals(Object r9) {
        if (r9 != this) goto L6;
        return true;
    L6:
        if ((r9 instanceof zzle) == true) goto L9;
        return false;
    L9:
        if (zzd() == ((zzle) r9).zzd()) goto L12;
        return false;
    L12:
        if (zzd() != 0) goto L15;
        return true;
    L15:
        if ((r9 instanceof zzlc) == false) goto L38;
        zzlc r92 = (zzlc) r9;
        int r12 = zzj();
        int r32 = r92.zzj();
        if (r12 == 0) goto L22;
        if (r32 == 0) goto L22;
        if (r12 == r32) goto L22;
        return false;
    L22:
        int r13 = zzd();
        if (r13 > r92.zzd()) goto L36;
        if (r13 > r92.zzd()) goto L34;
        byte[] r33 = this.zza;
        byte[] r42 = r92.zza;
        r92.zzc();
        int r93 = 0;
        int r52 = 0;
    L27:
        if (r93 >= r13) goto L41;
        if (r33[r93] != r42[r52]) goto L32;
        r93 = r93 + 1;
        r52 = r52 + 1;
        goto L27
    L32:
        return false;
    L41:
        return true;
    L34:
        throw new IllegalArgumentException(AbstractC0028w.n("Ran off end of other: 0, ", r13, r92.zzd(), ", "));
    L36:
        throw new IllegalArgumentException("Length too large: " + r13 + zzd());
    L38:
        return r9.equals(this);
    }

    @Override // com.google.android.recaptcha.internal.zzle
    public byte zza(int r22) {
        return this.zza[r22];
    }

    @Override // com.google.android.recaptcha.internal.zzle
    public byte zzb(int r22) {
        return this.zza[r22];
    }

    public int zzc() {
        return 0;
    }

    @Override // com.google.android.recaptcha.internal.zzle
    public int zzd() {
        return this.zza.length;
    }

    @Override // com.google.android.recaptcha.internal.zzle
    public void zze(byte[] r12, int r22, int r32, int r42) {
        System.arraycopy(this.zza, 0, r12, 0, r42);
    }

    @Override // com.google.android.recaptcha.internal.zzle
    public final int zzf(int r22, int r32, int r42) {
        return zznl.zzb(r22, this.zza, 0, r42);
    }

    @Override // com.google.android.recaptcha.internal.zzle
    public final zzle zzg(int r32, int r42) {
        int r33 = zzle.zzi(0, r42, zzd());
        if (r33 != 0) goto L7;
        return zzle.zzb;
    L7:
        return new zzkz(this.zza, 0, r33);
    }

    @Override // com.google.android.recaptcha.internal.zzle
    public final void zzh(zzkw r42) {
        int r02 = zzd();
        ((zzlk) r42).zzc(this.zza, 0, r02);
    }
}
