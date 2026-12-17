package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class zzop {
    private static final zzor<zzoi> zza = null;
    private static final zzop zzb = null;
    private final Map<Class<? extends zzcb>, zzor<? extends zzcb>> zzc;

    static {
        zza = new zzos();
        zzb = zzb();
    }

    public zzop() {
        this.zzc = new HashMap();
    }

    private final synchronized <ParametersT extends zzcb> zzbi zzb(ParametersT r32, Integer r42) {
        monitor-enter(this);
        zzor<? extends zzcb> r02 = this.zzc.get(r32.getClass());     // Catch: Throwable -> L8
        if (r02 == null) goto L11;
        zzbi r33 = r02.zza(r32, r42);     // Catch: Throwable -> L8
        monitor-exit(this);
        return r33;
    L11:
        throw new GeneralSecurityException("Cannot create a new key for parameters " + String.valueOf(r32) + ": no key creator for this class was registered.");     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        throw th;
    }

    public final zzbi zza(zzcb r12, Integer r22) {
        return zzb(r12, r22);
    }

    public static /* synthetic */ zzof zza(zzoi r32, Integer r42) {
        zzxb r33 = r32.zzb().zza();
        zzbh<?> r02 = zznq.zza().zza(r33.zzf());
        if (zznq.zza().zzb(r33.zzf()) == false) goto L7;
        zzwx r03 = r02.zza(r33.zze());
        return new zzof(zzqb.zza(r03.zzf(), r03.zze(), r03.zzb(), r33.zzd(), r42), zzbf.zza());
    L7:
        throw new GeneralSecurityException("Creating new keys is not allowed.");
    }

    private static zzop zzb() {
        zzop r02 = new zzop();
        r02.zza(zza, zzoi.class);     // Catch: GeneralSecurityException -> L5
        return r02;
    L5:
        e = move-exception;
        throw new IllegalStateException("unexpected error.", e);
    }

    public static zzop zza() {
        return zzb;
    }

    public final synchronized <ParametersT extends zzcb> void zza(zzor<ParametersT> r32, Class<ParametersT> r42) {
        monitor-enter(this);
        zzor<? extends zzcb> r02 = this.zzc.get(r42);     // Catch: Throwable -> L10
        if (r02 != null) goto L6;
    L12:
        this.zzc.put(r42, r32);     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L6:
        if (r02.equals(r32) == true) goto L12;
        throw new GeneralSecurityException("Different key creator for parameters class " + String.valueOf(r42) + " already inserted");     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    }
}
