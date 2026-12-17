package com.mapbox.maps;

import com.mapbox.bindgen.Expected;
import com.mapbox.maps.interactions.QueryRenderedFeaturesetFeaturesCallback;
import com.mapbox.maps.interactions.TypedFeaturesetDescriptor;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class g implements QueryRenderedFeaturesCallback, Expected.Action {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ QueryRenderedFeaturesetFeaturesCallback f10973a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TypedFeaturesetDescriptor f10974b;

    public /* synthetic */ g(TypedFeaturesetDescriptor r12, QueryRenderedFeaturesetFeaturesCallback r22) {
        this.f10973a = r22;
        this.f10974b = r12;
    }

    @Override // com.mapbox.maps.QueryRenderedFeaturesCallback
    public void run(Expected r32) {
        MapboxMap.x(this.f10973a, this.f10974b, r32);
    }

    @Override // com.mapbox.bindgen.Expected.Action
    public void run(Object r32) {
        QueryRenderedFeaturesetFeaturesCallback r12 = this.f10973a;
        MapboxMap.t(r12, this.f10974b, (List) r32);
    }
}
