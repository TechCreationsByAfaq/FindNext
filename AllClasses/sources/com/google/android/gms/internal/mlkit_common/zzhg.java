package com.google.android.gms.internal.mlkit_common;

import S0.r;
import java.util.HashMap;
import p3.c;
import p3.d;
import p3.e;

/* loaded from: classes.dex */
final class zzhg implements d {
    static final zzhg zza = null;
    private static final c zzb = null;
    private static final c zzc = null;
    private static final c zzd = null;

    static {
        zza = new zzhg();
        zzbo r02 = r.m(1);
        HashMap r12 = new HashMap();
        r12.put(r02.annotationType(), r02);
        zzb = new c(r.w(r12), "textEnhancementParam");
        zzbo r03 = r.m(2);
        HashMap r13 = new HashMap();
        r13.put(r03.annotationType(), r03);
        zzc = new c(r.w(r13), "autoWhiteBalanceEnabled");
        zzbo r04 = r.m(3);
        HashMap r14 = new HashMap();
        r14.put(r04.annotationType(), r04);
        zzd = new c(r.w(r14), "lightnessEnhancementParam");
    }

    private zzhg() {
    }

    @Override // p3.InterfaceC1529a
    public final /* bridge */ /* synthetic */ void encode(Object r12, Object r22) {
        zzms r13 = (zzms) r12;
        e r23 = (e) r22;
        throw null;
    }
}
