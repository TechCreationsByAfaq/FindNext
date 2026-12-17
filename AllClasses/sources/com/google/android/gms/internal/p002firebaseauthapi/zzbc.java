package com.google.android.gms.internal.p002firebaseauthapi;

import java.io.OutputStream;

/* loaded from: classes.dex */
public final class zzbc implements zzby {
    private final OutputStream zza;

    private zzbc(OutputStream r12) {
        this.zza = r12;
    }

    public static zzby zza(OutputStream r12) {
        return new zzbc(r12);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzby
    public final void zza(zzvv r22) {
        ((zzvv) ((zzalf) r22.zzn().zza().zze())).zza(this.zza);     // Catch: Throwable -> L5
        this.zza.close();
        return;
    L5:
        th = move-exception;
        this.zza.close();
        throw th;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzby
    public final void zza(zzxh r22) {
        r22.zza(this.zza);     // Catch: Throwable -> L5
        this.zza.close();
        return;
    L5:
        th = move-exception;
        this.zza.close();
        throw th;
    }
}
