package com.mapbox.common.module.cronet;

import com.mapbox.common.Scheduler;
import com.mapbox.common.Task;
import com.mapbox.common.TaskOptions;
import com.mapbox.common.TaskPriority;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class CronetTimeout implements Task {
    private static final Companion Companion = null;

    @Deprecated
    private static final TaskOptions DEFAULT_TIMEOUT_TASK_OPTIONS = null;
    private final Task action;
    private AtomicLong deadline;
    private final Scheduler sequencedScheduler;
    private final long timeout;

    public static final class Companion {
        public /* synthetic */ Companion(f r12) {
            this();
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion(null);
        DEFAULT_TIMEOUT_TASK_OPTIONS = new TaskOptions(60000, TaskPriority.DEFAULT);
    }

    public CronetTimeout(Scheduler r32, long r42, Task r6) {
        l.g(r32, "sequencedScheduler");
        l.g(r6, "action");
        this.sequencedScheduler = r32;
        this.action = r6;
        this.deadline = new AtomicLong(-1);
        this.timeout = r42 * 1000;
    }

    private final void scheduleCallback(TaskOptions r22) {
        this.sequencedScheduler.schedule(this, r22);
    }

    public final void cancel() {
        this.deadline.set(-1);
    }

    public final void resetDeadline() {
        this.deadline.set(CronetTimeoutKt.access$nowMilliseconds() + this.timeout);
    }

    @Override // com.mapbox.common.Task
    public void run() {
        long r02 = this.deadline.get();
        if (r02 != (-1)) goto L5;
        return;
    L5:
        long r22 = CronetTimeoutKt.access$nowMilliseconds();
        if (r02 > r22) goto L8;
        this.action.run();
        return;
    L8:
        scheduleCallback(new TaskOptions(r02 - r22, TaskPriority.DEFAULT));
    }

    public final void start() {
        resetDeadline();
        long r02 = this.timeout;
        TaskOptions r22 = DEFAULT_TIMEOUT_TASK_OPTIONS;
        if (r02 == r22.getDelay()) goto L6;
        r22 = new TaskOptions(this.timeout, TaskPriority.DEFAULT);
    L6:
        scheduleCallback(r22);
    }
}
