package com.google.android.gms.internal.location;

import I2.b;
import Q2.o;
import android.app.PendingIntent;
import android.location.Location;
import android.os.Looper;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.api.internal.InterfaceC0846f;
import com.google.android.gms.common.api.internal.K;
import com.google.android.gms.common.api.p;
import com.google.android.gms.common.api.t;
import com.google.android.gms.common.internal.I;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
public final class zzbb {
    public zzbb() {
    }

    public static /* synthetic */ TaskCompletionSource zza(final InterfaceC0846f r32) {
        TaskCompletionSource r02 = new TaskCompletionSource();
        r02.getTask().addOnCompleteListener(new zzbd(r32));
        return r02;
    }

    public final t flushLocations(p r22) {
        zzaq r02 = new zzaq(this, r22);
        return ((K) r22).f10202b.doWrite(r02);
    }

    public final Location getLastLocation(p r32) {
        if (r32 == null) goto L4;
        boolean r02 = true;
    L5:
        I.a("GoogleApiClient parameter is required.", r02);
        i r03 = zzbi.zzb;
        r32.getClass();
        throw new UnsupportedOperationException();
    L4:
        r02 = false;
        goto L5
    }

    public final LocationAvailability getLocationAvailability(p r32) {
        if (r32 == null) goto L4;
        boolean r02 = true;
    L5:
        I.a("GoogleApiClient parameter is required.", r02);
        i r03 = zzbi.zzb;
        r32.getClass();
        throw new UnsupportedOperationException();
    L4:
        r02 = false;
        goto L5
    }

    public final t removeLocationUpdates(p r22, PendingIntent r32) {
        zzav r02 = new zzav(this, r22, r32);
        return ((K) r22).f10202b.doWrite(r02);
    }

    public final t requestLocationUpdates(p r22, LocationRequest r32, PendingIntent r42) {
        zzat r02 = new zzat(this, r22, r42, r32);
        return ((K) r22).f10202b.doWrite(r02);
    }

    public final t setMockLocation(p r22, Location r32) {
        zzay r02 = new zzay(this, r22, r32);
        return ((K) r22).f10202b.doWrite(r02);
    }

    public final t setMockMode(p r22, boolean r32) {
        zzax r02 = new zzax(this, r22, r32);
        return ((K) r22).f10202b.doWrite(r02);
    }

    public final t removeLocationUpdates(p r22, o r32) {
        zzaw r02 = new zzaw(this, r22, r32);
        return ((K) r22).f10202b.doWrite(r02);
    }

    public final t requestLocationUpdates(p r22, LocationRequest r32, o r42, Looper r52) {
        if (r52 != null) goto L4;
        r52 = Looper.myLooper();
        I.h(r52, "invalid null looper");
    L4:
        zzas r53 = new zzas(this, r22, b.v(r52, r42, o.class.getSimpleName()), r32);
        return ((K) r22).f10202b.doWrite(r53);
    }

    public final t removeLocationUpdates(p r22, Q2.p r32) {
        zzau r02 = new zzau(this, r22, r32);
        return ((K) r22).f10202b.doWrite(r02);
    }

    public final t requestLocationUpdates(p r32, LocationRequest r42, Q2.p r52) {
        Looper r02 = Looper.myLooper();
        I.h(r02, "invalid null looper");
        zzar r03 = new zzar(this, r32, b.v(r02, r52, Q2.p.class.getSimpleName()), r42);
        return ((K) r32).f10202b.doWrite(r03);
    }

    public final t requestLocationUpdates(p r22, LocationRequest r32, Q2.p r42, Looper r52) {
        if (r52 != null) goto L4;
        r52 = Looper.myLooper();
        I.h(r52, "invalid null looper");
    L4:
        zzar r53 = new zzar(this, r22, b.v(r52, r42, Q2.p.class.getSimpleName()), r32);
        return ((K) r22).f10202b.doWrite(r53);
    }
}
