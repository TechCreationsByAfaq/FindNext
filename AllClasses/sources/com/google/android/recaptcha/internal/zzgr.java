package com.google.android.recaptcha.internal;

import B5.e;
import kotlin.jvm.internal.m;
import o5.C1514n;

/* loaded from: classes.dex */
final class zzgr extends m implements e {
    final /* synthetic */ zzgd zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ int zzc;

    public zzgr(zzgd r12, String r22, int r32) {
        this.zza = r12;
        this.zzb = r22;
        this.zzc = r32;
        super(2);
    }

    @Override // B5.e
    public final /* bridge */ /* synthetic */ Object invoke(Object r32, Object r42) {
        Object[] r33 = (Object[]) r32;
        String r12 = this.zzb;
        this.zza.zzi().zzb(r12, new String[]{(String) r42});
        int r43 = this.zzc;
        if (r43 == (-1)) goto L6;
        this.zza.zzc().zze(r43, r33);
    L6:
        return C1514n.f14137a;
    }
}
