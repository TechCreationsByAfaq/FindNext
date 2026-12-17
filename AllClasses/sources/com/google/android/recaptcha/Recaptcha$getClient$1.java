package com.google.android.recaptcha;

import o5.C1510j;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1783c;

/* loaded from: classes.dex */
public final class Recaptcha$getClient$1 extends AbstractC1783c {
    /* synthetic */ Object zza;
    final /* synthetic */ Recaptcha zzb;
    int zzc;

    public Recaptcha$getClient$1(Recaptcha r12, InterfaceC1690d r22) {
        this.zzb = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r7) {
        this.zza = r7;
        this.zzc |= Integer.MIN_VALUE;
        Object r72 = this.zzb.m6getClientBWLJW6A(null, null, 0, this);
        if (r72 != EnumC1740a.f15587a) goto L6;
        return r72;
    L6:
        return new C1510j(r72);
    }
}
