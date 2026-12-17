package com.mapbox.common.geofencing;

import com.mapbox.geojson.Feature;

/* loaded from: classes.dex */
public interface GeofencingService {
    void addFeature(Feature r12, AddFeatureCallback r22);

    void addObserver(GeofencingObserver r12, AddObserverCallback r22);

    void clearFeatures(ClearFeaturesCallback r12);

    void configure(GeofencingOptions r12, ConfigureCallback r22);

    void getFeature(String r12, GetFeatureCallback r22);

    void getOptions(GetOptionsCallback r12);

    void removeFeature(String r12, RemoveFeatureCallback r22);

    void removeObserver(GeofencingObserver r12, RemoveObserverCallback r22);
}
