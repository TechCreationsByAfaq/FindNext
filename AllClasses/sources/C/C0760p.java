package c;

import android.os.Build;
import android.view.View;
import android.view.Window;
import d4.AbstractC0984a;
import r1.C1662u;
import r1.v0;
import r1.w0;
import r1.x0;

/* renamed from: c.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0760p extends AbstractC0984a {
    @Override // d4.AbstractC0984a
    public void T(C0744J r22, C0744J r32, Window r42, View r52, boolean r6, boolean r7) {
        kotlin.jvm.internal.l.g(r22, "statusBarStyle");
        kotlin.jvm.internal.l.g(r32, "navigationBarStyle");
        kotlin.jvm.internal.l.g(r42, "window");
        kotlin.jvm.internal.l.g(r52, "view");
        v0.c.X(r42, false);
        if (r6 == false) goto L5;
        int r23 = r22.f9572b;
    L6:
        r42.setStatusBarColor(r23);
        if (r7 == false) goto L9;
        int r24 = r32.f9572b;
    L10:
        r42.setNavigationBarColor(r24);
        if (Build.VERSION.SDK_INT < 30) goto L13;
        new C1662u(r52, 23).f15353c = r52;
    L13:
        int r25 = Build.VERSION.SDK_INT;
        if (r25 < 30) goto L17;
        I2.b r26 = new x0(r42);
    L20:
        r26.Q(!r6);
        r26.P(!r7);
        return;
    L17:
        if (r25 < 26) goto L19;
        r26 = new w0(r42);
        goto L20
    L19:
        r26 = new v0(r42);
        goto L20
    L9:
        r24 = r32.f9571a;
        goto L10
    L5:
        r23 = r22.f9571a;
        goto L6
    }
}
