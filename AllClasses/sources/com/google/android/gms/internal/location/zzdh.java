package com.google.android.gms.internal.location;

import I2.b;
import Q2.o;
import android.location.Location;
import android.os.RemoteException;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.List;

/* loaded from: classes.dex */
final class zzdh extends o {
    final /* synthetic */ TaskCompletionSource zza;
    final /* synthetic */ zzdz zzb;

    public zzdh(zzdz r12, TaskCompletionSource r22) {
        this.zza = r22;
        this.zzb = r12;
    }

    @Override // Q2.o
    public final void onLocationResult(LocationResult r42) {
        TaskCompletionSource r02 = this.zza;
        List r43 = r42.f10516a;
        int r12 = r43.size();
        if (r12 != 0) goto L5;
        Location r44 = null;
    L6:
        r02.trySetResult(r44);
        this.zzb.zzw(b.x(this, "GetCurrentLocation"), false, new TaskCompletionSource());     // Catch: RemoteException -> L9
        return;
    L12:
        return;
    L5:
        r44 = (Location) r43.get(r12 - 1);
        goto L6
    }
}
