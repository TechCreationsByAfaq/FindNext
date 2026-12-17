package com.google.android.recaptcha.internal;

import B5.e;
import K2.h;
import L5.D;
import android.webkit.WebView;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
final class zziq extends AbstractC1789i implements e {
    int zza;
    final /* synthetic */ zzja zzb;
    final /* synthetic */ String zzc;

    public zziq(zzja r12, String r22, InterfaceC1690d r32) {
        this.zzb = r12;
        this.zzc = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        return new zziq(this.zzb, this.zzc, r42);
    }

    @Override // B5.e
    public final /* bridge */ /* synthetic */ Object invoke(Object r12, Object r22) {
        return ((zziq) create((D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r42) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.zza;
        h.R(r42);
        if (r12 != 0) goto L8;
        zzja r43 = this.zzb;
        this.zza = 1;
        r42 = r43.zzw(this);
        if (r42 != r02) goto L8;
        return r02;
    L8:
        ((WebView) r42).evaluateJavascript("recaptcha.m.Main.execute(\"" + this.zzc + "\")", null);
        return C1514n.f14137a;
    }
}
