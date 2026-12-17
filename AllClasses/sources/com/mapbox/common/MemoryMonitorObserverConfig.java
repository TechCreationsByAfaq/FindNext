package com.mapbox.common;

import S0.r;
import com.mapbox.bindgen.RecordUtils;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class MemoryMonitorObserverConfig implements Serializable {
    private final long maxUsedMemoryPercentThreshold;
    private final long maxUsedMemoryThreshold;
    private final boolean sendAppRunningInBackgroundNotification;
    private final long thresholdReachedNotificationTimeout;

    /* renamed from: com.mapbox.common.MemoryMonitorObserverConfig$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private long maxUsedMemoryPercentThreshold;
        private long maxUsedMemoryThreshold;
        private boolean sendAppRunningInBackgroundNotification;
        private long thresholdReachedNotificationTimeout;

        public Builder() {
            this.sendAppRunningInBackgroundNotification = true;
            this.maxUsedMemoryPercentThreshold = 75;
            this.maxUsedMemoryThreshold = 0;
            this.thresholdReachedNotificationTimeout = 300000;
        }

        public MemoryMonitorObserverConfig build() {
            return new MemoryMonitorObserverConfig(this.sendAppRunningInBackgroundNotification, this.maxUsedMemoryPercentThreshold, this.maxUsedMemoryThreshold, this.thresholdReachedNotificationTimeout, null);
        }

        public Builder maxUsedMemoryPercentThreshold(long r12) {
            this.maxUsedMemoryPercentThreshold = r12;
            return this;
        }

        public Builder maxUsedMemoryThreshold(long r12) {
            this.maxUsedMemoryThreshold = r12;
            return this;
        }

        public Builder sendAppRunningInBackgroundNotification(boolean r12) {
            this.sendAppRunningInBackgroundNotification = r12;
            return this;
        }

        public Builder thresholdReachedNotificationTimeout(long r12) {
            this.thresholdReachedNotificationTimeout = r12;
            return this;
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public /* synthetic */ MemoryMonitorObserverConfig(boolean r12, long r22, long r42, long r6, AnonymousClass1 r8) {
        this(r12, r22, r42, r6);
    }

    public boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L23:
        return false;
    L8:
        if (MemoryMonitorObserverConfig.class != r7.getClass()) goto L23;
        MemoryMonitorObserverConfig r72 = (MemoryMonitorObserverConfig) r7;
        if (this.sendAppRunningInBackgroundNotification == r72.sendAppRunningInBackgroundNotification) goto L14;
        return false;
    L14:
        if (this.maxUsedMemoryPercentThreshold == r72.maxUsedMemoryPercentThreshold) goto L17;
        return false;
    L17:
        if (this.maxUsedMemoryThreshold == r72.maxUsedMemoryThreshold) goto L20;
        return false;
    L20:
        if (this.thresholdReachedNotificationTimeout == r72.thresholdReachedNotificationTimeout) goto L22;
        return false;
    L22:
        return true;
    }

    public long getMaxUsedMemoryPercentThreshold() {
        return this.maxUsedMemoryPercentThreshold;
    }

    public long getMaxUsedMemoryThreshold() {
        return this.maxUsedMemoryThreshold;
    }

    public boolean getSendAppRunningInBackgroundNotification() {
        return this.sendAppRunningInBackgroundNotification;
    }

    public long getThresholdReachedNotificationTimeout() {
        return this.thresholdReachedNotificationTimeout;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{Boolean.valueOf(this.sendAppRunningInBackgroundNotification), Long.valueOf(this.maxUsedMemoryPercentThreshold), Long.valueOf(this.maxUsedMemoryThreshold), Long.valueOf(this.thresholdReachedNotificationTimeout)});
    }

    public Builder toBuilder() {
        return new Builder().sendAppRunningInBackgroundNotification(this.sendAppRunningInBackgroundNotification).maxUsedMemoryPercentThreshold(this.maxUsedMemoryPercentThreshold).maxUsedMemoryThreshold(this.maxUsedMemoryThreshold).thresholdReachedNotificationTimeout(this.thresholdReachedNotificationTimeout);
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[sendAppRunningInBackgroundNotification: ");
        r02.append(RecordUtils.fieldToString(Boolean.valueOf(this.sendAppRunningInBackgroundNotification)));
        r02.append(", maxUsedMemoryPercentThreshold: ");
        r.y(this.maxUsedMemoryPercentThreshold, r02, ", maxUsedMemoryThreshold: ");
        r.y(this.maxUsedMemoryThreshold, r02, ", thresholdReachedNotificationTimeout: ");
        r02.append(RecordUtils.fieldToString(Long.valueOf(this.thresholdReachedNotificationTimeout)));
        r02.append("]");
        return r02.toString();
    }

    private MemoryMonitorObserverConfig(boolean r12, long r22, long r42, long r6) {
        this.sendAppRunningInBackgroundNotification = r12;
        this.maxUsedMemoryPercentThreshold = r22;
        this.maxUsedMemoryThreshold = r42;
        this.thresholdReachedNotificationTimeout = r6;
    }

    private MemoryMonitorObserverConfig() {
        this.sendAppRunningInBackgroundNotification = true;
        this.maxUsedMemoryPercentThreshold = 75;
        this.maxUsedMemoryThreshold = 0;
        this.thresholdReachedNotificationTimeout = 300000;
    }
}
