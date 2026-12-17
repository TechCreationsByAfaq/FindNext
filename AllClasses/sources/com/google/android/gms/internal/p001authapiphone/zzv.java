package com.google.android.gms.internal.p001authapiphone;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.common.api.AbstractC0838a;
import com.google.android.gms.common.api.e;
import com.google.android.gms.common.api.h;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.api.internal.A;
import com.google.android.gms.common.api.internal.B;
import com.google.android.gms.common.api.l;
import com.google.android.gms.common.api.m;
import com.google.android.gms.common.c;
import com.google.android.gms.tasks.Task;

/* loaded from: classes.dex */
public final class zzv extends m {
    private static final h zza = null;
    private static final AbstractC0838a zzb = null;
    private static final i zzc = null;

    static {
        h r02 = new h();
        zza = r02;
        zzt r12 = new zzt();
        zzb = r12;
        zzc = new i("SmsCodeBrowser.API", r12, r02);
    }

    public zzv(Activity r7) {
        super(r7, r7, zzc, e.j, l.f10309c);
    }

    public final Task<Void> startSmsCodeRetriever() {
        A r02 = B.a();
        r02.f10172c = new c[]{zzac.zzb};
        r02.f10170a = new zzs(this);
        r02.f10173d = 1566;
        return doWrite(r02.a());
    }

    public zzv(Context r7) {
        super(r7, null, zzc, e.j, l.f10309c);
    }
}
