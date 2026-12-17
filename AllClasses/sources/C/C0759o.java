package c;

import android.os.Build;
import android.view.View;
import android.view.Window;
import d4.AbstractC0984a;
import r1.C1662u;
import r1.v0;
import r1.w0;
import r1.x0;

/* renamed from: c.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0759o extends AbstractC0984a {
    @Override // d4.AbstractC0984a
    public void T(C0744J r12, C0744J r22, Window r32, View r42, boolean r52, boolean r6) {
        kotlin.jvm.internal.l.g(r12, "statusBarStyle");
        kotlin.jvm.internal.l.g(r22, "navigationBarStyle");
        kotlin.jvm.internal.l.g(r32, "window");
        kotlin.jvm.internal.l.g(r42, "view");
        v0.c.X(r32, false);
        if (r52 == false) goto L5;
        int r13 = r12.f9572b;
    L6:
        r32.setStatusBarColor(r13);
        r32.setNavigationBarColor(r22.f9572b);
        if (Build.VERSION.SDK_INT < 30) goto L9;
        new C1662u(r42, 23).f15353c = r42;
    L9:
        int r14 = Build.VERSION.SDK_INT;
        if (r14 < 30) goto L13;
        I2.b r15 = new x0(r32);
    L16:
        r15.Q(!r52);
        return;
    L13:
        if (r14 < 26) goto L15;
        r15 = new w0(r32);
        goto L16
    L15:
        r15 = new v0(r32);
        goto L16
    L5:
        r13 = r12.f9571a;
        goto L6
    }
}
