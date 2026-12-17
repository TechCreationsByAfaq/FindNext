package com.mapbox.maps;

import com.mapbox.bindgen.Expected;
import java.util.List;

/* loaded from: classes.dex */
public interface QueryRenderedFeaturesCallback {
    void run(Expected<String, List<QueriedRenderedFeature>> r12);
}
