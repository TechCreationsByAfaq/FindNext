package com.mapbox.maps;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public class TileCacheBudgetInMegabytes implements Serializable {
    private final long size;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public TileCacheBudgetInMegabytes(long r12) {
        this.size = r12;
    }

    public boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L14:
        return false;
    L8:
        if (getClass() != r7.getClass()) goto L14;
        if (this.size == ((TileCacheBudgetInMegabytes) r7).size) goto L13;
        return false;
    L13:
        return true;
    }

    public long getSize() {
        return this.size;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{Long.valueOf(this.size)});
    }

    public String toString() {
        return "[size: " + RecordUtils.fieldToString(Long.valueOf(this.size)) + "]";
    }
}
