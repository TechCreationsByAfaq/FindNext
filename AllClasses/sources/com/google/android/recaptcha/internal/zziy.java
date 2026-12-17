package com.google.android.recaptcha.internal;

import B5.e;
import K2.h;
import L5.C0316u;
import L5.D;
import L5.InterfaceC0315t;
import android.webkit.WebView;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
final class zziy extends AbstractC1789i implements e {
    Object zza;
    Object zzb;
    Object zzc;
    Object zzd;
    int zze;
    final /* synthetic */ zzja zzf;
    final /* synthetic */ zzen zzg;

    public zziy(zzja r12, zzen r22, InterfaceC1690d r32) {
        this.zzf = r12;
        this.zzg = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        return new zziy(this.zzf, this.zzg, r42);
    }

    @Override // B5.e
    public final /* bridge */ /* synthetic */ Object invoke(Object r12, Object r22) {
        return ((zziy) create((D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r9) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.zze;
        if (r12 == 0) goto L10;
        if (r12 == 1) goto L9;
        h.R(r9);
        if (r12 == 2) goto L24;
        if (r12 != 3) goto L29;
    L26:
        zzcb r92 = this.zzf.zzm();
        zzje r13 = zzje.zzc;
        this.zze = 4;
        if (r92.zzc(r13, this) != r02) goto L29;
    L31:
        return r02;
    L29:
        this.zzg.zza();
        return C1514n.f14137a;
    L24:
        new Integer(this.zzf.zzA().hashCode());
        InterfaceC0315t r93 = this.zzf.zzA();
        this.zze = 3;
        if (((C0316u) r93).p(this) == r02) goto L31;
    L9:
        zzcg r14 = (zzcg) this.zzd;
        zzsc r42 = (zzsc) this.zzc;
        zzja r6 = (zzja) this.zzb;
        zzja r7 = (zzja) this.zza;
        h.R(r9);
    L19:
        r7.zzb = r6.zzC(r42, r14, (WebView) r9);
        new Integer(this.zzf.zzA().hashCode());
        zzja.zzr(this.zzf).zzd();
        zzja.zzr(this.zzf).zze();
        zzja r94 = this.zzf;
        zzsc r15 = zzja.zzs(r94);
        if (r15 != null) goto L22;
        r15 = null;
    L22:
        this.zza = null;
        this.zzb = null;
        this.zzc = null;
        this.zzd = null;
        this.zze = 2;
        if (zzja.zzt(r94, r15, this) == r02) goto L31;
    L10:
        h.R(r9);
        r6 = this.zzf;
        zzsc r95 = zzja.zzs(r6);
        if (r95 != null) goto L13;
        r95 = null;
    L13:
        zzsc r16 = zzja.zzs(this.zzf);
        if (r16 != null) goto L16;
        r16 = null;
    L16:
        zzcg r72 = new zzcg(r16.zzf());
        zzja r17 = this.zzf;
        this.zza = r6;
        this.zzb = r6;
        this.zzc = r95;
        this.zzd = r72;
        this.zze = 1;
        Object r18 = r17.zzw(this);
        if (r18 == r02) goto L31;
        r42 = r95;
        r9 = r18;
        r14 = r72;
        r7 = r6;
        goto L19
    }
}
