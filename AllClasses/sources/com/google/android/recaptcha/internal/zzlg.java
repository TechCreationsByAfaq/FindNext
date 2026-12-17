package com.google.android.recaptcha.internal;

import A.AbstractC0028w;
import com.google.android.gms.common.api.f;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
final class zzlg extends zzli {
    private final InputStream zze;
    private final byte[] zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;

    public /* synthetic */ zzlg(InputStream r12, int r22, zzlh r32) {
        super(null);
        this.zzl = f.API_PRIORITY_OTHER;
        byte[] r23 = zznl.zzb;
        this.zze = r12;
        this.zzf = new byte[4096];
        this.zzg = 0;
        this.zzi = 0;
        this.zzk = 0;
    }

    private final List zzJ(int r7) {
        ArrayList r02 = new ArrayList();
    L3:
        if (r7 <= 0) goto L12;
        int r12 = Math.min(r7, 4096);
        byte[] r22 = new byte[r12];
        int r32 = 0;
    L5:
        if (r32 >= r12) goto L11;
        int r42 = this.zze.read(r22, r32, r12 - r32);
        if (r42 == (-1)) goto L10;
        this.zzk += r42;
        r32 = r32 + r42;
        goto L5
    L10:
        throw new zznn("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    L11:
        r7 = r7 - r12;
        r02.add(r22);
        goto L3
    L12:
        return r02;
    }

    private final void zzK() {
        int r02 = this.zzg + this.zzh;
        this.zzg = r02;
        int r12 = this.zzk + r02;
        int r22 = this.zzl;
        if (r12 <= r22) goto L6;
        int r13 = r12 - r22;
        this.zzh = r13;
        this.zzg = r02 - r13;
        return;
    L6:
        this.zzh = 0;
    }

    private final void zzL(int r32) {
        if (zzM(r32) == false) goto L5;
        return;
    L5:
        if (r32 <= ((f.API_PRIORITY_OTHER - this.zzk) - this.zzi)) goto L9;
        throw new zznn("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    L9:
        throw new zznn("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    private final boolean zzM(int r8) {
        int r02 = this.zzi;
        int r12 = r02 + r8;
        int r22 = this.zzg;
        if (r12 <= r22) goto L35;
        int r13 = this.zzk;
        if (r8 <= ((f.API_PRIORITY_OTHER - r13) - r02)) goto L8;
        return false;
    L8:
        if (((r13 + r02) + r8) <= this.zzl) goto L10;
        return false;
    L10:
        if (r02 <= 0) goto L36;
        if (r22 <= r02) goto L13;
        byte[] r14 = this.zzf;
        System.arraycopy(r14, r02, r14, 0, r22 - r02);
    L13:
        r13 = this.zzk + r02;
        this.zzk = r13;
        r22 = this.zzg - r02;
        this.zzg = r22;
        this.zzi = 0;
    L36:
        int r03 = this.zze.read(this.zzf, r22, Math.min(4096 - r22, (f.API_PRIORITY_OTHER - r13) - r22));     // Catch: zznn -> L31
        if (r03 == 0) goto L30;
        if (r03 < (-1)) goto L30;
        if (r03 > 4096) goto L30;
        if (r03 <= 0) goto L28;
        this.zzg += r03;
        zzK();
        if (this.zzg < r8) goto L27;
        return true;
    L27:
        return zzM(r8);
    L28:
        return false;
    L30:
        throw new IllegalStateException(String.valueOf(this.zze.getClass()) + "#read(byte[]) returned invalid result: " + r03 + "\nThe InputStream implementation is buggy.");
    L31:
        e = move-exception;
        e.zza();
        throw e;
    L35:
        throw new IllegalStateException(AbstractC0028w.o("refillBuffer() called when ", r8, " bytes were already available in buffer"));
    }

    private final byte[] zzN(int r52, boolean r6) {
        byte[] r62 = zzO(r52);
        if (r62 == null) goto L5;
        return r62;
    L5:
        int r63 = this.zzi;
        int r02 = this.zzg;
        int r12 = r02 - r63;
        this.zzk += r02;
        this.zzi = 0;
        this.zzg = 0;
        List r22 = zzJ(r52 - r12);
        byte[] r53 = new byte[r52];
        System.arraycopy(this.zzf, r63, r53, 0, r12);
        Iterator r64 = r22.iterator();
    L7:
        if (r64.hasNext() == false) goto L9;
        byte[] r23 = (byte[]) r64.next();
        int r32 = r23.length;
        System.arraycopy(r23, 0, r53, r12, r32);
        r12 = r12 + r32;
        goto L7
    L9:
        return r53;
    }

    private final byte[] zzO(int r7) {
        if (r7 == 0) goto L4;
        int r02 = this.zzk;
        int r12 = this.zzi;
        int r22 = (r02 + r12) + r7;
        if (((-2147483647) + r22) > 0) goto L36;
        int r32 = this.zzl;
        if (r22 > r32) goto L33;
        int r03 = this.zzg - r12;
        int r13 = r7 - r03;
        if (r13 >= 4096) goto L37;
    L20:
        byte[] r14 = new byte[r7];
        System.arraycopy(this.zzf, this.zzi, r14, 0, r03);
        this.zzk += this.zzg;
        this.zzi = 0;
        this.zzg = 0;
    L21:
        if (r03 >= r7) goto L32;
        int r23 = this.zze.read(r14, r03, r7 - r03);     // Catch: zznn -> L29
        if (r23 == (-1)) goto L28;
        this.zzk += r23;
        r03 = r03 + r23;
        goto L21
    L28:
        throw new zznn("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    L29:
        e = move-exception;
        e.zza();
        throw e;
    L32:
        return r14;
    L37:
        if (r13 <= this.zze.available()) goto L20;
        return null;
    L17:
        e = move-exception;
        e.zza();
        throw e;
    L33:
        zzB((r32 - r02) - r12);
        throw new zznn("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    L36:
        throw new zznn("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    L4:
        return zznl.zzb;
    }

    @Override // com.google.android.recaptcha.internal.zzli
    public final void zzA(int r12) {
        this.zzl = r12;
        zzK();
    }

    public final void zzB(int r9) {
        int r02 = this.zzg;
        int r12 = this.zzi;
        int r03 = r02 - r12;
        if (r9 > r03) goto L8;
        if (r9 < 0) goto L8;
        this.zzi = r12 + r9;
        return;
    L8:
        if (r9 < 0) goto L43;
        int r22 = this.zzk;
        int r32 = r22 + r12;
        int r42 = this.zzl;
        if ((r32 + r9) > r42) goto L40;
        this.zzk = r32;
        this.zzg = 0;
        this.zzi = 0;
    L12:
        if (r03 >= r9) goto L32;
    L25:
        th = move-exception;
        this.zzk += r03;
        zzK();
        throw th;
    L14:
        long r23 = r9 - r03;
        long r43 = this.zze.skip(r23);     // Catch: Throwable -> L25 zznn -> L27
    L17:
        if (r43 < 0) goto L24;
        if (r43 > r23) goto L24;
        if (r43 == 0) goto L32;
        r03 = r03 + ((int) r43);
    L24:
        throw new IllegalStateException(String.valueOf(this.zze.getClass()) + "#skip returned invalid result: " + r43 + "\nThe InputStream implementation is buggy.");     // Catch: Throwable -> L25
    L27:
        e = move-exception;
        e.zza();     // Catch: Throwable -> L25
        throw e;     // Catch: Throwable -> L25
    L32:
        this.zzk += r03;
        zzK();
        if (r03 >= r9) goto L52;
        int r04 = this.zzg;
        int r13 = r04 - this.zzi;
        this.zzi = r04;
        zzL(1);
    L35:
        int r24 = r9 - r13;
        int r33 = this.zzg;
        if (r24 <= r33) goto L38;
        r13 = r13 + r33;
        this.zzi = r33;
        zzL(1);
        goto L35
    L38:
        this.zzi = r24;
        return;
    L52:
        return;
    L40:
        zzB((r42 - r22) - r12);
        throw new zznn("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    L43:
        throw new zznn("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    @Override // com.google.android.recaptcha.internal.zzli
    public final boolean zzC() {
        if (this.zzi == this.zzg) goto L5;
        return false;
    L5:
        if (zzM(1) == true) goto L9;
        return true;
    L9:
        return false;
    }

    @Override // com.google.android.recaptcha.internal.zzli
    public final boolean zzD() {
        if (zzr() == 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.google.android.recaptcha.internal.zzli
    public final boolean zzE(int r7) {
        int r02 = r7 & 7;
        int r12 = 0;
        if (r02 == 0) goto L24;
        if (r02 != 1) goto L6;
        zzB(8);
        return true;
    L6:
        if (r02 != 2) goto L8;
        zzB(zzj());
        return true;
    L8:
        if (r02 == 3) goto L17;
        if (r02 != 4) goto L11;
        return false;
    L11:
        if (r02 != 5) goto L15;
        zzB(4);
        return true;
    L15:
        throw new zznm("Protocol message tag had invalid wire type.");
    L17:
        zzI();
        zzz(((r7 >>> 3) << 3) | 4);
        return true;
    L24:
        if ((this.zzg - this.zzi) < 10) goto L32;
    L25:
        if (r12 >= 10) goto L31;
        byte[] r72 = this.zzf;
        int r42 = this.zzi;
        this.zzi = r42 + 1;
        if (r72[r42] >= 0) goto L36;
        r12 = r12 + 1;
    L36:
        return true;
    L31:
        throw new zznn("CodedInputStream encountered a malformed varint.");
    L32:
        if (r12 >= 10) goto L38;
        if (zza() >= 0) goto L36;
        r12 = r12 + 1;
        goto L32
    L38:
        throw new zznn("CodedInputStream encountered a malformed varint.");
    }

    public final byte zza() {
        if (this.zzi != this.zzg) goto L5;
        zzL(1);
    L5:
        byte[] r02 = this.zzf;
        int r12 = this.zzi;
        this.zzi = r12 + 1;
        return r02[r12];
    }

    @Override // com.google.android.recaptcha.internal.zzli
    public final double zzb() {
        return Double.longBitsToDouble(zzq());
    }

    @Override // com.google.android.recaptcha.internal.zzli
    public final float zzc() {
        return Float.intBitsToFloat(zzi());
    }

    @Override // com.google.android.recaptcha.internal.zzli
    public final int zzd() {
        return this.zzk + this.zzi;
    }

    @Override // com.google.android.recaptcha.internal.zzli
    public final int zze(int r32) {
        if (r32 < 0) goto L14;
        int r02 = (this.zzk + this.zzi) + r32;
        if (r02 < 0) goto L12;
        int r33 = this.zzl;
        if (r02 > r33) goto L10;
        this.zzl = r02;
        zzK();
        return r33;
    L10:
        throw new zznn("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    L12:
        throw new zznn("Failed to parse the message.");
    L14:
        throw new zznn("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    @Override // com.google.android.recaptcha.internal.zzli
    public final int zzf() {
        return zzj();
    }

    @Override // com.google.android.recaptcha.internal.zzli
    public final int zzg() {
        return zzi();
    }

    @Override // com.google.android.recaptcha.internal.zzli
    public final int zzh() {
        return zzj();
    }

    public final int zzi() {
        int r02 = this.zzi;
        if ((this.zzg - r02) >= 4) goto L5;
        zzL(4);
        r02 = this.zzi;
    L5:
        byte[] r12 = this.zzf;
        this.zzi = r02 + 4;
        int r22 = r12[r02] & 255;
        int r32 = r12[r02 + 1] & 255;
        int r42 = r12[r02 + 2] & 255;
        int r03 = r12[r02 + 3] & 255;
        int r04 = r03 << 24;
        return r04 | (((r32 << 8) | r22) | (r42 << 16));
    }

    public final int zzj() {
        int r02 = this.zzi;
        int r12 = this.zzg;
        if (r12 == r02) goto L41;
        byte[] r22 = this.zzf;
        int r32 = r02 + 1;
        byte r42 = r22[r02];
        if (r42 < 0) goto L10;
        this.zzi = r32;
        return r42;
    L10:
        if ((r12 - r32) < 9) goto L41;
        int r13 = r02 + 2;
        int r33 = (r22[r32] << 7) ^ r42;
        if (r33 >= 0) goto L14;
        int r03 = r33 ^ (-128);
    L38:
        this.zzi = r13;
        return r03;
    L14:
        int r43 = r02 + 3;
        int r14 = (r22[r13] << 14) ^ r33;
        if (r14 < 0) goto L18;
        r03 = r14 ^ 16256;
    L17:
        r13 = r43;
        goto L38
    L18:
        int r34 = r02 + 4;
        int r15 = r14 ^ (r22[r43] << 21);
        if (r15 >= 0) goto L22;
        r03 = (-2080896) ^ r15;
    L21:
        r13 = r34;
        goto L38
    L22:
        r43 = r02 + 5;
        byte r35 = r22[r34];
        int r16 = (r15 ^ (r35 << 28)) ^ 266354560;
        if (r35 >= 0) goto L36;
        r34 = r02 + 6;
        if (r22[r43] >= 0) goto L37;
        r43 = r02 + 7;
        if (r22[r34] >= 0) goto L36;
        r34 = r02 + 8;
        if (r22[r43] >= 0) goto L37;
        r43 = r02 + 9;
        if (r22[r34] >= 0) goto L36;
        int r04 = r02 + 10;
        if (r22[r43] < 0) goto L41;
        r13 = r04;
        r03 = r16;
    L37:
        r03 = r16;
    L36:
        r03 = r16;
    L41:
        return (int) zzs();
    }

    @Override // com.google.android.recaptcha.internal.zzli
    public final int zzk() {
        return zzi();
    }

    @Override // com.google.android.recaptcha.internal.zzli
    public final int zzl() {
        return zzli.zzF(zzj());
    }

    @Override // com.google.android.recaptcha.internal.zzli
    public final int zzm() {
        if (zzC() == false) goto L6;
        this.zzj = 0;
        return 0;
    L6:
        int r02 = zzj();
        this.zzj = r02;
        if ((r02 >>> 3) == 0) goto L10;
        return r02;
    L10:
        throw new zznn("Protocol message contained an invalid tag (zero).");
    }

    @Override // com.google.android.recaptcha.internal.zzli
    public final int zzn() {
        return zzj();
    }

    @Override // com.google.android.recaptcha.internal.zzli
    public final long zzo() {
        return zzq();
    }

    @Override // com.google.android.recaptcha.internal.zzli
    public final long zzp() {
        return zzr();
    }

    public final long zzq() {
        int r12 = this.zzi;
        if ((this.zzg - r12) >= 8) goto L5;
        zzL(8);
        r12 = this.zzi;
    L5:
        byte[] r22 = this.zzf;
        this.zzi = r12 + 8;
        long r42 = r22[r12];
        long r10 = r22[r12 + 2];
        long r122 = r22[r12 + 3];
        long r14 = r22[r12 + 4];
        long r8 = r22[r12 + 5];
        long r82 = r22[r12 + 6];
        long r32 = (((r42 & 255) | ((r22[r12 + 1] & 255) << 8)) | ((r10 & 255) << 16)) | ((r122 & 255) << 24);
        return ((r22[r12 + 7] & 255) << 56) | (((r32 | ((r14 & 255) << 32)) | ((r8 & 255) << 40)) | ((r82 & 255) << 48));
    }

    public final long zzr() {
        int r02 = this.zzi;
        int r12 = this.zzg;
        if (r12 == r02) goto L44;
        byte[] r22 = this.zzf;
        int r32 = r02 + 1;
        byte r42 = r22[r02];
        if (r42 < 0) goto L10;
        this.zzi = r32;
        return r42;
    L10:
        if ((r12 - r32) < 9) goto L44;
        int r13 = r02 + 2;
        int r33 = (r22[r32] << 7) ^ r42;
        if (r33 >= 0) goto L14;
        long r23 = r33 ^ (-128);
    L41:
        this.zzi = r13;
        return r23;
    L14:
        int r43 = r02 + 3;
        int r14 = (r22[r13] << 14) ^ r33;
        if (r14 < 0) goto L18;
        r23 = r14 ^ 16256;
    L17:
        r13 = r43;
        goto L41
    L18:
        int r34 = r02 + 4;
        int r15 = r14 ^ (r22[r43] << 21);
        if (r15 >= 0) goto L21;
        long r03 = (-2080896) ^ r15;
        r13 = r34;
        r23 = r03;
        goto L41
    L21:
        r43 = r02 + 5;
        long r52 = (r22[r34] << 28) ^ r15;
        if (r52 < 0) goto L24;
        r23 = r52 ^ 266354560;
        goto L17
    L24:
        r13 = r02 + 6;
        long r35 = (r22[r43] << 35) ^ r52;
        if (r35 >= 0) goto L28;
        long r53 = -34093383808L;
    L27:
        r23 = r35 ^ r53;
        goto L41
    L28:
        int r54 = r02 + 7;
        long r36 = r35 ^ (r22[r13] << 42);
        if (r36 < 0) goto L32;
        r23 = r36 ^ 4363953127296L;
    L31:
        r13 = r54;
        goto L41
    L32:
        r13 = r02 + 8;
        r35 = r36 ^ (r22[r54] << 49);
        if (r35 >= 0) goto L35;
        r53 = -558586000294016L;
        goto L27
    L35:
        r54 = r02 + 9;
        long r37 = (r35 ^ (r22[r13] << 56)) ^ 71499008037633920L;
        if (r37 >= 0) goto L40;
        r13 = r02 + 10;
        if (r22[r54] < 0) goto L44;
        r23 = r37;
        goto L41
    L40:
        r23 = r37;
    L44:
        return zzs();
    }

    public final long zzs() {
        int r02 = 0;
        long r12 = 0;
    L4:
        if (r02 >= 64) goto L10;
        r12 = r12 | ((r3 & 127) << r02);
        if ((zza() & 128) == 0) goto L7;
        r02 = r02 + 7;
        goto L4
    L7:
        return r12;
    L10:
        throw new zznn("CodedInputStream encountered a malformed varint.");
    }

    @Override // com.google.android.recaptcha.internal.zzli
    public final long zzt() {
        return zzq();
    }

    @Override // com.google.android.recaptcha.internal.zzli
    public final long zzu() {
        return zzli.zzG(zzr());
    }

    @Override // com.google.android.recaptcha.internal.zzli
    public final long zzv() {
        return zzr();
    }

    @Override // com.google.android.recaptcha.internal.zzli
    public final zzle zzw() {
        int r02 = zzj();
        int r12 = this.zzg;
        int r22 = this.zzi;
        if (r02 > (r12 - r22)) goto L8;
        if (r02 <= 0) goto L8;
        zzle r13 = zzle.zzk(this.zzf, r22, r02);
        this.zzi += r02;
        return r13;
    L8:
        if (r02 == 0) goto L10;
        if (r02 < 0) goto L22;
        byte[] r14 = zzO(r02);
        if (r14 != null) goto L24;
        int r15 = this.zzi;
        int r32 = this.zzg;
        int r42 = r32 - r15;
        this.zzk += r32;
        this.zzi = 0;
        this.zzg = 0;
        List r33 = zzJ(r02 - r42);
        byte[] r03 = new byte[r02];
        System.arraycopy(this.zzf, r15, r03, 0, r42);
        Iterator r16 = r33.iterator();
    L17:
        if (r16.hasNext() == false) goto L20;
        byte[] r34 = (byte[]) r16.next();
        int r52 = r34.length;
        System.arraycopy(r34, 0, r03, r42, r52);
        r42 = r42 + r52;
        goto L17
    L20:
        return new zzlc(r03);
    L24:
        return zzle.zzk(r14, 0, r14.length);
    L22:
        throw new zznn("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    L10:
        return zzle.zzb;
    }

    @Override // com.google.android.recaptcha.internal.zzli
    public final String zzx() {
        int r02 = zzj();
        if (r02 <= 0) goto L9;
        int r12 = this.zzg;
        int r22 = this.zzi;
        if (r02 > (r12 - r22)) goto L9;
        String r32 = new String(this.zzf, r22, r02, zznl.zza);
        this.zzi += r02;
        return r32;
    L9:
        if (r02 != 0) goto L12;
        return "";
    L12:
        if (r02 < 0) goto L20;
        if (r02 > this.zzg) goto L18;
        zzL(r02);
        String r23 = new String(this.zzf, this.zzi, r02, zznl.zza);
        this.zzi += r02;
        return r23;
    L18:
        return new String(zzN(r02, false), zznl.zza);
    L20:
        throw new zznn("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    @Override // com.google.android.recaptcha.internal.zzli
    public final String zzy() {
        int r02 = zzj();
        int r12 = this.zzi;
        int r22 = this.zzg;
        if (r02 > (r22 - r12)) goto L6;
        if (r02 <= 0) goto L6;
        byte[] r23 = this.zzf;
        this.zzi = r12 + r02;
    L15:
        return zzpv.zzd(r23, r12, r02);
    L6:
        if (r02 != 0) goto L9;
        return "";
    L9:
        if (r02 < 0) goto L17;
        r12 = 0;
        if (r02 > r22) goto L13;
        zzL(r02);
        r23 = this.zzf;
        this.zzi = r02;
        goto L15
    L13:
        r23 = zzN(r02, false);
        goto L15
    L17:
        throw new zznn("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    @Override // com.google.android.recaptcha.internal.zzli
    public final void zzz(int r22) {
        if (this.zzj != r22) goto L6;
        return;
    L6:
        throw new zznn("Protocol message end-group tag did not match expected tag.");
    }
}
