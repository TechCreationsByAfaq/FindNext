package com.google.android.recaptcha.internal;

import B5.e;
import K2.h;
import L5.D;
import L5.F;
import L5.InterfaceC0302j0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import o5.C1510j;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
final class zzs extends AbstractC1789i implements e {
    int zza;
    final /* synthetic */ zzv zzb;
    final /* synthetic */ String zzc;
    private /* synthetic */ Object zzd;

    public zzs(zzv r12, String r22, InterfaceC1690d r32) {
        this.zzb = r12;
        this.zzc = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        zzs r02 = new zzs(this.zzb, this.zzc, r52);
        r02.zzd = r42;
        return r02;
    }

    @Override // B5.e
    public final /* bridge */ /* synthetic */ Object invoke(Object r12, Object r22) {
        return ((zzs) create((D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r9) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.zza;
        h.R(r9);
        if (r12 != 0) goto L19;
        D r92 = (D) this.zzd;
        ArrayList r13 = new ArrayList();
        zzv r22 = this.zzb;
        String r32 = this.zzc;
        r22.zzo().put(r32, r13);
        ArrayList r23 = new ArrayList();
        List r33 = zzv.zzn(this.zzb);
        ArrayList r42 = new ArrayList();
        Iterator r34 = r33.iterator();
    L7:
        if (r34.hasNext() == false) goto L11;
        Object r52 = r34.next();
        if (((zzy) r52).zzf() == false) goto L7;
        r42.add(r52);
        goto L7
    L11:
        Iterator r35 = r42.iterator();
    L13:
        if (r35.hasNext() == false) goto L15;
        r23.add(F.x(r92, null, new zzr((zzy) r35.next(), this.zzc, r13, null), 3));
        goto L13
    L15:
        InterfaceC0302j0[] r93 = (InterfaceC0302j0[]) r23.toArray(new InterfaceC0302j0[0]);
        InterfaceC0302j0[] r94 = (InterfaceC0302j0[]) Arrays.copyOf(r93, r93.length);
        this.zza = 1;
        if (F.w(r94, this) != r02) goto L19;
        return r02;
    L19:
        return new C1510j(zzv.zzm(this.zzb, this.zzc));
    }
}
