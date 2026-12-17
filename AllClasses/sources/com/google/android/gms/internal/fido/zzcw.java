package com.google.android.gms.internal.fido;

import A.AbstractC0028w;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
class zzcw extends zzcv {
    protected final byte[] zza;

    public zzcw(byte[] r12) {
        r12.getClass();
        this.zza = r12;
    }

    @Override // com.google.android.gms.internal.fido.zzcz
    public final boolean equals(Object r9) {
        if (r9 != this) goto L6;
        return true;
    L6:
        if ((r9 instanceof zzcz) == true) goto L9;
        return false;
    L9:
        if (zzd() == ((zzcz) r9).zzd()) goto L12;
        return false;
    L12:
        if (zzd() != 0) goto L15;
        return true;
    L15:
        if ((r9 instanceof zzcw) == false) goto L38;
        zzcw r92 = (zzcw) r9;
        int r12 = zzk();
        int r32 = r92.zzk();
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
        int r52 = zzc() + r13;
        int r14 = zzc();
        int r93 = r92.zzc();
    L27:
        if (r14 >= r52) goto L41;
        if (r33[r14] != r42[r93]) goto L32;
        r14 = r14 + 1;
        r93 = r93 + 1;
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

    @Override // com.google.android.gms.internal.fido.zzcz
    public byte zza(int r22) {
        return this.zza[r22];
    }

    @Override // com.google.android.gms.internal.fido.zzcz
    public byte zzb(int r22) {
        return this.zza[r22];
    }

    public int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.fido.zzcz
    public int zzd() {
        return this.zza.length;
    }

    @Override // com.google.android.gms.internal.fido.zzcz
    public void zze(byte[] r12, int r22, int r32, int r42) {
        System.arraycopy(this.zza, 0, r12, 0, r42);
    }

    @Override // com.google.android.gms.internal.fido.zzcz
    public final int zzf(int r42, int r52, int r6) {
        byte[] r53 = this.zza;
        int r02 = zzc();
        byte[] r12 = zzde.zzd;
        int r13 = r02;
    L4:
        if (r13 >= (r02 + r6)) goto L6;
        r42 = (r42 * 31) + r53[r13];
        r13 = r13 + 1;
        goto L4
    L6:
        return r42;
    }

    @Override // com.google.android.gms.internal.fido.zzcz
    public final zzcz zzg(int r42, int r52) {
        int r53 = zzcz.zzj(r42, r52, zzd());
        if (r53 != 0) goto L7;
        return zzcz.zzb;
    L7:
        return new zzct(this.zza, zzc() + r42, r53);
    }

    @Override // com.google.android.gms.internal.fido.zzcz
    public final InputStream zzh() {
        return new ByteArrayInputStream(this.zza, zzc(), zzd());
    }

    @Override // com.google.android.gms.internal.fido.zzcz
    public final ByteBuffer zzi() {
        return ByteBuffer.wrap(this.zza, zzc(), zzd()).asReadOnlyBuffer();
    }
}
