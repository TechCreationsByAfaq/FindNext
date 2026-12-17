package com.mapbox.maps;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class QueriedSourceFeature implements Serializable {
    private final QueriedFeature queriedFeature;
    private final FeaturesetQueryTarget target;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public QueriedSourceFeature(QueriedFeature r12, FeaturesetQueryTarget r22) {
        this.queriedFeature = r12;
        this.target = r22;
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L17:
        return false;
    L8:
        if (QueriedSourceFeature.class != r52.getClass()) goto L17;
        QueriedSourceFeature r53 = (QueriedSourceFeature) r52;
        if (Objects.equals(this.queriedFeature, r53.queriedFeature) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.target, r53.target) == true) goto L16;
        return false;
    L16:
        return true;
    }

    public QueriedFeature getQueriedFeature() {
        return this.queriedFeature;
    }

    public FeaturesetQueryTarget getTarget() {
        return this.target;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.queriedFeature, this.target});
    }

    public String toString() {
        return "[queriedFeature: " + RecordUtils.fieldToString(this.queriedFeature) + ", target: " + RecordUtils.fieldToString(this.target) + "]";
    }
}
