package o;

import android.view.View;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import c.C0737C;
import java.util.Objects;

/* loaded from: classes.dex */
public abstract class l1 {
    public static OnBackInvokedDispatcher a(View r02) {
        return r02.findOnBackInvokedDispatcher();
    }

    public static OnBackInvokedCallback b(Runnable r22) {
        Objects.requireNonNull(r22);
        return new C0737C(r22, 3);
    }

    public static void c(Object r12, Object r22) {
        ((OnBackInvokedDispatcher) r12).registerOnBackInvokedCallback(1000000, (OnBackInvokedCallback) r22);
    }

    public static void d(Object r02, Object r12) {
        ((OnBackInvokedDispatcher) r02).unregisterOnBackInvokedCallback((OnBackInvokedCallback) r12);
    }
}
