package c;

import android.app.Activity;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;

/* renamed from: c.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0752h {
    public static OnBackInvokedDispatcher a(Activity r12) {
        OnBackInvokedDispatcher r13 = r12.getOnBackInvokedDispatcher();
        kotlin.jvm.internal.l.f(r13, "activity.getOnBackInvokedDispatcher()");
        return r13;
    }

    public static void b(Object r12, Object r22) {
        kotlin.jvm.internal.l.g(r12, "dispatcher");
        kotlin.jvm.internal.l.g(r22, "callback");
        ((OnBackInvokedDispatcher) r12).registerOnBackInvokedCallback(0, (OnBackInvokedCallback) r22);
    }

    public static void c(Object r12, Object r22) {
        kotlin.jvm.internal.l.g(r12, "dispatcher");
        kotlin.jvm.internal.l.g(r22, "callback");
        ((OnBackInvokedDispatcher) r12).unregisterOnBackInvokedCallback((OnBackInvokedCallback) r22);
    }
}
