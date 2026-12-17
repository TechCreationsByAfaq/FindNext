package com.google.android.gms.internal.auth;

import com.google.android.gms.common.api.Status;

/* loaded from: classes.dex */
final class zzaf extends zzah {
    final /* synthetic */ zzag zza;

    public zzaf(zzag r12) {
        this.zza = r12;
    }

    @Override // com.google.android.gms.internal.auth.zzah, p2.InterfaceC1525c
    public final void zzc(boolean r32) {
        zzag r02 = this.zza;
        if (r32 == false) goto L5;
        Status r33 = Status.f10158e;
    L6:
        r02.setResult(new zzak(r33));
        return;
    L5:
        r33 = zzal.zza();
        goto L6
    }
}
