package com.google.android.gms.internal.mlkit_common;

import B.O;
import E3.b;
import android.content.Context;
import b2.AbstractC0730c;
import b2.C0728a;
import b2.C0729b;
import c2.C0786a;
import e2.C1017h;
import e2.i;
import k3.m;

/* loaded from: classes.dex */
public final class zzqh implements zzpr {
    private b zza;
    private final b zzb;
    private final zzpt zzc;

    public zzqh(Context r32, zzpt r42) {
        this.zzc = r42;
        C0786a r43 = C0786a.f9817e;
        i.b(r32);
        final O r33 = i.a().c(r43);
        if (C0786a.f9816d.contains(new C0729b("json")) == false) goto L5;
        this.zza = new m(new zzqe(r33));
    L5:
        this.zzb = new m(new zzqf(r33));
    }

    public static AbstractC0730c zzb(zzpt r12, zzpq r22) {
        return new C0728a(r22.zze(r12.zza(), false));
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzpr
    public final void zza(zzpq r32) {
        if (this.zzc.zza() != 0) goto L8;
        b r02 = this.zza;
        if (r02 == null) goto L10;
        ((C1017h) r02.get()).a(zzb(this.zzc, r32));
        return;
    L10:
        return;
    L8:
        ((C1017h) this.zzb.get()).a(zzb(this.zzc, r32));
    }
}
