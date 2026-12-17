package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import com.google.android.gms.common.api.InterfaceC0839b;
import com.google.android.gms.common.api.p;

/* loaded from: classes.dex */
final class zzav extends zzba {
    final /* synthetic */ PendingIntent zza;

    public zzav(zzbb r12, p r22, PendingIntent r32) {
        this.zza = r32;
        super(r22);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC0845e
    public final /* bridge */ /* synthetic */ void doExecute(InterfaceC0839b r42) {
        ((zzdz) r42).zzx(this.zza, zzbb.zza(this), null);
    }
}
