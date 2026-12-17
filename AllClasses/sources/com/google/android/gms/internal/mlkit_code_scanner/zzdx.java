package com.google.android.gms.internal.mlkit_code_scanner;

import S0.r;
import java.util.HashMap;
import p3.c;
import p3.d;
import p3.e;

/* loaded from: classes.dex */
final class zzdx implements d {
    static final zzdx zza = null;
    private static final c zzb = null;
    private static final c zzc = null;
    private static final c zzd = null;
    private static final c zze = null;

    static {
        zza = new zzdx();
        zzah r02 = r.l(1);
        HashMap r12 = new HashMap();
        r12.put(r02.annotationType(), r02);
        zzb = new c(r.w(r12), "supportedFormats");
        zzah r03 = r.l(2);
        HashMap r13 = new HashMap();
        r13.put(r03.annotationType(), r03);
        zzc = new c(r.w(r13), "durationMs");
        zzah r04 = r.l(3);
        HashMap r14 = new HashMap();
        r14.put(r04.annotationType(), r04);
        zzd = new c(r.w(r14), "errorCode");
        zzah r05 = r.l(4);
        HashMap r15 = new HashMap();
        r15.put(r05.annotationType(), r05);
        zze = new c(r.w(r15), "allowManualInput");
    }

    private zzdx() {
    }

    @Override // p3.InterfaceC1529a
    public final /* bridge */ /* synthetic */ void encode(Object r32, Object r42) {
        zzix r33 = (zzix) r32;
        e r43 = (e) r42;
        r43.add(zzb, r33.zzc());
        r43.add(zzc, r33.zzd());
        r43.add(zzd, r33.zza());
        r43.add(zze, r33.zzb());
    }
}
