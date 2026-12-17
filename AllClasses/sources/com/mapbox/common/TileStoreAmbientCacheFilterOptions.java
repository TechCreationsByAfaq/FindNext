package com.mapbox.common;

import com.mapbox.bindgen.RecordUtils;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public class TileStoreAmbientCacheFilterOptions implements Serializable {
    private final List<TileDataDomain> domainFilter;
    private final List<TileStoreAmbientCacheType> typeFilter;

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public TileStoreAmbientCacheFilterOptions(List<TileStoreAmbientCacheType> r12, List<TileDataDomain> r22) {
        this.typeFilter = r12;
        this.domainFilter = r22;
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L17:
        return false;
    L8:
        if (getClass() != r52.getClass()) goto L17;
        TileStoreAmbientCacheFilterOptions r53 = (TileStoreAmbientCacheFilterOptions) r52;
        if (Objects.equals(this.typeFilter, r53.typeFilter) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.domainFilter, r53.domainFilter) == true) goto L16;
        return false;
    L16:
        return true;
    }

    public List<TileDataDomain> getDomainFilter() {
        return this.domainFilter;
    }

    public List<TileStoreAmbientCacheType> getTypeFilter() {
        return this.typeFilter;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.typeFilter, this.domainFilter});
    }

    public String toString() {
        return "[typeFilter: " + RecordUtils.fieldToString(this.typeFilter) + ", domainFilter: " + RecordUtils.fieldToString(this.domainFilter) + "]";
    }
}
