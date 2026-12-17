package B3;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: B3.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0084i implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f628a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I.v f629b;

    public C0084i(I.v r12, AtomicBoolean r22) {
        this.f629b = r12;
        this.f628a = r22;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity r22, Bundle r32) {
        if (this.f628a.compareAndSet(true, false) == false) goto L6;
        this.f629b.Q();
        return;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity r32) {
        if (this.f628a.compareAndSet(true, false) == false) goto L6;
        this.f629b.Q();
        return;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity r32) {
        if (this.f628a.compareAndSet(true, false) == false) goto L6;
        this.f629b.Q();
        return;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity r12) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity r12) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity r12) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity r12, Bundle r22) {
    }
}
