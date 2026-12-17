package com.google.android.gms.internal.p002firebaseauthapi;

import A.AbstractC0028w;
import com.google.android.gms.common.api.f;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
final class zzakj extends zzakh {
    private final InputStream zzd;
    private final byte[] zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;

    public /* synthetic */ zzakj(InputStream r12, int r22, zzakm r32) {
        this(r12, 4096);
    }

    private final int zzaa() {
        int r02 = this.zzh;
        int r12 = this.zzf;
        if (r12 == r02) goto L39;
        byte[] r22 = this.zze;
        int r32 = r02 + 1;
        byte r42 = r22[r02];
        if (r42 < 0) goto L9;
        this.zzh = r32;
        return r42;
    L9:
        if ((r12 - r32) < 9) goto L39;
        int r13 = r02 + 2;
        int r33 = (r22[r32] << 7) ^ r42;
        if (r33 >= 0) goto L13;
        int r03 = r33 ^ (-128);
    L36:
        this.zzh = r13;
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
        int r02 = this.zzh;
        if ((this.zzf - r02) >= 8) goto L5;
        zzg(8);
        r02 = this.zzh;
    L5:
        byte[] r12 = this.zze;
        this.zzh = r02 + 8;
        return ((r12[r02 + 7] & 255) << 56) | (((((((r12[r02] & 255) | ((r12[r02 + 1] & 255) << 8)) | ((r12[r02 + 2] & 255) << 16)) | ((r12[r02 + 3] & 255) << 24)) | ((r12[r02 + 4] & 255) << 32)) | ((r12[r02 + 5] & 255) << 40)) | ((r12[r02 + 6] & 255) << 48));
    }

    private final long zzac() {
        int r02 = this.zzh;
        int r12 = this.zzf;
        if (r12 == r02) goto L42;
        byte[] r22 = this.zze;
        int r32 = r02 + 1;
        byte r42 = r22[r02];
        if (r42 < 0) goto L9;
        this.zzh = r32;
        return r42;
    L9:
        if ((r12 - r32) < 9) goto L42;
        int r13 = r02 + 2;
        int r33 = (r22[r32] << 7) ^ r42;
        if (r33 >= 0) goto L13;
        long r23 = r33 ^ (-128);
    L39:
        this.zzh = r13;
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
        int r02 = this.zzf + this.zzg;
        this.zzf = r02;
        int r12 = this.zzj + r02;
        int r22 = this.zzk;
        if (r12 <= r22) goto L6;
        int r13 = r12 - r22;
        this.zzg = r13;
        this.zzf = r02 - r13;
        return;
    L6:
        this.zzg = 0;
    }

    private final byte zzy() {
        if (this.zzh != this.zzf) goto L5;
        zzg(1);
    L5:
        byte[] r02 = this.zze;
        int r12 = this.zzh;
        this.zzh = r12 + 1;
        return r02[r12];
    }

