package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zziv;
import java.security.GeneralSecurityException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public final class zznq {
    private static final Logger zza = null;
    private static final zznq zzb = null;
    private ConcurrentMap<String, zzbh<?>> zzc;
    private ConcurrentMap<String, Boolean> zzd;

    static {
        zza = Logger.getLogger(zznq.class.getName());
        zzb = new zznq();
    }

    public zznq() {
        this.zzc = new ConcurrentHashMap();
        this.zzd = new ConcurrentHashMap();
    }

    private final synchronized zzbh<?> zzc(String r42) {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.zzc.containsKey(r42) == false) goto L11;
        zzbh<?> r43 = this.zzc.get(r42);     // Catch: Throwable -> L8
        monitor-exit(this);
        return r43;
    L11:
        throw new GeneralSecurityException("No key manager found for key type " + r42 + ", see https://developers.google.com/tink/faq/registration_errors");     // Catch: Throwable -> L8
    }

    public final <P> zzbh<P> zza(String r52, Class<P> r6) {
        zzbh<P> r53 = (zzbh<P>) zzc(r52);
        if (r53.zza().equals(r6) == false) goto L6;
        return r53;
    L6:
        throw new GeneralSecurityException("Primitive type " + r6.getName() + " not supported by key manager of type " + String.valueOf(r53.getClass()) + ", which only supports: " + String.valueOf(r53.zza()));
    }

    public final boolean zzb(String r22) {
        return this.zzd.get(r22).booleanValue();
    }

    public final zzbh<?> zza(String r12) {
        return zzc(r12);
    }

    public static zznq zza() {
        return zzb;
    }

    private final synchronized void zza(zzbh<?> r8, boolean r9, boolean r10) {
        monitor-enter(this);
        String r02 = r8.zzb();     // Catch: Throwable -> L13
        if (r10 == true) goto L7;
    L15:
        zzbh<?> r12 = this.zzc.get(r02);     // Catch: Throwable -> L13
        if (r12 != null) goto L18;
    L22:
        this.zzc.putIfAbsent(r02, r8);     // Catch: Throwable -> L13
        this.zzd.put(r02, Boolean.valueOf(r10));     // Catch: Throwable -> L13
        monitor-exit(this);
        return;
    L18:
        if (r12.getClass().equals(r8.getClass()) == true) goto L22;
        zza.logp(Level.WARNING, "com.google.crypto.tink.internal.KeyManagerRegistry", "insertKeyManager", "Attempted overwrite of a registered key manager for key type " + r02);     // Catch: Throwable -> L13
        throw new GeneralSecurityException("typeUrl (" + r02 + ") is already registered with " + r12.getClass().getName() + ", cannot be re-registered with " + r8.getClass().getName());     // Catch: Throwable -> L13
    L7:
        if (this.zzd.containsKey(r02) == false) goto L15;
        if (this.zzd.get(r02).booleanValue() == true) goto L15;
        throw new GeneralSecurityException("New keys are already disallowed for key type " + r02);     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        throw th;
    }

    public final synchronized <P> void zza(zzbh<P> r22, boolean r32) {
        monitor-enter(this);
        zza(r22, zziv.zza.zza, r32);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized <P> void zza(zzbh<P> r12, zziv.zza r22, boolean r32) {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (r22.zza() == false) goto L11;
        zza(r12, false, r32);     // Catch: Throwable -> L8
        monitor-exit(this);
        return;
    L11:
        throw new GeneralSecurityException("Cannot register key manager: FIPS compatibility insufficient");     // Catch: Throwable -> L8
    }
}
