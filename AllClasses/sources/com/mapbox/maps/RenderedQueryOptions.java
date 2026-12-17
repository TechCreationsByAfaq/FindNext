package com.mapbox.maps;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.bindgen.Value;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public final class RenderedQueryOptions implements Serializable {
    private final Value filter;
    private final List<String> layerIds;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public RenderedQueryOptions(List<String> r12, Value r22) {
        this.layerIds = r12;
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
        if (RenderedQueryOptions.class != r52.getClass()) goto L17;
        RenderedQueryOptions r53 = (RenderedQueryOptions) r52;
        if (Objects.equals(this.layerIds, r53.layerIds) == true) goto L14;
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

    public List<String> getLayerIds() {
        return this.layerIds;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.layerIds, this.filter});
    }

    public String toString() {
        return "[layerIds: " + RecordUtils.fieldToString(this.layerIds) + ", filter: " + RecordUtils.fieldToString(this.filter) + "]";
    }
}
