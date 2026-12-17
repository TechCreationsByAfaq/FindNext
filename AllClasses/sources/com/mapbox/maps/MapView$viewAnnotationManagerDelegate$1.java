package com.mapbox.maps;

import com.mapbox.maps.viewannotation.ViewAnnotationManagerImpl;

/* loaded from: classes.dex */
public final class MapView$viewAnnotationManagerDelegate$1 extends kotlin.jvm.internal.m implements B5.a {
    final /* synthetic */ MapView this$0;

    public MapView$viewAnnotationManagerDelegate$1(MapView r12) {
        this.this$0 = r12;
        super(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // B5.a
    public final ViewAnnotationManagerImpl invoke() {
        return new ViewAnnotationManagerImpl(this.this$0, null, 2, 0 == true ? 1 : 0);
    }

    @Override // B5.a
    public /* bridge */ /* synthetic */ Object invoke() {
        return invoke();
    }
}
