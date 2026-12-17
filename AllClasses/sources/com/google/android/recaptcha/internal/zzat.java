package com.google.android.recaptcha.internal;

import B5.a;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.m;
import p5.AbstractC1557w;

/* loaded from: classes.dex */
final class zzat extends m implements a {
    public static final zzat zza = null;

    static {
        zza = new zzat();
    }

    public zzat() {
        super(0);
    }

    public static final Map zza() {
        Map r02 = zzav.zzc();
        LinkedHashMap r12 = new LinkedHashMap(AbstractC1557w.X(r02.size()));
        Iterator r03 = r02.entrySet().iterator();
    L4:
        if (r03.hasNext() == false) goto L6;
        Map.Entry r22 = (Map.Entry) r03.next();
        r12.put(r22.getKey(), ((zzaw) r22.getValue()).zzb());
        goto L4
    L6:
        return r12;
    }

    @Override // B5.a
    public final /* bridge */ /* synthetic */ Object invoke() {
        return zza();
    }
}
