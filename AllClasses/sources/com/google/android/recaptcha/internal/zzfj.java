package com.google.android.recaptcha.internal;

import I2.b;
import K2.h;
import L5.F;
import o5.InterfaceC1505e;
import s5.InterfaceC1690d;
import t5.EnumC1740a;

/* loaded from: classes.dex */
public final class zzfj {
    private final InterfaceC1505e zza;

    public zzfj() {
        int r02 = zzav.zza;
        this.zza = b.L(zzfi.zza);
    }

    public static final /* synthetic */ zzex zza(zzfj r02) {
        return (zzex) r02.zza.getValue();
    }

    public static Object zzc(zzfj r42, zzbr r52, zzsp r6, InterfaceC1690d r7) {
        if ((r7 instanceof zzfg) == false) goto L7;
        zzfg r02 = (zzfg) r7;
        int r12 = r02.zzc;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.zzc = r12 - Integer.MIN_VALUE;
    L8:
        Object r72 = r02.zza;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r22 = r02.zzc;
        if (r22 == 0) goto L14;
        if (r22 != 1) goto L13;
        h.R(r72);
    L17:
        return r72;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        h.R(r72);
        zzfh r73 = new zzfh(r42, r52, r6, null);
        r02.zzc = 1;
        r72 = F.h(r73, r02);
        if (r72 != r13) goto L17;
        return r13;
    L7:
        r02 = new zzfg(r42, r7);
        goto L8
    }

    public final Object zzb(zzbr r12, zzsp r22, InterfaceC1690d r32) {
        return zzc(this, r12, r22, r32);
    }
}
