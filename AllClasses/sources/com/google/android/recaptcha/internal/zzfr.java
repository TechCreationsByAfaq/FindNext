package com.google.android.recaptcha.internal;

import B5.e;
import K2.h;
import L5.D;
import L5.F;
import kotlin.jvm.internal.y;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
final class zzfr extends AbstractC1789i implements e {
    final /* synthetic */ Exception zza;
    final /* synthetic */ zzgd zzb;
    final /* synthetic */ zzft zzc;
    private /* synthetic */ Object zzd;

    public zzfr(Exception r12, zzgd r22, zzft r32, InterfaceC1690d r42) {
        this.zza = r12;
        this.zzb = r22;
        this.zzc = r32;
        super(2, r42);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r52, InterfaceC1690d r6) {
        zzfr r02 = new zzfr(this.zza, this.zzb, this.zzc, r6);
        r02.zzd = r52;
        return r02;
    }

    @Override // B5.e
    public final /* bridge */ /* synthetic */ Object invoke(Object r12, Object r22) {
        return ((zzfr) create((D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r7) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        h.R(r7);
        D r72 = (D) this.zzd;
        Exception r03 = this.zza;
        if ((r03 instanceof zzce) == false) goto L5;
        zztd r04 = ((zzce) r03).zza();
        r04.zze(this.zzb.zza());
    L6:
        zzte r05 = (zzte) r04.zzi();
        r05.zzl();
        r05.zzk();
        y.a(this.zza.getClass()).b();
        this.zza.getMessage();
        zzgd r12 = this.zzb;
        zzbn r22 = r12.zzb();
        zzbn r13 = r12.zza;
        if (r13 != null) goto L9;
        r13 = null;
    L9:
        zzrl r14 = zzev.zza(r22, r13);
        String r23 = this.zzb.zzd();
        if (r23.length() != 0) goto L13;
        r23 = "recaptcha.m.Main.rge";
    L13:
        if (F.s(r72) == false) goto L16;
        zzft r73 = this.zzc;
        zzkh r32 = zzkh.zzh();
        byte[] r06 = r05.zzd();
        String r07 = r32.zzi(r06, 0, r06.length);
        zzkh r33 = zzkh.zzh();
        byte[] r15 = r14.zzd();
        zzft.zze(r73, r23, new String[]{r07, r33.zzi(r15, 0, r15.length)});
    L16:
        return C1514n.f14137a;
    L5:
        zzgd r08 = this.zzb;
        zztd r16 = zzte.zzf();
        r16.zze(r08.zza());
        r16.zzr(2);
        r16.zzq(2);
        r04 = r16;
        goto L6
    }
}
