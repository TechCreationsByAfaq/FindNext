package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zziv;
import f5.f;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.AEADBadTagException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes.dex */
public final class zzyw implements zzba {
    private static final zziv.zza zza = null;
    private static final ThreadLocal<Cipher> zzb = null;
    private final byte[] zzc;
    private final zzsq zzd;
    private final SecretKeySpec zze;
    private final int zzf;

    static {
        zza = zziv.zza.zza;
        zzb = new zzyv();
    }

    private zzyw(byte[] r22, int r32, byte[] r42) {
        if (zza.zza() == false) goto L14;
        if (r32 != 12) goto L7;
    L11:
        this.zzf = r32;
        zzaai.zza(r22.length);
        this.zze = new SecretKeySpec(r22, "AES");
        this.zzd = zzzz.zza(zzso.zza(zzsr.zza(r22.length), zzaal.zza(r22, zzbf.zza())));
        this.zzc = r42;
        return;
    L7:
        if (r32 == 16) goto L11;
        throw new IllegalArgumentException("IV size should be either 12 or 16 bytes");
    L14:
        throw new GeneralSecurityException("Can not use AES-EAX in FIPS-mode.");
    }

    public static zzba zza(zzdl r32) {
        if (zza.zza() == false) goto L11;
        if (((zzdq) ((zzcy) r32.zza())).zzd() != 16) goto L9;
        return new zzyw(r32.zzf().zza(zzbf.zza()), ((zzdq) ((zzcy) r32.zza())).zzb(), r32.zzd().zzb());
    L9:
        throw new GeneralSecurityException(f.q(((zzdq) ((zzcy) r32.zza())).zzd(), "AesEaxJce only supports 16 byte tag size, not "));
    L11:
        throw new GeneralSecurityException("Can not use AES-EAX in FIPS-mode.");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzba
    public final byte[] zzb(byte[] r13, byte[] r14) {
        int r02 = r13.length;
        byte[] r12 = this.zzc;
        int r32 = com.google.android.gms.common.api.f.API_PRIORITY_OTHER - r12.length;
        int r22 = this.zzf;
        if (r02 > ((r32 - r22) - 16)) goto L12;
        byte[] r03 = Arrays.copyOf(r12, ((r12.length + r22) + r13.length) + 16);
        byte[] r15 = zzqd.zza(this.zzf);
        int r11 = 0;
        System.arraycopy(r15, 0, r03, this.zzc.length, this.zzf);
        byte[] r16 = zza(0, r15, 0, r15.length);
        if (r14 != null) goto L7;
        r14 = new byte[0];
    L7:
        byte[] r142 = zza(1, r14, 0, r14.length);
        Cipher r52 = zzb.get();
        r52.init(1, this.zze, new IvParameterSpec(r16));
        r52.doFinal(r13, 0, r13.length, r03, this.zzc.length + this.zzf);
        byte[] r23 = zza(2, r03, this.zzc.length + this.zzf, r13.length);
        int r33 = (this.zzc.length + r13.length) + this.zzf;
    L8:
        if (r11 >= 16) goto L10;
        r03[r33 + r11] = (byte) ((r142[r11] ^ r16[r11]) ^ r23[r11]);
        r11 = r11 + 1;
        goto L8
    L10:
        return r03;
    L12:
        throw new GeneralSecurityException("plaintext too long");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzba
    public final byte[] zza(byte[] r11, byte[] r12) {
        int r02 = r11.length;
        byte[] r13 = this.zzc;
        int r03 = ((r02 - r13.length) - this.zzf) - 16;
        if (r03 < 0) goto L20;
        if (zzqn.zza(r13, r11) == false) goto L18;
        int r42 = 0;
        byte[] r14 = zza(0, r11, this.zzc.length, this.zzf);
        if (r12 != null) goto L9;
        r12 = new byte[0];
    L9:
        byte[] r122 = zza(1, r12, 0, r12.length);
        byte[] r32 = zza(2, r11, this.zzc.length + this.zzf, r03);
        int r6 = r11.length - 16;
        byte r7 = 0;
    L10:
        if (r42 >= 16) goto L12;
        r7 = (byte) (r7 | (((r11[r6 + r42] ^ r122[r42]) ^ r14[r42]) ^ r32[r42]));
        r42 = r42 + 1;
        goto L10
    L12:
        if (r7 != 0) goto L16;
        Cipher r123 = zzb.get();
        r123.init(1, this.zze, new IvParameterSpec(r14));
        return r123.doFinal(r11, this.zzc.length + this.zzf, r03);
    L16:
        throw new AEADBadTagException("tag mismatch");
    L18:
        throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
    L20:
        throw new GeneralSecurityException("ciphertext too short");
    }

    private final byte[] zza(int r32, byte[] r42, int r52, int r6) {
        byte[] r02 = new byte[r6 + 16];
        r02[15] = (byte) r32;
        System.arraycopy(r42, r52, r02, 16, r6);
        return this.zzd.zza(r02, 16);
    }
}
