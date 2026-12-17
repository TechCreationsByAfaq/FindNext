package com.google.android.recaptcha.internal;

import B5.e;
import K2.h;
import L5.D;
import android.app.Application;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
final class zzco extends AbstractC1789i implements e {
    int zza;
    final /* synthetic */ Application zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ long zzd;

    public zzco(Application r12, String r22, long r32, InterfaceC1690d r52) {
        this.zzb = r12;
        this.zzc = r22;
        this.zzd = r32;
        super(2, r52);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r7, InterfaceC1690d r8) {
        return new zzco(this.zzb, this.zzc, this.zzd, r8);
    }

    @Override // B5.e
    public final /* bridge */ /* synthetic */ Object invoke(Object r12, Object r22) {
        return ((zzco) create((D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r6) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.zza;
        h.R(r6);
        if (r12 != 0) goto L8;
        Application r62 = this.zzb;
        String r13 = this.zzc;
        long r22 = this.zzd;
        this.zza = 1;
        r6 = zzcq.zzb(r62, r13, r22, this);
        if (r6 != r02) goto L8;
        return r02;
    L8:
        return r6;
    }
}
