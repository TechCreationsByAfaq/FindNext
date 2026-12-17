package com.mapbox.common;

/* loaded from: classes.dex */
public interface Scheduler {
    SchedulerType getType();

    void schedule(Task r12, TaskOptions r22);
}
