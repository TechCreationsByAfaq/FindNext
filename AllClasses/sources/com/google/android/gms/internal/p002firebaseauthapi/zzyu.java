package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.api.f;
import com.google.android.gms.internal.p002firebaseauthapi.zziv;
import java.security.GeneralSecurityException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes.dex */
public final class zzyu implements zzaaa {
    private static final zziv.zza zza = null;
    private static final ThreadLocal<Cipher> zzb = null;
    private final SecretKeySpec zzc;
    private final int zzd;
    private final int zze;

    static {
        zza = zziv.zza.zzb;
        zzb = new zzyt();
    }

    public zzyu(byte[] r32, int r42) {
        if (zza.zza() == false) goto L12;
        zzaai.zza(r32.length);
        this.zzc = new SecretKeySpec(r32, "AES");
        int r33 = zzb.get().getBlockSize();
        this.zze = r33;
        if (r42 < 12) goto L10;
        if (r42 > r33) goto L10;
        this.zzd = r42;
        return;
    L10:
        throw new GeneralSecurityException("invalid IV size");
    L12:
        throw new GeneralSecurityException("Can not use AES-CTR in FIPS-mode, as BoringCrypto module is not available.");
    }

    private final void zza(byte[] r8, int r9, int r10, byte[] r11, int r12, byte[] r13, boolean r14) {
        Cipher r15 = zzb.get();
        byte[] r02 = new byte[this.zze];
        System.arraycopy(r13, 0, r02, 0, this.zzd);
        IvParameterSpec r132 = new IvParameterSpec(r02);
        if (r14 == false) goto L5;
        r15.init(1, this.zzc, r132);
    L7:
        if (r15.doFinal(r8, r9, r10, r11, r12) != r10) goto L10;
        return;
    L10:
        throw new GeneralSecurityException("stored output's length does not match input's length");
    L5:
        r15.init(2, this.zzc, r132);
        goto L7
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaaa
    public final byte[] zzb(byte[] r11) {
        int r02 = r11.length;
        int r12 = this.zzd;
        if (r02 > (f.API_PRIORITY_OTHER - r12)) goto L7;
        byte[] r03 = new byte[r11.length + r12];
        byte[] r8 = zzqd.zza(r12);
        System.arraycopy(r8, 0, r03, 0, this.zzd);
        zza(r11, 0, r11.length, r03, this.zzd, r8, true);
        return r03;
    L7:
        throw new GeneralSecurityException(f5.f.q(f.API_PRIORITY_OTHER - this.zzd, "plaintext length can not exceed "));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaaa
    public final byte[] zza(byte[] r11) {
        int r02 = r11.length;
        int r12 = this.zzd;
        if (r02 < r12) goto L7;
        byte[] r8 = new byte[r12];
        System.arraycopy(r11, 0, r8, 0, r12);
        int r03 = r11.length;
        int r42 = this.zzd;
        byte[] r04 = new byte[r03 - r42];
        zza(r11, r42, r11.length - r42, r04, 0, r8, false);
        return r04;
    L7:
        throw new GeneralSecurityException("ciphertext too short");
    }
}
