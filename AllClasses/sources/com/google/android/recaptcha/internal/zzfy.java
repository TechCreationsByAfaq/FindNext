package com.google.android.recaptcha.internal;

import B5.e;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.l;
import p5.C1553s;

/* loaded from: classes.dex */
public final class zzfy extends zzfx {
    private final e zza;
    private final String zzb;

    public zzfy(e r12, String r22, Object r32) {
        super(r32);
        this.zza = r12;
        this.zzb = r22;
    }

    @Override // com.google.android.recaptcha.internal.zzfx
    public final boolean zza(Object r52, Method r6, Object[] r7) {
        if (l.c(r6.getName(), this.zzb) == false) goto L13;
        zztf r53 = zzti.zzf();
        if (r7 == null) goto L10;
        List r02 = new ArrayList(r7.length);
        int r12 = 0;
    L8:
        if (r12 >= r7.length) goto L11;
        Object r22 = r7[r12];
        zztg r32 = zzth.zzf();
        r32.zzw(r22.toString());
        r02.add((zzth) r32.zzi());
        r12 = r12 + 1;
    L11:
        r53.zze(r02);
        zzti r54 = (zzti) r53.zzi();
        e r03 = this.zza;
        byte[] r55 = r54.zzd();
        r03.invoke(r7, zzkh.zzh().zzi(r55, 0, r55.length));
        return true;
    L10:
        r02 = C1553s.f14914a;
        goto L11
    L13:
        return false;
    }
}
