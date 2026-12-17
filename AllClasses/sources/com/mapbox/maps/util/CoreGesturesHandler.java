package com.mapbox.maps.util;

import L4.a;
import L4.g;
import android.animation.AnimatorListenerAdapter;
import com.mapbox.maps.MapCenterAltitudeMode;
import com.mapbox.maps.threading.AnimationThreadController;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import o5.C1514n;

/* loaded from: classes.dex */
public final class CoreGesturesHandler {
    private MapCenterAltitudeMode cachedCenterAltitudeMode;
    private final AnimatorListenerAdapter coreGestureAnimatorHandler;
    private boolean gestureAnimationStarted;
    private boolean gestureStarted;
    private final a mapCameraManagerDelegate;
    private final g mapTransformDelegate;

    /* renamed from: com.mapbox.maps.util.CoreGesturesHandler$notifyCoreGestureStarted$1, reason: invalid class name */
    public static final class AnonymousClass1 extends m implements B5.a {
        final /* synthetic */ CoreGesturesHandler this$0;

        public AnonymousClass1(CoreGesturesHandler r12) {
            this.this$0 = r12;
            super(0);
        }

        @Override // B5.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m75invoke();
            return C1514n.f14137a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m75invoke() {
            CoreGesturesHandler r02 = this.this$0;
            CoreGesturesHandler.access$setCachedCenterAltitudeMode$p(r02, CoreGesturesHandler.access$getMapCameraManagerDelegate$p(r02).getCenterAltitudeMode());
            CoreGesturesHandler.access$setGestureStarted$p(this.this$0, true);
            CoreGesturesHandler.access$getMapTransformDelegate$p(this.this$0).setGestureInProgress(true);
            if (CoreGesturesHandler.access$isSetCenterAltitudeModeNeeded(this.this$0) == false) goto L6;
            CoreGesturesHandler.access$getMapCameraManagerDelegate$p(this.this$0).setCenterAltitudeMode(MapCenterAltitudeMode.SEA);
            return;
        }
    }

    /* renamed from: com.mapbox.maps.util.CoreGesturesHandler$notifyCoreTouchEnded$1, reason: invalid class name and case insensitive filesystem */
    public static final class C09571 extends m implements B5.a {
        final /* synthetic */ CoreGesturesHandler this$0;

        public C09571(CoreGesturesHandler r12) {
            this.this$0 = r12;
            super(0);
        }

        @Override // B5.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m76invoke();
            return C1514n.f14137a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m76invoke() {
            if (CoreGesturesHandler.access$isSetCenterAltitudeModeNeeded(this.this$0) == false) goto L5;
            CoreGesturesHandler.access$getMapCameraManagerDelegate$p(this.this$0).setCenterAltitudeMode(CoreGesturesHandler.access$getCachedCenterAltitudeMode$p(this.this$0));
        L5:
            CoreGesturesHandler.access$getMapTransformDelegate$p(this.this$0).setGestureInProgress(false);
            CoreGesturesHandler.access$setGestureStarted$p(this.this$0, false);
        }
    }

    public CoreGesturesHandler(g r22, a r32) {
        l.g(r22, "mapTransformDelegate");
        l.g(r32, "mapCameraManagerDelegate");
        this.mapTransformDelegate = r22;
        this.mapCameraManagerDelegate = r32;
        this.cachedCenterAltitudeMode = r32.getCenterAltitudeMode();
        this.coreGestureAnimatorHandler = new CoreGesturesHandler$coreGestureAnimatorHandler$1(this);
    }

    public static final /* synthetic */ MapCenterAltitudeMode access$getCachedCenterAltitudeMode$p(CoreGesturesHandler r02) {
        return r02.cachedCenterAltitudeMode;
    }

    public static final /* synthetic */ a access$getMapCameraManagerDelegate$p(CoreGesturesHandler r02) {
        return r02.mapCameraManagerDelegate;
    }

    public static final /* synthetic */ g access$getMapTransformDelegate$p(CoreGesturesHandler r02) {
        return r02.mapTransformDelegate;
    }

    public static final /* synthetic */ boolean access$isSetCenterAltitudeModeNeeded(CoreGesturesHandler r02) {
        return r02.isSetCenterAltitudeModeNeeded();
    }

    public static final /* synthetic */ void access$setCachedCenterAltitudeMode$p(CoreGesturesHandler r02, MapCenterAltitudeMode r12) {
        r02.cachedCenterAltitudeMode = r12;
    }

    public static final /* synthetic */ void access$setGestureAnimationStarted$p(CoreGesturesHandler r02, boolean r12) {
        r02.gestureAnimationStarted = r12;
    }

    public static final /* synthetic */ void access$setGestureStarted$p(CoreGesturesHandler r02, boolean r12) {
        r02.gestureStarted = r12;
    }

    private final boolean isSetCenterAltitudeModeNeeded() {
        if (this.cachedCenterAltitudeMode == MapCenterAltitudeMode.SEA) goto L5;
        return true;
    L5:
        return false;
    }

    public final AnimatorListenerAdapter getCoreGestureAnimatorHandler() {
        return this.coreGestureAnimatorHandler;
    }

    public final void notifyCoreGestureStarted() {
        if (this.gestureStarted == true) goto L6;
        AnimationThreadController.INSTANCE.postOnMainThread(new AnonymousClass1(this));
        return;
    }

    public final void notifyCoreTouchEnded() {
        if (this.gestureStarted == true) goto L5;
        return;
    L5:
        if (this.gestureAnimationStarted == true) goto L9;
        AnimationThreadController.INSTANCE.postOnMainThread(new C09571(this));
        return;
    }
}
