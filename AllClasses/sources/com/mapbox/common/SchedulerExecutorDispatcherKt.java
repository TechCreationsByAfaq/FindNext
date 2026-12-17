package com.mapbox.common;

import L5.AbstractC0288c0;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class SchedulerExecutorDispatcherKt {
    public static final AbstractC0288c0 asDispatcher(Scheduler r12) {
        l.g(r12, "<this>");
        return new SchedulerExecutorDispatcher(asExecutor(r12));
    }

    public static final Executor asExecutor(final Scheduler r12) {
        l.g(r12, "<this>");
        return new AnonymousClass1(r12);
    }
}
