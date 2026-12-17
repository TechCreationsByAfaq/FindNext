package c1;

import android.view.View;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import c.C0737C;

/* loaded from: classes.dex */
public abstract class k {
    public static final OnBackInvokedCallback a(B5.a r22) {
        return new C0737C(r22, 1);
    }

    public static final void b(View r12, Object r22) {
        if ((r22 instanceof OnBackInvokedCallback) == false) goto L8;
        OnBackInvokedDispatcher r13 = r12.findOnBackInvokedDispatcher();
        if (r13 == null) goto L9;
        r13.registerOnBackInvokedCallback(1000000, (OnBackInvokedCallback) r22);
        return;
    L9:
        return;
    }

    public static final void c(View r12, Object r22) {
        if ((r22 instanceof OnBackInvokedCallback) == false) goto L8;
        OnBackInvokedDispatcher r13 = r12.findOnBackInvokedDispatcher();
        if (r13 == null) goto L9;
        r13.unregisterOnBackInvokedCallback((OnBackInvokedCallback) r22);
        return;
    L9:
        return;
    }
}
