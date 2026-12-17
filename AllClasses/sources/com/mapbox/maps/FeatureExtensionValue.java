package com.mapbox.maps;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.bindgen.Value;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.geojson.Feature;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public final class FeatureExtensionValue implements Serializable {
    private final List<Feature> featureCollection;
    private final Value value;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public FeatureExtensionValue(Value r12, List<Feature> r22) {
        this.value = r12;
        this.featureCollection = r22;
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L17:
        return false;
    L8:
        if (FeatureExtensionValue.class != r52.getClass()) goto L17;
        FeatureExtensionValue r53 = (FeatureExtensionValue) r52;
        if (Objects.equals(this.value, r53.value) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.featureCollection, r53.featureCollection) == true) goto L16;
        return false;
    L16:
        return true;
    }

    public List<Feature> getFeatureCollection() {
        return this.featureCollection;
    }

    public Value getValue() {
        return this.value;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.value, this.featureCollection});
    }

    public String toString() {
        return "[value: " + RecordUtils.fieldToString(this.value) + ", featureCollection: " + RecordUtils.fieldToString(this.featureCollection) + "]";
    }
}
