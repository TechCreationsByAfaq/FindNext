package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;

/* loaded from: classes.dex */
public abstract class D {
    public static final void a(Activity r12, Application.ActivityLifecycleCallbacks r22) {
        kotlin.jvm.internal.l.g(r12, "activity");
        kotlin.jvm.internal.l.g(r22, "callback");
        r12.registerActivityLifecycleCallbacks(r22);
    }
}
