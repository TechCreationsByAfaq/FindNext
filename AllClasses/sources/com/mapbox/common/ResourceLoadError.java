package com.mapbox.common;

import S0.r;
import com.mapbox.bindgen.RecordUtils;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public class ResourceLoadError implements Serializable {
    private final String message;
    private final long transferredBytes;
    private final ResourceLoadErrorType type;

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public ResourceLoadError(ResourceLoadErrorType r12, String r22, long r32) {
        this.type = r12;
        this.message = r22;
        this.transferredBytes = r32;
    }

    public boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L20:
        return false;
    L8:
        if (getClass() != r7.getClass()) goto L20;
        ResourceLoadError r72 = (ResourceLoadError) r7;
        if (Objects.equals(this.type, r72.type) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.message, r72.message) == true) goto L17;
        return false;
    L17:
        if (this.transferredBytes == r72.transferredBytes) goto L19;
        return false;
    L19:
        return true;
    }

    public String getMessage() {
        return this.message;
    }

    public long getTransferredBytes() {
        return this.transferredBytes;
    }

    public ResourceLoadErrorType getType() {
        return this.type;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.type, this.message, Long.valueOf(this.transferredBytes)});
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[type: ");
        r02.append(RecordUtils.fieldToString(this.type));
        r02.append(", message: ");
        r.z(this.message, r02, ", transferredBytes: ");
        r02.append(RecordUtils.fieldToString(Long.valueOf(this.transferredBytes)));
        r02.append("]");
        return r02.toString();
    }
}
