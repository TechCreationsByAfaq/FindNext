package com.google.android.gms.internal.mlkit_code_scanner;

import K2.h;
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
public final class zzny {
    private static zzp zza;
    private static final zzr zzb = null;
    private final String zzc;
    private final String zzd;
    private final zznr zze;
    private final k zzf;
    private final Task zzg;
    private final Task zzh;
    private final String zzi;
    private final int zzj;
    private final Map zzk;
    private final Map zzl;

    static {
        zzb = zzr.zzc("optional-module-barcode", "com.google.android.gms.vision.barcode");
    }

    public zzny(Context r22, final k r32, zznr r42, String r52) {
        this.zzk = new HashMap();
        this.zzl = new HashMap();
        this.zzc = r22.getPackageName();
        this.zzd = c.a(r22);
        this.zzf = r32;
        this.zze = r42;
        zzok.zza();
        this.zzi = r52;
        f r43 = f.a();
        Callable r02 = new zznv(this);
        r43.getClass();
        this.zzg = f.b(r02);
        f r44 = f.a();
        r32.getClass();
        Callable r03 = new zznw(r32);
        r44.getClass();
        this.zzh = f.b(r03);
        zzr r33 = zzb;
        if (r33.containsKey(r52) == false) goto L5;
        int r23 = K2.f.c(r22, (String) r33.get(r52), false);
    L6:
        this.zzj = r23;
        return;
    L5:
        r23 = -1;
        goto L6
    }

    private static synchronized zzp zzd() {
        monitor-enter(zzny.class);
        zzp r12 = zza;     // Catch: Throwable -> L12
        if (r12 == null) goto L8;
        monitor-exit(zzny.class);
        return r12;
    L8:
        i r13 = h.y(Resources.getSystem().getConfiguration());     // Catch: Throwable -> L12
        zzm r22 = new zzm();     // Catch: Throwable -> L12
        int r32 = 0;
    L10:
        if (r32 >= r13.f13610a.size()) goto L14;
        Locale r42 = r13.f13610a.get(r32);     // Catch: Throwable -> L12
        C0879n r52 = c.f7495a;     // Catch: Throwable -> L12
        r22.zza(r42.toLanguageTag());     // Catch: Throwable -> L12
        r32 = r32 + 1;     // Catch: Throwable -> L12
        goto L10
    L14:
        zzp r14 = r22.zzb();     // Catch: Throwable -> L12
        zza = r14;     // Catch: Throwable -> L12
        monitor-exit(zzny.class);
        return r14;
    L12:
        th = move-exception;
        throw th;
    }

    public final String zza() {
        return C0883s.f10428c.a(this.zzi);
    }

    public final /* synthetic */ void zzb(zznq r32, zzkb r42, String r52) {
        r32.zza(r42);
        String r43 = r32.zzc();
        zzmq r02 = new zzmq();
        r02.zzb(this.zzc);
        r02.zzc(this.zzd);
        r02.zzh(zzd());
        r02.zzg(Boolean.TRUE);
        r02.zzl(r43);
        r02.zzj(r52);
        if (this.zzh.isSuccessful() == false) goto L5;
        String r44 = (String) this.zzh.getResult();
    L6:
        r02.zzi(r44);
        r02.zzd(10);
        r02.zzk(Integer.valueOf(this.zzj));
        r32.zzb(r02);
        this.zze.zza(r32);
        return;
    L5:
        r44 = this.zzf.a();
        goto L6
    }

    public final void zzc(final zznq r42, final zzkb r52) {
        if (this.zzg.isSuccessful() == false) goto L5;
        final String r02 = (String) this.zzg.getResult();
    L6:
        n.f7515a.execute(new zznx(this, r42, r52, r02));
        return;
    L5:
        r02 = C0883s.f10428c.a(this.zzi);
        goto L6
    }
}
