package androidx.lifecycle;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;

/* loaded from: classes.dex */
public final class E extends AbstractC0692h {
    final /* synthetic */ F this$0;

    public static final class a extends AbstractC0692h {
        final /* synthetic */ F this$0;

        public a(F r12) {
            this.this$0 = r12;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity r22) {
            kotlin.jvm.internal.l.g(r22, "activity");
            this.this$0.c();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity r32) {
            kotlin.jvm.internal.l.g(r32, "activity");
            F r33 = this.this$0;
            int r02 = r33.f9318a + 1;
            r33.f9318a = r02;
            if (r02 == 1) goto L5;
            return;
        L5:
            if (r33.f9321d == false) goto L9;
            r33.f9323f.d(EnumC0698n.ON_START);
            r33.f9321d = false;
            return;
        }
    }

    public E(F r12) {
        this.this$0 = r12;
    }

    @Override // androidx.lifecycle.AbstractC0692h, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity r22, Bundle r32) {
        kotlin.jvm.internal.l.g(r22, "activity");
        if (Build.VERSION.SDK_INT >= 29) goto L6;
        int r33 = N.f9351b;
        Fragment r23 = r22.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
        kotlin.jvm.internal.l.e(r23, "null cannot be cast to non-null type androidx.lifecycle.ReportFragment");
        C2.f r34 = this.this$0.f9325m;
        ((N) r23).f9352a = r34;
        return;
    }

    @Override // androidx.lifecycle.AbstractC0692h, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity r42) {
        kotlin.jvm.internal.l.g(r42, "activity");
        F r43 = this.this$0;
        int r02 = r43.f9319b - 1;
        r43.f9319b = r02;
        if (r02 != 0) goto L6;
        Handler r03 = r43.f9322e;
        kotlin.jvm.internal.l.d(r03);
        r03.postDelayed(r43.f9324l, 700);
        return;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity r22, Bundle r32) {
        kotlin.jvm.internal.l.g(r22, "activity");
        D.a(r22, new a(this.this$0));
    }

    @Override // androidx.lifecycle.AbstractC0692h, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity r32) {
        kotlin.jvm.internal.l.g(r32, "activity");
        F r33 = this.this$0;
        int r02 = r33.f9318a - 1;
        r33.f9318a = r02;
        if (r02 == 0) goto L5;
        return;
    L5:
        if (r33.f9320c == false) goto L9;
        r33.f9323f.d(EnumC0698n.ON_STOP);
        r33.f9321d = true;
        return;
    }
}
