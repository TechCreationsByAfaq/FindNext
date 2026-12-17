package com.google.android.gms.internal.location;

import Q2.C;
import Q2.C0449d;
import Q2.v;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import com.google.android.gms.common.api.e;
import com.google.android.gms.common.api.h;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.api.internal.A;
import com.google.android.gms.common.api.internal.B;
import com.google.android.gms.common.api.l;
import com.google.android.gms.common.api.m;
import com.google.android.gms.common.c;
import com.google.android.gms.common.internal.I;
import com.google.android.gms.location.ActivityRecognitionClient;
import com.google.android.gms.tasks.Task;

/* loaded from: classes.dex */
public final class zzaj extends m implements ActivityRecognitionClient {
    static final h zza = null;
    public static final i zzb = null;

    static {
        h r02 = new h();
        zza = r02;
        zzb = new i("ActivityRecognition.API", new zzag(), r02);
    }

    public zzaj(Activity r7) {
        super(r7, r7, zzb, e.j, l.f10309c);
    }

    @Override // com.google.android.gms.location.ActivityRecognitionClient
    public final Task<Void> removeActivityTransitionUpdates(final PendingIntent r32) {
        A r02 = B.a();
        r02.f10170a = new zzam(r32);
        r02.f10173d = 2406;
        return doWrite(r02.a());
    }

    @Override // com.google.android.gms.location.ActivityRecognitionClient
    public final Task<Void> removeActivityUpdates(final PendingIntent r32) {
        A r02 = B.a();
        r02.f10170a = new zzak(r32);
        r02.f10173d = 2402;
        return doWrite(r02.a());
    }

    @Override // com.google.android.gms.location.ActivityRecognitionClient
    public final Task<Void> removeSleepSegmentUpdates(final PendingIntent r32) {
        A r02 = B.a();
        r02.f10170a = new zzan(r32);
        r02.f10173d = 2411;
        return doWrite(r02.a());
    }

    @Override // com.google.android.gms.location.ActivityRecognitionClient
    public final Task<Void> requestActivityTransitionUpdates(final C0449d r32, final PendingIntent r42) {
        r32.f5776d = getContextAttributionTag();
        A r02 = B.a();
        r02.f10170a = new zzal(r32, r42);
        r02.f10173d = 2405;
        return doWrite(r02.a());
    }

    @Override // com.google.android.gms.location.ActivityRecognitionClient
    public final Task<Void> requestActivityUpdates(long r15, final PendingIntent r17) {
        boolean r12 = false;
        if (r15 < 0) goto L5;
        boolean r02 = true;
    L6:
        I.a("intervalMillis can't be negative.", r02);
        if (r15 == Long.MIN_VALUE) goto L9;
        r12 = true;
    L9:
        I.i("Must set intervalMillis.", r12);
        final Q2.A r03 = new Q2.A(r15, true, null, null, null, false, null, 0, null);
        r03.f5758n = getContextAttributionTag();
        A r13 = B.a();
        r13.f10170a = new zzap(r03, r17);
        r13.f10173d = 2401;
        return doWrite(r13.a());
    L5:
        r02 = false;
        goto L6
    }

    @Override // com.google.android.gms.location.ActivityRecognitionClient
    public final Task<Void> requestSleepSegmentUpdates(final PendingIntent r32, final v r42) {
        I.h(r32, "PendingIntent must be specified.");
        A r02 = B.a();
        r02.f10170a = new zzao(this, r32, r42);
        r02.f10172c = new c[]{C.f5759a};
        r02.f10173d = 2410;
        return doRead(r02.a());
    }

    public zzaj(Context r7) {
        super(r7, null, zzb, e.j, l.f10309c);
    }
}
