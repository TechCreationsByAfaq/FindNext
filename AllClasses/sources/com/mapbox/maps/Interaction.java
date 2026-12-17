package com.mapbox.maps;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.bindgen.Value;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
class Interaction implements Serializable {
    private final FeaturesetDescriptor featureset;
    private final Value filter;
    private final InteractionHandler handler;
    private final Double radius;
    private final InteractionType type;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public Interaction(FeaturesetDescriptor r12, Value r22, InteractionType r32, InteractionHandler r42, Double r52) {
        this.featureset = r12;
        this.filter = r22;
        this.type = r32;
        this.handler = r42;
        this.radius = r52;
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L26:
        return false;
    L8:
        if (getClass() != r52.getClass()) goto L26;
        Interaction r53 = (Interaction) r52;
        if (Objects.equals(this.featureset, r53.featureset) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.filter, r53.filter) == true) goto L17;
        return false;
    L17:
        if (Objects.equals(this.type, r53.type) == true) goto L20;
        return false;
    L20:
        if (Objects.equals(this.handler, r53.handler) == true) goto L23;
        return false;
    L23:
        if (Objects.equals(this.radius, r53.radius) == true) goto L25;
        return false;
    L25:
        return true;
    }

    public FeaturesetDescriptor getFeatureset() {
        return this.featureset;
    }

    public Value getFilter() {
        return this.filter;
    }

    public InteractionHandler getHandler() {
        return this.handler;
    }

    public Double getRadius() {
        return this.radius;
    }

    public InteractionType getType() {
        return this.type;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.featureset, this.filter, this.type, this.handler, this.radius});
    }

    public String toString() {
        return "[featureset: " + RecordUtils.fieldToString(this.featureset) + ", filter: " + RecordUtils.fieldToString(this.filter) + ", type: " + RecordUtils.fieldToString(this.type) + ", handler: " + RecordUtils.fieldToString(this.handler) + ", radius: " + RecordUtils.fieldToString(this.radius) + "]";
    }
}
