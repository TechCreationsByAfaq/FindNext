package com.google.android.recaptcha.internal;

import B5.e;
import K2.h;
import L5.D;
import java.util.Iterator;
import o5.C1510j;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
final class zzu extends AbstractC1789i implements e {
    Object zza;
    Object zzb;
    int zzc;
    final /* synthetic */ zzsc zzd;
    final /* synthetic */ zzv zze;

    public zzu(zzsc r12, zzv r22, InterfaceC1690d r32) {
        this.zzd = r12;
        this.zze = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        return new zzu(this.zzd, this.zze, r42);
    }

    @Override // B5.e
    public final /* bridge */ /* synthetic */ Object invoke(Object r12, Object r22) {
        return ((zzu) create((D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r52) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        if (this.zzc == 0) goto L5;
        Iterator r12 = (Iterator) this.zzb;
        zzse r22 = (zzse) this.zza;
        h.R(r52);
    L13:
        if (r12.hasNext() == false) goto L18;
        zzy r53 = (zzy) r12.next();
        this.zza = r22;
        this.zzb = r12;
        this.zzc = 1;
        if (r53.zzd(r22, this) != r02) goto L13;
        return r02;
    L18:
        return new C1510j(C1514n.f14137a);
    L5:
        h.R(r52);
        if (this.zzd.zzS() == false) goto L8;
        r22 = this.zzd.zzj();
        if (r22.zzi().zzd() == 0) goto L20;
        zzv.zzp(this.zze, r22.zzi());
        r12 = zzv.zzn(this.zze).iterator();
        goto L13
    L20:
        return new C1510j(h.s(new zzbd(zzbb.zzb, zzba.zzab, null)));
    L8:
        return new C1510j(h.s(new zzbd(zzbb.zzb, zzba.zzab, null)));
    }
}
