package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import L5.C0;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import b2.EnumC0731d;
import e2.C1011b;
import e2.i;
import j2.f;
import j2.h;
import n2.AbstractC1396a;

/* loaded from: classes.dex */
public class JobInfoSchedulerService extends JobService {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f10070a = 0;

    public JobInfoSchedulerService() {
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters r7) {
        String r02 = r7.getExtras().getString("backendName");
        String r12 = r7.getExtras().getString("extras");
        int r22 = r7.getExtras().getInt("priority");
        int r32 = r7.getExtras().getInt("attemptNumber");
        i.b(getApplicationContext());
        if (r02 == null) goto L11;
        EnumC0731d r23 = AbstractC1396a.b(r22);
        if (r12 == null) goto L7;
        byte[] r13 = Base64.decode(r12, 0);
    L8:
        h r42 = i.a().f11220d;
        C1011b r52 = new C1011b(r02, r13, r23);
        C0 r03 = new C0(11, this, r7);
        r42.getClass();
        f r72 = new f(r42, r52, r32, r03);
        r42.f12717e.execute(r72);
        return true;
    L7:
        r13 = null;
        goto L8
    L11:
        throw new NullPointerException("Null backendName");
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters r12) {
        return true;
    }
}
