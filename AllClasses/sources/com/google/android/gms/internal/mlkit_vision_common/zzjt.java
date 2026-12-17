package com.google.android.gms.internal.mlkit_vision_common;

import K2.h;
import Y3.c;
import Y3.f;
import Y3.k;
import Y3.n;
import android.content.Context;
import android.content.res.Resources;
import android.os.SystemClock;
import com.google.android.gms.common.internal.C0879n;
import com.google.android.gms.common.internal.C0883s;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import n1.i;

/* loaded from: classes.dex */
public final class zzjt {
    public static final /* synthetic */ int zza = 0;
    private static zzp zzb;
    private static final zzr zzc = null;
    private final String zzd;
    private final String zze;
    private final zzjs zzf;
    private final k zzg;
    private final Task zzh;
    private final Task zzi;
    private final String zzj;
    private final int zzk;
    private final Map zzl;
    private final Map zzm;

    static {
        zzc = zzr.zzc("optional-module-barcode", "com.google.android.gms.vision.barcode");
    }

    public zzjt(Context r22, final k r32, zzjs r42, final String r52) {
        this.zzl = new HashMap();
        this.zzm = new HashMap();
        this.zzd = r22.getPackageName();
        this.zze = c.a(r22);
        this.zzg = r32;
        this.zzf = r42;
        this.zzj = r52;
        f r43 = f.a();
        Callable r02 = new zzjr(r52);
        r43.getClass();
        this.zzh = f.b(r02);
        f r44 = f.a();
        r32.getClass();
        Callable r03 = new zzjq(r32);
        r44.getClass();
        this.zzi = f.b(r03);
        zzr r33 = zzc;
        if (r33.containsKey(r52) == false) goto L5;
        int r23 = K2.f.c(r22, (String) r33.get(r52), false);
    L6:
        this.zzk = r23;
        return;
    L5:
        r23 = -1;
        goto L6
    }

    private static synchronized zzp zzc() {
        monitor-enter(zzjt.class);
        zzp r12 = zzb;     // Catch: Throwable -> L12
        if (r12 == null) goto L8;
        monitor-exit(zzjt.class);
        return r12;
    L8:
        i r13 = h.y(Resources.getSystem().getConfiguration());     // Catch: Throwable -> L12
        zzm r22 = new zzm();     // Catch: Throwable -> L12
        int r32 = 0;
    L10:
        if (r32 >= r13.f13610a.size()) goto L14;
        Locale r42 = r13.f13610a.get(r32);     // Catch: Throwable -> L12
        C0879n r52 = c.f7495a;     // Catch: Throwable -> L12
        r22.zzb(r42.toLanguageTag());     // Catch: Throwable -> L12
        r32 = r32 + 1;     // Catch: Throwable -> L12
        goto L10
    L14:
        zzp r14 = r22.zzc();     // Catch: Throwable -> L12
        zzb = r14;     // Catch: Throwable -> L12
        monitor-exit(zzjt.class);
        return r14;
    L12:
        th = move-exception;
        throw th;
    }

    public final /* synthetic */ void zza(zzju r32, zzgz r42, String r52) {
        r32.zzd(r42);
        String r43 = r32.zza();
        zzil r02 = new zzil();
        r02.zzb(this.zzd);
        r02.zzc(this.zze);
        r02.zzh(zzc());
        r02.zzg(Boolean.TRUE);
        r02.zzl(r43);
        r02.zzj(r52);
        if (this.zzi.isSuccessful() == false) goto L5;
        String r44 = (String) this.zzi.getResult();
    L6:
        r02.zzi(r44);
        r02.zzd(10);
        r02.zzk(Integer.valueOf(this.zzk));
        r32.zze(r02);
        this.zzf.zza(r32);
        return;
    L5:
        r44 = this.zzg.a();
        goto L6
    }

    public final void zzb(zzkd r10, final zzgz r11) {
        long r02 = SystemClock.elapsedRealtime();
        if (this.zzl.get(r11) != null) goto L6;
    L8:
        this.zzl.put(r11, Long.valueOf(r02));
        int r03 = r10.zza;
        int r12 = r10.zzb;
        int r22 = r10.zzc;
        int r32 = r10.zzd;
        int r42 = r10.zze;
        long r52 = r10.zzf;
        int r102 = r10.zzg;
        zzgr r7 = new zzgr();
        if (r03 != (-1)) goto L11;
        zzgn r04 = zzgn.zzg;
    L24:
        r7.zzd(r04);
        if (r12 != 1) goto L27;
        zzgs r05 = zzgs.zzb;
    L37:
        r7.zzf(r05);
        r7.zzc(Integer.valueOf(r22));
        r7.zze(Integer.valueOf(r32));
        r7.zzg(Integer.valueOf(r42));
        r7.zzb(Long.valueOf(r52));
        r7.zzh(Integer.valueOf(r102));
        zzgu r103 = r7.zzj();
        zzha r06 = new zzha();
        r06.zzd(r103);
        final zzju r33 = zzju.zzc(r06);
        if (this.zzh.isSuccessful() == false) goto L41;
        String r104 = (String) this.zzh.getResult();
    L40:
        final String r53 = r104;
        final byte[] r6 = null;
        n.f7515a.execute(new zzjp(this, r33, r11, r53, r6));
        return;
    L41:
        r104 = C0883s.f10428c.a(this.zzj);
        goto L40
    L27:
        if (r12 != 2) goto L29;
        r05 = zzgs.zzc;
        goto L37
    L29:
        if (r12 != 3) goto L31;
        r05 = zzgs.zzd;
        goto L37
    L31:
        if (r12 == 4) goto L33;
        r05 = zzgs.zzf;
        goto L37
    L33:
        r05 = zzgs.zze;
        goto L37
    L11:
        if (r03 != 35) goto L13;
        r04 = zzgn.zze;
        goto L24
    L13:
        if (r03 != 842094169) goto L15;
        r04 = zzgn.zzd;
        goto L24
    L15:
        if (r03 != 16) goto L17;
        r04 = zzgn.zzb;
        goto L24
    L17:
        if (r03 == 17) goto L19;
        r04 = zzgn.zza;
        goto L24
    L19:
        r04 = zzgn.zzc;
        goto L24
    L6:
        if ((r02 - ((Long) this.zzl.get(r11)).longValue()) > TimeUnit.SECONDS.toMillis(30)) goto L8;
    }
}
