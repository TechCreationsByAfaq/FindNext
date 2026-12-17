package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.api.f;
import java.util.Arrays;

/* loaded from: classes.dex */
final class zzakk extends zzakh {
    private final byte[] zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;

    public /* synthetic */ zzakk(byte[] r12, int r22, int r32, boolean r42, zzakm r52) {
        this(r12, r22, r32, r42);
    }

    private final int zzaa() {
        int r02 = this.zzg;
        int r12 = this.zze;
        if (r12 == r02) goto L39;
        byte[] r22 = this.zzd;
        int r32 = r02 + 1;
        byte r42 = r22[r02];
        if (r42 < 0) goto L9;
        this.zzg = r32;
        return r42;
    L9:
        if ((r12 - r32) < 9) goto L39;
        int r13 = r02 + 2;
        int r33 = (r22[r32] << 7) ^ r42;
        if (r33 >= 0) goto L13;
        int r03 = r33 ^ (-128);
    L36:
        this.zzg = r13;
        return r03;
    L13:
        int r43 = r02 + 3;
        int r14 = (r22[r13] << 14) ^ r33;
        if (r14 < 0) goto L17;
        r03 = r14 ^ 16256;
    L16:
        r13 = r43;
        goto L36
    L17:
        int r34 = r02 + 4;
        int r15 = r14 ^ (r22[r43] << 21);
        if (r15 >= 0) goto L21;
        r03 = (-2080896) ^ r15;
    L20:
        r13 = r34;
        goto L36
    L21:
        r43 = r02 + 5;
        byte r35 = r22[r34];
        int r16 = (r15 ^ (r35 << 28)) ^ 266354560;
        if (r35 >= 0) goto L34;
        r34 = r02 + 6;
        if (r22[r43] >= 0) goto L35;
        r43 = r02 + 7;
        if (r22[r34] >= 0) goto L34;
        r34 = r02 + 8;
        if (r22[r43] >= 0) goto L35;
        r43 = r02 + 9;
        if (r22[r34] >= 0) goto L34;
        int r04 = r02 + 10;
        if (r22[r43] < 0) goto L39;
        r13 = r04;
        r03 = r16;
    L35:
        r03 = r16;
    L34:
        r03 = r16;
    L39:
        return (int) zzm();
    }

    private final long zzab() {
        int r02 = this.zzg;
        if ((this.zze - r02) < 8) goto L7;
        byte[] r12 = this.zzd;
        this.zzg = r02 + 8;
        return ((r12[r02 + 7] & 255) << 56) | (((((((r12[r02] & 255) | ((r12[r02 + 1] & 255) << 8)) | ((r12[r02 + 2] & 255) << 16)) | ((r12[r02 + 3] & 255) << 24)) | ((r12[r02 + 4] & 255) << 32)) | ((r12[r02 + 5] & 255) << 40)) | ((r12[r02 + 6] & 255) << 48));
    L7:
        throw zzall.zzj();
    }

    private final long zzac() {
        int r02 = this.zzg;
        int r12 = this.zze;
        if (r12 == r02) goto L42;
        byte[] r22 = this.zzd;
        int r32 = r02 + 1;
        byte r42 = r22[r02];
        if (r42 < 0) goto L9;
        this.zzg = r32;
        return r42;
    L9:
        if ((r12 - r32) < 9) goto L42;
        int r13 = r02 + 2;
        int r33 = (r22[r32] << 7) ^ r42;
        if (r33 >= 0) goto L13;
        long r23 = r33 ^ (-128);
    L39:
        this.zzg = r13;
        return r23;
    L13:
        int r43 = r02 + 3;
        int r14 = (r22[r13] << 14) ^ r33;
        if (r14 < 0) goto L16;
        r23 = r14 ^ 16256;
        r13 = r43;
        goto L39
    L16:
        int r34 = r02 + 4;
        int r15 = r14 ^ (r22[r43] << 21);
        if (r15 >= 0) goto L19;
        long r03 = (-2080896) ^ r15;
        r13 = r34;
        r23 = r03;
        goto L39
    L19:
        long r44 = r15;
        r13 = r02 + 5;
        long r35 = r44 ^ (r22[r34] << 28);
        if (r35 < 0) goto L23;
        long r52 = 266354560;
    L22:
        r23 = r35 ^ r52;
        goto L39
    L23:
        int r7 = r02 + 6;
        long r36 = r35 ^ (r22[r13] << 35);
        if (r36 >= 0) goto L27;
        long r04 = -34093383808L;
    L26:
        r23 = r36 ^ r04;
        r13 = r7;
        goto L39
    L27:
        r13 = r02 + 7;
        r35 = r36 ^ (r22[r7] << 42);
        if (r35 < 0) goto L30;
        r52 = 4363953127296L;
        goto L22
    L30:
        r7 = r02 + 8;
        r36 = r35 ^ (r22[r13] << 49);
        if (r36 >= 0) goto L33;
        r04 = -558586000294016L;
        goto L26
    L33:
        r13 = r02 + 9;
        long r37 = (r36 ^ (r22[r7] << 56)) ^ 71499008037633920L;
        if (r37 >= 0) goto L38;
        int r05 = r02 + 10;
        if (r22[r13] < 0) goto L42;
        r13 = r05;
    L38:
        r23 = r37;
    L42:
        return zzm();
    }

