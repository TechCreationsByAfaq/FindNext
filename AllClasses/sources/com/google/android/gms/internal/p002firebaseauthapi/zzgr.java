package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes.dex */
public final class zzgr {
    private static final ThreadLocal<Cipher> zza = null;

    static {
        zza = new zzgu();
    }

    public static AlgorithmParameterSpec zza(byte[] r22) {
        return zza(r22, 0, r22.length);
    }

    public static SecretKey zzb(byte[] r22) {
        zzaai.zza(r22.length);
        return new SecretKeySpec(r22, "AES");
    }

    public static AlgorithmParameterSpec zza(byte[] r22, int r32, int r42) {
        Integer r02 = zzqn.zzb();
        if (r02 == null) goto L9;
        if (r02.intValue() > 19) goto L9;
        return new IvParameterSpec(r22, r32, r42);
    L9:
        return new GCMParameterSpec(128, r22, r32, r42);
    }

    public static Cipher zza() {
        return zza.get();
    }
}
