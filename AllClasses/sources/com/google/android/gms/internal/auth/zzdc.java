package com.google.android.gms.internal.auth;

import android.content.Context;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public abstract class zzdc {
    private static final Object zza = null;
    public static final /* synthetic */ int zzd = 0;
    private static volatile zzda zze = null;
    private static volatile boolean zzf = false;
    private static final AtomicReference zzg = null;
    private static final zzde zzh = null;
    private static final AtomicInteger zzi = null;
    final zzcz zzb;
    final String zzc;
    private final Object zzj;
    private volatile int zzk;
    private volatile Object zzl;
    private final boolean zzm;

    static {
        zza = new Object();
        zzg = new AtomicReference();
        zzh = new zzde(zzcu.zza, null);
        zzi = new AtomicInteger();
    }

    public /* synthetic */ zzdc(zzcz r12, String r22, Object r32, boolean r42, zzdb r52) {
        this.zzk = -1;
        if (r12.zzb == null) goto L7;
        this.zzb = r12;
        this.zzc = r22;
        this.zzj = r32;
        this.zzm = true;
        return;
    L7:
        throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
    }

    public static void zzd() {
        zzi.incrementAndGet();
    }

    public static void zze(final Context r32) {
        if (zze != null) goto L29;
        Object r02 = zza;
        monitor-enter(r02);
    L23:
        th = move-exception;
        throw th;
    L7:
        if (zze != null) goto L25;
        monitor-enter(r02);     // Catch: Throwable -> L23
        zzda r12 = zze;     // Catch: Throwable -> L16
        Context r22 = r32.getApplicationContext();     // Catch: Throwable -> L16
        if (r22 == null) goto L12;
        r32 = r22;
    L12:
        if (r12 != null) goto L14;
    L18:
        zzcg.zzd();     // Catch: Throwable -> L16
        zzdd.zzc();     // Catch: Throwable -> L16
        zzco.zze();     // Catch: Throwable -> L16
        zze = new zzcd(r32, zzdn.zza(new zzct(r32)));     // Catch: Throwable -> L16
        zzi.incrementAndGet();     // Catch: Throwable -> L16
    L19:
        monitor-exit(r02);     // Catch: Throwable -> L16
    L14:
        if (r12.zza() == r32) goto L19;
    L16:
        th = move-exception;
        throw th;     // Catch: Throwable -> L23
    L25:
        monitor-exit(r02);     // Catch: Throwable -> L23
        return;
    }

    public abstract Object zza(Object r12);

    public final Object zzb() {
        if (this.zzm == false) goto L5;
    L9:
        int r02 = zzi.get();
        if (this.zzk >= r02) goto L58;
        monitor-enter(this);
    L21:
        th = move-exception;
        throw th;
    L13:
        if (this.zzk >= r02) goto L53;
        zzda r12 = zze;     // Catch: Throwable -> L21
        if (r12 == null) goto L52;
        zzcz r22 = this.zzb;     // Catch: Throwable -> L21
        boolean r32 = r22.zzf;     // Catch: Throwable -> L21
        if (r22.zzb != null) goto L19;
        Context r23 = r12.zza();     // Catch: Throwable -> L21
        String r42 = this.zzb.zza;     // Catch: Throwable -> L21
        zzcl r24 = zzdd.zza(r23, null, zzcs.zza);     // Catch: Throwable -> L21
    L25:
        if (r24 == null) goto L29;
        Object r25 = r24.zzb(zzc());     // Catch: Throwable -> L21
        if (r25 == null) goto L29;
        Object r26 = zza(r25);     // Catch: Throwable -> L21
    L30:
        if (r26 == null) goto L33;
    L44:
        zzdh r13 = (zzdh) r12.zzb().zza();     // Catch: Throwable -> L21
        if (r13.zzb() == false) goto L50;
        zzci r14 = (zzci) r13.zza();     // Catch: Throwable -> L21
        zzcz r27 = this.zzb;     // Catch: Throwable -> L21
        String r15 = r14.zza(r27.zzb, null, r27.zzd, this.zzc);     // Catch: Throwable -> L21
        if (r15 != null) goto L49;
        r26 = this.zzj;     // Catch: Throwable -> L21
        goto L50
    L49:
        r26 = zza(r15);     // Catch: Throwable -> L21
    L50:
        this.zzl = r26;     // Catch: Throwable -> L21
        this.zzk = r02;     // Catch: Throwable -> L21
        goto L53
    L33:
        if (this.zzb.zze == true) goto L41;
        zzco r28 = zzco.zza(r12.zza());     // Catch: Throwable -> L21
        if (this.zzb.zze == false) goto L37;
        String r43 = null;
    L38:
        String r29 = r28.zzc(r43);     // Catch: Throwable -> L21
        if (r29 == null) goto L41;
        r26 = zza(r29);     // Catch: Throwable -> L21
    L42:
        if (r26 != null) goto L44;
        r26 = this.zzj;     // Catch: Throwable -> L21
        goto L44
    L37:
        r43 = this.zzc;     // Catch: Throwable -> L21
    L41:
        r26 = null;
    L29:
        r26 = null;
        goto L30
    L19:
        if (zzcq.zza(r12.zza(), this.zzb.zzb) == false) goto L23;
        boolean r210 = this.zzb.zzh;     // Catch: Throwable -> L21
        r24 = zzcg.zza(r12.zza().getContentResolver(), this.zzb.zzb, zzcs.zza);     // Catch: Throwable -> L21
        goto L25
    L23:
        r24 = null;
        goto L25
    L52:
        throw new IllegalStateException("Must call PhenotypeFlag.init() first");     // Catch: Throwable -> L21
    L53:
        monitor-exit(this);     // Catch: Throwable -> L21
    L58:
        return this.zzl;
    L5:
        if (this.zzc != null) goto L9;
        throw new NullPointerException("flagName must not be null");
    }

    public final String zzc() {
        String r02 = this.zzb.zzd;
        return this.zzc;
    }
}