    private final int zzz() {
        int r02 = this.zzh;
        if ((this.zzf - r02) >= 4) goto L5;
        zzg(4);
        r02 = this.zzh;
    L5:
        byte[] r12 = this.zze;
        this.zzh = r02 + 4;
        int r22 = ((r12[r02] & 255) | ((r12[r02 + 1] & 255) << 8)) | ((r12[r02 + 2] & 255) << 16);
        return ((r12[r02 + 3] & 255) << 24) | r22;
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
        return this.zzj + this.zzh;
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
        int r12 = this.zzf;
        int r22 = this.zzh;
        if (r02 > (r12 - r22)) goto L7;
        if (r02 <= 0) goto L7;
        zzajv r13 = zzajv.zza(this.zze, r22, r02);
        this.zzh += r02;
        return r13;
    L7:
        if (r02 == 0) goto L9;
        if (r02 < 0) goto L22;
        byte[] r14 = zzj(r02);
        if (r14 != null) goto L14;
        int r15 = this.zzh;
        int r23 = this.zzf;
        int r32 = r23 - r15;
        this.zzj += r23;
        this.zzh = 0;
        this.zzf = 0;
        List<byte[]> r42 = zzf(r02 - r32);
        byte[] r03 = new byte[r02];
        System.arraycopy(this.zze, r15, r03, 0, r32);
        Iterator<byte[]> r16 = r42.iterator();
    L17:
        if (r16.hasNext() == false) goto L20;
        byte[] r43 = r16.next();
        System.arraycopy(r43, 0, r03, r32, r43.length);
        r32 = r32 + r43.length;
        goto L17
    L20:
        return zzajv.zzb(r03);
    L14:
        return zzajv.zza(r14);
    L22:
        throw zzall.zzf();
    L9:
        return zzajv.zza;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakh
    public final String zzr() {
        int r02 = zzaa();
        if (r02 <= 0) goto L8;
        int r12 = this.zzf;
        int r22 = this.zzh;
        if (r02 > (r12 - r22)) goto L8;
        String r13 = new String(this.zze, r22, r02, zzalh.zza);
        this.zzh += r02;
        return r13;
    L8:
        if (r02 != 0) goto L11;
        return "";
    L11:
        if (r02 < 0) goto L19;
        if (r02 > this.zzf) goto L17;
        zzg(r02);
        String r14 = new String(this.zze, this.zzh, r02, zzalh.zza);
        this.zzh += r02;
        return r14;
    L17:
        return new String(zza(r02, false), zzalh.zza);
    L19:
        throw zzall.zzf();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakh
    public final String zzs() {
        int r02 = zzaa();
        int r12 = this.zzh;
        int r22 = this.zzf;
        if (r02 > (r22 - r12)) goto L6;
        if (r02 <= 0) goto L6;
        byte[] r23 = this.zze;
        this.zzh = r12 + r02;
    L15:
        return zzaoa.zzb(r23, r12, r02);
    L6:
        if (r02 != 0) goto L9;
        return "";
    L9:
        if (r02 < 0) goto L17;
        r12 = 0;
        if (r02 > r22) goto L13;
        zzg(r02);
        r23 = this.zze;
        this.zzh = r02;
        goto L15
    L13:
        r23 = zza(r02, false);
        goto L15
    L17:
        throw zzall.zzf();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakh
    public final boolean zzw() {
        if (this.zzh == this.zzf) goto L5;
        return false;
    L5:
        if (zzi(1) == true) goto L9;
        return true;
    L9:
        return false;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakh
    public final boolean zzx() {
        if (zzac() == 0) goto L6;
        return true;
    L6:
        return false;
    }

    private zzakj(InputStream r12, int r22) {
        super(null);
        this.zzk = f.API_PRIORITY_OTHER;
        zzalh.zza(r12, "input");
        this.zzd = r12;
        this.zze = new byte[4096];
        this.zzf = 0;
        this.zzh = 0;
        this.zzj = 0;
    }

    private static int zza(InputStream r02) {
        return r02.available();
    L4:
        e = move-exception;
        e.zzk();
        throw e;
    }

    private final List<byte[]> zzf(int r7) {
        ArrayList r02 = new ArrayList();
    L3:
        if (r7 <= 0) goto L12;
        int r12 = Math.min(r7, 4096);
        byte[] r22 = new byte[r12];
        int r32 = 0;
    L5:
        if (r32 >= r12) goto L11;
        int r42 = this.zzd.read(r22, r32, r12 - r32);
        if (r42 == (-1)) goto L10;
        this.zzj += r42;
        r32 = r32 + r42;
        goto L5
    L10:
        throw zzall.zzj();
    L11:
        r7 = r7 - r12;
        r02.add(r22);
        goto L3
    L12:
        return r02;
    }

    private final void zzg(int r32) {
        if (zzi(r32) == false) goto L5;
        return;
    L5:
        if (r32 <= ((this.zzb - this.zzj) - this.zzh)) goto L9;
        throw zzall.zzi();
    L9:
        throw zzall.zzj();
    }

    private final void zzh(int r8) {
        int r02 = this.zzf;
        int r12 = this.zzh;
        if (r8 > (r02 - r12)) goto L7;
        if (r8 < 0) goto L7;
        this.zzh = r12 + r8;
        return;
    L7:
        if (r8 < 0) goto L35;
        int r22 = this.zzj;
        int r32 = (r22 + r12) + r8;
        int r42 = this.zzk;
        if (r32 > r42) goto L32;
        this.zzj = r22 + r12;
        int r03 = r02 - r12;
        this.zzf = 0;
        this.zzh = 0;
    L11:
        if (r03 >= r8) goto L24;
        long r33 = r8 - r03;
        long r13 = zza(this.zzd, r33);     // Catch: Throwable -> L21
        if (r13 < 0) goto L20;
        if (r13 > r33) goto L20;
        if (r13 == 0) goto L24;
        r03 = r03 + ((int) r13);     // Catch: Throwable -> L21
    L20:
        throw new IllegalStateException(String.valueOf(this.zzd.getClass()) + "#skip returned invalid result: " + r13 + "\nThe InputStream implementation is buggy.");     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        this.zzj += r03;
        zzad();
        throw th;
    L24:
        this.zzj += r03;
        zzad();
        if (r03 >= r8) goto L43;
        int r04 = this.zzf;
        int r14 = r04 - this.zzh;
        this.zzh = r04;
        zzg(1);
    L27:
        int r23 = r8 - r14;
        int r34 = this.zzf;
        if (r23 <= r34) goto L30;
        r14 = r14 + r34;
        this.zzh = r34;
        zzg(1);
        goto L27
    L30:
        this.zzh = r23;
        return;
    L43:
        return;
    L32:
        zzh((r42 - r22) - r12);
        throw zzall.zzj();
    L35:
        throw zzall.zzf();
    }

    private final byte[] zzj(int r6) {
        if (r6 == 0) goto L4;
        if (r6 < 0) goto L30;
        int r02 = this.zzj;
        int r12 = this.zzh;
        int r22 = (r02 + r12) + r6;
        if ((r22 - this.zzb) > 0) goto L28;
        int r32 = this.zzk;
        if (r22 > r32) goto L25;
        int r03 = this.zzf - r12;
        int r13 = r6 - r03;
        if (r13 >= 4096) goto L13;
    L17:
        byte[] r14 = new byte[r6];
        System.arraycopy(this.zze, this.zzh, r14, 0, r03);
        this.zzj += this.zzf;
        this.zzh = 0;
        this.zzf = 0;
    L18:
        if (r03 >= r6) goto L24;
        int r23 = zza(this.zzd, r14, r03, r6 - r03);
        if (r23 == (-1)) goto L23;
        this.zzj += r23;
        r03 = r03 + r23;
        goto L18
    L23:
        throw zzall.zzj();
    L24:
        return r14;
    L13:
        if (r13 <= zza(this.zzd)) goto L17;
        return null;
    L25:
        zzh((r32 - r02) - r12);
        throw zzall.zzj();
    L28:
        throw zzall.zzi();
    L30:
        throw zzall.zzf();
    L4:
        return zzalh.zzb;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakh
    public final int zzb(int r32) {
        if (r32 < 0) goto L14;
        int r02 = (this.zzj + this.zzh) + r32;
        if (r02 < 0) goto L12;
        int r33 = this.zzk;
        if (r02 > r33) goto L10;
        this.zzk = r02;
        zzad();
        return r33;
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
        this.zzk = r12;
        zzad();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakh
    public final boolean zze(int r6) {
        int r02 = r6 & 7;
        int r12 = 0;
        if (r02 == 0) goto L25;
        if (r02 != 1) goto L6;
        zzh(8);
        return true;
    L6:
        if (r02 != 2) goto L8;
        zzh(zzaa());
        return true;
    L8:
        if (r02 == 3) goto L18;
        if (r02 != 4) goto L11;
        zzu();
        return false;
    L11:
        if (r02 != 5) goto L15;
        zzh(4);
        return true;
    L15:
        throw zzall.zza();
    L18:
        zzv();
        zzc(((r6 >>> 3) << 3) | 4);
        return true;
    L25:
        if ((this.zzf - this.zzh) < 10) goto L32;
    L26:
        if (r12 >= 10) goto L31;
        byte[] r62 = this.zze;
        int r32 = this.zzh;
        this.zzh = r32 + 1;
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

    private static int zza(InputStream r02, byte[] r12, int r22, int r32) {
        return r02.read(r12, r22, r32);
    L4:
        e = move-exception;
        e.zzk();
        throw e;
    }

    private final boolean zzi(int r8) {
        int r02 = this.zzh;
        int r12 = r02 + r8;
        int r22 = this.zzf;
        if (r12 <= r22) goto L33;
        int r13 = this.zzb;
        int r32 = this.zzj;
        if (r8 <= ((r13 - r32) - r02)) goto L8;
        return false;
    L8:
        if (((r32 + r02) + r8) <= this.zzk) goto L10;
        return false;
    L10:
        if (r02 <= 0) goto L14;
        if (r22 <= r02) goto L13;
        byte[] r14 = this.zze;
        System.arraycopy(r14, r02, r14, 0, r22 - r02);
    L13:
        this.zzj += r02;
        this.zzf -= r02;
        this.zzh = 0;
    L14:
        InputStream r03 = this.zzd;
        byte[] r15 = this.zze;
        int r23 = this.zzf;
        int r04 = zza(r03, r15, r23, Math.min(r15.length - r23, (this.zzb - this.zzj) - r23));
        if (r04 == 0) goto L31;
        if (r04 < (-1)) goto L31;
        if (r04 > this.zze.length) goto L31;
        if (r04 <= 0) goto L29;
        this.zzf += r04;
        zzad();
        if (this.zzf < r8) goto L24;
        return true;
    L24:
        if (zzi(r8) == true) goto L34;
        return false;
    L34:
        return true;
    L29:
        return false;
    L31:
        throw new IllegalStateException(String.valueOf(this.zzd.getClass()) + "#read(byte[]) returned invalid result: " + r04 + "\nThe InputStream implementation is buggy.");
    L33:
        throw new IllegalStateException(AbstractC0028w.o("refillBuffer() called when ", r8, " bytes were already available in buffer"));
    }

    private static long zza(InputStream r02, long r12) {
        return r02.skip(r12);
    L4:
        e = move-exception;
        e.zzk();
        throw e;
    }

    private final byte[] zza(int r52, boolean r6) {
        byte[] r62 = zzj(r52);
        if (r62 == null) goto L5;
        return r62;
    L5:
        int r63 = this.zzh;
        int r02 = this.zzf;
        int r12 = r02 - r63;
        this.zzj += r02;
        this.zzh = 0;
        this.zzf = 0;
        List<byte[]> r22 = zzf(r52 - r12);
        byte[] r53 = new byte[r52];
        System.arraycopy(this.zze, r63, r53, 0, r12);
        Iterator<byte[]> r64 = r22.iterator();
    L7:
        if (r64.hasNext() == false) goto L9;
        byte[] r23 = r64.next();
        System.arraycopy(r23, 0, r53, r12, r23.length);
        r12 = r12 + r23.length;
        goto L7
    L9:
        return r53;
    }
}
