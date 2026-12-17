package com.mapbox.common;

import com.mapbox.bindgen.Expected;

/* loaded from: classes.dex */
public interface ResourceLoadResultCallback {
    void run(Expected<ResourceLoadError, ResourceLoadResult> r12);
}
