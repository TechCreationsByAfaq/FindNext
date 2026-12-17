package com.mapbox.maps;

import com.mapbox.maps.debugoptions.DebugOptionsController;

/* loaded from: classes.dex */
public final class MapView$debugOptionsControllerDelegate$1 extends kotlin.jvm.internal.m implements B5.a {
    final /* synthetic */ MapView this$0;

    public MapView$debugOptionsControllerDelegate$1(MapView r12) {
        this.this$0 = r12;
        super(0);
    }

    @Override // B5.a
    public /* bridge */ /* synthetic */ Object invoke() {
        return invoke();
    }

    @Override // B5.a
    public final DebugOptionsController invoke() {
        MapView r12 = this.this$0;
        return new DebugOptionsController(r12, r12.getMapController$maps_sdk_release().getMapboxMap());
    }
}
