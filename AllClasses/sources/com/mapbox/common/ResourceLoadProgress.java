package com.mapbox.common;

import S0.r;
import com.mapbox.bindgen.RecordUtils;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public class ResourceLoadProgress implements Serializable {
    private final long bytes;
    private final Long totalBytes;

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public ResourceLoadProgress(long r12, Long r32) {
        this.bytes = r12;
        this.totalBytes = r32;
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
        ResourceLoadProgress r72 = (ResourceLoadProgress) r7;
        if (this.bytes == r72.bytes) goto L14;
        return false;
    L14:
        if (Objects.equals(this.totalBytes, r72.totalBytes) == true) goto L16;
        return false;
    L16:
        return true;
    }

    public long getBytes() {
        return this.bytes;
    }

    public Long getTotalBytes() {
        return this.totalBytes;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{Long.valueOf(this.bytes), this.totalBytes});
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[bytes: ");
        r.y(this.bytes, r02, ", totalBytes: ");
        r02.append(RecordUtils.fieldToString(this.totalBytes));
        r02.append("]");
        return r02.toString();
    }
}
