package com.mapbox.common;

import S0.r;
import com.mapbox.bindgen.RecordUtils;
import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

/* loaded from: classes.dex */
public class ResourceLoadResult implements Serializable {
    private final boolean belongsToGroup;
    private final String contentType;
    private final ResourceData data;
    private final String etag;
    private final Date expires;
    private final boolean immutable;
    private final boolean mustRevalidate;
    private final ResourceLoadStatus status;
    private final long totalBytes;
    private final long transferredBytes;

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public ResourceLoadResult(ResourceData r12, ResourceLoadStatus r22, boolean r32, boolean r42, Date r52, long r6, long r8, String r10, String r11, boolean r122) {
        this.data = r12;
        this.status = r22;
        this.immutable = r32;
        this.mustRevalidate = r42;
        this.expires = r52;
        this.totalBytes = r6;
        this.transferredBytes = r8;
        this.contentType = r10;
        this.etag = r11;
        this.belongsToGroup = r122;
    }

    public boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L41:
        return false;
    L8:
        if (getClass() != r7.getClass()) goto L41;
        ResourceLoadResult r72 = (ResourceLoadResult) r7;
        if (Objects.equals(this.data, r72.data) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.status, r72.status) == true) goto L17;
        return false;
    L17:
        if (this.immutable == r72.immutable) goto L20;
        return false;
    L20:
        if (this.mustRevalidate == r72.mustRevalidate) goto L23;
        return false;
    L23:
        if (Objects.equals(this.expires, r72.expires) == true) goto L26;
        return false;
    L26:
        if (this.totalBytes == r72.totalBytes) goto L29;
        return false;
    L29:
        if (this.transferredBytes == r72.transferredBytes) goto L32;
        return false;
    L32:
        if (Objects.equals(this.contentType, r72.contentType) == true) goto L35;
        return false;
    L35:
        if (Objects.equals(this.etag, r72.etag) == true) goto L38;
        return false;
    L38:
        if (this.belongsToGroup == r72.belongsToGroup) goto L40;
        return false;
    L40:
        return true;
    }

    public boolean getBelongsToGroup() {
        return this.belongsToGroup;
    }

    public String getContentType() {
        return this.contentType;
    }

    public ResourceData getData() {
        return this.data;
    }

    public String getEtag() {
        return this.etag;
    }

    public Date getExpires() {
        return this.expires;
    }

    public boolean getImmutable() {
        return this.immutable;
    }

    public boolean getMustRevalidate() {
        return this.mustRevalidate;
    }

    public ResourceLoadStatus getStatus() {
        return this.status;
    }

    public long getTotalBytes() {
        return this.totalBytes;
    }

    public long getTransferredBytes() {
        return this.transferredBytes;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.data, this.status, Boolean.valueOf(this.immutable), Boolean.valueOf(this.mustRevalidate), this.expires, Long.valueOf(this.totalBytes), Long.valueOf(this.transferredBytes), this.contentType, this.etag, Boolean.valueOf(this.belongsToGroup)});
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[data: ");
        r02.append(RecordUtils.fieldToString(this.data));
        r02.append(", status: ");
        r02.append(RecordUtils.fieldToString(this.status));
        r02.append(", immutable: ");
        r02.append(RecordUtils.fieldToString(Boolean.valueOf(this.immutable)));
        r02.append(", mustRevalidate: ");
        r02.append(RecordUtils.fieldToString(Boolean.valueOf(this.mustRevalidate)));
        r02.append(", expires: ");
        r02.append(RecordUtils.fieldToString(this.expires));
        r02.append(", totalBytes: ");
        r.y(this.totalBytes, r02, ", transferredBytes: ");
        r.y(this.transferredBytes, r02, ", contentType: ");
        r.z(this.contentType, r02, ", etag: ");
        r.z(this.etag, r02, ", belongsToGroup: ");
        r02.append(RecordUtils.fieldToString(Boolean.valueOf(this.belongsToGroup)));
        r02.append("]");
        return r02.toString();
    }
}
