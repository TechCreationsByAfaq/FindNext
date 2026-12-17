package com.google.android.gms.internal.p002firebaseauthapi;

import javax.crypto.Cipher;

/* loaded from: classes.dex */
final class zzyv extends ThreadLocal<Cipher> {
    public zzyv() {
    }

    private static Cipher zza() {
        return zzzj.zza.zza("AES/CTR/NOPADDING");
    L4:
        e = move-exception;
        throw new IllegalStateException(e);
    }

    @Override // java.lang.ThreadLocal
    public final /* synthetic */ Cipher initialValue() {
        return zza();
    }
}
