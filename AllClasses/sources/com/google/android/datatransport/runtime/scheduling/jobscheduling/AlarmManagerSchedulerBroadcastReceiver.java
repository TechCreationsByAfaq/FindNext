package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import b2.EnumC0731d;
import e2.C1011b;
import e2.i;
import j2.RunnableC1227a;
import j2.f;
import j2.h;
import n2.AbstractC1396a;

/* loaded from: classes.dex */
public class AlarmManagerSchedulerBroadcastReceiver extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f10069a = 0;

    public AlarmManagerSchedulerBroadcastReceiver() {
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context r52, Intent r6) {
        String r02 = r6.getData().getQueryParameter("backendName");
        String r12 = r6.getData().getQueryParameter("extras");
        int r22 = Integer.valueOf(r6.getData().getQueryParameter("priority")).intValue();
        int r62 = r6.getExtras().getInt("attemptNumber");
        i.b(r52);
        if (r02 == null) goto L11;
        EnumC0731d r53 = AbstractC1396a.b(r22);
        if (r12 == null) goto L7;
        byte[] r13 = Base64.decode(r12, 0);
    L8:
        h r23 = i.a().f11220d;
        C1011b r32 = new C1011b(r02, r13, r53);
        RunnableC1227a r54 = RunnableC1227a.f12691a;
        r23.getClass();
        f r03 = new f(r23, r32, r62, r54);
        r23.f12717e.execute(r03);
        return;
    L7:
        r13 = null;
        goto L8
    L11:
        throw new NullPointerException("Null backendName");
    }
}
