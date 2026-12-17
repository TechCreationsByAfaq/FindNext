package com.google.android.gms.internal.location;

import Q2.InterfaceC0456k;
import Q2.m;
import android.app.PendingIntent;
import com.google.android.gms.common.api.internal.InterfaceC0846f;
import com.google.android.gms.common.api.internal.K;
import com.google.android.gms.common.api.p;
import com.google.android.gms.common.api.t;
import com.google.android.gms.common.internal.I;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class zzcr {
    public zzcr() {
    }

    public static /* synthetic */ TaskCompletionSource zza(final InterfaceC0846f r32) {
        TaskCompletionSource r02 = new TaskCompletionSource();
        r02.getTask().addOnCompleteListener(new zzcs(r32));
        return r02;
    }

    public final t addGeofences(p r22, m r32, PendingIntent r42) {
        zzcn r02 = new zzcn(this, r22, r32, r42);
        return ((K) r22).f10202b.doWrite(r02);
    }

    public final t removeGeofences(p r22, PendingIntent r32) {
        zzco r02 = new zzco(this, r22, r32);
        return ((K) r22).f10202b.doWrite(r02);
    }

    @Deprecated
    public final t addGeofences(p r52, List<InterfaceC0456k> r6, PendingIntent r7) {
        ArrayList r02 = new ArrayList();
        Iterator<InterfaceC0456k> r62 = r6.iterator();
    L4:
        if (r62.hasNext() == false) goto L6;
        InterfaceC0456k r12 = r62.next();
        I.a("Geofence must be created using Geofence.Builder.", r12 instanceof zzek);
        r02.add((zzek) r12);
        goto L4
    L6:
        I.a("No geofence has been added to this request.", !r02.isEmpty());
        return ((K) r52).f10202b.doWrite(new zzcn(this, r52, new m(5, null, new ArrayList(r02)), r7));
    }

    public final t removeGeofences(p r22, List<String> r32) {
        zzcp r02 = new zzcp(this, r22, r32);
        return ((K) r22).f10202b.doWrite(r02);
    }
}
