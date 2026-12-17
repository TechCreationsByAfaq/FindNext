package com.mapbox.maps;

import com.mapbox.bindgen.Value;
import com.mapbox.geojson.Feature;
import com.mapbox.maps.interactions.FeatureState;
import com.mapbox.maps.interactions.FeaturesetFeature;
import com.mapbox.maps.interactions.TypedFeaturesetDescriptor;

/* loaded from: classes.dex */
public final class LongClickInteraction$Companion$featureset$1 extends kotlin.jvm.internal.m implements B5.f {
    final /* synthetic */ String $id;
    final /* synthetic */ String $importId;

    public LongClickInteraction$Companion$featureset$1(String r12, String r22) {
        this.$id = r12;
        this.$importId = r22;
        super(3);
    }

    @Override // B5.f
    public /* bridge */ /* synthetic */ Object invoke(Object r12, Object r22, Object r32) {
        return invoke((Feature) r12, (FeaturesetFeatureId) r22, (Value) r32);
    }

    public final FeaturesetFeature<FeatureState> invoke(Feature r42, FeaturesetFeatureId r52, Value r6) {
        kotlin.jvm.internal.l.g(r42, "feature");
        kotlin.jvm.internal.l.g(r6, "state");
        return new FeaturesetFeature(r52, new TypedFeaturesetDescriptor.Featureset(this.$id, this.$importId), new FeatureState(r6), r42);
    }
}
