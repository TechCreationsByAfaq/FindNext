package com.google.android.recaptcha.internal;

import java.io.Serializable;
import java.security.MessageDigest;

/* loaded from: classes.dex */
final class zzkc extends zzjs implements Serializable {
    private final MessageDigest zza;
    private final int zzb;
    private final boolean zzc;
    private final String zzd;

    public zzkc(String r12, String r22) {
        MessageDigest r13 = zzc("SHA-256");
        this.zza = r13;
        this.zzb = r13.getDigestLength();
        this.zzd = "Hashing.sha256()";
        this.zzc = zzd(r13);
    }

    private static MessageDigest zzc(String r12) {
        return MessageDigest.getInstance(r12);
    L4:
        e = move-exception;
        throw new AssertionError(e);
    }

    private static boolean zzd(MessageDigest r02) {
        r02.clone();     // Catch: CloneNotSupportedException -> L5
        return true;
    L5:
        return false;
    }

    public final String toString() {
        return this.zzd;
    }

    @Override // com.google.android.recaptcha.internal.zzjw
    public final zzjx zzb() {
        zzkb r12 = null;
        if (this.zzc == false) goto L7;
        return new zzka((MessageDigest) this.zza.clone(), this.zzb, r12);
    L7:
        return new zzka(zzc(this.zza.getAlgorithm()), this.zzb, r12);
    }
}
