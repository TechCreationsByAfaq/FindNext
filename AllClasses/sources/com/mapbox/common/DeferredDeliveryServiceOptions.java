package com.mapbox.common;

import S0.r;
import com.mapbox.bindgen.RecordUtils;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public class DeferredDeliveryServiceOptions implements Serializable {
    private final long batchFlushTimeout;
    private final long batchLengthToFlush;
    private final String dataStoragePath;
    private final Long maxStorageUsage;
    private final long memoryQueueFlushTimeout;
    private final long memoryQueueLengthToFlush;
    private final Long memoryQueueMaxLength;
    private final DeferredDeliveryOverflowPolicy memoryQueueOverflowPolicy;
    private final long persistentQueueFlushTimeout;
    private final long persistentQueueLengthToFlush;
    private final Long persistentQueueMaxLength;
    private final DeferredDeliveryOverflowPolicy persistentQueueOverflowPolicy;
    private final DeferredDeliveryOverflowPolicy storageOverflowPolicy;

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public DeferredDeliveryServiceOptions(long r42, long r6, Long r8, long r9, long r11, DeferredDeliveryOverflowPolicy r13, Long r14, long r15, long r17, DeferredDeliveryOverflowPolicy r19, String r20, Long r21, DeferredDeliveryOverflowPolicy r22) {
        this.batchLengthToFlush = r42;
        this.batchFlushTimeout = r6;
        this.memoryQueueMaxLength = r8;
        this.memoryQueueLengthToFlush = r9;
        this.memoryQueueFlushTimeout = r11;
        this.memoryQueueOverflowPolicy = r13;
        this.persistentQueueMaxLength = r14;
        this.persistentQueueLengthToFlush = r15;
        this.persistentQueueFlushTimeout = r17;
        this.persistentQueueOverflowPolicy = r19;
        this.dataStoragePath = r20;
        this.maxStorageUsage = r21;
        this.storageOverflowPolicy = r22;
    }

    public boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L50:
        return false;
    L8:
        if (getClass() != r7.getClass()) goto L50;
        DeferredDeliveryServiceOptions r72 = (DeferredDeliveryServiceOptions) r7;
        if (this.batchLengthToFlush == r72.batchLengthToFlush) goto L14;
        return false;
    L14:
        if (this.batchFlushTimeout == r72.batchFlushTimeout) goto L17;
        return false;
    L17:
        if (Objects.equals(this.memoryQueueMaxLength, r72.memoryQueueMaxLength) == true) goto L20;
        return false;
    L20:
        if (this.memoryQueueLengthToFlush == r72.memoryQueueLengthToFlush) goto L23;
        return false;
    L23:
        if (this.memoryQueueFlushTimeout == r72.memoryQueueFlushTimeout) goto L26;
        return false;
    L26:
        if (Objects.equals(this.memoryQueueOverflowPolicy, r72.memoryQueueOverflowPolicy) == true) goto L29;
        return false;
    L29:
        if (Objects.equals(this.persistentQueueMaxLength, r72.persistentQueueMaxLength) == true) goto L32;
        return false;
    L32:
        if (this.persistentQueueLengthToFlush == r72.persistentQueueLengthToFlush) goto L35;
        return false;
    L35:
        if (this.persistentQueueFlushTimeout == r72.persistentQueueFlushTimeout) goto L38;
        return false;
    L38:
        if (Objects.equals(this.persistentQueueOverflowPolicy, r72.persistentQueueOverflowPolicy) == true) goto L41;
        return false;
    L41:
        if (Objects.equals(this.dataStoragePath, r72.dataStoragePath) == true) goto L44;
        return false;
    L44:
        if (Objects.equals(this.maxStorageUsage, r72.maxStorageUsage) == true) goto L47;
        return false;
    L47:
        if (Objects.equals(this.storageOverflowPolicy, r72.storageOverflowPolicy) == true) goto L49;
        return false;
    L49:
        return true;
    }

    public long getBatchFlushTimeout() {
        return this.batchFlushTimeout;
    }

    public long getBatchLengthToFlush() {
        return this.batchLengthToFlush;
    }

    public String getDataStoragePath() {
        return this.dataStoragePath;
    }

    public Long getMaxStorageUsage() {
        return this.maxStorageUsage;
    }

    public long getMemoryQueueFlushTimeout() {
        return this.memoryQueueFlushTimeout;
    }

    public long getMemoryQueueLengthToFlush() {
        return this.memoryQueueLengthToFlush;
    }

    public Long getMemoryQueueMaxLength() {
        return this.memoryQueueMaxLength;
    }

    public DeferredDeliveryOverflowPolicy getMemoryQueueOverflowPolicy() {
        return this.memoryQueueOverflowPolicy;
    }

    public long getPersistentQueueFlushTimeout() {
        return this.persistentQueueFlushTimeout;
    }

    public long getPersistentQueueLengthToFlush() {
        return this.persistentQueueLengthToFlush;
    }

    public Long getPersistentQueueMaxLength() {
        return this.persistentQueueMaxLength;
    }

    public DeferredDeliveryOverflowPolicy getPersistentQueueOverflowPolicy() {
        return this.persistentQueueOverflowPolicy;
    }

    public DeferredDeliveryOverflowPolicy getStorageOverflowPolicy() {
        return this.storageOverflowPolicy;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{Long.valueOf(this.batchLengthToFlush), Long.valueOf(this.batchFlushTimeout), this.memoryQueueMaxLength, Long.valueOf(this.memoryQueueLengthToFlush), Long.valueOf(this.memoryQueueFlushTimeout), this.memoryQueueOverflowPolicy, this.persistentQueueMaxLength, Long.valueOf(this.persistentQueueLengthToFlush), Long.valueOf(this.persistentQueueFlushTimeout), this.persistentQueueOverflowPolicy, this.dataStoragePath, this.maxStorageUsage, this.storageOverflowPolicy});
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[batchLengthToFlush: ");
        r.y(this.batchLengthToFlush, r02, ", batchFlushTimeout: ");
        r.y(this.batchFlushTimeout, r02, ", memoryQueueMaxLength: ");
        r02.append(RecordUtils.fieldToString(this.memoryQueueMaxLength));
        r02.append(", memoryQueueLengthToFlush: ");
        r.y(this.memoryQueueLengthToFlush, r02, ", memoryQueueFlushTimeout: ");
        r.y(this.memoryQueueFlushTimeout, r02, ", memoryQueueOverflowPolicy: ");
        r02.append(RecordUtils.fieldToString(this.memoryQueueOverflowPolicy));
        r02.append(", persistentQueueMaxLength: ");
        r02.append(RecordUtils.fieldToString(this.persistentQueueMaxLength));
        r02.append(", persistentQueueLengthToFlush: ");
        r.y(this.persistentQueueLengthToFlush, r02, ", persistentQueueFlushTimeout: ");
        r.y(this.persistentQueueFlushTimeout, r02, ", persistentQueueOverflowPolicy: ");
        r02.append(RecordUtils.fieldToString(this.persistentQueueOverflowPolicy));
        r02.append(", dataStoragePath: ");
        r.z(this.dataStoragePath, r02, ", maxStorageUsage: ");
        r02.append(RecordUtils.fieldToString(this.maxStorageUsage));
        r02.append(", storageOverflowPolicy: ");
        r02.append(RecordUtils.fieldToString(this.storageOverflowPolicy));
        r02.append("]");
        return r02.toString();
    }

    public DeferredDeliveryServiceOptions(Long r22, Long r32, String r42, Long r52) {
        this.memoryQueueMaxLength = r22;
        this.persistentQueueMaxLength = r32;
        this.dataStoragePath = r42;
        this.maxStorageUsage = r52;
        this.batchLengthToFlush = 180;
        this.batchFlushTimeout = 180000;
        this.memoryQueueLengthToFlush = 180;
        this.memoryQueueFlushTimeout = 180000;
        DeferredDeliveryOverflowPolicy r02 = DeferredDeliveryOverflowPolicy.RETIRE_OLDEST;
        this.memoryQueueOverflowPolicy = r02;
        this.persistentQueueLengthToFlush = 180;
        this.persistentQueueFlushTimeout = 180000;
        this.persistentQueueOverflowPolicy = r02;
        this.storageOverflowPolicy = DeferredDeliveryOverflowPolicy.DISCARD_INCOMING;
    }
}
