package com.google.android.recaptcha.internal;

import java.lang.reflect.Method;
import java.util.List;
import kotlin.jvm.internal.l;
import p5.AbstractC1544j;
import p5.C1553s;

/* loaded from: classes.dex */
public final class zzga extends zzfx {
    private final zzfz zza;
    private final String zzb;

    public zzga(zzfz r12, String r22, Object r32) {
        super(r32);
        this.zza = r12;
        this.zzb = r22;
    }

    @Override // com.google.android.recaptcha.internal.zzfx
    public final boolean zza(Object r12, Method r22, Object[] r32) {
        if (l.c(r22.getName(), this.zzb) == false) goto L10;
        zzfz r13 = this.zza;
        if (r32 == null) goto L7;
        List r23 = AbstractC1544j.U(r32);
    L8:
        r13.zzb(r23);
        return true;
    L7:
        r23 = C1553s.f14914a;
        goto L8
    L10:
        return false;
    }
}