    private final void zzad() {
        int r02 = this.zze + this.zzf;
        this.zze = r02;
        int r12 = r02 - this.zzh;
        int r22 = this.zzj;
        if (r12 <= r22) goto L6;
        int r13 = r12 - r22;
        this.zzf = r13;
        this.zze = r02 - r13;
        return;
    L6:
        this.zzf = 0;
    }

    private final byte zzy() {
        int r02 = this.zzg;
        if (r02 == this.zze) goto L7;
        byte[] r12 = this.zzd;
        this.zzg = r02 + 1;
        return r12[r02];
    L7:
        throw zzall.zzj();
    }

    private final int zzz() {
        int r02 = this.zzg;
        if ((this.zze - r02) < 4) goto L7;
        byte[] r12 = this.zzd;
        this.zzg = r02 + 4;
        int r22 = ((r12[r02] & 255) | ((r12[r02 + 1] & 255) << 8)) | ((r12[r02 + 2] & 255) << 16);
        return ((r12[r02 + 3] & 255) << 24) | r22;
    L7:
        throw zzall.zzj();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakh
    public final double zza() {
        return Double.longBitsToDouble(zzab());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakh
    public final float zzb() {
        return Float.intBitsToFloat(zzz());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakh
    public final int zzc() {
        return this.zzg - this.zzh;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakh
    public final int zzd() {
        return zzaa();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakh
    public final int zze() {
        return zzz();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakh
    public final int zzf() {
        return zzaa();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakh
    public final int zzg() {
        return zzz();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakh
    public final int zzh() {
        return zzakh.zza(zzaa());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakh
    public final int zzi() {
        if (zzw() == false) goto L6;
        this.zzi = 0;
        return 0;
    L6:
        int r02 = zzaa();
        this.zzi = r02;
        if ((r02 >>> 3) == 0) goto L10;
        return r02;
    L10:
        throw zzall.zzc();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakh
    public final int zzj() {
        return zzaa();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakh
    public final long zzk() {
        return zzab();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakh
    public final long zzl() {
        return zzac();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakh
    public final long zzm() {
        long r02 = 0;
        int r22 = 0;
    L4:
        if (r22 >= 64) goto L10;
        r02 = r02 | ((r3 & 127) << r22);
        if ((zzy() & 128) == 0) goto L7;
        r22 = r22 + 7;
        goto L4
    L7:
        return r02;
    L10:
        throw zzall.zze();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakh
    public final long zzn() {
        return zzab();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakh
    public final long zzo() {
        return zzakh.zza(zzac());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakh
    public final long zzp() {
        return zzac();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakh
    public final zzajv zzq() {
        int r02 = zzaa();
        if (r02 <= 0) goto L8;
        int r12 = this.zze;
        int r22 = this.zzg;
        if (r02 > (r12 - r22)) goto L8;
        zzajv r13 = zzajv.zza(this.zzd, r22, r02);
        this.zzg += r02;
        return r13;
    L8:
        if (r02 == 0) goto L10;
        if (r02 <= 0) goto L15;
        int r14 = this.zze;
        int r23 = this.zzg;
        if (r02 > (r14 - r23)) goto L15;
        int r03 = r02 + r23;
        this.zzg = r03;
        byte[] r04 = Arrays.copyOfRange(this.zzd, r23, r03);
    L19:
        return zzajv.zzb(r04);
    L15:
        if (r02 > 0) goto L23;
        if (r02 != 0) goto L21;
        r04 = zzalh.zzb;
        goto L19
    L21:
        throw zzall.zzf();
    L23:
        throw zzall.zzj();
    L10:
        return zzajv.zza;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakh
    public final String zzr() {
        int r02 = zzaa();
        if (r02 <= 0) goto L8;
        int r12 = this.zze;
        int r22 = this.zzg;
        if (r02 > (r12 - r22)) goto L8;
        String r13 = new String(this.zzd, r22, r02, zzalh.zza);
        this.zzg += r02;
        return r13;
    L8:
        if (r02 != 0) goto L11;
        return "";
    L11:
        if (r02 >= 0) goto L15;
        throw zzall.zzf();
    L15:
        throw zzall.zzj();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakh
    public final String zzs() {
        int r02 = zzaa();
        if (r02 <= 0) goto L8;
        int r12 = this.zze;
        int r22 = this.zzg;
        if (r02 > (r12 - r22)) goto L8;
        String r13 = zzaoa.zzb(this.zzd, r22, r02);
        this.zzg += r02;
        return r13;
    L8:
        if (r02 != 0) goto L11;
        return "";
    L11:
        if (r02 > 0) goto L15;
        throw zzall.zzf();
    L15:
        throw zzall.zzj();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakh
    public final boolean zzw() {
        if (this.zzg != this.zze) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakh
    public final boolean zzx() {
        if (zzac() == 0) goto L6;
        return true;
    L6:
        return false;
    }

    private zzakk(byte[] r12, int r22, int r32, boolean r42) {
        super(null);
        this.zzj = f.API_PRIORITY_OTHER;
        this.zzd = r12;
        this.zze = r32 + r22;
        this.zzg = r22;
        this.zzh = r22;
    }

    private final void zzf(int r32) {
        if (r32 < 0) goto L7;
        int r02 = this.zze;
        int r12 = this.zzg;
        if (r32 > (r02 - r12)) goto L7;
        this.zzg = r12 + r32;
        return;
    L7:
        if (r32 >= 0) goto L11;
        throw zzall.zzf();
    L11:
        throw zzall.zzj();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakh
    public final int zzb(int r22) {
        if (r22 < 0) goto L14;
        int r23 = r22 + zzc();
        if (r23 < 0) goto L12;
        int r02 = this.zzj;
        if (r23 > r02) goto L10;
        this.zzj = r23;
        zzad();
        return r02;
    L10:
        throw zzall.zzj();
    L12:
        throw zzall.zzi();
    L14:
        throw zzall.zzf();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakh
    public final void zzc(int r22) {
        if (this.zzi != r22) goto L6;
        return;
    L6:
        throw zzall.zzb();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakh
    public final void zzd(int r12) {
        this.zzj = r12;
        zzad();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakh
    public final boolean zze(int r6) {
        int r02 = r6 & 7;
        int r12 = 0;
        if (r02 == 0) goto L25;
        if (r02 != 1) goto L6;
        zzf(8);
        return true;
    L6:
        if (r02 != 2) goto L8;
        zzf(zzaa());
        return true;
    L8:
        if (r02 == 3) goto L18;
        if (r02 != 4) goto L11;
        zzu();
        return false;
    L11:
        if (r02 != 5) goto L15;
        zzf(4);
        return true;
    L15:
        throw zzall.zza();
    L18:
        zzv();
        zzc(((r6 >>> 3) << 3) | 4);
        return true;
    L25:
        if ((this.zze - this.zzg) < 10) goto L32;
    L26:
        if (r12 >= 10) goto L31;
        byte[] r62 = this.zzd;
        int r32 = this.zzg;
        this.zzg = r32 + 1;
        if (r62[r32] >= 0) goto L36;
        r12 = r12 + 1;
    L36:
        return true;
    L31:
        throw zzall.zze();
    L32:
        if (r12 >= 10) goto L38;
        if (zzy() >= 0) goto L36;
        r12 = r12 + 1;
        goto L32
    L38:
        throw zzall.zze();
    }
}
