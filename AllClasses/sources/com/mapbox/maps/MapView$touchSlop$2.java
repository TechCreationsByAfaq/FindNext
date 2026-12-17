package com.mapbox.maps;

import android.view.ViewConfiguration;

/* loaded from: classes.dex */
public final class MapView$touchSlop$2 extends kotlin.jvm.internal.m implements B5.a {
    final /* synthetic */ MapView this$0;

    public MapView$touchSlop$2(MapView r12) {
        this.this$0 = r12;
        super(0);
    }

    @Override // B5.a
    public final Integer invoke() {
        return Integer.valueOf(ViewConfiguration.get(this.this$0.getContext()).getScaledTouchSlop());
    }

    @Override // B5.a
    public /* bridge */ /* synthetic */ Object invoke() {
        return invoke();
    }
}
