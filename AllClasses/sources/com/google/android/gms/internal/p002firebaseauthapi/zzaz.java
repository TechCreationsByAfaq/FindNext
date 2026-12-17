package com.google.android.gms.internal.p002firebaseauthapi;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class zzaz implements zzbv {
    private final InputStream zza;

    private zzaz(InputStream r12) {
        this.zza = r12;
    }

    public static zzbv zza(byte[] r22) {
        return new zzaz(new ByteArrayInputStream(r22));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbv
    public final zzxh zzb() {
        zzxh r02 = zzxh.zza(this.zza, zzaku.zza());     // Catch: Throwable -> L5
        this.zza.close();
        return r02;
    L5:
        th = move-exception;
        this.zza.close();
        throw th;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbv
    public final zzvv zza() {
        zzvv r02 = zzvv.zza(this.zza, zzaku.zza());     // Catch: Throwable -> L5
        this.zza.close();
        return r02;
    L5:
        th = move-exception;
        this.zza.close();
        throw th;
    }
}
