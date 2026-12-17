package com.google.android.gms.internal.auth;

import com.google.android.gms.common.api.internal.K;
import com.google.android.gms.common.api.p;
import com.google.android.gms.common.api.t;
import com.google.android.gms.common.internal.I;
import v2.C1822a;

/* loaded from: classes.dex */
public final class zzbt {
    public zzbt() {
    }

    public final t getSpatulaHeader(p r22) {
        I.g(r22);
        zzbs r02 = new zzbs(this, r22);
        return ((K) r22).f10202b.doWrite(r02);
    }

    public final t performProxyRequest(p r22, C1822a r32) {
        I.g(r22);
        I.g(r32);
        zzbq r02 = new zzbq(this, r22, r32);
        return ((K) r22).f10202b.doWrite(r02);
    }
}
