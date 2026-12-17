package com.mapbox.common;

import S0.r;
import com.mapbox.bindgen.RecordUtils;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public class TaskOptions implements Serializable {
    private final long delay;
    private final TaskPriority priority;

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public TaskOptions(long r12, TaskPriority r32) {
        this.delay = r12;
        this.priority = r32;
    }

    public boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L17:
        return false;
    L8:
        if (getClass() != r7.getClass()) goto L17;
        TaskOptions r72 = (TaskOptions) r7;
        if (this.delay == r72.delay) goto L14;
        return false;
    L14:
        if (Objects.equals(this.priority, r72.priority) == true) goto L16;
        return false;
    L16:
        return true;
    }

    public long getDelay() {
        return this.delay;
    }

    public TaskPriority getPriority() {
        return this.priority;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{Long.valueOf(this.delay), this.priority});
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[delay: ");
        r.y(this.delay, r02, ", priority: ");
        r02.append(RecordUtils.fieldToString(this.priority));
        r02.append("]");
        return r02.toString();
    }

    public TaskOptions(long r12) {
        this.delay = r12;
        this.priority = TaskPriority.DEFAULT;
    }
}
