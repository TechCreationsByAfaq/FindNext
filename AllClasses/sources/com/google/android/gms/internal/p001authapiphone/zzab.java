package com.google.android.gms.internal.p001authapiphone;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.common.api.internal.A;
import com.google.android.gms.common.api.internal.B;
import com.google.android.gms.common.c;
import com.google.android.gms.tasks.Task;
import u2.AbstractC1777a;

/* loaded from: classes.dex */
public final class zzab extends AbstractC1777a {
    public zzab(Activity r12) {
        super(r12);
    }

    public final Task<Void> startSmsRetriever() {
        A r02 = B.a();
        r02.f10170a = new zzx(this);
        r02.f10172c = new c[]{zzac.zzc};
        r02.f10173d = 1567;
        return doWrite(r02.a());
    }

    public final Task<Void> startSmsUserConsent(final String r42) {
        A r02 = B.a();
        r02.f10170a = new zzy(this, r42);
        r02.f10172c = new c[]{zzac.zzd};
        r02.f10173d = 1568;
        return doWrite(r02.a());
    }

    public zzab(Context r12) {
        super(r12);
    }
}
