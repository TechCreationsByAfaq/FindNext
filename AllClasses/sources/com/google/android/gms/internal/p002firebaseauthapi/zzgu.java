package com.google.android.gms.internal.p002firebaseauthapi;

import javax.crypto.Cipher;

/* loaded from: classes.dex */
final class zzgu extends ThreadLocal<Cipher> {
    public zzgu() {
    }

    private static Cipher zza() {
        return zzzj.zza.zza("AES/GCM/NoPadding");
    L4:
        e = move-exception;
        throw new IllegalStateException(e);
    }

    @Override // java.lang.ThreadLocal
    public final /* synthetic */ Cipher initialValue() {
        return zza();
    }
}
