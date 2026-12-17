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
final class zzil extends AbstractC1789i implements e {
    Object zza;
    int zzb;
    final /* synthetic */ zzja zzc;

    public zzil(zzja r12, InterfaceC1690d r22) {
        this.zzc = r12;
        super(2, r22);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r22, InterfaceC1690d r32) {
        return new zzil(this.zzc, r32);
    }

    @Override // B5.e
    public final /* bridge */ /* synthetic */ Object invoke(Object r12, Object r22) {
        return ((zzil) create((D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r7) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.zzb;
        if (r12 == 0) goto L11;
        if (r12 == 1) goto L10;
        if (r12 == 2) goto L9;
        h.R(r7);
        if (r12 != 3) goto L20;
    L17:
        ((WebView) r7).addJavascriptInterface(this.zzc.zzq(), "RN");
        zzja r72 = this.zzc;
        this.zzb = 4;
        r7 = r72.zzw(this);
        if (r7 != r02) goto L20;
    L22:
        return r02;
    L20:
        ((WebView) r7).setWebViewClient(new zzik(this.zzc));
        return C1514n.f14137a;
    L9:
        zzja r13 = (zzja) this.zza;
        h.R(r7);
    L15:
        ((WebView) r7).getSettings().setJavaScriptEnabled(true);
        zzja r73 = this.zzc;
        this.zza = null;
        this.zzb = 3;
        r7 = r73.zzw(this);
        if (r7 == r02) goto L22;
    L10:
        h.R(r7);
    L13:
        ((WebView) r7).removeJavascriptInterface("RN");
        zzja r74 = this.zzc;
        this.zza = r74;
        this.zzb = 2;
        r7 = r74.zzw(this);
        if (r7 == r02) goto L22;
    L11:
        h.R(r7);
        zzja r75 = this.zzc;
        this.zzb = 1;
        r7 = r75.zzw(this);
        if (r7 == r02) goto L22;
        goto L13
    }
}
