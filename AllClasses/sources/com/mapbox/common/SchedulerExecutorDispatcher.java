package com.mapbox.common;

import L5.AbstractC0288c0;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.l;
import s5.InterfaceC1696j;

/* loaded from: classes.dex */
public final class SchedulerExecutorDispatcher extends AbstractC0288c0 {
    private final Executor executor;

    public SchedulerExecutorDispatcher(Executor r22) {
        l.g(r22, "executor");
        this.executor = r22;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // L5.AbstractC0321z
    public void dispatch(InterfaceC1696j r22, Runnable r32) {
        l.g(r22, "context");
        l.g(r32, "block");
        getExecutor().execute(r32);
    }

    @Override // L5.AbstractC0288c0
    public Executor getExecutor() {
        return this.executor;
    }
}
