package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import com.google.android.gms.common.api.InterfaceC0839b;
import com.google.android.gms.common.api.p;

/* loaded from: classes.dex */
final class zzco extends zzcq {
    final /* synthetic */ PendingIntent zza;

    public zzco(zzcr r12, p r22, PendingIntent r32) {
        this.zza = r32;
        super(r22);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC0845e
    public final /* bridge */ /* synthetic */ void doExecute(InterfaceC0839b r32) {
        ((zzdz) r32).zzF(zzem.zzb(this.zza), zzcr.zza(this));
    }
}
