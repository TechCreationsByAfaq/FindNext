package com.mapbox.maps.interactions.standard.generated;

import com.mapbox.geojson.Feature;
import com.mapbox.geojson.Geometry;
import com.mapbox.geojson.Point;
import com.mapbox.maps.FeaturesetFeatureId;
import com.mapbox.maps.interactions.FeaturesetFeature;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class StandardPlaceLabelsFeature extends FeaturesetFeature<StandardPlaceLabelsState> {
    public StandardPlaceLabelsFeature(FeaturesetFeatureId r22, String r32, Feature r42, StandardPlaceLabelsState r52) {
        l.g(r42, "originalFeature");
        l.g(r52, "state");
        super(r22, new StandardPlaceLabels(r32), r52, r42);
    }

    public final String getClass() {
        return getOriginalFeature$sdk_base_release().getStringProperty("class");
    }

    @Override // com.mapbox.maps.interactions.FeaturesetFeature
    public /* bridge */ /* synthetic */ Geometry getGeometry() {
        return getGeometry();
    }

    public final String getName() {
        return getOriginalFeature$sdk_base_release().getStringProperty("name");
    }

    @Override // com.mapbox.maps.interactions.FeaturesetFeature
    public Point getGeometry() {
        Geometry r02 = super.getGeometry();
        l.e(r02, "null cannot be cast to non-null type com.mapbox.geojson.Point");
        return (Point) r02;
    }
}
