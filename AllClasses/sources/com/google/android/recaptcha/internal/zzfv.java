package com.google.android.recaptcha.internal;

import B5.e;
import K2.h;
import L5.D;
import java.util.ArrayList;
import o5.C1514n;
import p5.AbstractC1545k;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
final class zzfv extends AbstractC1789i implements e {
    final /* synthetic */ String[] zza;
    final /* synthetic */ zzfw zzb;
    final /* synthetic */ String zzc;

    public zzfv(String[] r12, zzfw r22, String r32, InterfaceC1690d r42) {
        this.zza = r12;
        this.zzb = r22;
        this.zzc = r32;
        super(2, r42);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        return new zzfv(this.zza, this.zzb, this.zzc, r52);
    }

    @Override // B5.e
    public final /* bridge */ /* synthetic */ Object invoke(Object r12, Object r22) {
        return ((zzfv) create((D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r8) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        h.R(r8);
        String[] r82 = this.zza;
        int r03 = r82.length;
        ArrayList r12 = new ArrayList(r03);
        int r22 = 0;
    L3:
        if (r22 >= r03) goto L5;
        r12.add("\"" + r82[r22] + "\"");
        r22 = r22 + 1;
        goto L3
    L5:
        zzfw r83 = this.zzb;
        String r04 = this.zzc;
        zzfw.zza(r83).evaluateJavascript(r04 + "(" + AbstractC1545k.z0(r12, ",", null, null, null, 62) + ")", null);
        return C1514n.f14137a;
    }
}
