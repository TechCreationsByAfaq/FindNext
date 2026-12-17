package com.mapbox.maps.util;

import B5.a;
import kotlin.jvm.internal.m;
import o5.C1514n;

/* loaded from: classes.dex */
public final class CoreGesturesHandler$coreGestureAnimatorHandler$1$onAnimationEnd$1 extends m implements a {
    final /* synthetic */ CoreGesturesHandler this$0;

    public CoreGesturesHandler$coreGestureAnimatorHandler$1$onAnimationEnd$1(CoreGesturesHandler r12) {
        this.this$0 = r12;
        super(0);
    }

    @Override // B5.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m73invoke();
        return C1514n.f14137a;
    }

    /* renamed from: invoke, reason: collision with other method in class */
    public final void m73invoke() {
        CoreGesturesHandler.access$setGestureAnimationStarted$p(this.this$0, false);
        if (CoreGesturesHandler.access$isSetCenterAltitudeModeNeeded(this.this$0) == false) goto L5;
        CoreGesturesHandler.access$getMapCameraManagerDelegate$p(this.this$0).setCenterAltitudeMode(CoreGesturesHandler.access$getCachedCenterAltitudeMode$p(this.this$0));
    L5:
        CoreGesturesHandler.access$getMapTransformDelegate$p(this.this$0).setGestureInProgress(false);
    }
}
