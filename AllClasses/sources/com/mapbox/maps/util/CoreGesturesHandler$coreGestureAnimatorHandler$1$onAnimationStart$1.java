package com.mapbox.maps.util;

import B5.a;
import com.mapbox.maps.MapCenterAltitudeMode;
import kotlin.jvm.internal.m;
import o5.C1514n;

/* loaded from: classes.dex */
public final class CoreGesturesHandler$coreGestureAnimatorHandler$1$onAnimationStart$1 extends m implements a {
    final /* synthetic */ CoreGesturesHandler this$0;

    public CoreGesturesHandler$coreGestureAnimatorHandler$1$onAnimationStart$1(CoreGesturesHandler r12) {
        this.this$0 = r12;
        super(0);
    }

    @Override // B5.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m74invoke();
        return C1514n.f14137a;
    }

    /* renamed from: invoke, reason: collision with other method in class */
    public final void m74invoke() {
        CoreGesturesHandler.access$setGestureAnimationStarted$p(this.this$0, true);
        if (CoreGesturesHandler.access$isSetCenterAltitudeModeNeeded(this.this$0) == false) goto L6;
        CoreGesturesHandler.access$getMapCameraManagerDelegate$p(this.this$0).setCenterAltitudeMode(MapCenterAltitudeMode.SEA);
        return;
    }
}
