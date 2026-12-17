package com.mapbox.maps.interactions.standard.generated;

import com.mapbox.geojson.Feature;
import com.mapbox.geojson.Geometry;
import com.mapbox.geojson.Point;
import com.mapbox.maps.FeaturesetFeatureId;
import com.mapbox.maps.interactions.FeaturesetFeature;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class StandardPoiFeature extends FeaturesetFeature<StandardPoiState> {
    public StandardPoiFeature(FeaturesetFeatureId r22, String r32, Feature r42, StandardPoiState r52) {
        l.g(r42, "originalFeature");
        l.g(r52, "state");
        super(r22, new StandardPoi(r32), r52, r42);
    }

    public final String getAirportRef() {
        return getOriginalFeature$sdk_base_release().getStringProperty("airport_ref");
    }

    public final String getClass() {
        return getOriginalFeature$sdk_base_release().getStringProperty("class");
    }

    @Override // com.mapbox.maps.interactions.FeaturesetFeature
    public /* bridge */ /* synthetic */ Geometry getGeometry() {
        return getGeometry();
    }

    public final String getGroup() {
        return getOriginalFeature$sdk_base_release().getStringProperty("group");
    }

    public final String getMaki() {
        return getOriginalFeature$sdk_base_release().getStringProperty("maki");
    }

    public final String getName() {
        return getOriginalFeature$sdk_base_release().getStringProperty("name");
    }

    public final String getTransitMode() {
        return getOriginalFeature$sdk_base_release().getStringProperty("transit_mode");
    }

    public final String getTransitNetwork() {
        return getOriginalFeature$sdk_base_release().getStringProperty("transit_network");
    }

    public final String getTransitStopType() {
        return getOriginalFeature$sdk_base_release().getStringProperty("transit_stop_type");
    }

    @Override // com.mapbox.maps.interactions.FeaturesetFeature
    public Point getGeometry() {
        Geometry r02 = super.getGeometry();
        l.e(r02, "null cannot be cast to non-null type com.mapbox.geojson.Point");
        return (Point) r02;
    }
}
