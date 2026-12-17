package com.google.android.gms.internal.mlkit_common;

import S0.r;
import java.util.HashMap;
import p3.c;
import p3.d;
import p3.e;

/* loaded from: classes.dex */
final class zzgo implements d {
    static final zzgo zza = null;
    private static final c zzb = null;
    private static final c zzc = null;
    private static final c zzd = null;
    private static final c zze = null;

    static {
        zza = new zzgo();
        zzbo r02 = r.m(1);
        HashMap r12 = new HashMap();
        r12.put(r02.annotationType(), r02);
        zzb = new c(r.w(r12), "modelInfo");
        zzbo r03 = r.m(2);
        HashMap r13 = new HashMap();
        r13.put(r03.annotationType(), r03);
        zzc = new c(r.w(r13), "initialDownloadConditions");
        zzbo r04 = r.m(3);
        HashMap r14 = new HashMap();
        r14.put(r04.annotationType(), r04);
        zzd = new c(r.w(r14), "updateDownloadConditions");
        zzbo r05 = r.m(4);
        HashMap r15 = new HashMap();
        r15.put(r05.annotationType(), r05);
        zze = new c(r.w(r15), "isModelUpdateEnabled");
    }

    private zzgo() {
    }

    @Override // p3.InterfaceC1529a
    public final /* bridge */ /* synthetic */ void encode(Object r22, Object r32) {
        e r33 = (e) r32;
        r33.add(zzb, ((zzmd) r22).zza());
        r33.add(zzc, null);
        r33.add(zzd, null);
        r33.add(zze, null);
    }
}
