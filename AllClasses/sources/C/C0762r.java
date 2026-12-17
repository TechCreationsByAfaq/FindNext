package c;

import android.os.Build;
import android.view.View;
import android.view.Window;
import r1.C1662u;
import r1.v0;
import r1.w0;
import r1.x0;

/* renamed from: c.r, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0762r extends C0761q {
    @Override // c.C0760p, d4.AbstractC0984a
    public void T(C0744J r32, C0744J r42, Window r52, View r6, boolean r7, boolean r8) {
        kotlin.jvm.internal.l.g(r32, "statusBarStyle");
        kotlin.jvm.internal.l.g(r42, "navigationBarStyle");
        kotlin.jvm.internal.l.g(r52, "window");
        kotlin.jvm.internal.l.g(r6, "view");
        boolean r02 = false;
        v0.c.X(r52, false);
        if (r32.f9573c != 0) goto L5;
        int r33 = 0;
    L8:
        r52.setStatusBarColor(r33);
        int r34 = r42.f9573c;
        if (r34 != 0) goto L11;
        int r43 = 0;
    L14:
        r52.setNavigationBarColor(r43);
        X5.a.e(r52);
        if (r34 != 0) goto L17;
        r02 = true;
    L17:
        X5.a.f(r52, r02);
        if (Build.VERSION.SDK_INT < 30) goto L20;
        new C1662u(r6, 23).f15353c = r6;
    L20:
        int r35 = Build.VERSION.SDK_INT;
        if (r35 < 30) goto L24;
        I2.b r36 = new x0(r52);
    L27:
        r36.Q(!r7);
        r36.P(true ^ r8);
        return;
    L24:
        if (r35 < 26) goto L26;
        r36 = new w0(r52);
        goto L27
    L26:
        r36 = new v0(r52);
        goto L27
    L11:
        if (r8 == false) goto L13;
        r43 = r42.f9572b;
        goto L14
    L13:
        r43 = r42.f9571a;
        goto L14
    L5:
        if (r7 == false) goto L7;
        r33 = r32.f9572b;
        goto L8
    L7:
        r33 = r32.f9571a;
        goto L8
    }
}
