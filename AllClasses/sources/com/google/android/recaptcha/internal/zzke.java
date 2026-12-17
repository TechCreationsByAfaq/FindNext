package com.google.android.recaptcha.internal;

import f5.f;

/* loaded from: classes.dex */
final class zzke extends zzkg {
    public zzke(String r22, String r32, Character r42) {
        zzkd r02 = new zzkd(r22, r32.toCharArray());
        super(r02, r42);
        if (zzkd.zze(r02).length != 64) goto L5;
        boolean r23 = true;
    L6:
        zzjf.zza(r23);
        return;
    L5:
        r23 = false;
        goto L6
    }

    @Override // com.google.android.recaptcha.internal.zzkg, com.google.android.recaptcha.internal.zzkh
    public final int zza(byte[] r8, CharSequence r9) {
        CharSequence r92 = zze(r9);
        if (this.zza.zzc(r92.length()) == false) goto L16;
        int r02 = 0;
        int r12 = 0;
    L6:
        if (r02 >= r92.length()) goto L14;
        int r42 = r12 + 1;
        int r22 = (this.zza.zzb(r92.charAt(r02)) << 18) | (this.zza.zzb(r92.charAt(r02 + 1)) << 12);
        r8[r12] = (byte) (r22 >>> 16);
        int r32 = r02 + 2;
        if (r32 < r92.length()) goto L9;
        r02 = r32;
        r12 = r42;
        goto L6
    L9:
        int r6 = r02 + 3;
        int r23 = r22 | (this.zza.zzb(r92.charAt(r32)) << 6);
        int r33 = r12 + 2;
        r8[r42] = (byte) ((r23 >>> 8) & 255);
        if (r6 < r92.length()) goto L11;
        r12 = r33;
        r02 = r6;
        goto L6
    L11:
        r02 = r02 + 4;
        r12 = r12 + 3;
        r8[r33] = (byte) ((r23 | this.zza.zzb(r92.charAt(r6))) & 255);
        goto L6
    L14:
        return r12;
    L16:
        throw new zzkf(f.q(r92.length(), "Invalid input length "));
    }

    @Override // com.google.android.recaptcha.internal.zzkg, com.google.android.recaptcha.internal.zzkh
    public final void zzb(Appendable r6, byte[] r7, int r8, int r9) {
        int r02 = 0;
        zzjf.zzd(0, r9, r7.length);
        int r82 = r9;
    L4:
        if (r82 < 3) goto L6;
        int r22 = r7[r02] & 255;
        int r12 = r7[r02 + 1] & 255;
        int r13 = ((r12 << 8) | (r22 << 16)) | (r7[r02 + 2] & 255);
        r6.append(this.zza.zza(r13 >>> 18));
        r6.append(this.zza.zza((r13 >>> 12) & 63));
        r6.append(this.zza.zza((r13 >>> 6) & 63));
        r6.append(this.zza.zza(r13 & 63));
        r02 = r02 + 3;
        r82 = r82 - 3;
        goto L4
    L6:
        if (r02 >= r9) goto L10;
        zzf(r6, r7, r02, r9 - r02);
        return;
    }
}
