package com.mapbox.maps;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.bindgen.Value;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class FeaturesetQueryTarget implements Serializable {
    private final FeaturesetDescriptor featureset;
    private final Value filter;
    private final Long id;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public FeaturesetQueryTarget(FeaturesetDescriptor r12, Value r22, Long r32) {
        this.featureset = r12;
        this.filter = r22;
        this.id = r32;
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L20:
        return false;
    L8:
        if (FeaturesetQueryTarget.class != r52.getClass()) goto L20;
        FeaturesetQueryTarget r53 = (FeaturesetQueryTarget) r52;
        if (Objects.equals(this.featureset, r53.featureset) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.filter, r53.filter) == true) goto L17;
        return false;
    L17:
        if (Objects.equals(this.id, r53.id) == true) goto L19;
        return false;
    L19:
        return true;
    }

    public FeaturesetDescriptor getFeatureset() {
        return this.featureset;
    }

    public Value getFilter() {
        return this.filter;
    }

    public Long getId() {
        return this.id;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.featureset, this.filter, this.id});
    }

    public String toString() {
        return "[featureset: " + RecordUtils.fieldToString(this.featureset) + ", filter: " + RecordUtils.fieldToString(this.filter) + ", id: " + RecordUtils.fieldToString(this.id) + "]";
    }
}
