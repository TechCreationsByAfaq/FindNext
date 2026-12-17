package com.google.android.gms.internal.location;

import com.google.android.gms.common.api.internal.InterfaceC0856p;

/* loaded from: classes.dex */
final class zzdx implements InterfaceC0856p {
    final /* synthetic */ zzdy zza;

    public zzdx(zzdy r12) {
        this.zza = r12;
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0856p
    public final /* synthetic */ void notifyListener(Object r12) {
        if (r12 != null) goto L6;
        this.zza.zzg().zzc();
        return;
    L6:
        throw new ClassCastException();
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0856p
    public final void onNotifyListenerFailed() {
    }
}
