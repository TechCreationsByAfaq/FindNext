package com.google.android.gms.internal.mlkit_common;

import S0.r;
import java.util.HashMap;
import p3.c;
import p3.d;
import p3.e;

/* loaded from: classes.dex */
final class zzgn implements d {
    static final zzgn zza = null;
    private static final c zzb = null;
    private static final c zzc = null;
    private static final c zzd = null;
    private static final c zze = null;
    private static final c zzf = null;
    private static final c zzg = null;
    private static final c zzh = null;
    private static final c zzi = null;
    private static final c zzj = null;

    static {
        zza = new zzgn();
        zzbo r02 = r.m(1);
        HashMap r12 = new HashMap();
        r12.put(r02.annotationType(), r02);
        zzb = new c(r.w(r12), "name");
        zzbo r03 = r.m(2);
        HashMap r13 = new HashMap();
        r13.put(r03.annotationType(), r03);
        zzc = new c(r.w(r13), "version");
        zzbo r04 = r.m(3);
        HashMap r14 = new HashMap();
        r14.put(r04.annotationType(), r04);
        zzd = new c(r.w(r14), "source");
        zzbo r05 = r.m(4);
        HashMap r15 = new HashMap();
        r15.put(r05.annotationType(), r05);
        zze = new c(r.w(r15), "uri");
        zzbo r06 = r.m(5);
        HashMap r16 = new HashMap();
        r16.put(r06.annotationType(), r06);
        zzf = new c(r.w(r16), "hash");
        zzbo r07 = r.m(6);
        HashMap r17 = new HashMap();
        r17.put(r07.annotationType(), r07);
        zzg = new c(r.w(r17), "modelType");
        zzbo r08 = r.m(7);
        HashMap r18 = new HashMap();
        r18.put(r08.annotationType(), r08);
        zzh = new c(r.w(r18), "size");
        zzbo r09 = r.m(8);
        HashMap r19 = new HashMap();
        r19.put(r09.annotationType(), r09);
        zzi = new c(r.w(r19), "hasLabelMap");
        zzbo r010 = r.m(9);
        HashMap r110 = new HashMap();
        r110.put(r010.annotationType(), r010);
        zzj = new c(r.w(r110), "isManifestModel");
    }

    private zzgn() {
    }

    @Override // p3.InterfaceC1529a
    public final /* bridge */ /* synthetic */ void encode(Object r42, Object r52) {
        zzlz r43 = (zzlz) r42;
        e r53 = (e) r52;
        r53.add(zzb, r43.zzd());
        r53.add(zzc, null);
        r53.add(zzd, r43.zzb());
        r53.add(zze, null);
        r53.add(zzf, r43.zzc());
        r53.add(zzg, r43.zza());
        r53.add(zzh, null);
        r53.add(zzi, null);
        r53.add(zzj, null);
    }
}
