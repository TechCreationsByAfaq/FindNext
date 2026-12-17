package com.mapbox.maps;

import S0.r;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.bindgen.Value;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.geojson.Feature;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class QueriedFeature implements Serializable {
    private final Feature feature;
    private final FeaturesetFeatureId featuresetFeatureId;
    private final String source;
    private final String sourceLayer;
    private final Value state;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public QueriedFeature(Feature r12, String r22, String r32, Value r42, FeaturesetFeatureId r52) {
        this.feature = r12;
        this.source = r22;
        this.sourceLayer = r32;
        this.state = r42;
        this.featuresetFeatureId = r52;
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L26:
        return false;
    L8:
        if (QueriedFeature.class != r52.getClass()) goto L26;
        QueriedFeature r53 = (QueriedFeature) r52;
        if (Objects.equals(this.feature, r53.feature) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.source, r53.source) == true) goto L17;
        return false;
    L17:
        if (Objects.equals(this.sourceLayer, r53.sourceLayer) == true) goto L20;
        return false;
    L20:
        if (Objects.equals(this.state, r53.state) == true) goto L23;
        return false;
    L23:
        if (Objects.equals(this.featuresetFeatureId, r53.featuresetFeatureId) == true) goto L25;
        return false;
    L25:
        return true;
    }

    public Feature getFeature() {
        return this.feature;
    }

    public FeaturesetFeatureId getFeaturesetFeatureId() {
        return this.featuresetFeatureId;
    }

    public String getSource() {
        return this.source;
    }

    public String getSourceLayer() {
        return this.sourceLayer;
    }

    public Value getState() {
        return this.state;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.feature, this.source, this.sourceLayer, this.state, this.featuresetFeatureId});
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[feature: ");
        r02.append(RecordUtils.fieldToString(this.feature));
        r02.append(", source: ");
        r.z(this.source, r02, ", sourceLayer: ");
        r.z(this.sourceLayer, r02, ", state: ");
        r02.append(RecordUtils.fieldToString(this.state));
        r02.append(", featuresetFeatureId: ");
        r02.append(RecordUtils.fieldToString(this.featuresetFeatureId));
        r02.append("]");
        return r02.toString();
    }
}
