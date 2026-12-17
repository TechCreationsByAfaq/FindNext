package com.mapbox.common.module.cronet;

import kotlin.jvm.internal.m;
import o5.C1514n;

/* loaded from: classes.dex */
public final class UrlCallback$notifyObserverOnData$1 extends m implements B5.a {
    final /* synthetic */ UrlCallback this$0;

    public UrlCallback$notifyObserverOnData$1(UrlCallback r12) {
        this.this$0 = r12;
        super(0);
    }

    @Override // B5.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m27invoke();
        return C1514n.f14137a;
    }

    /* renamed from: invoke, reason: collision with other method in class */
    public final void m27invoke() {
        UrlCallback.access$getObserver$p(this.this$0).onData(UrlCallback.access$getId$p(this.this$0));
    }
}
