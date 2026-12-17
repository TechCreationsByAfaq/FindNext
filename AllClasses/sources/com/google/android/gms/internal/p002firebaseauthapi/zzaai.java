package com.google.android.gms.internal.p002firebaseauthapi;

import f5.f;
import java.security.InvalidAlgorithmParameterException;
import java.util.Locale;

/* loaded from: classes.dex */
public final class zzaai {
    public static String zza(String r12, String r22) {
        if (r22.toLowerCase(Locale.US).startsWith(r12) == false) goto L7;
        return r22.substring(r12.length());
    L7:
        throw new IllegalArgumentException(f.r("key URI must start with ", r12));
    }

    public static void zza(int r32) {
        if (r32 != 16) goto L5;
        return;
    L5:
        if (r32 != 32) goto L8;
        return;
    L8:
        throw new InvalidAlgorithmParameterException(String.format("invalid key size %d; only 128-bit and 256-bit AES keys are supported", new Object[]{Integer.valueOf(r32 << 3)}));
    }
}
