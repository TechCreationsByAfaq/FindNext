package com.mapbox.common;

import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class SchedulerUtilitiesKt {
    public static final void schedule(Scheduler r12, TaskOptions r22, final B5.a r32) {
        l.g(r12, "<this>");
        l.g(r22, "options");
        l.g(r32, "task");
        r12.schedule(new AnonymousClass1(r32), r22);
    }

    public static /* synthetic */ void schedule$default(Scheduler r12, TaskOptions r22, B5.a r32, int r42, Object r52) {
        if ((r42 & 1) == 0) goto L5;
        r22 = new TaskOptions(0, TaskPriority.DEFAULT);
    L5:
        schedule(r12, r22, r32);
    }
}
