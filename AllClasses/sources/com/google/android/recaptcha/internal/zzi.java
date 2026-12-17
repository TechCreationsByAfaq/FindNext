package com.google.android.recaptcha.internal;

import o5.C1510j;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1783c;

/* loaded from: classes.dex */
final class zzi extends AbstractC1783c {
    /* synthetic */ Object zza;
    final /* synthetic */ zzl zzb;
    int zzc;

    public zzi(zzl r12, InterfaceC1690d r22) {
        this.zzb = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r7) {
        this.zza = r7;
        this.zzc |= Integer.MIN_VALUE;
        Object r72 = this.zzb.zzc(0, null, null, this);
        if (r72 != EnumC1740a.f15587a) goto L6;
        return r72;
    L6:
        return new C1510j(r72);
    }
}
