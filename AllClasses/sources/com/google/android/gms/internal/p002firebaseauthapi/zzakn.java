package com.google.android.gms.internal.p002firebaseauthapi;

import A.AbstractC0028w;
import f5.f;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public abstract class zzakn extends zzajw {
    private static final Logger zzb = null;
    private static final boolean zzc = false;
    zzakp zza;

    public static class zza extends zzakn {
        private final byte[] zzb;
        private final int zzc;
        private int zzd;

        public zza(byte[] r32, int r42, int r52) {
            super(null);
            if (r32 == null) goto L11;
            if (((r32.length - r52) | r52) < 0) goto L8;
            this.zzb = r32;
            this.zzd = 0;
            this.zzc = r52;
            return;
        L8:
            Locale r02 = Locale.US;
            throw new IllegalArgumentException(AbstractC0028w.n("Array range is invalid. Buffer.length=", r32.length, r52, ", offset=0, length="));
        L11:
            throw new NullPointerException("buffer");
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakn
        public final int zza() {
            return this.zzc - this.zzd;
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakn
        public final void zzb(int r22, boolean r32) {
            zzj(r22, 0);
            zza(r32 ? 1 : 0);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakn
        public final void zzc() {
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakn
        public final void zzd(int r42, zzajv r52) {
            zzj(1, 3);
            zzk(2, r42);
            zzc(3, r52);
            zzj(1, 4);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakn
        public final void zzf(int r22, long r32) {
            zzj(r22, 1);
            zzf(r32);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakn
        public final void zzg(int r22, int r32) {
            zzj(r22, 5);
            zzj(r32);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakn
        public final void zzh(int r22, int r32) {
            zzj(r22, 0);
            zzk(r32);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakn
        public final void zzj(int r6) {
            int r02 = this.zzd;
            byte[] r22 = this.zzb;     // Catch: IndexOutOfBoundsException -> L6
            r22[r02] = (byte) r6;     // Catch: IndexOutOfBoundsException -> L6
            r22[r02 + 1] = (byte) (r6 >> 8);     // Catch: IndexOutOfBoundsException -> L6
            r22[r02 + 2] = (byte) (r6 >> 16);     // Catch: IndexOutOfBoundsException -> L6
            r22[r02 + 3] = r6 >> 24;     // Catch: IndexOutOfBoundsException -> L6
            this.zzd = r02 + 4;
            return;
        L6:
            e = move-exception;
            throw new zzd(r02, this.zzc, 4, e);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakn
        public final void zzk(int r32) {
            if (r32 < 0) goto L5;
            zzm(r32);
            return;
        L5:
            zzh(r32);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakn
        public final void zzm(int r52) {
            int r02 = this.zzd;
        L4:
            if ((r52 & (-128)) == 0) goto L5;
        L12:
            e = e;
        L19:
            throw new zzd(r02, this.zzc, 1, e);
        L15:
            int r22 = r02 + 1;
            this.zzb[r02] = (byte) (r52 | 128);     // Catch: IndexOutOfBoundsException -> L10
            r52 = r52 >>> 7;
            r02 = r22;
        L10:
            e = e;
            r02 = r22;
            goto L19
        L5:
            r22 = r02 + 1;
            this.zzb[r02] = (byte) r52;     // Catch: IndexOutOfBoundsException -> L10
            this.zzd = r22;
        }

        private final void zzc(byte[] r32, int r42, int r52) {
            System.arraycopy(r32, r42, this.zzb, this.zzd, r52);     // Catch: IndexOutOfBoundsException -> L5
            this.zzd += r52;
            return;
        L5:
            e = move-exception;
            throw new zzd(this.zzd, this.zzc, r52, e);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakn
        public final void zza(byte r52) {
            int r02 = this.zzd;
            int r22 = r02 + 1;
            this.zzb[r02] = r52;     // Catch: IndexOutOfBoundsException -> L8
            this.zzd = r22;
            return;
        L8:
            e = e;
            r02 = r22;
        L12:
            throw new zzd(r02, this.zzc, 1, e);
        L10:
            e = e;
            goto L12
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakn
        public final void zzb(byte[] r12, int r22, int r32) {
            zzm(r32);
            zzc(r12, 0, r32);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakn
        public final void zzf(long r7) {
            int r02 = this.zzd;
            byte[] r22 = this.zzb;     // Catch: IndexOutOfBoundsException -> L6
            r22[r02] = (byte) r7;     // Catch: IndexOutOfBoundsException -> L6
            r22[r02 + 1] = (byte) (r7 >> 8);     // Catch: IndexOutOfBoundsException -> L6
            r22[r02 + 2] = (byte) (r7 >> 16);     // Catch: IndexOutOfBoundsException -> L6
            r22[r02 + 3] = (byte) (r7 >> 24);     // Catch: IndexOutOfBoundsException -> L6
            r22[r02 + 4] = (byte) (r7 >> 32);     // Catch: IndexOutOfBoundsException -> L6
            r22[r02 + 5] = (byte) (r7 >> 40);     // Catch: IndexOutOfBoundsException -> L6
            r22[r02 + 6] = (byte) (r7 >> 48);     // Catch: IndexOutOfBoundsException -> L6
            r22[r02 + 7] = (byte) (r7 >> 56);     // Catch: IndexOutOfBoundsException -> L6
            this.zzd = r02 + 8;
            return;
        L6:
            e = move-exception;
            throw new zzd(r02, this.zzc, 8, e);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakn
        public final void zzh(int r22, long r32) {
            zzj(r22, 0);
            zzh(r32);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakn
        public final void zzk(int r22, int r32) {
            zzj(r22, 0);
            zzm(r32);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakn
        public final void zzb(zzajv r22) {
            zzm(r22.zzb());
            r22.zza(this);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakn
        public final void zzc(int r22, zzajv r32) {
            zzj(r22, 2);
            zzb(r32);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakn
        public final void zzh(long r11) {
            int r02 = this.zzd;
            if (zzakn.zzd() == false) goto L11;
            if (zza() < 10) goto L11;
        L7:
            if ((r11 & (-128)) == 0) goto L8;
            zzanz.zza(this.zzb, r02, (byte) (((int) r11) | 128));
            r11 = r11 >>> 7;
            r02 = r02 + 1;
            goto L7
        L8:
            int r22 = r02 + 1;
            zzanz.zza(this.zzb, r02, (byte) r11);
        L15:
            this.zzd = r22;
            return;
        L11:
            if ((r11 & (-128)) == 0) goto L12;
        L19:
            e = e;
        L28:
            throw new zzd(r02, this.zzc, 1, e);
        L22:
            int r7 = r02 + 1;
            this.zzb[r02] = (byte) (((int) r11) | 128);     // Catch: IndexOutOfBoundsException -> L25
            r11 = r11 >>> 7;
            r02 = r7;
        L25:
            e = e;
            r02 = r7;
            goto L28
        L12:
            r22 = r02 + 1;
            this.zzb[r02] = (byte) r11;     // Catch: IndexOutOfBoundsException -> L17
        L17:
            e = e;
            r02 = r22;
            goto L28
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajw
        public final void zza(byte[] r12, int r22, int r32) {
            zzc(r12, r22, r32);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakn
        public final void zzb(zzamm r22) {
            zzm(r22.zzl());
            r22.zza(this);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakn
        public final void zzj(int r12, int r22) {
            zzm((r12 << 3) | r22);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakn
        public final void zzb(int r42, zzamm r52) {
            zzj(1, 3);
            zzk(2, r42);
            zzj(3, 2);
            zzb(r52);
            zzj(1, 4);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakn
        public final void zzb(int r22, String r32) {
            zzj(r22, 2);
            zzb(r32);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakn
        public final void zzb(String r6) {
            int r02 = this.zzd;
            int r12 = zzakn.zzi(r6.length() * 3);     // Catch: IndexOutOfBoundsException -> L7 zzaod -> L9
            int r22 = zzakn.zzi(r6.length());     // Catch: IndexOutOfBoundsException -> L7 zzaod -> L9
            if (r22 != r12) goto L11;
            int r13 = r02 + r22;     // Catch: IndexOutOfBoundsException -> L7 zzaod -> L9
            this.zzd = r13;     // Catch: IndexOutOfBoundsException -> L7 zzaod -> L9
            int r14 = zzaoa.zza(r6, this.zzb, r13, zza());     // Catch: IndexOutOfBoundsException -> L7 zzaod -> L9
            this.zzd = r02;     // Catch: IndexOutOfBoundsException -> L7 zzaod -> L9
            zzm((r14 - r02) - r22);     // Catch: IndexOutOfBoundsException -> L7 zzaod -> L9
            this.zzd = r14;     // Catch: IndexOutOfBoundsException -> L7 zzaod -> L9
            return;
        L11:
            zzm(zzaoa.zza(r6));     // Catch: IndexOutOfBoundsException -> L7 zzaod -> L9
            this.zzd = zzaoa.zza(r6, this.zzb, this.zzd, zza());     // Catch: IndexOutOfBoundsException -> L7 zzaod -> L9
            return;
        L9:
            e = move-exception;
            this.zzd = r02;
            zza(r6, e);
            return;
        L7:
            e = move-exception;
            throw new zzd(e);
        }
    }

    public static abstract class zzb extends zzakn {
        final byte[] zzb;
        final int zzc;
        int zzd;
        int zze;

        public zzb(int r22) {
            super(null);
            if (r22 < 0) goto L7;
            byte[] r23 = new byte[Math.max(r22, 20)];
            this.zzb = r23;
            this.zzc = r23.length;
            return;
        L7:
            throw new IllegalArgumentException("bufferSize must be >= 0");
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakn
        public final int zza() {
            throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array or ByteBuffer.");
        }

        public final void zzb(byte r32) {
            int r02 = this.zzd;
            this.zzb[r02] = r32;
            this.zzd = r02 + 1;
            this.zze++;
        }

        public final void zzi(long r8) {
            int r02 = this.zzd;
            byte[] r12 = this.zzb;
            r12[r02] = (byte) r8;
            r12[r02 + 1] = (byte) (r8 >> 8);
            r12[r02 + 2] = (byte) (r8 >> 16);
            r12[r02 + 3] = (byte) (r8 >> 24);
            r12[r02 + 4] = (byte) (r8 >> 32);
            r12[r02 + 5] = (byte) (r8 >> 40);
            r12[r02 + 6] = (byte) (r8 >> 48);
            r12[r02 + 7] = (byte) (r8 >> 56);
            this.zzd = r02 + 8;
            this.zze += 8;
        }

        public final void zzj(long r12) {
            if (zzakn.zzd() == false) goto L11;
            long r6 = this.zzd;
        L6:
            if ((r12 & (-128)) == 0) goto L7;
            byte[] r02 = this.zzb;
            int r8 = this.zzd;
            this.zzd = r8 + 1;
            zzanz.zza(r02, r8, (byte) (((int) r12) | 128));
            r12 = r12 >>> 7;
            goto L6
        L7:
            byte[] r03 = this.zzb;
            int r13 = this.zzd;
            this.zzd = r13 + 1;
            zzanz.zza(r03, r13, (byte) r12);
            this.zze += (int) (this.zzd - r6);
            return;
        L11:
            if ((r12 & (-128)) == 0) goto L12;
            byte[] r04 = this.zzb;
            int r62 = this.zzd;
            this.zzd = r62 + 1;
            r04[r62] = (byte) (((int) r12) | 128);
            this.zze++;
            r12 = r12 >>> 7;
            goto L11
        L12:
            byte[] r05 = this.zzb;
            int r14 = this.zzd;
            this.zzd = r14 + 1;
            r05[r14] = (byte) r12;
            this.zze++;
        }

        public final void zzl(int r12, int r22) {
            zzo((r12 << 3) | r22);
        }

        public final void zzn(int r6) {
            int r02 = this.zzd;
            byte[] r12 = this.zzb;
            r12[r02] = (byte) r6;
            r12[r02 + 1] = (byte) (r6 >> 8);
            r12[r02 + 2] = (byte) (r6 >> 16);
            r12[r02 + 3] = r6 >> 24;
            this.zzd = r02 + 4;
            this.zze += 4;
        }

        public final void zzo(int r7) {
            if (zzakn.zzd() == false) goto L11;
            long r02 = this.zzd;
        L6:
            if ((r7 & (-128)) == 0) goto L7;
            byte[] r22 = this.zzb;
            int r32 = this.zzd;
            this.zzd = r32 + 1;
            zzanz.zza(r22, r32, (byte) (r7 | 128));
            r7 = r7 >>> 7;
            goto L6
        L7:
            byte[] r23 = this.zzb;
            int r33 = this.zzd;
            this.zzd = r33 + 1;
            zzanz.zza(r23, r33, (byte) r7);
            this.zze += (int) (this.zzd - r02);
            return;
        L11:
            if ((r7 & (-128)) == 0) goto L12;
            byte[] r03 = this.zzb;
            int r12 = this.zzd;
            this.zzd = r12 + 1;
            r03[r12] = (byte) (r7 | 128);
            this.zze++;
            r7 = r7 >>> 7;
            goto L11
        L12:
            byte[] r04 = this.zzb;
            int r13 = this.zzd;
            this.zzd = r13 + 1;
            r04[r13] = (byte) r7;
            this.zze++;
        }
    }

    public static final class zzc extends zzb {
        private final OutputStream zzf;

        public zzc(OutputStream r12, int r22) {
            super(r22);
            if (r12 == null) goto L7;
            this.zzf = r12;
            return;
        L7:
            throw new NullPointerException("out");
        }

        private final void zze() {
            this.zzf.write(this.zzb, 0, this.zzd);
            this.zzd = 0;
        }

        private final void zzp(int r32) {
            if ((this.zzc - this.zzd) >= r32) goto L6;
            zze();
            return;
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakn
        public final void zza(byte r32) {
            if (this.zzd != this.zzc) goto L5;
            zze();
        L5:
            zzb(r32);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakn
        public final void zzb(int r22, boolean r32) {
            zzp(11);
            zzl(r22, 0);
            zzb(r32 ? 1 : 0);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakn
        public final void zzc() {
            if (this.zzd <= 0) goto L6;
            zze();
            return;
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakn
        public final void zzd(int r42, zzajv r52) {
            zzj(1, 3);
            zzk(2, r42);
            zzc(3, r52);
            zzj(1, 4);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakn
        public final void zzf(int r22, long r32) {
            zzp(18);
            zzl(r22, 1);
            zzi(r32);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakn
        public final void zzg(int r22, int r32) {
            zzp(14);
            zzl(r22, 5);
            zzn(r32);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakn
        public final void zzh(int r22, int r32) {
            zzp(20);
            zzl(r22, 0);
            if (r32 < 0) goto L6;
            zzo(r32);
            return;
        L6:
            zzj(r32);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakn
        public final void zzj(int r22) {
            zzp(4);
            zzn(r22);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakn
        public final void zzk(int r32) {
            if (r32 < 0) goto L5;
            zzm(r32);
            return;
        L5:
            zzh(r32);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakn
        public final void zzm(int r22) {
            zzp(5);
            zzo(r22);
        }

        private final void zzc(byte[] r42, int r52, int r6) {
            int r02 = this.zzc;
            int r12 = this.zzd;
            if ((r02 - r12) < r6) goto L5;
            System.arraycopy(r42, r52, this.zzb, r12, r6);
            this.zzd += r6;
        L9:
            this.zze += r6;
            return;
        L5:
            int r03 = r02 - r12;
            System.arraycopy(r42, r52, this.zzb, r12, r03);
            int r53 = r52 + r03;
            r6 = r6 - r03;
            this.zzd = this.zzc;
            this.zze += r03;
            zze();
            if (r6 > this.zzc) goto L8;
            System.arraycopy(r42, r53, this.zzb, 0, r6);
            this.zzd = r6;
            goto L9
        L8:
            this.zzf.write(r42, r53, r6);
            goto L9
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakn
        public final void zzj(int r12, int r22) {
            zzm((r12 << 3) | r22);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakn
        public final void zzk(int r22, int r32) {
            zzp(20);
            zzl(r22, 0);
            zzo(r32);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajw
        public final void zza(byte[] r12, int r22, int r32) {
            zzc(r12, r22, r32);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakn
        public final void zzb(byte[] r12, int r22, int r32) {
            zzm(r32);
            zzc(r12, 0, r32);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakn
        public final void zzf(long r22) {
            zzp(8);
            zzi(r22);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakn
        public final void zzh(int r22, long r32) {
            zzp(20);
            zzl(r22, 0);
            zzj(r32);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakn
        public final void zzb(zzajv r22) {
            zzm(r22.zzb());
            r22.zza(this);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakn
        public final void zzb(zzamm r22) {
            zzm(r22.zzl());
            r22.zza(this);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakn
        public final void zzh(long r22) {
            zzp(10);
            zzj(r22);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakn
        public final void zzb(int r42, zzamm r52) {
            zzj(1, 3);
            zzk(2, r42);
            zzj(3, 2);
            zzb(r52);
            zzj(1, 4);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakn
        public final void zzb(int r22, String r32) {
            zzj(r22, 2);
            zzb(r32);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakn
        public final void zzc(int r22, zzajv r32) {
            zzj(r22, 2);
            zzb(r32);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakn
        public final void zzb(String r6) {
            int r02 = r6.length() * 3;     // Catch: zzaod -> L6
            int r12 = zzakn.zzi(r02);     // Catch: zzaod -> L6
            int r22 = r12 + r02;     // Catch: zzaod -> L6
            int r32 = this.zzc;     // Catch: zzaod -> L6
            if (r22 <= r32) goto L9;
            byte[] r13 = new byte[r02];     // Catch: zzaod -> L6
            int r03 = zzaoa.zza(r6, r13, 0, r02);     // Catch: zzaod -> L6
            zzm(r03);     // Catch: zzaod -> L6
            zza(r13, 0, r03);     // Catch: zzaod -> L6
            return;
        L9:
            if (r22 <= (r32 - this.zzd)) goto L11;
            zze();     // Catch: zzaod -> L6
        L11:
            int r04 = zzakn.zzi(r6.length());     // Catch: zzaod -> L6
            int r23 = this.zzd;     // Catch: zzaod -> L6
            if (r04 != r12) goto L19;
            int r14 = r23 + r04;
            this.zzd = r14;     // Catch: ArrayIndexOutOfBoundsException -> L15 zzaod -> L17
            int r15 = zzaoa.zza(r6, this.zzb, r14, this.zzc - r14);     // Catch: ArrayIndexOutOfBoundsException -> L15 zzaod -> L17
            this.zzd = r23;     // Catch: ArrayIndexOutOfBoundsException -> L15 zzaod -> L17
            int r33 = (r15 - r23) - r04;     // Catch: ArrayIndexOutOfBoundsException -> L15 zzaod -> L17
            zzo(r33);     // Catch: ArrayIndexOutOfBoundsException -> L15 zzaod -> L17
            this.zzd = r15;     // Catch: ArrayIndexOutOfBoundsException -> L15 zzaod -> L17
        L20:
            this.zze += r33;
            return;
        L19:
            r33 = zzaoa.zza(r6);     // Catch: ArrayIndexOutOfBoundsException -> L15 zzaod -> L17
            zzo(r33);     // Catch: ArrayIndexOutOfBoundsException -> L15 zzaod -> L17
            this.zzd = zzaoa.zza(r6, this.zzb, this.zzd, r33);     // Catch: ArrayIndexOutOfBoundsException -> L15 zzaod -> L17
        L17:
            e = move-exception;
            this.zze -= this.zzd - r23;
            this.zzd = r23;     // Catch: zzaod -> L6
            throw e;     // Catch: zzaod -> L6
        L15:
            e = move-exception;
            throw new zzd(e);     // Catch: zzaod -> L6
        L6:
            e = move-exception;
            zza(r6, e);
        }
    }

    public static class zzd extends IOException {
        public zzd() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }

        public zzd(Throwable r22) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", r22);
        }

        private zzd(String r22, Throwable r32) {
            super(f.r("CodedOutputStream was writing to a flat byte array and ran out of space.: ", r22), r32);
        }

        public zzd(int r8, int r9, int r10, Throwable r11) {
            this(r8, r9, r10, r11);
        }

        private zzd(long r32, long r52, int r7, Throwable r8) {
            Locale r02 = Locale.US;
            this("Pos: " + r32 + ", limit: " + r52 + ", len: " + r7, r8);
        }
    }

    static {
        zzb = Logger.getLogger(zzakn.class.getName());
        zzc = zzanz.zzc();
    }

    public /* synthetic */ zzakn(zzakq r12) {
        this();
    }

    public static int zza(double r02) {
        return 8;
    }

    public static int zzb(int r02) {
        return 4;
    }

    public static int zzc(long r02) {
        return 8;
    }

    public static /* bridge */ /* synthetic */ boolean zzd() {
        return zzc;
    }

    public static int zze(int r12) {
        if (r12 <= 4096) goto L5;
        return 4096;
    L5:
        return r12;
    }

    public static int zzf(int r02) {
        return 4;
    }

    public static int zzg(int r02) {
        return zzi(zzn(r02));
    }

    public static int zzh(int r02) {
        return zzi(r02 << 3);
    }

    private static long zzi(long r32) {
        long r02 = r32 << 1;
        return (r32 >> 63) ^ r02;
    }

    private static int zzn(int r12) {
        int r02 = r12 << 1;
        return (r12 >> 31) ^ r02;
    }

    public abstract int zza();

    public abstract void zza(byte r12);

    public abstract void zzb(int r12, zzamm r22);

    public abstract void zzb(int r12, String r22);

    public abstract void zzb(int r12, boolean r22);

    public abstract void zzb(zzajv r12);

    public abstract void zzb(zzamm r12);

    public abstract void zzb(String r12);

    public abstract void zzb(byte[] r12, int r22, int r32);

    public abstract void zzc();

    public abstract void zzc(int r12, zzajv r22);

    public abstract void zzd(int r12, zzajv r22);

    public abstract void zzf(int r12, long r22);

    public abstract void zzf(long r12);

    public abstract void zzg(int r12, int r22);

    public abstract void zzh(int r12, int r22);

    public abstract void zzh(int r12, long r22);

    public abstract void zzh(long r12);

    public abstract void zzj(int r12);

    public abstract void zzj(int r12, int r22);

    public abstract void zzk(int r12);

    public abstract void zzk(int r12, int r22);

    public final void zzl(int r12) {
        zzm(zzn(r12));
    }

    public abstract void zzm(int r12);

    private zzakn() {
    }

    public static int zza(float r02) {
        return 4;
    }

    public static int zzb(int r02, int r12) {
        return zzi(r02 << 3) + 4;
    }

    public static int zzc(int r22, int r32) {
        return zze(r32) + zzi(r22 << 3);
    }

    public static int zzd(int r12) {
        return zzi(r12) + r12;
    }

    public static int zze(int r02, int r12) {
        int r03 = zzi(r02 << 3);
        return zzi(zzn(r12)) + r03;
    }

    public static int zzf(int r02, int r12) {
        int r03 = zzi(r02 << 3);
        return zzi(r12) + r03;
    }

    public static int zzi(int r02) {
        return (352 - (Integer.numberOfLeadingZeros(r02) * 9)) >>> 6;
    }

    public final void zzg(int r12, long r22) {
        zzh(r12, zzi(r22));
    }

    public static int zza(long r02) {
        return 8;
    }

    public static int zzb(int r02, long r12) {
        int r03 = zzi(r02 << 3);
        return zze(r12) + r03;
    }

    public static int zzd(int r02, int r12) {
        return zzi(r02 << 3) + 4;
    }

    public final void zzg(long r12) {
        zzh(zzi(r12));
    }

    public final void zzi(int r12, int r22) {
        zzk(r12, zzn(r22));
    }

    public static int zza(boolean r02) {
        return 1;
    }

    public static int zzc(int r22) {
        return zze(r22);
    }

    public static int zzd(int r02, long r12) {
        int r03 = zzi(r02 << 3);
        return zze(zzi(r12)) + r03;
    }

    public static int zze(int r02, long r12) {
        int r03 = zzi(r02 << 3);
        return zze(r12) + r03;
    }

    public static int zza(int r02, boolean r12) {
        return zzi(r02 << 3) + 1;
    }

    public static int zzb(long r02) {
        return zze(r02);
    }

    public static int zzc(int r02, long r12) {
        return zzi(r02 << 3) + 8;
    }

    public static int zza(byte[] r12) {
        int r13 = r12.length;
        return zzi(r13) + r13;
    }

    public static int zzb(int r12, zzalu r22) {
        int r13 = zzi(r12 << 3);
        int r23 = r22.zza();
        return (zzi(r23) + r23) + r13;
    }

    public static int zzd(long r02) {
        return zze(zzi(r02));
    }

    public static int zze(long r02) {
        return (640 - (Long.numberOfLeadingZeros(r02) * 9)) >>> 6;
    }

    public static int zza(int r12, zzajv r22) {
        int r13 = zzi(r12 << 3);
        int r23 = r22.zzb();
        return (zzi(r23) + r23) + r13;
    }

    public static int zzb(int r22, zzajv r32) {
        int r02 = zzi(8) << 1;
        int r23 = zzf(2, r22) + r02;
        return zza(3, r32) + r23;
    }

    public static int zza(zzajv r12) {
        int r13 = r12.zzb();
        return zzi(r13) + r13;
    }

    public static zzakn zzb(byte[] r32) {
        return new zza(r32, 0, r32.length);
    }

    public static int zza(int r02, double r12) {
        return zzi(r02 << 3) + 8;
    }

    public static int zza(int r22, int r32) {
        return zze(r32) + zzi(r22 << 3);
    }

    public final void zzb() {
        if (zza() != 0) goto L6;
        return;
    L6:
        throw new IllegalStateException("Did not write as much data as expected.");
    }

    public static int zza(int r22) {
        return zze(r22);
    }

    public final void zzb(boolean r12) {
        zza(r12 ? 1 : 0);
    }

    public static int zza(int r02, long r12) {
        return zzi(r02 << 3) + 8;
    }

    public final void zzb(int r12, double r22) {
        zzf(r12, Double.doubleToRawLongBits(r22));
    }

    public static int zza(int r02, float r12) {
        return zzi(r02 << 3) + 4;
    }

    public final void zzb(double r12) {
        zzf(Double.doubleToRawLongBits(r12));
    }

    public static int zza(int r22, zzalu r32) {
        int r02 = zzi(8) << 1;
        int r23 = zzf(2, r22) + r02;
        return zzb(3, r32) + r23;
    }

    public final void zzb(int r12, float r22) {
        zzg(r12, Float.floatToRawIntBits(r22));
    }

    public final void zzb(float r12) {
        zzj(Float.floatToRawIntBits(r12));
    }

    public static int zza(zzalu r12) {
        int r13 = r12.zza();
        return zzi(r13) + r13;
    }

    public static int zza(int r22, zzamm r32) {
        int r02 = zzi(8) << 1;
        int r23 = zzf(2, r22) + r02;
        int r03 = zzi(24);
        return (zza(r32) + r03) + r23;
    }

    public static int zza(zzamm r12) {
        int r13 = r12.zzl();
        return zzi(r13) + r13;
    }

    public static int zza(int r02, String r12) {
        int r03 = zzi(r02 << 3);
        return zza(r12) + r03;
    }

    public static int zza(String r12) {
        int r13 = zzaoa.zza(r12);     // Catch: zzaod -> L4
    L6:
        return zzi(r13) + r13;
    L4:
        r13 = r12.getBytes(zzalh.zza).length;
        goto L6
    }

    public static zzakn zza(OutputStream r12, int r22) {
        return new zzc(r12, r22);
    }

    public final void zza(String r7, zzaod r8) {
        zzb.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", r8);
        byte[] r72 = r7.getBytes(zzalh.zza);
        zzm(r72.length);     // Catch: IndexOutOfBoundsException -> L5
        zza(r72, 0, r72.length);     // Catch: IndexOutOfBoundsException -> L5
        return;
    L5:
        e = move-exception;
        throw new zzd(e);
    }
}
