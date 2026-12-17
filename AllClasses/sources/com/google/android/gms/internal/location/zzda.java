package com.google.android.gms.internal.location;

import Q2.C;
import Q2.s;
import android.app.Activity;
import android.content.Context;
import com.google.android.gms.common.api.e;
import com.google.android.gms.common.api.internal.A;
import com.google.android.gms.common.api.internal.B;
import com.google.android.gms.common.api.l;
import com.google.android.gms.common.api.m;
import com.google.android.gms.common.c;
import com.google.android.gms.tasks.Task;
import m5.C1380c;

/* loaded from: classes.dex */
public final class zzda extends m {
    public static final /* synthetic */ int zza = 0;

    public zzda(Activity r7) {
        super(r7, r7, zzbi.zzb, e.j, l.f10309c);
    }

    public final Task<C1380c> checkLocationSettings(final s r32) {
        A r02 = B.a();
        r02.f10170a = new zzdb(r32);
        r02.f10173d = 2426;
        return doRead(r02.a());
    }

    public final Task<Boolean> isGoogleLocationAccuracyEnabled() {
        A r02 = B.a();
        r02.f10170a = zzdc.zza;
        r02.f10173d = 2444;
        r02.f10172c = new c[]{C.g};
        return doRead(r02.a());
    }

    public zzda(Context r7) {
        super(r7, null, zzbi.zzb, e.j, l.f10309c);
    }
}
