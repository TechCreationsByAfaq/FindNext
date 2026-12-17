package com.google.android.gms.internal.mlkit_common;

import S0.r;
import java.util.HashMap;
import p3.c;
import p3.d;
import p3.e;

/* loaded from: classes.dex */
final class zzgg implements d {
    static final zzgg zza = null;
    private static final c zzb = null;

    static {
        zza = new zzgg();
        zzbo r02 = r.m(1);
        HashMap r12 = new HashMap();
        r12.put(r02.annotationType(), r02);
        zzb = new c(r.w(r12), "api");
    }

    private zzgg() {
    }

    @Override // p3.InterfaceC1529a
    public final /* bridge */ /* synthetic */ void encode(Object r22, Object r32) {
        ((e) r32).add(zzb, ((zzlh) r22).zza());
    }
}
