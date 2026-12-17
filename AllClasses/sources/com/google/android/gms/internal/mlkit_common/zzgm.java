package com.google.android.gms.internal.mlkit_common;

import S0.r;
import java.util.HashMap;
import p3.c;
import p3.d;
import p3.e;

/* loaded from: classes.dex */
final class zzgm implements d {
    static final zzgm zza = null;
    private static final c zzb = null;
    private static final c zzc = null;
    private static final c zzd = null;
    private static final c zze = null;
    private static final c zzf = null;
    private static final c zzg = null;
    private static final c zzh = null;

    static {
        zza = new zzgm();
        zzbo r02 = r.m(1);
        HashMap r12 = new HashMap();
        r12.put(r02.annotationType(), r02);
        zzb = new c(r.w(r12), "options");
        zzbo r03 = r.m(2);
        HashMap r13 = new HashMap();
        r13.put(r03.annotationType(), r03);
        zzc = new c(r.w(r13), "roughDownloadDurationMs");
        zzbo r04 = r.m(3);
        HashMap r14 = new HashMap();
        r14.put(r04.annotationType(), r04);
        zzd = new c(r.w(r14), "errorCode");
        zzbo r05 = r.m(4);
        HashMap r15 = new HashMap();
        r15.put(r05.annotationType(), r05);
        zze = new c(r.w(r15), "exactDownloadDurationMs");
        zzbo r06 = r.m(5);
        HashMap r16 = new HashMap();
        r16.put(r06.annotationType(), r06);
        zzf = new c(r.w(r16), "downloadStatus");
        zzbo r07 = r.m(6);
        HashMap r17 = new HashMap();
        r17.put(r07.annotationType(), r07);
        zzg = new c(r.w(r17), "downloadFailureStatus");
        zzbo r08 = r.m(7);
        HashMap r18 = new HashMap();
        r18.put(r08.annotationType(), r08);
        zzh = new c(r.w(r18), "mddDownloadErrorCodes");
    }

    private zzgm() {
    }

    @Override // p3.InterfaceC1529a
    public final /* bridge */ /* synthetic */ void encode(Object r32, Object r42) {
        zzlu r33 = (zzlu) r32;
        e r43 = (e) r42;
        r43.add(zzb, r33.zzc());
        r43.add(zzc, r33.zzf());
        r43.add(zzd, r33.zza());
        r43.add(zze, r33.zze());
        r43.add(zzf, r33.zzb());
        r43.add(zzg, r33.zzd());
        r43.add(zzh, null);
    }
}
