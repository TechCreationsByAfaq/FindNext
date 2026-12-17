package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import com.google.android.gms.common.api.InterfaceC0839b;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.p;
import com.google.android.gms.common.internal.I;

/* loaded from: classes.dex */
final class zzac extends zzae {
    final /* synthetic */ long zza;
    final /* synthetic */ PendingIntent zzb;

    public zzac(zzaf r12, p r22, long r32, PendingIntent r52) {
        this.zza = r32;
        this.zzb = r52;
        super(r22);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC0845e
    public final /* bridge */ /* synthetic */ void doExecute(InterfaceC0839b r7) {
        PendingIntent r02 = this.zzb;
        zzg r72 = (zzg) r7;
        I.g(r02);
        long r12 = this.zza;
        if (r12 < 0) goto L5;
        boolean r32 = true;
    L6:
        I.a("detectionIntervalMillis must be >= 0", r32);
        ((zzv) r72.getService()).zzh(r12, true, r02);
        setResult(Status.f10158e);
        return;
    L5:
        r32 = false;
        goto L6
    }
}
