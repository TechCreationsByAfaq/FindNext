package com.google.android.gms.internal.p001authapiphone;

import K2.h;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.AbstractBinderC0850j;
import com.google.android.gms.common.internal.I;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
final class zzu extends AbstractBinderC0850j {
    final /* synthetic */ TaskCompletionSource zza;

    public zzu(zzv r12, TaskCompletionSource r22) {
        this.zza = r22;
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0851k
    public final void onResult(Status r32) {
        if (r32.f10163a != 6) goto L6;
        this.zza.trySetException(I.k(r32));
        return;
    L6:
        h.Q(r32, null, this.zza);
    }
}
