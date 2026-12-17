package com.mapbox.maps.interactions;

import com.mapbox.maps.interactions.FeaturesetFeature;
import java.util.List;

/* loaded from: classes.dex */
public interface QueryRenderedFeaturesetFeaturesCallback<FF extends FeaturesetFeature<?>> {
    void onQueryRenderedFeatures(List<? extends FF> r12);
}
