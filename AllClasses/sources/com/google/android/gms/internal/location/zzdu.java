package com.google.android.gms.internal.location;

import Q2.o;
import com.google.android.gms.common.api.internal.InterfaceC0856p;

/* loaded from: classes.dex */
final class zzdu implements InterfaceC0856p {
    final /* synthetic */ zzdv zza;

    public zzdu(zzdv r12) {
        this.zza = r12;
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0856p
    public final /* bridge */ /* synthetic */ void notifyListener(Object r12) {
        o r13 = (o) r12;
        this.zza.zzh().zzc();
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0856p
    public final void onNotifyListenerFailed() {
    }
}
