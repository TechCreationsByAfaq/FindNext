package com.mapbox.maps;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public final class QueriedRenderedFeature implements Serializable {
    private final List<String> layers;
    private final QueriedFeature queriedFeature;
    private final List<FeaturesetQueryTarget> targets;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public QueriedRenderedFeature(QueriedFeature r12, List<String> r22, List<FeaturesetQueryTarget> r32) {
        this.queriedFeature = r12;
        this.layers = r22;
        this.targets = r32;
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L20:
        return false;
    L8:
        if (QueriedRenderedFeature.class != r52.getClass()) goto L20;
        QueriedRenderedFeature r53 = (QueriedRenderedFeature) r52;
        if (Objects.equals(this.queriedFeature, r53.queriedFeature) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.layers, r53.layers) == true) goto L17;
        return false;
    L17:
        if (Objects.equals(this.targets, r53.targets) == true) goto L19;
        return false;
    L19:
        return true;
    }

    public List<String> getLayers() {
        return this.layers;
    }

    public QueriedFeature getQueriedFeature() {
        return this.queriedFeature;
    }

    public List<FeaturesetQueryTarget> getTargets() {
        return this.targets;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.queriedFeature, this.layers, this.targets});
    }

    public String toString() {
        return "[queriedFeature: " + RecordUtils.fieldToString(this.queriedFeature) + ", layers: " + RecordUtils.fieldToString(this.layers) + ", targets: " + RecordUtils.fieldToString(this.targets) + "]";
    }
}
