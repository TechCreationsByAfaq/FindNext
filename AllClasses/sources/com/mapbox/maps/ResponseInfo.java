package com.mapbox.maps;

import S0.r;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

/* loaded from: classes.dex */
public final class ResponseInfo implements Serializable {
    private final ResourceRequestError error;
    private final String etag;
    private final Date expires;
    private final Date modified;
    private final boolean mustRevalidate;
    private final boolean noContent;
    private final boolean notModified;
    private final long size;
    private final ResponseSourceType source;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public ResponseInfo(boolean r12, boolean r22, boolean r32, ResponseSourceType r42, long r52, Date r7, Date r8, String r9, ResourceRequestError r10) {
        this.noContent = r12;
        this.notModified = r22;
        this.mustRevalidate = r32;
        this.source = r42;
        this.size = r52;
        this.modified = r7;
        this.expires = r8;
        this.etag = r9;
        this.error = r10;
    }

    public boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L38:
        return false;
    L8:
        if (ResponseInfo.class != r7.getClass()) goto L38;
        ResponseInfo r72 = (ResponseInfo) r7;
        if (this.noContent == r72.noContent) goto L14;
        return false;
    L14:
        if (this.notModified == r72.notModified) goto L17;
        return false;
    L17:
        if (this.mustRevalidate == r72.mustRevalidate) goto L20;
        return false;
    L20:
        if (Objects.equals(this.source, r72.source) == true) goto L23;
        return false;
    L23:
        if (this.size == r72.size) goto L26;
        return false;
    L26:
        if (Objects.equals(this.modified, r72.modified) == true) goto L29;
        return false;
    L29:
        if (Objects.equals(this.expires, r72.expires) == true) goto L32;
        return false;
    L32:
        if (Objects.equals(this.etag, r72.etag) == true) goto L35;
        return false;
    L35:
        if (Objects.equals(this.error, r72.error) == true) goto L37;
        return false;
    L37:
        return true;
    }

    public ResourceRequestError getError() {
        return this.error;
    }

    public String getEtag() {
        return this.etag;
    }

    public Date getExpires() {
        return this.expires;
    }

    public Date getModified() {
        return this.modified;
    }

    public boolean getMustRevalidate() {
        return this.mustRevalidate;
    }

    public boolean getNoContent() {
        return this.noContent;
    }

    public boolean getNotModified() {
        return this.notModified;
    }

    public long getSize() {
        return this.size;
    }

    public ResponseSourceType getSource() {
        return this.source;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{Boolean.valueOf(this.noContent), Boolean.valueOf(this.notModified), Boolean.valueOf(this.mustRevalidate), this.source, Long.valueOf(this.size), this.modified, this.expires, this.etag, this.error});
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[noContent: ");
        r02.append(RecordUtils.fieldToString(Boolean.valueOf(this.noContent)));
        r02.append(", notModified: ");
        r02.append(RecordUtils.fieldToString(Boolean.valueOf(this.notModified)));
        r02.append(", mustRevalidate: ");
        r02.append(RecordUtils.fieldToString(Boolean.valueOf(this.mustRevalidate)));
        r02.append(", source: ");
        r02.append(RecordUtils.fieldToString(this.source));
        r02.append(", size: ");
        r.y(this.size, r02, ", modified: ");
        r02.append(RecordUtils.fieldToString(this.modified));
        r02.append(", expires: ");
        r02.append(RecordUtils.fieldToString(this.expires));
        r02.append(", etag: ");
        r.z(this.etag, r02, ", error: ");
        r02.append(RecordUtils.fieldToString(this.error));
        r02.append("]");
        return r02.toString();
    }
}
