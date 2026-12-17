package com.google.android.gms.internal.mlkit_vision_common;

import S0.r;
import java.util.HashMap;
import p3.c;
import p3.d;
import p3.e;

/* loaded from: classes.dex */
final class zzfg implements d {
    static final zzfg zza = null;
    private static final c zzb = null;
    private static final c zzc = null;
    private static final c zzd = null;
    private static final c zze = null;
    private static final c zzf = null;
    private static final c zzg = null;
    private static final c zzh = null;
    private static final c zzi = null;
    private static final c zzj = null;
    private static final c zzk = null;
    private static final c zzl = null;
    private static final c zzm = null;
    private static final c zzn = null;
    private static final c zzo = null;

    static {
        zza = new zzfg();
        zzah r02 = r.n(1);
        HashMap r12 = new HashMap();
        r12.put(r02.annotationType(), r02);
        zzb = new c(r.w(r12), "appId");
        zzah r03 = r.n(2);
        HashMap r13 = new HashMap();
        r13.put(r03.annotationType(), r03);
        zzc = new c(r.w(r13), "appVersion");
        zzah r04 = r.n(3);
        HashMap r14 = new HashMap();
        r14.put(r04.annotationType(), r04);
        zzd = new c(r.w(r14), "firebaseProjectId");
        zzah r05 = r.n(4);
        HashMap r15 = new HashMap();
        r15.put(r05.annotationType(), r05);
        zze = new c(r.w(r15), "mlSdkVersion");
        zzah r06 = r.n(5);
        HashMap r16 = new HashMap();
        r16.put(r06.annotationType(), r06);
        zzf = new c(r.w(r16), "tfliteSchemaVersion");
        zzah r07 = r.n(6);
        HashMap r17 = new HashMap();
        r17.put(r07.annotationType(), r07);
        zzg = new c(r.w(r17), "gcmSenderId");
        zzah r08 = r.n(7);
        HashMap r18 = new HashMap();
        r18.put(r08.annotationType(), r08);
        zzh = new c(r.w(r18), "apiKey");
        zzah r09 = r.n(8);
        HashMap r19 = new HashMap();
        r19.put(r09.annotationType(), r09);
        zzi = new c(r.w(r19), "languages");
        zzah r010 = r.n(9);
        HashMap r110 = new HashMap();
        r110.put(r010.annotationType(), r010);
        zzj = new c(r.w(r110), "mlSdkInstanceId");
        zzah r011 = r.n(10);
        HashMap r111 = new HashMap();
        r111.put(r011.annotationType(), r011);
        zzk = new c(r.w(r111), "isClearcutClient");
        zzah r012 = r.n(11);
        HashMap r112 = new HashMap();
        r112.put(r012.annotationType(), r012);
        zzl = new c(r.w(r112), "isStandaloneMlkit");
        zzah r013 = r.n(12);
        HashMap r113 = new HashMap();
        r113.put(r013.annotationType(), r013);
        zzm = new c(r.w(r113), "isJsonLogging");
        zzah r014 = r.n(13);
        HashMap r114 = new HashMap();
        r114.put(r014.annotationType(), r014);
        zzn = new c(r.w(r114), "buildLevel");
        zzah r015 = r.n(14);
        HashMap r115 = new HashMap();
        r115.put(r015.annotationType(), r015);
        zzo = new c(r.w(r115), "optionalModuleVersion");
    }

    private zzfg() {
    }

    @Override // p3.InterfaceC1529a
    public final /* bridge */ /* synthetic */ void encode(Object r42, Object r52) {
        zzin r43 = (zzin) r42;
        e r53 = (e) r52;
        r53.add(zzb, r43.zzg());
        r53.add(zzc, r43.zzh());
        r53.add(zzd, null);
        r53.add(zze, r43.zzj());
        r53.add(zzf, r43.zzk());
        r53.add(zzg, null);
        r53.add(zzh, null);
        r53.add(zzi, r43.zza());
        r53.add(zzj, r43.zzi());
        r53.add(zzk, r43.zzb());
        r53.add(zzl, r43.zzd());
        r53.add(zzm, r43.zzc());
        r53.add(zzn, r43.zze());
        r53.add(zzo, r43.zzf());
    }
}
