package com.mapbox.maps.interactions;

import B5.c;
import com.mapbox.maps.interactions.FeatureState;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class FeatureStateKt {
    public static final /* synthetic */ FeatureState FeatureState(c r12) {
        l.g(r12, "init");
        FeatureState.Builder r02 = new FeatureState.Builder();
        r12.invoke(r02);
        return r02.build();
    }
}
