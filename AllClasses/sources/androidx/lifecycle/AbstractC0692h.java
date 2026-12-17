package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;

/* renamed from: androidx.lifecycle.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0692h implements Application.ActivityLifecycleCallbacks {
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity r12, Bundle r22) {
        kotlin.jvm.internal.l.g(r12, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity r22) {
        kotlin.jvm.internal.l.g(r22, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity r22) {
        kotlin.jvm.internal.l.g(r22, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity r22) {
        kotlin.jvm.internal.l.g(r22, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity r22, Bundle r32) {
        kotlin.jvm.internal.l.g(r22, "activity");
        kotlin.jvm.internal.l.g(r32, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity r22) {
        kotlin.jvm.internal.l.g(r22, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity r22) {
        kotlin.jvm.internal.l.g(r22, "activity");
    }
}
