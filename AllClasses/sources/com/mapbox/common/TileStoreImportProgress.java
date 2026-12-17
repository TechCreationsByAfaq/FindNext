package com.mapbox.common;

import S0.r;
import com.mapbox.bindgen.RecordUtils;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public class TileStoreImportProgress implements Serializable {
    private final long erroredResourceCount;
    private final long importedResourceCount;
    private final long importedResourceSize;
    private final long requiredResourceBytes;
    private final long requiredResourceCount;
    private final long skippedResourceCount;
    private final long startTime;

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public TileStoreImportProgress(long r12, long r32, long r52, long r7, long r9, long r11, long r13) {
        this.startTime = r12;
        this.erroredResourceCount = r32;
        this.skippedResourceCount = r52;
        this.importedResourceCount = r7;
        this.importedResourceSize = r9;
        this.requiredResourceCount = r11;
        this.requiredResourceBytes = r13;
    }

    public boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L32:
        return false;
    L8:
        if (getClass() != r7.getClass()) goto L32;
        TileStoreImportProgress r72 = (TileStoreImportProgress) r7;
        if (this.startTime == r72.startTime) goto L14;
        return false;
    L14:
        if (this.erroredResourceCount == r72.erroredResourceCount) goto L17;
        return false;
    L17:
        if (this.skippedResourceCount == r72.skippedResourceCount) goto L20;
        return false;
    L20:
        if (this.importedResourceCount == r72.importedResourceCount) goto L23;
        return false;
    L23:
        if (this.importedResourceSize == r72.importedResourceSize) goto L26;
        return false;
    L26:
        if (this.requiredResourceCount == r72.requiredResourceCount) goto L29;
        return false;
    L29:
        if (this.requiredResourceBytes == r72.requiredResourceBytes) goto L31;
        return false;
    L31:
        return true;
    }

    public long getErroredResourceCount() {
        return this.erroredResourceCount;
    }

    public long getImportedResourceCount() {
        return this.importedResourceCount;
    }

    public long getImportedResourceSize() {
        return this.importedResourceSize;
    }

    public native double getProgressRate();

    public long getRequiredResourceBytes() {
        return this.requiredResourceBytes;
    }

    public long getRequiredResourceCount() {
        return this.requiredResourceCount;
    }

    public long getSkippedResourceCount() {
        return this.skippedResourceCount;
    }

    public long getStartTime() {
        return this.startTime;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{Long.valueOf(this.startTime), Long.valueOf(this.erroredResourceCount), Long.valueOf(this.skippedResourceCount), Long.valueOf(this.importedResourceCount), Long.valueOf(this.importedResourceSize), Long.valueOf(this.requiredResourceCount), Long.valueOf(this.requiredResourceBytes)});
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[startTime: ");
        r.y(this.startTime, r02, ", erroredResourceCount: ");
        r.y(this.erroredResourceCount, r02, ", skippedResourceCount: ");
        r.y(this.skippedResourceCount, r02, ", importedResourceCount: ");
        r.y(this.importedResourceCount, r02, ", importedResourceSize: ");
        r.y(this.importedResourceSize, r02, ", requiredResourceCount: ");
        r.y(this.requiredResourceCount, r02, ", requiredResourceBytes: ");
        r02.append(RecordUtils.fieldToString(Long.valueOf(this.requiredResourceBytes)));
        r02.append("]");
        return r02.toString();
    }
}
