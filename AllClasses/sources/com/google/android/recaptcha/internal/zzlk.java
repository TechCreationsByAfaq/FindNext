package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
final class zzlk extends zzln {
    private final byte[] zzb;
    private final int zzc;
    private int zzd;

    public zzlk(byte[] r42, int r52, int r6) {
        super(null);
        int r53 = r42.length;
        if (((r53 - r6) | r6) < 0) goto L7;
        this.zzb = r42;
        this.zzd = 0;
        this.zzc = r6;
        return;
    L7:
        throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", new Object[]{Integer.valueOf(r53), 0, Integer.valueOf(r6)}));
    }

    @Override // com.google.android.recaptcha.internal.zzln
    public final int zza() {
        return this.zzc - this.zzd;
    }

    @Override // com.google.android.recaptcha.internal.zzln
    public final void zzb(byte r8) {
        byte[] r12 = this.zzb;     // Catch: IndexOutOfBoundsException -> L5
        int r22 = this.zzd;     // Catch: IndexOutOfBoundsException -> L5
        this.zzd = r22 + 1;     // Catch: IndexOutOfBoundsException -> L5
        r12[r22] = r8;     // Catch: IndexOutOfBoundsException -> L5
        return;
    L5:
        e = move-exception;
        throw new zzll(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.zzd), Integer.valueOf(this.zzc), 1}), e);
    }

    public final void zzc(byte[] r52, int r6, int r7) {
        System.arraycopy(r52, 0, this.zzb, this.zzd, r7);     // Catch: IndexOutOfBoundsException -> L5
        this.zzd += r7;
        return;
    L5:
        e = move-exception;
        throw new zzll(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.zzd), Integer.valueOf(this.zzc), Integer.valueOf(r7)}), e);
    }

    @Override // com.google.android.recaptcha.internal.zzln
    public final void zzd(int r12, boolean r22) {
        zzt(r12 << 3);
        zzb(r22 ? 1 : 0);
    }

    @Override // com.google.android.recaptcha.internal.zzln
    public final void zze(int r12, zzle r22) {
        zzt((r12 << 3) | 2);
        zzt(r22.zzd());
        r22.zzh(this);
    }

    @Override // com.google.android.recaptcha.internal.zzln
    public final void zzf(int r12, int r22) {
        zzt((r12 << 3) | 5);
        zzg(r22);
    }

    @Override // com.google.android.recaptcha.internal.zzln
    public final void zzg(int r9) {
        byte[] r32 = this.zzb;     // Catch: IndexOutOfBoundsException -> L5
        int r42 = this.zzd;     // Catch: IndexOutOfBoundsException -> L5
        int r52 = r42 + 1;     // Catch: IndexOutOfBoundsException -> L5
        this.zzd = r52;     // Catch: IndexOutOfBoundsException -> L5
        r32[r42] = (byte) (r9 & 255);     // Catch: IndexOutOfBoundsException -> L5
        int r6 = r42 + 2;     // Catch: IndexOutOfBoundsException -> L5
        this.zzd = r6;     // Catch: IndexOutOfBoundsException -> L5
        r32[r52] = (byte) ((r9 >> 8) & 255);     // Catch: IndexOutOfBoundsException -> L5
        int r53 = r42 + 3;     // Catch: IndexOutOfBoundsException -> L5
        this.zzd = r53;     // Catch: IndexOutOfBoundsException -> L5
        r32[r6] = (byte) ((r9 >> 16) & 255);     // Catch: IndexOutOfBoundsException -> L5
        this.zzd = r42 + 4;     // Catch: IndexOutOfBoundsException -> L5
        r32[r53] = (byte) ((r9 >> 24) & 255);     // Catch: IndexOutOfBoundsException -> L5
        return;
    L5:
        e = move-exception;
        throw new zzll(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.zzd), Integer.valueOf(this.zzc), 1}), e);
    }

    @Override // com.google.android.recaptcha.internal.zzln
    public final void zzh(int r12, long r22) {
        zzt((r12 << 3) | 1);
        zzi(r22);
    }

    @Override // com.google.android.recaptcha.internal.zzln
    public final void zzi(long r11) {
        byte[] r32 = this.zzb;     // Catch: IndexOutOfBoundsException -> L5
        int r42 = this.zzd;     // Catch: IndexOutOfBoundsException -> L5
        int r52 = r42 + 1;     // Catch: IndexOutOfBoundsException -> L5
        this.zzd = r52;     // Catch: IndexOutOfBoundsException -> L5
        r32[r42] = (byte) (((int) r11) & 255);     // Catch: IndexOutOfBoundsException -> L5
        int r6 = r42 + 2;     // Catch: IndexOutOfBoundsException -> L5
        this.zzd = r6;     // Catch: IndexOutOfBoundsException -> L5
        r32[r52] = (byte) (((int) (r11 >> 8)) & 255);     // Catch: IndexOutOfBoundsException -> L5
        int r53 = r42 + 3;     // Catch: IndexOutOfBoundsException -> L5
        this.zzd = r53;     // Catch: IndexOutOfBoundsException -> L5
        r32[r6] = (byte) (((int) (r11 >> 16)) & 255);     // Catch: IndexOutOfBoundsException -> L5
        int r62 = r42 + 4;     // Catch: IndexOutOfBoundsException -> L5
        this.zzd = r62;     // Catch: IndexOutOfBoundsException -> L5
        r32[r53] = (byte) (((int) (r11 >> 24)) & 255);     // Catch: IndexOutOfBoundsException -> L5
        int r54 = r42 + 5;     // Catch: IndexOutOfBoundsException -> L5
        this.zzd = r54;     // Catch: IndexOutOfBoundsException -> L5
        r32[r62] = (byte) (((int) (r11 >> 32)) & 255);     // Catch: IndexOutOfBoundsException -> L5
        int r63 = r42 + 6;     // Catch: IndexOutOfBoundsException -> L5
        this.zzd = r63;     // Catch: IndexOutOfBoundsException -> L5
        r32[r54] = (byte) (((int) (r11 >> 40)) & 255);     // Catch: IndexOutOfBoundsException -> L5
        int r55 = r42 + 7;     // Catch: IndexOutOfBoundsException -> L5
        this.zzd = r55;     // Catch: IndexOutOfBoundsException -> L5
        r32[r63] = (byte) (((int) (r11 >> 48)) & 255);     // Catch: IndexOutOfBoundsException -> L5
        this.zzd = r42 + 8;     // Catch: IndexOutOfBoundsException -> L5
        r32[r55] = (byte) (((int) (r11 >> 56)) & 255);     // Catch: IndexOutOfBoundsException -> L5
        return;
    L5:
        e = move-exception;
        throw new zzll(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.zzd), Integer.valueOf(this.zzc), 1}), e);
    }

    @Override // com.google.android.recaptcha.internal.zzln
    public final void zzj(int r12, int r22) {
        zzt(r12 << 3);
        zzk(r22);
    }

    @Override // com.google.android.recaptcha.internal.zzln
    public final void zzk(int r32) {
        if (r32 < 0) goto L5;
        zzt(r32);
        return;
    L5:
        zzv(r32);
    }

    @Override // com.google.android.recaptcha.internal.zzln
    public final void zzl(byte[] r12, int r22, int r32) {
        zzc(r12, 0, r32);
    }

    @Override // com.google.android.recaptcha.internal.zzln
    public final void zzm(int r12, zzoi r22, zzow r32) {
        zzt((r12 << 3) | 2);
        zzt(((zzko) r22).zza(r32));
        r32.zzj(r22, this.zza);
    }

    @Override // com.google.android.recaptcha.internal.zzln
    public final void zzn(int r22, zzoi r32) {
        zzt(11);
        zzs(2, r22);
        zzt(26);
        zzt(r32.zzo());
        r32.zze(this);
        zzt(12);
    }

    @Override // com.google.android.recaptcha.internal.zzln
    public final void zzo(int r22, zzle r32) {
        zzt(11);
        zzs(2, r22);
        zze(3, r32);
        zzt(12);
    }

    @Override // com.google.android.recaptcha.internal.zzln
    public final void zzp(int r12, String r22) {
        zzt((r12 << 3) | 2);
        zzq(r22);
    }

    public final void zzq(String r6) {
        int r02 = this.zzd;
        int r12 = zzln.zzA(r6.length() * 3);     // Catch: IndexOutOfBoundsException -> L7 zzpu -> L9
        int r22 = zzln.zzA(r6.length());     // Catch: IndexOutOfBoundsException -> L7 zzpu -> L9
        if (r22 != r12) goto L11;
        int r13 = r02 + r22;     // Catch: IndexOutOfBoundsException -> L7 zzpu -> L9
        this.zzd = r13;     // Catch: IndexOutOfBoundsException -> L7 zzpu -> L9
        int r14 = zzpv.zzb(r6, this.zzb, r13, this.zzc - r13);     // Catch: IndexOutOfBoundsException -> L7 zzpu -> L9
        this.zzd = r02;     // Catch: IndexOutOfBoundsException -> L7 zzpu -> L9
        zzt((r14 - r02) - r22);     // Catch: IndexOutOfBoundsException -> L7 zzpu -> L9
        this.zzd = r14;     // Catch: IndexOutOfBoundsException -> L7 zzpu -> L9
        return;
    L11:
        zzt(zzpv.zzc(r6));     // Catch: IndexOutOfBoundsException -> L7 zzpu -> L9
        byte[] r15 = this.zzb;     // Catch: IndexOutOfBoundsException -> L7 zzpu -> L9
        int r23 = this.zzd;     // Catch: IndexOutOfBoundsException -> L7 zzpu -> L9
        this.zzd = zzpv.zzb(r6, r15, r23, this.zzc - r23);     // Catch: IndexOutOfBoundsException -> L7 zzpu -> L9
        return;
    L9:
        e = move-exception;
        this.zzd = r02;
        zzD(r6, e);
        return;
    L7:
        e = move-exception;
        throw new zzll(e);
    }

    @Override // com.google.android.recaptcha.internal.zzln
    public final void zzr(int r12, int r22) {
        zzt((r12 << 3) | r22);
    }

    @Override // com.google.android.recaptcha.internal.zzln
    public final void zzs(int r12, int r22) {
        zzt(r12 << 3);
        zzt(r22);
    }

    @Override // com.google.android.recaptcha.internal.zzln
    public final void zzt(int r8) {
    L4:
        if ((r8 & (-128)) == 0) goto L5;
        byte[] r12 = this.zzb;     // Catch: IndexOutOfBoundsException -> L7
        int r22 = this.zzd;     // Catch: IndexOutOfBoundsException -> L7
        this.zzd = r22 + 1;     // Catch: IndexOutOfBoundsException -> L7
        r12[r22] = (byte) ((r8 | 128) & 255);     // Catch: IndexOutOfBoundsException -> L7
        r8 = r8 >>> 7;
    L7:
        e = move-exception;
        throw new zzll(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.zzd), Integer.valueOf(this.zzc), 1}), e);
    L5:
        byte[] r13 = this.zzb;     // Catch: IndexOutOfBoundsException -> L7
        int r23 = this.zzd;     // Catch: IndexOutOfBoundsException -> L7
        this.zzd = r23 + 1;     // Catch: IndexOutOfBoundsException -> L7
        r13[r23] = (byte) r8;     // Catch: IndexOutOfBoundsException -> L7
    }

    @Override // com.google.android.recaptcha.internal.zzln
    public final void zzu(int r12, long r22) {
        zzt(r12 << 3);
        zzv(r22);
    }

    @Override // com.google.android.recaptcha.internal.zzln
    public final void zzv(long r11) {
        if (zzln.zzE() == false) goto L12;
        if ((this.zzc - this.zzd) < 10) goto L12;
    L6:
        int r7 = (int) r11;
        if ((r11 & (-128)) == 0) goto L8;
        byte[] r12 = this.zzb;
        int r8 = this.zzd;
        this.zzd = r8 + 1;
        zzps.zzn(r12, r8, (byte) ((r7 | 128) & 255));
        r11 = r11 >>> 7;
        goto L6
    L8:
        byte[] r112 = this.zzb;
        int r122 = this.zzd;
        this.zzd = 1 + r122;
        zzps.zzn(r112, r122, (byte) r7);
        return;
    L12:
        if ((r11 & (-128)) == 0) goto L13;
        byte[] r13 = this.zzb;     // Catch: IndexOutOfBoundsException -> L15
        int r72 = this.zzd;     // Catch: IndexOutOfBoundsException -> L15
        this.zzd = r72 + 1;     // Catch: IndexOutOfBoundsException -> L15
        r13[r72] = (byte) ((((int) r11) | 128) & 255);     // Catch: IndexOutOfBoundsException -> L15
        r11 = r11 >>> 7;
    L15:
        e = move-exception;
        throw new zzll(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.zzd), Integer.valueOf(this.zzc), 1}), e);
    L13:
        byte[] r14 = this.zzb;     // Catch: IndexOutOfBoundsException -> L15
        int r22 = this.zzd;     // Catch: IndexOutOfBoundsException -> L15
        this.zzd = r22 + 1;     // Catch: IndexOutOfBoundsException -> L15
        r14[r22] = (byte) r11;     // Catch: IndexOutOfBoundsException -> L15
    }
}
