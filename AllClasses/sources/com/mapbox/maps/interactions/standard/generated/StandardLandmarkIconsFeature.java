package com.mapbox.maps.interactions.standard.generated;

import com.mapbox.geojson.Feature;
import com.mapbox.maps.FeaturesetFeatureId;
import com.mapbox.maps.interactions.FeaturesetFeature;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class StandardLandmarkIconsFeature extends FeaturesetFeature<StandardLandmarkIconsState> {
    public StandardLandmarkIconsFeature(FeaturesetFeatureId r22, String r32, Feature r42, StandardLandmarkIconsState r52) {
        l.g(r42, "originalFeature");
        l.g(r52, "state");
        super(r22, new StandardLandmarkIcons(r32), r52, r42);
    }

    public final String getLandmarkId() {
        return getOriginalFeature$sdk_base_release().getStringProperty("id");
    }

    public final String getName() {
        return getOriginalFeature$sdk_base_release().getStringProperty("name");
    }

    public final String getNameEn() {
        return getOriginalFeature$sdk_base_release().getStringProperty("name_en");
    }

    public final String getShortName() {
        return getOriginalFeature$sdk_base_release().getStringProperty("short_name");
    }

    public final String getShortNameEn() {
        return getOriginalFeature$sdk_base_release().getStringProperty("short_name_en");
    }

    public final String getType() {
        return getOriginalFeature$sdk_base_release().getStringProperty("type");
    }
}
