package com.mapbox.maps;

import S0.r;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class AnnotatedLayerFeature implements Serializable {
    private final String featureId;
    private final String layerId;

    /* renamed from: com.mapbox.maps.AnnotatedLayerFeature$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private String featureId;
        private String layerId;

        public Builder() {
        }

        public AnnotatedLayerFeature build() {
            if (this.layerId == null) goto L7;
            return new AnnotatedLayerFeature(this.layerId, this.featureId, null);
        L7:
            throw new NullPointerException("layerId shouldn't be null");
        }

        public Builder featureId(String r12) {
            this.featureId = r12;
            return this;
        }

        public Builder layerId(String r12) {
            this.layerId = r12;
            return this;
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public /* synthetic */ AnnotatedLayerFeature(String r12, String r22, AnonymousClass1 r32) {
        this(r12, r22);
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L17:
        return false;
    L8:
        if (AnnotatedLayerFeature.class != r52.getClass()) goto L17;
        AnnotatedLayerFeature r53 = (AnnotatedLayerFeature) r52;
        if (Objects.equals(this.layerId, r53.layerId) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.featureId, r53.featureId) == true) goto L16;
        return false;
    L16:
        return true;
    }

    public String getFeatureId() {
        return this.featureId;
    }

    public String getLayerId() {
        return this.layerId;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.layerId, this.featureId});
    }

    public Builder toBuilder() {
        return new Builder().layerId(this.layerId).featureId(this.featureId);
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[layerId: ");
        r.z(this.layerId, r02, ", featureId: ");
        return r.s(this.featureId, r02, "]");
    }

    private AnnotatedLayerFeature(String r12, String r22) {
        this.layerId = r12;
        this.featureId = r22;
    }
}
