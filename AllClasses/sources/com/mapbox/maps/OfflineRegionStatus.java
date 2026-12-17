package com.mapbox.maps;

import S0.r;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

@Deprecated
/* loaded from: classes.dex */
public final class OfflineRegionStatus implements Serializable {
    private final long completedResourceCount;
    private final long completedResourceSize;
    private final long completedTileCount;
    private final long completedTileSize;
    private final OfflineRegionDownloadState downloadState;
    private final long requiredResourceCount;
    private final boolean requiredResourceCountIsPrecise;
    private final long requiredTileCount;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public OfflineRegionStatus(OfflineRegionDownloadState r12, long r22, long r42, long r6, long r8, long r10, long r122, boolean r14) {
        this.downloadState = r12;
        this.completedResourceCount = r22;
        this.completedResourceSize = r42;
        this.completedTileCount = r6;
        this.requiredTileCount = r8;
        this.completedTileSize = r10;
        this.requiredResourceCount = r122;
        this.requiredResourceCountIsPrecise = r14;
    }

    public boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L35:
        return false;
    L8:
        if (OfflineRegionStatus.class != r7.getClass()) goto L35;
        OfflineRegionStatus r72 = (OfflineRegionStatus) r7;
        if (Objects.equals(this.downloadState, r72.downloadState) == true) goto L14;
        return false;
    L14:
        if (this.completedResourceCount == r72.completedResourceCount) goto L17;
        return false;
    L17:
        if (this.completedResourceSize == r72.completedResourceSize) goto L20;
        return false;
    L20:
        if (this.completedTileCount == r72.completedTileCount) goto L23;
        return false;
    L23:
        if (this.requiredTileCount == r72.requiredTileCount) goto L26;
        return false;
    L26:
        if (this.completedTileSize == r72.completedTileSize) goto L29;
        return false;
    L29:
        if (this.requiredResourceCount == r72.requiredResourceCount) goto L32;
        return false;
    L32:
        if (this.requiredResourceCountIsPrecise == r72.requiredResourceCountIsPrecise) goto L34;
        return false;
    L34:
        return true;
    }

    public long getCompletedResourceCount() {
        return this.completedResourceCount;
    }

    public long getCompletedResourceSize() {
        return this.completedResourceSize;
    }

    public long getCompletedTileCount() {
        return this.completedTileCount;
    }

    public long getCompletedTileSize() {
        return this.completedTileSize;
    }

    public OfflineRegionDownloadState getDownloadState() {
        return this.downloadState;
    }

    public long getRequiredResourceCount() {
        return this.requiredResourceCount;
    }

    public boolean getRequiredResourceCountIsPrecise() {
        return this.requiredResourceCountIsPrecise;
    }

    public long getRequiredTileCount() {
        return this.requiredTileCount;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.downloadState, Long.valueOf(this.completedResourceCount), Long.valueOf(this.completedResourceSize), Long.valueOf(this.completedTileCount), Long.valueOf(this.requiredTileCount), Long.valueOf(this.completedTileSize), Long.valueOf(this.requiredResourceCount), Boolean.valueOf(this.requiredResourceCountIsPrecise)});
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[downloadState: ");
        r02.append(RecordUtils.fieldToString(this.downloadState));
        r02.append(", completedResourceCount: ");
        r.y(this.completedResourceCount, r02, ", completedResourceSize: ");
        r.y(this.completedResourceSize, r02, ", completedTileCount: ");
        r.y(this.completedTileCount, r02, ", requiredTileCount: ");
        r.y(this.requiredTileCount, r02, ", completedTileSize: ");
        r.y(this.completedTileSize, r02, ", requiredResourceCount: ");
        r.y(this.requiredResourceCount, r02, ", requiredResourceCountIsPrecise: ");
        r02.append(RecordUtils.fieldToString(Boolean.valueOf(this.requiredResourceCountIsPrecise)));
        r02.append("]");
        return r02.toString();
    }
}
