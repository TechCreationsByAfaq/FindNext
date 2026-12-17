package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zziv;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Mac;

/* loaded from: classes.dex */
public final class zzaae implements zzsq {
    private static final zziv.zza zza = null;
    private final ThreadLocal<Mac> zzb;
    private final String zzc;
    private final Key zzd;
    private final int zze;

    static {
        zza = zziv.zza.zzb;
    }

    public zzaae(String r32, Key r42) {
        zzaad r02 = new zzaad(this);
        this.zzb = r02;
        if (zza.zza() == false) goto L42;
        this.zzc = r32;
        this.zzd = r42;
        if (r42.getEncoded().length < 16) goto L40;
        r32.getClass();
        char r43 = 65535;
        switch(r32.hashCode()) {
            case -1823053428: goto L26;
            case 392315023: goto L22;
            case 392315118: goto L18;
            case 392316170: goto L14;
            case 392317873: goto L10;
            default: goto L29;
        };
    L29:
        switch(r43) {
            case 0: goto L36;
            case 1: goto L35;
            case 2: goto L34;
            case 3: goto L33;
            case 4: goto L32;
            default: goto L31;
        };
    L32:
        this.zze = 64;
    L37:
        r02.get();
        return;
    L33:
        this.zze = 48;
        goto L37
    L34:
        this.zze = 32;
        goto L37
    L35:
        this.zze = 28;
        goto L37
    L36:
        this.zze = 20;
        goto L37
    L31:
        throw new NoSuchAlgorithmException("unknown Hmac algorithm: ".concat(r32));
    L10:
        if (r32.equals("HMACSHA512") == false) goto L29;
        r43 = 4;
        goto L29
    L14:
        if (r32.equals("HMACSHA384") == false) goto L29;
        r43 = 3;
        goto L29
    L18:
        if (r32.equals("HMACSHA256") == false) goto L29;
        r43 = 2;
        goto L29
    L22:
        if (r32.equals("HMACSHA224") == false) goto L29;
        r43 = 1;
        goto L29
    L26:
        if (r32.equals("HMACSHA1") == false) goto L29;
        r43 = 0;
        goto L29
    L40:
        throw new InvalidAlgorithmParameterException("key size too small, need at least 16 bytes");
    L42:
        throw new GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
    }

    public static /* bridge */ /* synthetic */ String zza(zzaae r02) {
        return r02.zzc;
    }

    public static /* bridge */ /* synthetic */ Key zzb(zzaae r02) {
        return r02.zzd;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzsq
    public final byte[] zza(byte[] r22, int r32) {
        if (r32 > this.zze) goto L7;
        this.zzb.get().update(r22);
        return Arrays.copyOf(this.zzb.get().doFinal(), r32);
    L7:
        throw new InvalidAlgorithmParameterException("tag size too big");
    }
}
