package com.google.android.recaptcha.internal;

import B5.e;
import K2.h;
import L5.D;
import L5.F;
import L5.I;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import o5.C1509i;
import o5.C1510j;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
final class zzk extends AbstractC1789i implements e {
    int zza;
    final /* synthetic */ zzl zzb;
    final /* synthetic */ zzek zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ zzsc zze;
    private /* synthetic */ Object zzf;

    public zzk(zzl r12, zzek r22, long r32, zzsc r52, InterfaceC1690d r6) {
        this.zzb = r12;
        this.zzc = r22;
        this.zzd = r32;
        this.zze = r52;
        super(2, r6);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r9, InterfaceC1690d r10) {
        zzk r7 = new zzk(this.zzb, this.zzc, this.zzd, this.zze, r10);
        r7.zzf = r9;
        return r7;
    }

    @Override // B5.e
    public final /* bridge */ /* synthetic */ Object invoke(Object r12, Object r22) {
        return ((zzk) create((D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r12) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        if (this.zza == 0) goto L5;
        zzen r03 = (zzen) this.zzf;
        h.R(r12);
    L12:
        List r122 = (List) r12;
        if ((r122 instanceof Collection) == true) goto L15;
    L17:
        Iterator r123 = r122.iterator();
    L19:
        if (r123.hasNext() == false) goto L23;
        if ((((C1510j) r123.next()).f14129a instanceof C1509i) == true) goto L19;
        r03.zza();
        Object r124 = C1514n.f14137a;
    L25:
        return new C1510j(r124);
    L23:
        zzbd r125 = new zzbd(zzbb.zzb, zzba.zzY, null);
        r03.zzb(r125);
        r124 = h.s(r125);
        goto L25
    L15:
        if (r122.isEmpty() == false) goto L17;
    L5:
        h.R(r12);
        D r126 = (D) this.zzf;
        zzl.zze(this.zzb, this.zzc);
        zzek r13 = this.zzc;
        r13.zzc(r13.zzd());
        zzen r14 = r13.zzf(30);
        ArrayList r22 = new ArrayList();
        Iterator r32 = this.zzb.zzd().iterator();
    L7:
        if (r32.hasNext() == false) goto L9;
        r22.add(F.d(r126, new zzj((zze) r32.next(), this.zzd, this.zze, null)));
        goto L7
    L9:
        I[] r127 = (I[]) r22.toArray(new I[0]);
        I[] r128 = (I[]) Arrays.copyOf(r127, r127.length);
        this.zzf = r14;
        this.zza = 1;
        r12 = F.e(r128, this);
        if (r12 == r02) goto L30;
        r03 = r14;
        goto L12
    L30:
        return r02;
    }
}
