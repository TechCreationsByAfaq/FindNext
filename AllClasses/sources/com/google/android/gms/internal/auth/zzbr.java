package com.google.android.gms.internal.auth;

import com.google.android.gms.common.api.Status;

/* loaded from: classes.dex */
final class zzbr extends zzbd {
    final /* synthetic */ zzbs zza;

    public zzbr(zzbs r12) {
        this.zza = r12;
    }

    @Override // com.google.android.gms.internal.auth.zzbd, com.google.android.gms.internal.auth.zzbg
    public final void zzc(String r42) {
        if (r42 == null) goto L5;
        this.zza.setResult(new zzbv(r42));
        return;
    L5:
        this.zza.setResult(new zzbv(new Status(3006, null, null, null)));
    }
}
