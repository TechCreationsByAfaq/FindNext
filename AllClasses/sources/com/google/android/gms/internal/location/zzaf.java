package com.google.android.gms.internal.location;

import Q2.InterfaceC0446a;
import android.app.PendingIntent;
import com.google.android.gms.common.api.internal.K;
import com.google.android.gms.common.api.p;
import com.google.android.gms.common.api.t;

/* loaded from: classes.dex */
public final class zzaf implements InterfaceC0446a {
    public zzaf() {
    }

    public final t removeActivityUpdates(p r22, PendingIntent r32) {
        zzad r02 = new zzad(this, r22, r32);
        return ((K) r22).f10202b.doWrite(r02);
    }

    public final t requestActivityUpdates(p r8, long r9, PendingIntent r11) {
        zzac r6 = new zzac(this, r8, r9, r11);
        return ((K) r8).f10202b.doWrite(r6);
    }
}
