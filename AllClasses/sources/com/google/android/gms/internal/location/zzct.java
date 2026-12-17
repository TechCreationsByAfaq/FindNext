package com.google.android.gms.internal.location;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import com.google.android.gms.common.api.e;
import com.google.android.gms.common.api.internal.A;
import com.google.android.gms.common.api.internal.B;
import com.google.android.gms.common.api.l;
import com.google.android.gms.common.api.m;
import com.google.android.gms.tasks.Task;
import java.util.List;

/* loaded from: classes.dex */
public final class zzct extends m {
    public static final /* synthetic */ int zza = 0;

    public zzct(Activity r7) {
        super(r7, r7, zzbi.zzb, e.j, l.f10309c);
    }

    public final Task<Void> addGeofences(final Q2.m r32, final PendingIntent r42) {
        A r02 = B.a();
        r02.f10170a = new zzcw(r32, r42);
        r02.f10173d = 2424;
        return doWrite(r02.a());
    }

    public final Task<Void> removeGeofences(final PendingIntent r32) {
        A r02 = B.a();
        r02.f10170a = new zzcu(r32);
        r02.f10173d = 2425;
        return doWrite(r02.a());
    }

    public zzct(Context r7) {
        super(r7, null, zzbi.zzb, e.j, l.f10309c);
    }

    public final Task<Void> removeGeofences(final List<String> r32) {
        A r02 = B.a();
        r02.f10170a = new zzcv(r32);
        r02.f10173d = 2425;
        return doWrite(r02.a());
    }
}
