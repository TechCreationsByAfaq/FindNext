package r1;

import android.view.View;
import android.view.WindowInsets;

/* loaded from: classes.dex */
public abstract class E {
    public static u0 a(View r22) {
        WindowInsets r02 = r22.getRootWindowInsets();
        if (r02 != null) goto L5;
        return null;
    L5:
        u0 r03 = u0.c(null, r02);
        r0 r12 = r03.f15355a;
        r12.r(r03);
        r12.d(r22.getRootView());
        return r03;
    }

    public static int b(View r02) {
        return r02.getScrollIndicators();
    }

    public static void c(View r02, int r12) {
        r02.setScrollIndicators(r12);
    }

    public static void d(View r02, int r12, int r22) {
        r02.setScrollIndicators(r12, r22);
    }
}
