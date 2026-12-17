package com.google.android.recaptcha.internal;

import B5.e;
import K2.h;
import L5.C0316u;
import L5.D;
import L5.F;
import L5.InterfaceC0315t;
import kotlin.jvm.internal.x;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
final class zzam extends AbstractC1789i implements e {
    Object zza;
    int zzb;
    final /* synthetic */ zzan zzc;
    final /* synthetic */ zzen zzd;

    public zzam(zzan r12, zzen r22, InterfaceC1690d r32) {
        this.zzc = r12;
        this.zzd = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        return new zzam(this.zzc, this.zzd, r42);
    }

    @Override // B5.e
    public final /* bridge */ /* synthetic */ Object invoke(Object r12, Object r22) {
        return ((zzam) create((D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r7) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        if (this.zzb == 0) goto L9;
        x r03 = (x) this.zza;
        h.R(r7);     // Catch: Exception -> L7
    L20:
        return C1514n.f14137a;
    L7:
        Exception e6 = e;
    L15:
        InterfaceC0315t r12 = this.zzc.zzf();
        Throwable r04 = (Throwable) r03.f12981a;
        if (r04 != null) goto L18;
        r04 = e6;
    L18:
        ((C0316u) r12).X(r04);
        zzan.zzh(this.zzc, zzao.zza);
        this.zzd.zzb(new zzbd(zzbb.zzb, zzba.zza, e6.getMessage()));
        goto L20
    L9:
        h.R(r7);
        x r72 = new x();
        zzal r13 = new zzal(this.zzc, this.zzd, r72, null);     // Catch: Exception -> L13
        this.zza = r72;     // Catch: Exception -> L13
        this.zzb = 1;     // Catch: Exception -> L13
        if (F.H(60000, r13, this) != r02) goto L20;
        return r02;
    L13:
        e = move-exception;
        r03 = r72;
        e6 = e;
        goto L15
    }
}
