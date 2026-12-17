package com.mapbox.maps;

import com.mapbox.common.Cancelable;

/* loaded from: classes.dex */
public final class NativeObserver$subscribeStyleLoaded$resubscriber$1 extends kotlin.jvm.internal.m implements B5.a {
    final /* synthetic */ StyleLoadedCallback $styleLoadedCallback;
    final /* synthetic */ NativeObserver this$0;

    public NativeObserver$subscribeStyleLoaded$resubscriber$1(NativeObserver r12, StyleLoadedCallback r22) {
        this.this$0 = r12;
        this.$styleLoadedCallback = r22;
        super(0);
    }

    @Override // B5.a
    public /* bridge */ /* synthetic */ Object invoke() {
        return invoke();
    }

    @Override // B5.a
    public final Cancelable invoke() {
        return NativeObserver.access$getObservable$p(this.this$0).subscribe(this.$styleLoadedCallback);
    }
}
