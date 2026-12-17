package com.google.android.gms.internal.mlkit_common;

import K2.h;
import X3.b;
import Y3.c;
import Y3.f;
import Y3.k;
import Y3.n;
import android.content.Context;
import android.content.res.Resources;
import com.google.android.gms.common.internal.C0879n;
import com.google.android.gms.common.internal.C0883s;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import n1.i;

/* loaded from: classes.dex */
public final class zzpz {
    private static zzar zza;
    private static final zzau zzb = null;
    private final String zzc;
    private final String zzd;
    private final zzpr zze;
    private final k zzf;
    private final Task zzg;
    private final Task zzh;
    private final String zzi;
    private final int zzj;
    private final Map zzk;
    private final Map zzl;

    static {
        zzb = zzau.zzc("optional-module-barcode", "com.google.android.gms.vision.barcode");
    }

    public zzpz(Context r22, final k r32, zzpr r42, String r52) {
        this.zzk = new HashMap();
        this.zzl = new HashMap();
        this.zzc = r22.getPackageName();
        this.zzd = c.a(r22);
        this.zzf = r32;
        this.zze = r42;
        zzqn.zza();
        this.zzi = r52;
        f r43 = f.a();
        Callable r02 = new zzpv(this);
        r43.getClass();
        this.zzg = f.b(r02);
        f r44 = f.a();
        r32.getClass();
        Callable r03 = new zzpw(r32);
        r44.getClass();
        this.zzh = f.b(r03);
        zzau r33 = zzb;
        if (r33.containsKey(r52) == false) goto L5;
        int r23 = K2.f.c(r22, (String) r33.get(r52), false);
    L6:
        this.zzj = r23;
        return;
    L5:
        r23 = -1;
        goto L6
    }

    private static synchronized zzar zzh() {
        monitor-enter(zzpz.class);
        zzar r12 = zza;     // Catch: Throwable -> L12
        if (r12 == null) goto L8;
        monitor-exit(zzpz.class);
        return r12;
    L8:
        i r13 = h.y(Resources.getSystem().getConfiguration());     // Catch: Throwable -> L12
        zzao r22 = new zzao();     // Catch: Throwable -> L12
        int r32 = 0;
    L10:
        if (r32 >= r13.f13610a.size()) goto L14;
        Locale r42 = r13.f13610a.get(r32);     // Catch: Throwable -> L12
        C0879n r52 = c.f7495a;     // Catch: Throwable -> L12
        r22.zzb(r42.toLanguageTag());     // Catch: Throwable -> L12
        r32 = r32 + 1;     // Catch: Throwable -> L12
        goto L10
    L14:
        zzar r14 = r22.zzc();     // Catch: Throwable -> L12
        zza = r14;     // Catch: Throwable -> L12
        monitor-exit(zzpz.class);
        return r14;
    L12:
        th = move-exception;
        throw th;
    }

    private final zzol zzi(String r32, String r42) {
        zzol r02 = new zzol();
        r02.zzb(this.zzc);
        r02.zzc(this.zzd);
        r02.zzh(zzh());
        r02.zzg(Boolean.TRUE);
        r02.zzl(r32);
        r02.zzj(r42);
        if (this.zzh.isSuccessful() == false) goto L5;
        String r33 = (String) this.zzh.getResult();
    L6:
        r02.zzi(r33);
        r02.zzd(10);
        r02.zzk(Integer.valueOf(this.zzj));
        return r02;
    L5:
        r33 = this.zzf.a();
        goto L6
    }

    private final String zzj() {
        if (this.zzg.isSuccessful() == false) goto L7;
        return (String) this.zzg.getResult();
    L7:
        return C0883s.f10428c.a(this.zzi);
    }

    public final String zza() {
        return C0883s.f10428c.a(this.zzi);
    }

    public final /* synthetic */ void zzb(zzpq r12, zzln r22, String r32) {
        r12.zza(r22);
        r12.zzc(zzi(r12.zzd(), r32));
        this.zze.zza(r12);
    }

    public final /* synthetic */ void zzc(zzpq r32, zzqb r42, b r52) {
        r32.zza(zzln.zzaW);
        r32.zzc(zzi(r42.zze(), zzj()));
        r32.zzb(zzql.zza(r52, this.zzf, r42));
        this.zze.zza(r32);
    }

    public final void zzd(final zzpq r42, final zzln r52) {
        final String r02 = zzj();
        n.f7515a.execute(new zzpx(this, r42, r52, r02));
    }

    public final void zze(zzpq r12, b r22, boolean r32, int r42) {
        zzqb.zzh().zzf(false);
        throw null;
    }

    public final void zzf(zzpq r22, b r32, zzlm r42, boolean r52, Y3.i r6, zzls r7) {
        zzqa r02 = zzqb.zzh();
        r02.zzf(r52);
        r02.zzd(r6);
        r02.zzb(r42);
        r02.zza(r7);
        zzg(r22, r32, r02.zzh());
    }

    public final void zzg(final zzpq r32, final b r42, final zzqb r52) {
        n.f7515a.execute(new zzpy(this, r32, r52, r42));
    }
}
