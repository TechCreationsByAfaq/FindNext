package com.google.android.gms.internal.location;

import Q2.n;
import com.google.android.gms.common.api.internal.InterfaceC0862w;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
final /* synthetic */ class zzby implements InterfaceC0862w {
    static final /* synthetic */ zzby zza = null;

    static {
        zza = new zzby();
    }

    private /* synthetic */ zzby() {
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0862w
    public final void accept(Object r8, Object r9) {
        zzdz r82 = (zzdz) r8;
        n r6 = new n(Long.MAX_VALUE, 0, false, null);
        r82.zzq(r6, (TaskCompletionSource) r9);
    }
}
