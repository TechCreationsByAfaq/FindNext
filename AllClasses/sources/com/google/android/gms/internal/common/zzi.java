package com.google.android.gms.internal.common;

/* loaded from: classes.dex */
public class zzi {
    private final Class zza;
    private final Object zzb;

    private zzi(Class r12, Object r22) {
        this.zza = r12;
        this.zzb = r22;
    }

    public static zzi zzb(Class r12, Object r22) {
        return new zzi(r12, r22);
    }

    public final Class zzc() {
        return this.zza;
    }

    public final Object zzd() {
        return this.zzb;
    }

    public /* synthetic */ zzi(Class r12, Object r22, byte[] r32) {
        this(r12, r22);
    }
}
