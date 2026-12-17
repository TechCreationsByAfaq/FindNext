package com.mapbox.maps;

import com.mapbox.common.Cancelable;

/* loaded from: classes.dex */
public final class NativeObserver$subscribeStyleDataLoaded$resubscriber$1 extends kotlin.jvm.internal.m implements B5.a {
    final /* synthetic */ StyleDataLoadedCallback $styleDataLoadedCallback;
    final /* synthetic */ NativeObserver this$0;

    public NativeObserver$subscribeStyleDataLoaded$resubscriber$1(NativeObserver r12, StyleDataLoadedCallback r22) {
        this.this$0 = r12;
        this.$styleDataLoadedCallback = r22;
        super(0);
    }

    @Override // B5.a
    public /* bridge */ /* synthetic */ Object invoke() {
        return invoke();
    }

    @Override // B5.a
    public final Cancelable invoke() {
        return NativeObserver.access$getObservable$p(this.this$0).subscribe(this.$styleDataLoadedCallback);
    }
}
