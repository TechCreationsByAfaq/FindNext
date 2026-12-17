package i;

import android.app.Activity;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import c.C0737C;
import java.util.Objects;

/* renamed from: i.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1164m {
    public static OnBackInvokedDispatcher a(Activity r02) {
        return I.i.p(r02);
    }

    public static OnBackInvokedCallback b(Object r22, LayoutInflaterFactory2C1170s r32) {
        Objects.requireNonNull(r32);
        C0737C r02 = new C0737C(r32, 2);
        I.i.v(I.i.r(r22), r02);
        return r02;
    }

    public static void c(Object r02, Object r12) {
        OnBackInvokedCallback r13 = I.i.o(r12);
        I.i.u(I.i.r(r02), r13);
    }
}
