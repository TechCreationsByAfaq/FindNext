package com.google.android.gms.internal.p002firebaseauthapi;

import A.AbstractC0028w;
import com.google.android.gms.internal.p002firebaseauthapi.zziv;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Collection;
import javax.crypto.AEADBadTagException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes.dex */
public final class zzyx implements zzbe {
    private static final zziv.zza zza = null;
    private static final Collection<Integer> zzb = null;
    private static final byte[] zzc = null;
    private static final ThreadLocal<Cipher> zzd = null;
    private final zzsq zze;
    private final byte[] zzf;
    private final byte[] zzg;

    static {
        zza = zziv.zza.zza;
        zzb = Arrays.asList(new Integer[]{64});
        zzc = new byte[16];
        zzd = new zzza();
    }

    private zzyx(byte[] r42, zzaaj r52) {
        if (zza.zza() == false) goto L11;
        if (zzb.contains(Integer.valueOf(r42.length)) == false) goto L9;
        byte[] r02 = Arrays.copyOfRange(r42, 0, r42.length / 2);
        this.zzf = Arrays.copyOfRange(r42, r42.length / 2, r42.length);
        this.zze = zzzz.zza(zzso.zza(zzsr.zza(r02.length), zzaal.zza(r02, zzbf.zza())));
        this.zzg = r52.zzb();
        return;
    L9:
        throw new InvalidKeyException(AbstractC0028w.o("invalid key size: ", r42.length, " bytes; key must have 64 bytes"));
    L11:
        throw new GeneralSecurityException("Can not use AES-SIV in FIPS-mode.");
    }

    public static zzbe zza(zzja r32) {
        return new zzyx(r32.zzf().zza(zzbf.zza()), r32.zze());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbe
    public final byte[] zza(byte[] r11, byte[] r12) {
        int r02 = 0;
        int r32 = r11.length;
        byte[] r42 = this.zzg;
        if (r32 < (r42.length + 16)) goto L37;
        if (zzqn.zza(r42, r11) == false) goto L35;
        Cipher r33 = zzd.get();
        byte[] r43 = this.zzg;
        byte[] r44 = Arrays.copyOfRange(r11, r43.length, r43.length + 16);
        byte[] r52 = (byte[]) r44.clone();
        r52[8] = (byte) (r52[8] & 127);
        r52[12] = (byte) (r52[12] & 127);
        r33.init(2, new SecretKeySpec(this.zzf, "AES"), new IvParameterSpec(r52));
        int r53 = this.zzg.length + 16;
        int r7 = r11.length - r53;
        byte[] r112 = r33.doFinal(r11, r53, r7);
        if (r7 != 0) goto L12;
        if (r112 != null) goto L12;
        if (zzaaf.zza() == false) goto L12;
        r112 = new byte[0];
    L12:
        byte[][] r13 = {r12, r112};
        byte[] r122 = this.zze.zza(zzc, 16);
        int r34 = 0;
    L13:
        if (r34 > 0) goto L18;
        byte[] r54 = r13[r34];
        if (r54 != null) goto L17;
        r54 = new byte[0];
    L17:
        r122 = zzyz.zza(zzsf.zzb(r122), this.zze.zza(r54, 16));
        r34 = r34 + 1;
        goto L13
    L18:
        byte[] r14 = r13[1];
        if (r14.length >= 16) goto L21;
        byte[] r15 = zzyz.zza(zzsf.zza(r14), zzsf.zzb(r122));
    L30:
        if (MessageDigest.isEqual(r44, this.zze.zza(r15, 16)) == false) goto L33;
        return r112;
    L33:
        throw new AEADBadTagException("Integrity check failed.");
    L21:
        if (r14.length < r122.length) goto L27;
        int r35 = r14.length - r122.length;
        r15 = Arrays.copyOf(r14, r14.length);
    L24:
        if (r02 >= r122.length) goto L30;
        int r55 = r35 + r02;
        r15[r55] = (byte) (r15[r55] ^ r122[r02]);
        r02 = r02 + 1;
        goto L24
    L27:
        throw new IllegalArgumentException("xorEnd requires a.length >= b.length");
    L35:
        throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
    L37:
        throw new GeneralSecurityException("Ciphertext too short.");
    }
}
