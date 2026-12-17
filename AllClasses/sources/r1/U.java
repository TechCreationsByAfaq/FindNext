package r1;

import android.view.View;
import android.view.ViewParent;

/* loaded from: classes.dex */
public abstract class U {
    public static boolean a(ViewParent r02, View r12, float r22, float r32, boolean r42) {
        return r02.onNestedFling(r12, r22, r32, r42);
    }

    public static boolean b(ViewParent r02, View r12, float r22, float r32) {
        return r02.onNestedPreFling(r12, r22, r32);
    }

    public static void c(ViewParent r02, View r12, int r22, int r32, int[] r42) {
        r02.onNestedPreScroll(r12, r22, r32, r42);
    }

    public static void d(ViewParent r02, View r12, int r22, int r32, int r42, int r52) {
        r02.onNestedScroll(r12, r22, r32, r42, r52);
    }

    public static void e(ViewParent r02, View r12, View r22, int r32) {
        r02.onNestedScrollAccepted(r12, r22, r32);
    }

    public static boolean f(ViewParent r02, View r12, View r22, int r32) {
        return r02.onStartNestedScroll(r12, r22, r32);
    }

    public static void g(ViewParent r02, View r12) {
        r02.onStopNestedScroll(r12);
    }
}
