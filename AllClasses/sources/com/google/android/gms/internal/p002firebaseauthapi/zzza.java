package com.google.android.gms.internal.p002firebaseauthapi;

import javax.crypto.Cipher;

/* loaded from: classes.dex */
final class zzza extends ThreadLocal<Cipher> {
    public zzza() {
    }

    private static Cipher zza() {
        return zzzj.zza.zza("AES/CTR/NoPadding");
    L4:
        e = move-exception;
        throw new IllegalStateException(e);
    }

    @Override // java.lang.ThreadLocal
    public final /* synthetic */ Cipher initialValue() {
        return zza();
    }
}
