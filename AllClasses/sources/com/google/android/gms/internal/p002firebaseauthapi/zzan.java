package com.google.android.gms.internal.p002firebaseauthapi;

/* loaded from: classes.dex */
final class zzan {
    private final Object zza;
    private final Object zzb;
    private final Object zzc;

    public zzan(Object r12, Object r22, Object r32) {
        this.zza = r12;
        this.zzb = r22;
        this.zzc = r32;
    }

    public final IllegalArgumentException zza() {
        return new IllegalArgumentException("Multiple entries with same key: " + String.valueOf(this.zza) + "=" + String.valueOf(this.zzb) + " and " + String.valueOf(this.zza) + "=" + String.valueOf(this.zzc));
    }
}
