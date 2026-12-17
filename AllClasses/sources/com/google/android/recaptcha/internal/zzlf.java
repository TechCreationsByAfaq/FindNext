package com.google.android.recaptcha.internal;

import com.google.android.gms.common.api.f;
import java.util.Arrays;

/* loaded from: classes.dex */
final class zzlf extends zzli {
    private final byte[] zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;

    public /* synthetic */ zzlf(byte[] r12, int r22, int r32, boolean r42, zzlh r52) {
        super(null);
        this.zzj = f.API_PRIORITY_OTHER;
        this.zze = r12;
        this.zzf = 0;
        this.zzh = 0;
    }

    private final void zzJ() {
        int r02 = this.zzf + this.zzg;
        this.zzf = r02;
        int r12 = this.zzj;
        if (r02 <= r12) goto L6;
        int r13 = r02 - r12;
        this.zzg = r13;
        this.zzf = r02 - r13;
        return;
    L6:
        this.zzg = 0;
    }

    @Override // com.google.android.recaptcha.internal.zzli
    public final void zzA(int r12) {
        this.zzj = r12;
        zzJ();
    }

    public final void zzB(int r32) {
        if (r32 < 0) goto L8;
        int r02 = this.zzf;
        int r12 = this.zzh;
        if (r32 > (r02 - r12)) goto L8;
        this.zzh = r12 + r32;
        return;
    L8:
        if (r32 >= 0) goto L12;
        throw new zznn("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    L12:
        throw new zznn("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    @Override // com.google.android.recaptcha.internal.zzli
    public final boolean zzC() {
        if (this.zzh != this.zzf) goto L6;
        return true;
    L6:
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
        if ((this.zzf - this.zzh) < 10) goto L32;
    L25:
        if (r12 >= 10) goto L31;
        byte[] r72 = this.zze;
        int r42 = this.zzh;
        this.zzh = r42 + 1;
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
        int r02 = this.zzh;
        if (r02 == this.zzf) goto L7;
        byte[] r12 = this.zze;
        this.zzh = r02 + 1;
        return r12[r02];
    L7:
        throw new zznn("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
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
        return this.zzh;
    }

    @Override // com.google.android.recaptcha.internal.zzli
    public final int zze(int r22) {
        if (r22 < 0) goto L14;
        int r23 = r22 + this.zzh;
        if (r23 < 0) goto L12;
        int r02 = this.zzj;
        if (r23 > r02) goto L10;
        this.zzj = r23;
        zzJ();
        return r02;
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
        int r02 = this.zzh;
        if ((this.zzf - r02) < 4) goto L7;
        byte[] r12 = this.zze;
        this.zzh = r02 + 4;
        int r22 = r12[r02] & 255;
        int r32 = r12[r02 + 1] & 255;
        int r42 = r12[r02 + 2] & 255;
        int r03 = r12[r02 + 3] & 255;
        int r04 = r03 << 24;
        return r04 | (((r32 << 8) | r22) | (r42 << 16));
    L7:
        throw new zznn("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public final int zzj() {
        int r02 = this.zzh;
        int r12 = this.zzf;
        if (r12 == r02) goto L41;
        byte[] r22 = this.zze;
        int r32 = r02 + 1;
        byte r42 = r22[r02];
        if (r42 < 0) goto L10;
        this.zzh = r32;
        return r42;
    L10:
        if ((r12 - r32) < 9) goto L41;
        int r13 = r02 + 2;
        int r33 = (r22[r32] << 7) ^ r42;
        if (r33 >= 0) goto L14;
        int r03 = r33 ^ (-128);
    L38:
        this.zzh = r13;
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
        this.zzi = 0;
        return 0;
    L6:
        int r02 = zzj();
        this.zzi = r02;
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
        int r12 = this.zzh;
        if ((this.zzf - r12) < 8) goto L7;
        byte[] r22 = this.zze;
        this.zzh = r12 + 8;
        long r42 = r22[r12];
        long r10 = r22[r12 + 2];
        long r122 = r22[r12 + 3];
        long r14 = r22[r12 + 4];
        long r8 = r22[r12 + 5];
        long r82 = r22[r12 + 6];
        long r32 = (((r42 & 255) | ((r22[r12 + 1] & 255) << 8)) | ((r10 & 255) << 16)) | ((r122 & 255) << 24);
        return ((r22[r12 + 7] & 255) << 56) | (((r32 | ((r14 & 255) << 32)) | ((r8 & 255) << 40)) | ((r82 & 255) << 48));
    L7:
        throw new zznn("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public final long zzr() {
        int r02 = this.zzh;
        int r12 = this.zzf;
        if (r12 == r02) goto L44;
        byte[] r22 = this.zze;
        int r32 = r02 + 1;
        byte r42 = r22[r02];
        if (r42 < 0) goto L10;
        this.zzh = r32;
        return r42;
    L10:
        if ((r12 - r32) < 9) goto L44;
        int r13 = r02 + 2;
        int r33 = (r22[r32] << 7) ^ r42;
        if (r33 >= 0) goto L14;
        long r23 = r33 ^ (-128);
    L41:
        this.zzh = r13;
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
        if (r02 <= 0) goto L9;
        int r12 = this.zzf;
        int r22 = this.zzh;
        if (r02 > (r12 - r22)) goto L9;
        zzle r13 = zzle.zzk(this.zze, r22, r02);
        this.zzh += r02;
        return r13;
    L9:
        if (r02 == 0) goto L22;
        if (r02 <= 0) goto L16;
        int r14 = this.zzf;
        int r23 = this.zzh;
        if (r02 > (r14 - r23)) goto L16;
        int r03 = r02 + r23;
        this.zzh = r03;
        return new zzlc(Arrays.copyOfRange(this.zze, r23, r03));
    L16:
        if (r02 > 0) goto L20;
        throw new zznn("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    L20:
        throw new zznn("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    L22:
        return zzle.zzb;
    }

    @Override // com.google.android.recaptcha.internal.zzli
    public final String zzx() {
        int r02 = zzj();
        if (r02 <= 0) goto L9;
        int r12 = this.zzf;
        int r22 = this.zzh;
        if (r02 > (r12 - r22)) goto L9;
        String r32 = new String(this.zze, r22, r02, zznl.zza);
        this.zzh += r02;
        return r32;
    L9:
        if (r02 != 0) goto L12;
        return "";
    L12:
        if (r02 >= 0) goto L16;
        throw new zznn("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    L16:
        throw new zznn("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    @Override // com.google.android.recaptcha.internal.zzli
    public final String zzy() {
        int r02 = zzj();
        if (r02 <= 0) goto L9;
        int r12 = this.zzf;
        int r22 = this.zzh;
        if (r02 > (r12 - r22)) goto L9;
        String r13 = zzpv.zzd(this.zze, r22, r02);
        this.zzh += r02;
        return r13;
    L9:
        if (r02 != 0) goto L12;
        return "";
    L12:
        if (r02 > 0) goto L16;
        throw new zznn("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    L16:
        throw new zznn("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    @Override // com.google.android.recaptcha.internal.zzli
    public final void zzz(int r22) {
        if (this.zzi != r22) goto L6;
        return;
    L6:
        throw new zznn("Protocol message end-group tag did not match expected tag.");
    }
}
