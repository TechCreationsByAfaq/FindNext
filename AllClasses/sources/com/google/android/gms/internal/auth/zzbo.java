package com.google.android.gms.internal.auth;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.api.internal.A;
import com.google.android.gms.common.api.internal.B;
import com.google.android.gms.common.api.l;
import com.google.android.gms.common.api.m;
import com.google.android.gms.tasks.Task;
import q2.AbstractC1572c;
import q2.C1573d;
import v2.C1822a;
import v2.C1823b;

/* loaded from: classes.dex */
public final class zzbo extends m {
    public zzbo(Activity r7, C1573d r8) {
        i r32 = AbstractC1572c.f14951a;
        if (r8 != null) goto L5;
        r8 = C1573d.f14952b;
    L5:
        super(r7, r7, r32, r8, l.f10309c);
    }

    public final Task<String> getSpatulaHeader() {
        A r02 = B.a();
        r02.f10170a = new zzbk(this);
        r02.f10173d = 1520;
        return doRead(r02.a());
    }

    public final Task<C1823b> performProxyRequest(final C1822a r32) {
        A r02 = B.a();
        r02.f10170a = new zzbl(this, r32);
        r02.f10173d = 1518;
        return doWrite(r02.a());
    }

    public zzbo(Context r7, C1573d r8) {
        i r32 = AbstractC1572c.f14951a;
        if (r8 != null) goto L5;
        r8 = C1573d.f14952b;
    L5:
        super(r7, null, r32, r8, l.f10309c);
    }
}
