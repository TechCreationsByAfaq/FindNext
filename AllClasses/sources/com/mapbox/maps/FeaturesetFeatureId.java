package com.mapbox.maps;

import S0.r;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class FeaturesetFeatureId implements Serializable {
    private final String featureId;
    private final String featureNamespace;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public FeaturesetFeatureId(String r12, String r22) {
        this.featureId = r12;
        this.featureNamespace = r22;
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L17:
        return false;
    L8:
        if (FeaturesetFeatureId.class != r52.getClass()) goto L17;
        FeaturesetFeatureId r53 = (FeaturesetFeatureId) r52;
        if (Objects.equals(this.featureId, r53.featureId) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.featureNamespace, r53.featureNamespace) == true) goto L16;
        return false;
    L16:
        return true;
    }

    public String getFeatureId() {
        return this.featureId;
    }

    public String getFeatureNamespace() {
        return this.featureNamespace;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.featureId, this.featureNamespace});
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[featureId: ");
        r.z(this.featureId, r02, ", featureNamespace: ");
        return r.s(this.featureNamespace, r02, "]");
    }
}
