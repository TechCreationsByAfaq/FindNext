package com.google.android.recaptcha.internal;

import B5.e;
import K2.h;
import L5.D;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
final class zzbg extends AbstractC1789i implements e {
    public zzbg(InterfaceC1690d r22) {
        super(2, r22);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r12, InterfaceC1690d r22) {
        return new zzbg(r22);
    }

    @Override // B5.e
    public final /* bridge */ /* synthetic */ Object invoke(Object r12, Object r22) {
        return ((zzbg) create((D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r22) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        h.R(r22);
        Thread.currentThread().setPriority(8);
        return C1514n.f14137a;
    }
}
