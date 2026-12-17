package com.google.android.gms.internal.auth;

import android.content.Context;
import android.database.ContentObserver;
import android.util.Log;
import v0.c;

/* loaded from: classes.dex */
final class zzco implements zzcl {
    private static zzco zza;
    private final Context zzb;
    private final ContentObserver zzc;

    private zzco() {
        this.zzb = null;
        this.zzc = null;
    }

    public static zzco zza(Context r22) {
        monitor-enter(zzco.class);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (zza == null) goto L7;
    L13:
        zzco r23 = zza;     // Catch: Throwable -> L9
        monitor-exit(zzco.class);     // Catch: Throwable -> L9
        return r23;
    L7:
        if (c.x(r22, "com.google.android.providers.gsf.permission.READ_GSERVICES") != 0) goto L11;
        zzco r12 = new zzco(r22);     // Catch: Throwable -> L9
    L12:
        zza = r12;     // Catch: Throwable -> L9
        goto L13
    L11:
        r12 = new zzco();     // Catch: Throwable -> L9
        goto L12
    }

    public static synchronized void zze() {
        monitor-enter(zzco.class);
        zzco r12 = zza;     // Catch: Throwable -> L11
        if (r12 == null) goto L13;
        Context r22 = r12.zzb;     // Catch: Throwable -> L11
        if (r22 == null) goto L13;
        if (r12.zzc == null) goto L13;
        r22.getContentResolver().unregisterContentObserver(zza.zzc);     // Catch: Throwable -> L11
    L13:
        zza = null;     // Catch: Throwable -> L11
        monitor-exit(zzco.class);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.auth.zzcl
    public final /* bridge */ /* synthetic */ Object zzb(String r12) {
        return zzc(r12);
    }

    public final String zzc(final String r42) {
        Context r02 = this.zzb;
        if (r02 != null) goto L5;
    L15:
        return null;
    L5:
        if (zzcc.zza(r02) == true) goto L15;
        return (String) zzcj.zza(new zzcm(this, r42));
    L9:
        e = move-exception;
        Log.e("GservicesLoader", "Unable to read GServices for: ".concat(String.valueOf(r42)), e);
        goto L15
    }

    public final /* synthetic */ String zzd(String r32) {
        return zzcb.zza(this.zzb.getContentResolver(), r32, null);
    }

    private zzco(Context r42) {
        this.zzb = r42;
        zzcn r02 = new zzcn(this, null);
        this.zzc = r02;
        r42.getContentResolver().registerContentObserver(zzcb.zza, true, r02);
    }
}
