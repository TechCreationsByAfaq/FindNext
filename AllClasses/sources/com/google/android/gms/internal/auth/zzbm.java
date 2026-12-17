package com.google.android.gms.internal.auth;

import K2.h;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import v2.C1823b;

/* loaded from: classes.dex */
final class zzbm extends zzbd {
    final /* synthetic */ TaskCompletionSource zza;

    public zzbm(zzbo r12, TaskCompletionSource r22) {
        this.zza = r22;
    }

    @Override // com.google.android.gms.internal.auth.zzbd, com.google.android.gms.internal.auth.zzbg
    public final void zzb(C1823b r42) {
        h.Q(new Status(r42.f16135a, null, null, null), r42, this.zza);
    }
}
