package com.mapbox.maps;

import S0.r;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class FeaturesetDescriptor implements Serializable {
    private final String featuresetId;
    private final String importId;
    private final String layerId;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public FeaturesetDescriptor(String r12, String r22, String r32) {
        this.featuresetId = r12;
        this.importId = r22;
        this.layerId = r32;
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L20:
        return false;
    L8:
        if (FeaturesetDescriptor.class != r52.getClass()) goto L20;
        FeaturesetDescriptor r53 = (FeaturesetDescriptor) r52;
        if (Objects.equals(this.featuresetId, r53.featuresetId) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.importId, r53.importId) == true) goto L17;
        return false;
    L17:
        if (Objects.equals(this.layerId, r53.layerId) == true) goto L19;
        return false;
    L19:
        return true;
    }

    public String getFeaturesetId() {
        return this.featuresetId;
    }

    public String getImportId() {
        return this.importId;
    }

    public String getLayerId() {
        return this.layerId;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.featuresetId, this.importId, this.layerId});
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[featuresetId: ");
        r.z(this.featuresetId, r02, ", importId: ");
        r.z(this.importId, r02, ", layerId: ");
        return r.s(this.layerId, r02, "]");
    }
}
