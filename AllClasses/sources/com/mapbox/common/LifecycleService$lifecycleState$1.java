package com.mapbox.common;

import java.util.concurrent.CountDownLatch;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import o5.C1514n;

/* loaded from: classes.dex */
public final class LifecycleService$lifecycleState$1 extends m implements B5.c {
    final /* synthetic */ CountDownLatch $latch;

    public LifecycleService$lifecycleState$1(CountDownLatch r12) {
        this.$latch = r12;
        super(1);
    }

    @Override // B5.c
    public /* bridge */ /* synthetic */ Object invoke(Object r12) {
        invoke((LifecycleState) r12);
        return C1514n.f14137a;
    }

    public final void invoke(LifecycleState r22) {
        l.g(r22, "it");
        this.$latch.countDown();
    }
}
