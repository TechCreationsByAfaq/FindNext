package com.google.android.gms.internal.auth;

import android.accounts.Account;
import com.google.android.gms.common.api.Status;

/* loaded from: classes.dex */
final class zzad extends zzah {
    final /* synthetic */ zzae zza;

    public zzad(zzae r12) {
        this.zza = r12;
    }

    @Override // com.google.android.gms.internal.auth.zzah, p2.InterfaceC1525c
    public final void zzb(Account r42) {
        zzae r02 = this.zza;
        if (r42 == null) goto L5;
        Status r22 = Status.f10158e;
    L6:
        r02.setResult(new zzai(r22, r42));
        return;
    L5:
        r22 = zzal.zza();
        goto L6
    }
}
