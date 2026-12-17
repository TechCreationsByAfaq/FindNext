package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;

/* loaded from: classes.dex */
public class N extends Fragment {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f9351b = 0;

    /* renamed from: a, reason: collision with root package name */
    public C2.f f9352a;

    public static final class a implements Application.ActivityLifecycleCallbacks {
        public static final M Companion = null;

        static {
            Companion = new M();
        }

        public a() {
        }

        public static final void registerIn(Activity r12) {
            Companion.getClass();
            kotlin.jvm.internal.l.g(r12, "activity");
            X5.a.d(r12, new a());
        }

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
        public void onActivityPostCreated(Activity r12, Bundle r22) {
            kotlin.jvm.internal.l.g(r12, "activity");
            int r23 = N.f9351b;
            L.a(r12, EnumC0698n.ON_CREATE);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity r22) {
            kotlin.jvm.internal.l.g(r22, "activity");
            int r02 = N.f9351b;
            L.a(r22, EnumC0698n.ON_RESUME);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity r22) {
            kotlin.jvm.internal.l.g(r22, "activity");
            int r02 = N.f9351b;
            L.a(r22, EnumC0698n.ON_START);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreDestroyed(Activity r22) {
            kotlin.jvm.internal.l.g(r22, "activity");
            int r02 = N.f9351b;
            L.a(r22, EnumC0698n.ON_DESTROY);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPrePaused(Activity r22) {
            kotlin.jvm.internal.l.g(r22, "activity");
            int r02 = N.f9351b;
            L.a(r22, EnumC0698n.ON_PAUSE);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreStopped(Activity r22) {
            kotlin.jvm.internal.l.g(r22, "activity");
            int r02 = N.f9351b;
            L.a(r22, EnumC0698n.ON_STOP);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity r22) {
            kotlin.jvm.internal.l.g(r22, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity r22, Bundle r32) {
            kotlin.jvm.internal.l.g(r22, "activity");
            kotlin.jvm.internal.l.g(r32, "bundle");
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

    public N() {
    }

    public final void a(EnumC0698n r32) {
        if (Build.VERSION.SDK_INT >= 29) goto L6;
        Activity r02 = getActivity();
        kotlin.jvm.internal.l.f(r02, "activity");
        L.a(r02, r32);
        return;
    }

    @Override // android.app.Fragment
    public final void onActivityCreated(Bundle r12) {
        super.onActivityCreated(r12);
        a(EnumC0698n.ON_CREATE);
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        a(EnumC0698n.ON_DESTROY);
        this.f9352a = null;
    }

    @Override // android.app.Fragment
    public final void onPause() {
        super.onPause();
        a(EnumC0698n.ON_PAUSE);
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        C2.f r02 = this.f9352a;
        if (r02 == null) goto L5;
        ((F) r02.f898b).c();
    L5:
        a(EnumC0698n.ON_RESUME);
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        C2.f r02 = this.f9352a;
        if (r02 == null) goto L9;
        F r03 = (F) r02.f898b;
        int r12 = r03.f9318a + 1;
        r03.f9318a = r12;
        if (r12 != 1) goto L9;
        if (r03.f9321d == false) goto L9;
        r03.f9323f.d(EnumC0698n.ON_START);
        r03.f9321d = false;
    L9:
        a(EnumC0698n.ON_START);
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        a(EnumC0698n.ON_STOP);
    }
}
