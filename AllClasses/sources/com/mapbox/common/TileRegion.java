package com.mapbox.common;

import S0.r;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.bindgen.Value;
import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

/* loaded from: classes.dex */
public class TileRegion implements Serializable {
    private final long completedResourceCount;
    private final long completedResourceSize;
    private final Date expires;
    private final Value extraData;
    private final String id;
    private final long requiredResourceCount;

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public TileRegion(String r12, long r22, long r42, long r6, Date r8, Value r9) {
        this.id = r12;
        this.requiredResourceCount = r22;
        this.completedResourceCount = r42;
        this.completedResourceSize = r6;
        this.expires = r8;
        this.extraData = r9;
    }

    public boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L29:
        return false;
    L8:
        if (getClass() != r7.getClass()) goto L29;
        TileRegion r72 = (TileRegion) r7;
        if (Objects.equals(this.id, r72.id) == true) goto L14;
        return false;
    L14:
        if (this.requiredResourceCount == r72.requiredResourceCount) goto L17;
        return false;
    L17:
        if (this.completedResourceCount == r72.completedResourceCount) goto L20;
        return false;
    L20:
        if (this.completedResourceSize == r72.completedResourceSize) goto L23;
        return false;
    L23:
        if (Objects.equals(this.expires, r72.expires) == true) goto L26;
        return false;
    L26:
        if (Objects.equals(this.extraData, r72.extraData) == true) goto L28;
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

    public Date getExpires() {
        return this.expires;
    }

    public Value getExtraData() {
        return this.extraData;
    }

    public String getId() {
        return this.id;
    }

    public long getRequiredResourceCount() {
        return this.requiredResourceCount;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.id, Long.valueOf(this.requiredResourceCount), Long.valueOf(this.completedResourceCount), Long.valueOf(this.completedResourceSize), this.expires, this.extraData});
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[id: ");
        r.z(this.id, r02, ", requiredResourceCount: ");
        r.y(this.requiredResourceCount, r02, ", completedResourceCount: ");
        r.y(this.completedResourceCount, r02, ", completedResourceSize: ");
        r.y(this.completedResourceSize, r02, ", expires: ");
        r02.append(RecordUtils.fieldToString(this.expires));
        r02.append(", extraData: ");
        r02.append(RecordUtils.fieldToString(this.extraData));
        r02.append("]");
        return r02.toString();
    }
}
