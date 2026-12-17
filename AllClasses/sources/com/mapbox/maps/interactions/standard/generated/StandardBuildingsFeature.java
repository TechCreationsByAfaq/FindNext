package com.mapbox.maps.interactions.standard.generated;

import com.mapbox.geojson.Feature;
import com.mapbox.maps.FeaturesetFeatureId;
import com.mapbox.maps.interactions.FeaturesetFeature;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class StandardBuildingsFeature extends FeaturesetFeature<StandardBuildingsState> {
    public StandardBuildingsFeature(FeaturesetFeatureId r22, String r32, Feature r42, StandardBuildingsState r52) {
        l.g(r42, "originalFeature");
        l.g(r52, "state");
        super(r22, new StandardBuildings(r32), r52, r42);
    }

    public final String getGroup() {
        return getOriginalFeature$sdk_base_release().getStringProperty("group");
    }
}
