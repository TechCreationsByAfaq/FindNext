package f1;

import L5.C0;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.util.Log;

/* renamed from: f1.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1107c implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a, reason: collision with root package name */
    public Object f11893a;

    /* renamed from: b, reason: collision with root package name */
    public Activity f11894b;

    /* renamed from: c, reason: collision with root package name */
    public final int f11895c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f11896d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f11897e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f11898f;

    public C1107c(Activity r22) {
        this.f11896d = false;
        this.f11897e = false;
        this.f11898f = false;
        this.f11894b = r22;
        this.f11895c = r22.hashCode();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity r22) {
        if (this.f11894b != r22) goto L6;
        this.f11894b = null;
        this.f11897e = true;
        return;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity r52) {
        if (this.f11897e == true) goto L5;
        return;
    L5:
        if (this.f11898f == false) goto L7;
        return;
    L7:
        if (this.f11896d == true) goto L24;
        Object r02 = this.f11893a;
        Object r12 = AbstractC1108d.f11901c.get(r52);     // Catch: Throwable -> L17
        if (r12 == r02) goto L13;
        return;
    L13:
        if (r52.hashCode() != this.f11895c) goto L27;
        Object r53 = AbstractC1108d.f11900b.get(r52);     // Catch: Throwable -> L17
        AbstractC1108d.g.postAtFrontOfQueue(new C0(9, r53, r12));     // Catch: Throwable -> L17
        this.f11898f = true;
        this.f11893a = null;
        return;
    L27:
        return;
    L17:
        th = move-exception;
        Log.e("ActivityRecreator", "Exception while fetching field values", th);
        return;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity r22) {
        if (this.f11894b != r22) goto L6;
        this.f11896d = true;
        return;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity r12) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity r12) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity r12, Bundle r22) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity r12, Bundle r22) {
    }
}
