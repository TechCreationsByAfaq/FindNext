package com.mapbox.maps;

import com.mapbox.bindgen.Value;
import com.mapbox.geojson.Feature;
import com.mapbox.maps.interactions.FeatureState;
import com.mapbox.maps.interactions.FeaturesetFeature;
import com.mapbox.maps.interactions.TypedFeaturesetDescriptor;

/* loaded from: classes.dex */
public final class LongClickInteraction$Companion$layer$1 extends kotlin.jvm.internal.m implements B5.f {
    final /* synthetic */ String $id;

    public LongClickInteraction$Companion$layer$1(String r12) {
        this.$id = r12;
        super(3);
    }

    @Override // B5.f
    public /* bridge */ /* synthetic */ Object invoke(Object r12, Object r22, Object r32) {
        return invoke((Feature) r12, (FeaturesetFeatureId) r22, (Value) r32);
    }

    public final FeaturesetFeature<FeatureState> invoke(Feature r32, FeaturesetFeatureId r42, Value r52) {
        kotlin.jvm.internal.l.g(r32, "feature");
        kotlin.jvm.internal.l.g(r52, "state");
        return new FeaturesetFeature(r42, new TypedFeaturesetDescriptor.Layer(this.$id), new FeatureState(r52), r32);
    }
}
