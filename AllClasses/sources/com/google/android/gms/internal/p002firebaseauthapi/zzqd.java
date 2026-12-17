package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.Provider;
import java.security.SecureRandom;

/* loaded from: classes.dex */
public final class zzqd {
    private static final ThreadLocal<SecureRandom> zza = null;

    static {
        zza = new zzqg();
    }

    public static /* synthetic */ SecureRandom zza() {
        SecureRandom r02 = zzb();
        r02.nextLong();
        return r02;
    }

    private static SecureRandom zzb() {
        Provider r02 = zznh.zza();
        if (r02 != null) goto L14;
    L6:
        Provider r03 = zznh.zzb();
        if (r03 == null) goto L11;
        return SecureRandom.getInstance("SHA1PRNG", r03);
    L11:
        return new SecureRandom();
    L14:
        return SecureRandom.getInstance("SHA1PRNG", r02);
    }

    public static byte[] zza(int r12) {
        byte[] r13 = new byte[r12];
        zza.get().nextBytes(r13);
        return r13;
    }
}
