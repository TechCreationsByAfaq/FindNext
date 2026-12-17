package com.google.android.gms.internal.location;

import android.location.Location;
import com.google.android.gms.common.api.internal.InterfaceC0856p;
import u.AbstractC1756i;

/* loaded from: classes.dex */
final class zzdw implements InterfaceC0856p {
    final /* synthetic */ Location zza;

    public zzdw(zzdy r12, Location r22) {
        this.zza = r22;
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0856p
    public final /* synthetic */ void notifyListener(Object r12) {
        throw AbstractC1756i.d(r12);
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0856p
    public final void onNotifyListenerFailed() {
    }
}
