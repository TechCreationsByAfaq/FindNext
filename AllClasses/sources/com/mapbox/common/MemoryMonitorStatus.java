package com.mapbox.common;

import S0.r;
import com.mapbox.bindgen.RecordUtils;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class MemoryMonitorStatus implements Serializable {
    private final MemoryMonitorState state;
    private final long totalMemory;
    private final long usedMemory;

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public MemoryMonitorStatus(MemoryMonitorState r12, long r22, long r42) {
        this.state = r12;
        this.totalMemory = r22;
        this.usedMemory = r42;
    }

    public boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L20:
        return false;
    L8:
        if (MemoryMonitorStatus.class != r7.getClass()) goto L20;
        MemoryMonitorStatus r72 = (MemoryMonitorStatus) r7;
        if (Objects.equals(this.state, r72.state) == true) goto L14;
        return false;
    L14:
        if (this.totalMemory == r72.totalMemory) goto L17;
        return false;
    L17:
        if (this.usedMemory == r72.usedMemory) goto L19;
        return false;
    L19:
        return true;
    }

    public MemoryMonitorState getState() {
        return this.state;
    }

    public long getTotalMemory() {
        return this.totalMemory;
    }

    public long getUsedMemory() {
        return this.usedMemory;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.state, Long.valueOf(this.totalMemory), Long.valueOf(this.usedMemory)});
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[state: ");
        r02.append(RecordUtils.fieldToString(this.state));
        r02.append(", totalMemory: ");
        r.y(this.totalMemory, r02, ", usedMemory: ");
        r02.append(RecordUtils.fieldToString(Long.valueOf(this.usedMemory)));
        r02.append("]");
        return r02.toString();
    }
}
