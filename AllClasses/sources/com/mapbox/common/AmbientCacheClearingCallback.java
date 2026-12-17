package com.mapbox.common;

import com.mapbox.bindgen.Expected;

/* loaded from: classes.dex */
public interface AmbientCacheClearingCallback {
    void run(Expected<CacheClearingError, Long> r12);
}
