package com.google.android.gms.internal.fido;

import A.AbstractC0028w;
import f5.f;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

/* loaded from: classes.dex */
public final class zzdu implements Closeable {
    private final InputStream zza;
    private zzdt zzb;
    private final byte[] zzc;
    private final zzdv zzd;

    public zzdu(InputStream r22) {
        this.zzc = new byte[8];
        this.zzd = zzdv.zza();
        this.zza = r22;
    }

    private final long zzh() {
        if (this.zzb.zza() >= 24) goto L7;
        long r32 = this.zzb.zza();
        this.zzb = null;
        return r32;
    L7:
        if (this.zzb.zza() != 24) goto L15;
        int r12 = this.zza.read();
        if (r12 == (-1)) goto L13;
        this.zzb = null;
        return r12 & 255;
    L13:
        throw new EOFException();
    L15:
        if (this.zzb.zza() != 25) goto L19;
        zzk(this.zzc, 2);
        byte[] r13 = this.zzc;
        return ((r13[0] & 255) << 8) | (r13[1] & 255);
    L19:
        if (this.zzb.zza() != 26) goto L23;
        zzk(this.zzc, 4);
        byte[] r14 = this.zzc;
        long r122 = r14[0];
        long r6 = r14[1];
        long r142 = r14[2];
        return (r14[3] & 255) | ((((r6 & 255) << 16) | ((r122 & 255) << 24)) | ((r142 & 255) << 8));
    L23:
        if (this.zzb.zza() != 27) goto L27;
        zzk(this.zzc, 8);
        byte[] r15 = this.zzc;
        long r132 = r15[0];
        long r62 = r15[1];
        long r9 = r15[2];
        long r8 = r15[3];
        long r11 = r15[4];
        long r10 = r15[5];
        long r16 = r9 & 255;
        long r52 = (r62 & 255) << 48;
        long r33 = (r15[6] & 255) << 8;
        return (r15[7] & 255) | (r33 | (((((r52 | ((r132 & 255) << 56)) | (r16 << 40)) | ((r8 & 255) << 32)) | ((r11 & 255) << 24)) | ((r10 & 255) << 16)));
    L27:
        throw new IOException(AbstractC0028w.n("invalid additional information ", this.zzb.zza(), this.zzb.zzc(), " for major type "));
    }

    private final void zzi() {
        zzd();
        if (this.zzb.zza() == 31) goto L6;
        return;
    L6:
        throw new IllegalStateException(f.q(this.zzb.zza(), "expected definite length but found "));
    }

    private final void zzj(byte r52) {
        zzd();
        if (this.zzb.zzb() != r52) goto L6;
        return;
    L6:
        throw new IllegalStateException(AbstractC0028w.n("expected major type ", (r52 >> 5) & 7, this.zzb.zzc(), " but found "));
    }

    private final void zzk(byte[] r42, int r52) {
        int r02 = 0;
    L3:
        if (r02 == r52) goto L9;
        int r12 = this.zza.read(r42, r02, r52 - r02);
        if (r12 == (-1)) goto L8;
        r02 = r02 + r12;
        goto L3
    L8:
        throw new EOFException();
    L9:
        this.zzb = null;
    }

    private final byte[] zzl() {
        zzi();
        long r02 = zzh();
        if (r02 < 0) goto L13;
        if (r02 > 2147483647L) goto L13;
        if (this.zza.available() < r02) goto L11;
        int r03 = (int) r02;
        byte[] r12 = new byte[r03];
        zzk(r12, r03);
        return r12;
    L11:
        throw new EOFException();
    L13:
        throw new UnsupportedOperationException("the maximum supported byte/text string length is 2147483647 bytes");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.zza.close();
        this.zzd.zzb();
    }

    public final long zza() {
        zzj((byte) -128);
        zzi();
        long r02 = zzh();
        if (r02 < 0) goto L8;
        if (r02 <= 0) goto L6;
        this.zzd.zzg(r02);
    L6:
        return r02;
    L8:
        throw new UnsupportedOperationException("the maximum supported array length is 9223372036854775807");
    }

    public final long zzb() {
        zzd();
        if (this.zzb.zzb() != 0) goto L6;
        boolean r02 = true;
    L8:
        long r12 = zzh();
        if (r12 < 0) goto L15;
        if (r02 == false) goto L13;
        return r12;
    L13:
        return ~r12;
    L15:
        throw new UnsupportedOperationException("the maximum supported unsigned/negative integer is 9223372036854775807");
    L6:
        if (this.zzb.zzb() != 32) goto L17;
        r02 = false;
        goto L8
    L17:
        throw new IllegalStateException(f.q(this.zzb.zzc(), "expected major type 0 or 1 but found "));
    }

    public final long zzc() {
        zzj((byte) -96);
        zzi();
        long r02 = zzh();
        if (r02 < 0) goto L10;
        if (r02 > 4611686018427387903L) goto L10;
        if (r02 <= 0) goto L8;
        this.zzd.zzg(r02 + r02);
    L8:
        return r02;
    L10:
        throw new UnsupportedOperationException("the maximum supported map length is 4611686018427387903L");
    }

    public final zzdt zzd() {
        if (this.zzb != null) goto L33;
        int r02 = this.zza.read();
        if (r02 != (-1)) goto L8;
        this.zzd.zzb();
        return null;
    L8:
        zzdt r12 = new zzdt(r02);
        this.zzb = r12;
        byte r03 = r12.zzb();
        if (r03 != (-128)) goto L11;
    L30:
        this.zzd.zzd();
    L31:
        this.zzd.zzf();
        goto L33
    L11:
        if (r03 == (-96)) goto L30;
        if (r03 == (-64)) goto L30;
        if (r03 == (-32)) goto L28;
        if (r03 == 0) goto L30;
        if (r03 == 32) goto L30;
        if (r03 != 64) goto L22;
        this.zzd.zze(-1);
        goto L31
    L22:
        if (r03 != 96) goto L25;
        this.zzd.zze(-2);
        goto L31
    L25:
        throw new IllegalStateException(f.q(this.zzb.zzc(), "invalid major type: "));
    L28:
        if (this.zzb.zza() != 31) goto L30;
        this.zzd.zzc();
    L33:
        return this.zzb;
    }

    public final String zze() {
        zzj((byte) 96);
        return new String(zzl(), StandardCharsets.UTF_8);
    }

    public final boolean zzf() {
        zzj((byte) -32);
        if (this.zzb.zza() > 24) goto L15;
        int r02 = (int) zzh();
        if (r02 != 20) goto L9;
        return false;
    L9:
        if (r02 != 21) goto L13;
        return true;
    L13:
        throw new IllegalStateException("expected FALSE or TRUE");
    L15:
        throw new IllegalStateException("expected simple value");
    }

    public final byte[] zzg() {
        zzj((byte) 64);
        return zzl();
    }
}
