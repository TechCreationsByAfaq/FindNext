package com.google.android.recaptcha.internal;

import L5.C0290d0;
import L5.D;
import L5.E0;
import L5.F;
import L5.P;
import Q5.c;
import Q5.m;
import S5.d;
import S5.e;
import d4.AbstractC0984a;
import java.util.concurrent.Executors;

/* loaded from: classes.dex */
public final class zzbi {
    private final D zza;
    private final D zzb;
    private final D zzc;
    private final D zzd;

    public zzbi() {
        E0 r12 = F.c();
        e r22 = P.f3565a;
        this.zza = new c(AbstractC0984a.M(r12, m.f5990a));
        c r02 = F.b(new C0290d0(Executors.newSingleThreadExecutor()));
        F.x(r02, null, new zzbh(null), 3);
        this.zzb = r02;
        this.zzc = F.b(d.f6792a);
        c r03 = F.b(new C0290d0(Executors.newSingleThreadExecutor()));
        F.x(r03, null, new zzbg(null), 3);
        this.zzd = r03;
    }

    public final D zza() {
        return this.zzc;
    }

    public final D zzb() {
        return this.zza;
    }

    public final D zzc() {
        return this.zzd;
    }

    public final D zzd() {
        return this.zzb;
    }
}
