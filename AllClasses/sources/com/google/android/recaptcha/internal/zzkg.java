package com.google.android.recaptcha.internal;

import f5.f;
import java.math.RoundingMode;
import java.util.Objects;

/* loaded from: classes.dex */
class zzkg extends zzkh {
    final zzkd zza;
    final Character zzb;

    public zzkg(zzkd r32, Character r42) {
        this.zza = r32;
        if (r42 != null) goto L5;
    L9:
        this.zzb = r42;
        return;
    L5:
        if (r32.zzd('=') == false) goto L9;
        throw new IllegalArgumentException(zzji.zza("Padding character %s was already in alphabet", new Object[]{r42}));
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof zzkg) == false) goto L10;
        zzkg r43 = (zzkg) r42;
        if (this.zza.equals(r43.zza) == false) goto L10;
        if (Objects.equals(this.zzb, r43.zzb) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public final int hashCode() {
        Character r02 = this.zzb;
        int r12 = this.zza.hashCode();
        return Objects.hashCode(r02) ^ r12;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("BaseEncoding.");
        r02.append(this.zza);
        if ((8 % this.zza.zzb) == 0) goto L9;
        if (this.zzb != null) goto L7;
        r02.append(".omitPadding()");
        goto L9
    L7:
        r02.append(".withPadChar('");
        r02.append(this.zzb);
        r02.append("')");
    L9:
        return r02.toString();
    }

    @Override // com.google.android.recaptcha.internal.zzkh
    public int zza(byte[] r14, CharSequence r15) {
        CharSequence r152 = zze(r15);
        if (this.zza.zzc(r152.length()) == false) goto L21;
        int r12 = 0;
        int r22 = 0;
    L6:
        if (r12 >= r152.length()) goto L19;
        long r32 = 0;
        int r52 = 0;
        int r6 = 0;
    L8:
        zzkd r7 = this.zza;
        if (r52 >= r7.zzc) goto L14;
        r32 = r32 << r7.zzb;
        if ((r12 + r52) >= r152.length()) goto L13;
        r32 = r32 | this.zza.zzb(r152.charAt(r6 + r12));
        r6 = r6 + 1;
    L13:
        r52 = r52 + 1;
        goto L8
    L14:
        int r53 = r7.zzd;
        int r62 = r6 * r7.zzb;
        int r72 = (r53 - 1) * 8;
    L16:
        if (r72 < ((r53 * 8) - r62)) goto L18;
        r14[r22] = (byte) ((r32 >>> r72) & 255);
        r72 = r72 - 8;
        r22 = r22 + 1;
        goto L16
    L18:
        r12 = r12 + this.zza.zzc;
        goto L6
    L19:
        return r22;
    L21:
        throw new zzkf(f.q(r152.length(), "Invalid input length "));
    }

    @Override // com.google.android.recaptcha.internal.zzkh
    public void zzb(Appendable r32, byte[] r42, int r52, int r6) {
        int r02 = 0;
        zzjf.zzd(0, r6, r42.length);
    L3:
        if (r02 >= r6) goto L5;
        zzf(r32, r42, r02, Math.min(this.zza.zzd, r6 - r02));
        r02 = r02 + this.zza.zzd;
        goto L3
    }

    @Override // com.google.android.recaptcha.internal.zzkh
    public final int zzc(int r52) {
        return (int) (((this.zza.zzb * r52) + 7) / 8);
    }

    @Override // com.google.android.recaptcha.internal.zzkh
    public final int zzd(int r42) {
        zzkd r02 = this.zza;
        int r43 = zzkj.zza(r42, r02.zzd, RoundingMode.CEILING);
        return r02.zzc * r43;
    }

    @Override // com.google.android.recaptcha.internal.zzkh
    public final CharSequence zze(CharSequence r42) {
        r42.getClass();
        if (this.zzb != null) goto L5;
        return r42;
    L5:
        int r02 = r42.length();
    L6:
        r02 = r02 - 1;
        if (r02 < 0) goto L11;
        if (r42.charAt(r02) == '=') goto L6;
    L11:
        return r42.subSequence(0, r02 + 1);
    }

    public final void zzf(Appendable r8, byte[] r9, int r10, int r11) {
        zzjf.zzd(r10, r10 + r11, r9.length);
        int r12 = 0;
        if (r11 > this.zza.zzd) goto L5;
        boolean r02 = true;
    L6:
        zzjf.zza(r02);
        long r22 = 0;
        int r03 = 0;
    L8:
        if (r03 >= r11) goto L10;
        r22 = (r22 | (r9[r10 + r03] & 255)) << 8;
        r03 = r03 + 1;
        goto L8
    L10:
        int r92 = (r11 + 1) * 8;
        zzkd r102 = this.zza;
    L12:
        if (r12 >= (r11 * 8)) goto L15;
        long r52 = r22 >>> ((r92 - r102.zzb) - r12);
        zzkd r04 = this.zza;
        r8.append(r04.zza(((int) r52) & r04.zza));
        r12 = r12 + this.zza.zzb;
        goto L12
    L15:
        if (this.zzb != null) goto L17;
        return;
    L17:
        if (r12 >= (this.zza.zzd * 8)) goto L23;
        this.zzb.getClass();
        r8.append('=');
        r12 = r12 + this.zza.zzb;
        goto L17
    L23:
        return;
    L5:
        r02 = false;
        goto L6
    }

    public zzkg(String r22, String r32, Character r42) {
        this(new zzkd(r22, r32.toCharArray()), r42);
    }
}
