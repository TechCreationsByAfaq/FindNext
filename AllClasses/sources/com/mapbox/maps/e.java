package com.mapbox.maps;

import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.Value;
import com.mapbox.maps.interactions.FeatureStateCallback;
import com.mapbox.maps.interactions.TypedFeaturesetDescriptor;

/* loaded from: classes.dex */
public final /* synthetic */ class e implements Expected.Action, QueryFeatureStateCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FeatureStateCallback f10969a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TypedFeaturesetDescriptor f10970b;

    public /* synthetic */ e(FeatureStateCallback r12, TypedFeaturesetDescriptor r22) {
        this.f10969a = r12;
        this.f10970b = r22;
    }

    @Override // com.mapbox.maps.QueryFeatureStateCallback
    public void run(Expected r32) {
        MapboxMap.b(this.f10969a, this.f10970b, r32);
    }

    @Override // com.mapbox.bindgen.Expected.Action
    public void run(Object r32) {
        FeatureStateCallback r12 = this.f10969a;
        MapboxMap.h(r12, this.f10970b, (Value) r32);
    }
}
