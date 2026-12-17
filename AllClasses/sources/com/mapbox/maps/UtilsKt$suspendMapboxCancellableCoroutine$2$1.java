package com.mapbox.maps;

import com.mapbox.common.Cancelable;
import o5.C1514n;

/* loaded from: classes.dex */
public final class UtilsKt$suspendMapboxCancellableCoroutine$2$1 extends kotlin.jvm.internal.m implements B5.c {
    final /* synthetic */ Cancelable $cancelable;

    public UtilsKt$suspendMapboxCancellableCoroutine$2$1(Cancelable r12) {
        this.$cancelable = r12;
        super(1);
    }

    @Override // B5.c
    public /* bridge */ /* synthetic */ Object invoke(Object r12) {
        invoke((Throwable) r12);
        return C1514n.f14137a;
    }

    public final void invoke(Throwable r12) {
        this.$cancelable.cancel();
    }
}
