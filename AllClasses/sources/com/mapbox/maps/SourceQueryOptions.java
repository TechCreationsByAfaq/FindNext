package com.mapbox.maps;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.bindgen.Value;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public final class SourceQueryOptions implements Serializable {
    private final Value filter;
    private final List<String> sourceLayerIds;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public SourceQueryOptions(List<String> r12, Value r22) {
        this.sourceLayerIds = r12;
        this.filter = r22;
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L17:
        return false;
    L8:
        if (SourceQueryOptions.class != r52.getClass()) goto L17;
        SourceQueryOptions r53 = (SourceQueryOptions) r52;
        if (Objects.equals(this.sourceLayerIds, r53.sourceLayerIds) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.filter, r53.filter) == true) goto L16;
        return false;
    L16:
        return true;
    }

    public Value getFilter() {
        return this.filter;
    }

    public List<String> getSourceLayerIds() {
        return this.sourceLayerIds;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.sourceLayerIds, this.filter});
    }

    public String toString() {
        return "[sourceLayerIds: " + RecordUtils.fieldToString(this.sourceLayerIds) + ", filter: " + RecordUtils.fieldToString(this.filter) + "]";
    }
}
