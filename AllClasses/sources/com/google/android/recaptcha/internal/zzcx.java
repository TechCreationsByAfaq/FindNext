package com.google.android.recaptcha.internal;

import o5.C1510j;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1783c;

/* loaded from: classes.dex */
final class zzcx extends AbstractC1783c {
    /* synthetic */ Object zza;
    final /* synthetic */ zzdc zzb;
    int zzc;

    public zzcx(zzdc r12, InterfaceC1690d r22) {
        this.zzb = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r22) {
        this.zza = r22;
        this.zzc |= Integer.MIN_VALUE;
        Object r23 = this.zzb.mo8executegIAlus(null, this);
        if (r23 != EnumC1740a.f15587a) goto L6;
        return r23;
    L6:
        return new C1510j(r23);
    }
}
