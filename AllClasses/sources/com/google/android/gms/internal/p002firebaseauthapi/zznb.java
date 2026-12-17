package com.google.android.gms.internal.p002firebaseauthapi;

import android.util.Log;

/* loaded from: classes.dex */
public final class zznb implements zzba {
    private static final String zza = "zznb";
    private final zzba zzb;

    public zznb(String r12) {
        this.zzb = zzmz.zza(r12);
    }

    private static void zza() {
        Thread.sleep((int) (Math.random() * 100.0d));     // Catch: InterruptedException -> L5
        return;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzba
    public final byte[] zzb(byte[] r42, byte[] r52) {
        return this.zzb.zzb(r42, r52);
    L6:
        e = move-exception;
        Log.w(zza, "encountered a potentially transient KeyStore error, will wait and retry", e);
        zza();
        return this.zzb.zzb(r42, r52);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzba
    public final byte[] zza(byte[] r42, byte[] r52) {
        return this.zzb.zza(r42, r52);
    L4:
        e = e;
    L10:
        Log.w(zza, "encountered a potentially transient KeyStore error, will wait and retry", e);
        zza();
        return this.zzb.zza(r42, r52);
    L6:
        e = e;
    L8:
        e = move-exception;
        throw e;
    }
}
