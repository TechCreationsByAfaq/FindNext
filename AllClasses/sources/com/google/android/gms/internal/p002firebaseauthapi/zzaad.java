package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Objects;
import javax.crypto.Mac;

/* loaded from: classes.dex */
final class zzaad extends ThreadLocal<Mac> {
    private final /* synthetic */ zzaae zza;

    public zzaad(zzaae r12) {
        Objects.requireNonNull(r12);
        this.zza = r12;
    }

    private final Mac zza() {
        Mac r02 = zzzj.zzb.zza(zzaae.zza(this.zza));     // Catch: GeneralSecurityException -> L4
        r02.init(zzaae.zzb(this.zza));     // Catch: GeneralSecurityException -> L4
        return r02;
    L4:
        e = move-exception;
        throw new IllegalStateException(e);
    }

    @Override // java.lang.ThreadLocal
    public final /* synthetic */ Mac initialValue() {
        return zza();
    }
}
