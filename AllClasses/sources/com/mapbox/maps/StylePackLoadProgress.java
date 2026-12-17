package com.mapbox.maps;

import S0.r;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class StylePackLoadProgress implements Serializable {
    private final long completedResourceCount;
    private final long completedResourceSize;
    private final long erroredResourceCount;
    private final long loadedResourceCount;
    private final long loadedResourceSize;
    private final long requiredResourceCount;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public StylePackLoadProgress(long r12, long r32, long r52, long r7, long r9, long r11) {
        this.completedResourceCount = r12;
        this.completedResourceSize = r32;
        this.erroredResourceCount = r52;
        this.requiredResourceCount = r7;
        this.loadedResourceCount = r9;
        this.loadedResourceSize = r11;
    }

    public boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L29:
        return false;
    L8:
        if (StylePackLoadProgress.class != r7.getClass()) goto L29;
        StylePackLoadProgress r72 = (StylePackLoadProgress) r7;
        if (this.completedResourceCount == r72.completedResourceCount) goto L14;
        return false;
    L14:
        if (this.completedResourceSize == r72.completedResourceSize) goto L17;
        return false;
    L17:
        if (this.erroredResourceCount == r72.erroredResourceCount) goto L20;
        return false;
    L20:
        if (this.requiredResourceCount == r72.requiredResourceCount) goto L23;
        return false;
    L23:
        if (this.loadedResourceCount == r72.loadedResourceCount) goto L26;
        return false;
    L26:
        if (this.loadedResourceSize == r72.loadedResourceSize) goto L28;
        return false;
    L28:
        return true;
    }

    public long getCompletedResourceCount() {
        return this.completedResourceCount;
    }

    public long getCompletedResourceSize() {
        return this.completedResourceSize;
    }

    public long getErroredResourceCount() {
        return this.erroredResourceCount;
    }

    public long getLoadedResourceCount() {
        return this.loadedResourceCount;
    }

    public long getLoadedResourceSize() {
        return this.loadedResourceSize;
    }

    public long getRequiredResourceCount() {
        return this.requiredResourceCount;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{Long.valueOf(this.completedResourceCount), Long.valueOf(this.completedResourceSize), Long.valueOf(this.erroredResourceCount), Long.valueOf(this.requiredResourceCount), Long.valueOf(this.loadedResourceCount), Long.valueOf(this.loadedResourceSize)});
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[completedResourceCount: ");
        r.y(this.completedResourceCount, r02, ", completedResourceSize: ");
        r.y(this.completedResourceSize, r02, ", erroredResourceCount: ");
        r.y(this.erroredResourceCount, r02, ", requiredResourceCount: ");
        r.y(this.requiredResourceCount, r02, ", loadedResourceCount: ");
        r.y(this.loadedResourceCount, r02, ", loadedResourceSize: ");
        r02.append(RecordUtils.fieldToString(Long.valueOf(this.loadedResourceSize)));
        r02.append("]");
        return r02.toString();
    }
}
