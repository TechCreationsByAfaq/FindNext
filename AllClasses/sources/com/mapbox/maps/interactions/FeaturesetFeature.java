package com.mapbox.maps.interactions;

import I2.b;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.Geometry;
import com.mapbox.maps.FeaturesetFeatureId;
import com.mapbox.maps.interactions.FeatureState;
import java.util.Objects;
import kotlin.jvm.internal.l;
import o5.InterfaceC1505e;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class FeaturesetFeature<FS extends FeatureState> {
    private final TypedFeaturesetDescriptor<FS, ?> descriptor;
    private final Geometry geometry;
    private final FeaturesetFeatureId id;
    private final Feature originalFeature;
    private final InterfaceC1505e properties$delegate;
    private final FS state;

    public FeaturesetFeature(FeaturesetFeatureId r22, TypedFeaturesetDescriptor<FS, ?> r32, FS r42, Feature r52) {
        l.g(r32, "descriptor");
        l.g(r42, "state");
        l.g(r52, "originalFeature");
        this.id = r22;
        this.descriptor = r32;
        this.state = r42;
        this.originalFeature = r52;
        Geometry r23 = r52.geometry();
        l.d(r23);
        this.geometry = r23;
        this.properties$delegate = b.L(new FeaturesetFeature$properties$2(this));
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L5;
        return true;
    L5:
        Class<?> r12 = getClass();
        if (r52 == null) goto L8;
        Class<?> r22 = r52.getClass();
    L10:
        if (r12.equals(r22) == true) goto L12;
        return false;
    L12:
        l.e(r52, "null cannot be cast to non-null type com.mapbox.maps.interactions.FeaturesetFeature<*>");
        FeaturesetFeature r53 = (FeaturesetFeature) r52;
        if (l.c(this.descriptor, r53.descriptor) == true) goto L16;
        return false;
    L16:
        if (l.c(this.originalFeature, r53.originalFeature) == true) goto L19;
        return false;
    L19:
        if (l.c(this.state, r53.state) == true) goto L22;
        return false;
    L22:
        if (l.c(this.id, r53.id) == true) goto L24;
        return false;
    L24:
        return true;
    L8:
        r22 = null;
        goto L10
    }

    public final TypedFeaturesetDescriptor<FS, ?> getDescriptor() {
        return this.descriptor;
    }

    public Geometry getGeometry() {
        return this.geometry;
    }

    public final FeaturesetFeatureId getId() {
        return this.id;
    }

    public final Feature getOriginalFeature$sdk_base_release() {
        return this.originalFeature;
    }

    public final JSONObject getProperties() {
        return (JSONObject) this.properties$delegate.getValue();
    }

    public final FS getState() {
        return this.state;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.descriptor, this.originalFeature, this.state, this.id});
    }
}
