package com.mapbox.maps;

import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.Value;
import com.mapbox.maps.interactions.FeatureStateCallback;
import com.mapbox.maps.interactions.FeaturesetFeature;

/* loaded from: classes.dex */
public final /* synthetic */ class f implements Expected.Action, QueryFeatureStateCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FeatureStateCallback f10971a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FeaturesetFeature f10972b;

    public /* synthetic */ f(FeaturesetFeature r12, FeatureStateCallback r22) {
        this.f10971a = r22;
        this.f10972b = r12;
    }

    @Override // com.mapbox.maps.QueryFeatureStateCallback
    public void run(Expected r32) {
        MapboxMap.j(this.f10971a, this.f10972b, r32);
    }

    @Override // com.mapbox.bindgen.Expected.Action
    public void run(Object r32) {
        FeatureStateCallback r12 = this.f10971a;
        MapboxMap.q(r12, this.f10972b, (Value) r32);
    }
}
