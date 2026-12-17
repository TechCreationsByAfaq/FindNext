package com.google.android.recaptcha.internal;

import B5.e;
import K2.h;
import L5.D;
import java.util.Timer;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
final class zzeq extends AbstractC1789i implements e {
    final /* synthetic */ zzes zza;

    public zzeq(zzes r12, InterfaceC1690d r22) {
        this.zza = r12;
        super(2, r22);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r22, InterfaceC1690d r32) {
        return new zzeq(this.zza, r32);
    }

    @Override // B5.e
    public final /* bridge */ /* synthetic */ Object invoke(Object r12, Object r22) {
        return ((zzeq) create((D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r32) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        h.R(r32);
        zzes r33 = this.zza;
        monitor-enter(zzeo.class);
        zzei r12 = zzes.zzb(r33);     // Catch: Throwable -> L11
        if (r12 != null) goto L7;
    L14:
        zzes.zze(r33);     // Catch: Throwable -> L11
        monitor-exit(zzeo.class);
        return C1514n.f14137a;
    L7:
        if (r12.zzb() != 0) goto L14;
        Timer r13 = zzes.zzc();     // Catch: Throwable -> L11
        if (r13 == null) goto L13;
        r13.cancel();     // Catch: Throwable -> L11
    L13:
        zzes.zzf(null);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }
}
