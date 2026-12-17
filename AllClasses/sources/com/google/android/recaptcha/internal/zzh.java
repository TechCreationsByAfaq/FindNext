package com.google.android.recaptcha.internal;

import B5.e;
import K2.h;
import L5.D;
import L5.F;
import L5.I;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import o5.C1509i;
import o5.C1510j;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
final class zzh extends AbstractC1789i implements e {
    int zza;
    final /* synthetic */ zzl zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ long zzd;
    private /* synthetic */ Object zze;

    public zzh(zzl r12, String r22, long r32, InterfaceC1690d r52) {
        this.zzb = r12;
        this.zzc = r22;
        this.zzd = r32;
        super(2, r52);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r8, InterfaceC1690d r9) {
        zzh r6 = new zzh(this.zzb, this.zzc, this.zzd, r9);
        r6.zze = r8;
        return r6;
    }

    @Override // B5.e
    public final /* bridge */ /* synthetic */ Object invoke(Object r12, Object r22) {
        return ((zzh) create((D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r12) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        if (this.zza == 0) goto L5;
        zzen r03 = (zzen) this.zze;
        h.R(r12);
    L18:
        String r13 = this.zzc;
        zzsh r22 = zzsi.zzf();
        r22.zze(r13);
        Iterator r122 = ((List) r12).iterator();
    L20:
        if (r122.hasNext() == false) goto L24;
        Object r14 = ((C1510j) r122.next()).f14129a;
        if ((r14 instanceof C1509i) == true) goto L20;
        r22.zzh((zzsi) r14);
        goto L20
    L24:
        zzsi r123 = (zzsi) r22.zzi();
        if (r03 == null) goto L27;
        r03.zza();
    L27:
        return r123;
    L5:
        h.R(r12);
        D r124 = (D) this.zze;
        zzek r15 = zzl.zza(this.zzb);
        if (r15 == null) goto L8;
        r15.zzc(this.zzc);
        zzen r16 = r15.zzf(31);
    L9:
        ArrayList r23 = new ArrayList();
        Iterator r32 = this.zzb.zzd().iterator();
    L11:
        if (r32.hasNext() == false) goto L15;
        zze r6 = (zze) r32.next();
        if (r6.zzl() == false) goto L11;
        r23.add(F.d(r124, new zzg(r6, this.zzc, this.zzd, null)));
        goto L11
    L15:
        I[] r125 = (I[]) r23.toArray(new I[0]);
        I[] r126 = (I[]) Arrays.copyOf(r125, r125.length);
        this.zze = r16;
        this.zza = 1;
        r12 = F.e(r126, this);
        if (r12 == r02) goto L28;
        r03 = r16;
        goto L18
    L28:
        return r02;
    L8:
        r16 = null;
        goto L9
    }
}
