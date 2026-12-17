package com.google.android.gms.internal.location;

import K2.h;
import android.app.PendingIntent;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
final class zzdg extends zzs {
    final /* synthetic */ TaskCompletionSource zza;

    public zzdg(TaskCompletionSource r12) {
        this.zza = r12;
    }

    @Override // com.google.android.gms.internal.location.zzt
    public final void zzb(int r22, String[] r32) {
        if (r22 != 0) goto L5;
    L10:
        h.Q(new Status(r22, null, null, null), null, this.zza);
        return;
    L5:
        if (r22 >= 1000) goto L7;
    L9:
        r22 = 13;
        goto L10
    L7:
        if (r22 >= 1006) goto L9;
        goto L9
    }

    @Override // com.google.android.gms.internal.location.zzt
    public final void zzc(int r22, String[] r32) {
        if (r22 != 0) goto L5;
    L10:
        h.Q(new Status(r22, null, null, null), null, this.zza);
        return;
    L5:
        if (r22 >= 1000) goto L7;
    L9:
        r22 = 13;
        goto L10
    L7:
        if (r22 >= 1006) goto L9;
        goto L9
    }

    @Override // com.google.android.gms.internal.location.zzt
    public final void zzd(int r22, PendingIntent r32) {
        if (r22 != 0) goto L5;
    L10:
        h.Q(new Status(r22, null, null, null), null, this.zza);
        return;
    L5:
        if (r22 >= 1000) goto L7;
    L9:
        r22 = 13;
        goto L10
    L7:
        if (r22 >= 1006) goto L9;
        goto L9
    }
}
