package com.google.android.gms.internal.p002firebaseauthapi;

import javax.crypto.Cipher;

/* loaded from: classes.dex */
final class zzsu extends ThreadLocal<Cipher> {
    public zzsu() {
    }

    private static Cipher zza() {
        return zzzj.zza.zza("AES/ECB/NoPadding");
    L4:
        e = move-exception;
        throw new IllegalStateException(e);
    }

    @Override // java.lang.ThreadLocal
    public final /* synthetic */ Cipher initialValue() {
        return zza();
    }
}
