package com.google.android.gms.internal.auth;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.StrictMode;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import r.C1596e;

/* loaded from: classes.dex */
public final class zzcg implements zzcl {
    public static final String[] zza = null;
    private static final Map zzb = null;
    private final ContentResolver zzc;
    private final Uri zzd;
    private final Runnable zze;
    private final ContentObserver zzf;
    private final Object zzg;
    private volatile Map zzh;
    private final List zzi;

    static {
        zzb = new C1596e(0);
        zza = new String[]{"key", "value"};
    }

    private zzcg(ContentResolver r32, Uri r42, Runnable r52) {
        zzcf r02 = new zzcf(this, null);
        this.zzf = r02;
        this.zzg = new Object();
        this.zzi = new ArrayList();
        r32.getClass();
        r42.getClass();
        this.zzc = r32;
        this.zzd = r42;
        this.zze = r52;
        r32.registerContentObserver(r42, false, r02);
    }

    public static zzcg zza(ContentResolver r42, Uri r52, Runnable r6) {
        monitor-enter(zzcg.class);
        Map r12 = zzb;     // Catch: Throwable -> L9
        zzcg r22 = (zzcg) r12.get(r52);     // Catch: Throwable -> L9
        if (r22 == null) goto L22;
    L12:
        monitor-exit(zzcg.class);     // Catch: Throwable -> L9
        return r22;
    L22:
        zzcg r32 = new zzcg(r42, r52, r6);     // Catch: Throwable -> L9 SecurityException -> L17
        r12.put(r52, r32);     // Catch: Throwable -> L9 SecurityException -> L16
    L11:
        r22 = r32;
    L9:
        th = move-exception;
        throw th;
    }

    public static synchronized void zzd() {
        monitor-enter(zzcg.class);
        Iterator r12 = zzb.values().iterator();     // Catch: Throwable -> L8
    L6:
        if (r12.hasNext() == false) goto L10;
        zzcg r22 = (zzcg) r12.next();     // Catch: Throwable -> L8
        r22.zzc.unregisterContentObserver(r22.zzf);     // Catch: Throwable -> L8
        goto L6
    L10:
        zzb.clear();     // Catch: Throwable -> L8
        monitor-exit(zzcg.class);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.auth.zzcl
    public final /* bridge */ /* synthetic */ Object zzb(String r52) {
        Map r02 = this.zzh;
        Map r03 = r02;
        if (r02 != null) goto L25;
        Object r12 = this.zzg;
        monitor-enter(r12);
        Map r04 = this.zzh;     // Catch: Throwable -> L12
        Map r05 = r04;
        if (r04 != null) goto L21;
        StrictMode.ThreadPolicy r06 = StrictMode.allowThreadDiskReads();     // Catch: Throwable -> L12
        Map r22 = (Map) zzcj.zza(new zzce(this));     // Catch: Throwable -> L14 Throwable -> L16
        StrictMode.setThreadPolicy(r06);     // Catch: Throwable -> L12
    L18:
        this.zzh = r22;     // Catch: Throwable -> L12
        r06 = r22;
        r05 = r06;
    L14:
        th = move-exception;
        StrictMode.setThreadPolicy(r06);     // Catch: Throwable -> L12
        throw th;     // Catch: Throwable -> L12
    L16:
        Log.e("ConfigurationContentLdr", "PhenotypeFlag unable to load ContentProvider, using default values");     // Catch: Throwable -> L14
        StrictMode.setThreadPolicy(r06);     // Catch: Throwable -> L12
        r22 = null;
    L21:
        monitor-exit(r12);     // Catch: Throwable -> L12
        r03 = r05;
    L12:
        th = move-exception;
        throw th;
    L25:
        if (r03 != null) goto L28;
        r03 = Collections.emptyMap();
    L28:
        return (String) r03.get(r52);
    }

    public final Map zzc() {
        Cursor r02 = this.zzc.query(this.zzd, zza, null, null, null);
        if (r02 == null) goto L5;
        int r12 = r02.getCount();     // Catch: Throwable -> L11
        if (r12 != 0) goto L14;
        Map r13 = Collections.emptyMap();     // Catch: Throwable -> L11
        r02.close();
        return r13;
    L14:
        if (r12 > 256) goto L16;
        Map r22 = new C1596e(r12);     // Catch: Throwable -> L11
    L18:
        if (r02.moveToNext() == false) goto L21;
        r22.put(r02.getString(0), r02.getString(1));     // Catch: Throwable -> L11
        goto L18
    L21:
        r02.close();
        return r22;
    L16:
        r22 = new HashMap(r12, 1.0f);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        r02.close();
        throw th;
    L5:
        return Collections.emptyMap();
    }

    public final void zze() {
        Object r02 = this.zzg;
        monitor-enter(r02);
        this.zzh = null;     // Catch: Throwable -> L18
        zzdc.zzd();     // Catch: Throwable -> L18
        monitor-exit(r02);     // Catch: Throwable -> L18
        monitor-enter(this);
        Iterator r03 = this.zzi.iterator();     // Catch: Throwable -> L12
    L10:
        if (r03.hasNext() == false) goto L14;
        ((zzch) r03.next()).zza();     // Catch: Throwable -> L12
        goto L10
    L14:
        monitor-exit(this);     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        throw th;
    L18:
        th = move-exception;
        throw th;
    }
}
