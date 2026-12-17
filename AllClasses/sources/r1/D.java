package r1;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import com.neartrack.familygps.R;
import j1.C1226c;

/* loaded from: classes.dex */
public abstract class D {
    public static void a(WindowInsets r12, View r22) {
        View.OnApplyWindowInsetsListener r02 = (View.OnApplyWindowInsetsListener) r22.getTag(R.id.tag_window_insets_animation_callback);
        if (r02 == null) goto L6;
        r02.onApplyWindowInsets(r22, r12);
        return;
    }

    public static u0 b(View r12, u0 r22, Rect r32) {
        WindowInsets r02 = r22.b();
        if (r02 != null) goto L5;
        r32.setEmpty();
        return r22;
    L5:
        return u0.c(r12, r12.computeSystemWindowInsets(r02, r32));
    }

    public static boolean c(View r02, float r12, float r22, boolean r32) {
        return r02.dispatchNestedFling(r12, r22, r32);
    }

    public static boolean d(View r02, float r12, float r22) {
        return r02.dispatchNestedPreFling(r12, r22);
    }

    public static boolean e(View r02, int r12, int r22, int[] r32, int[] r42) {
        return r02.dispatchNestedPreScroll(r12, r22, r32, r42);
    }

    public static boolean f(View r02, int r12, int r22, int r32, int r42, int[] r52) {
        return r02.dispatchNestedScroll(r12, r22, r32, r42, r52);
    }

    public static ColorStateList g(View r02) {
        return r02.getBackgroundTintList();
    }

    public static PorterDuff.Mode h(View r02) {
        return r02.getBackgroundTintMode();
    }

    public static float i(View r02) {
        return r02.getElevation();
    }

    public static u0 j(View r7) {
        if (g0.f15317d == true) goto L5;
        return null;
    L5:
        if (r7.isAttachedToWindow() == true) goto L25;
        return null;
    L25:
        Object r02 = g0.f15314a.get(r7.getRootView());     // Catch: IllegalAccessException -> L22
        if (r02 == null) goto L28;
        Rect r22 = (Rect) g0.f15315b.get(r02);     // Catch: IllegalAccessException -> L22
        Rect r03 = (Rect) g0.f15316c.get(r02);     // Catch: IllegalAccessException -> L22
        if (r22 == null) goto L29;
        if (r03 == null) goto L30;
        int r32 = Build.VERSION.SDK_INT;     // Catch: IllegalAccessException -> L22
        if (r32 < 30) goto L17;
        l0 r33 = new k0();     // Catch: IllegalAccessException -> L22
    L20:
        r33.e(C1226c.b(r22.left, r22.top, r22.right, r22.bottom));     // Catch: IllegalAccessException -> L22
        r33.g(C1226c.b(r03.left, r03.top, r03.right, r03.bottom));     // Catch: IllegalAccessException -> L22
        u0 r04 = r33.b();     // Catch: IllegalAccessException -> L22
        r04.f15355a.r(r04);     // Catch: IllegalAccessException -> L22
        r04.f15355a.d(r7.getRootView());     // Catch: IllegalAccessException -> L22
        return r04;
    L17:
        if (r32 < 29) goto L19;
        r33 = new j0();     // Catch: IllegalAccessException -> L22
        goto L20
    L19:
        r33 = new h0();     // Catch: IllegalAccessException -> L22
        goto L20
    L30:
        return null;
    L29:
        return null;
    L28:
        return null;
    L22:
        e = move-exception;
        Log.w("WindowInsetsCompat", "Failed to get insets from AttachInfo. " + e.getMessage(), e);
        return null;
    }

    public static String k(View r02) {
        return r02.getTransitionName();
    }

    public static float l(View r02) {
        return r02.getTranslationZ();
    }

    public static float m(View r02) {
        return r02.getZ();
    }

    public static boolean n(View r02) {
        return r02.hasNestedScrollingParent();
    }

    public static boolean o(View r02) {
        return r02.isImportantForAccessibility();
    }

    public static boolean p(View r02) {
        return r02.isNestedScrollingEnabled();
    }

    public static void q(View r02, ColorStateList r12) {
        r02.setBackgroundTintList(r12);
    }

    public static void r(View r02, PorterDuff.Mode r12) {
        r02.setBackgroundTintMode(r12);
    }

    public static void s(View r02, float r12) {
        r02.setElevation(r12);
    }

    public static void t(View r02, boolean r12) {
        r02.setNestedScrollingEnabled(r12);
    }

    public static void u(View r22, InterfaceC1658p r32) {
        if (Build.VERSION.SDK_INT >= 30) goto L5;
        r22.setTag(R.id.tag_on_apply_window_listener, r32);
    L5:
        if (r32 != null) goto L8;
        r22.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) r22.getTag(R.id.tag_window_insets_animation_callback));
        return;
    L8:
        r22.setOnApplyWindowInsetsListener(new ViewOnApplyWindowInsetsListenerC1642C(r22, r32));
    }

    public static void v(View r02, String r12) {
        r02.setTransitionName(r12);
    }

    public static void w(View r02, float r12) {
        r02.setTranslationZ(r12);
    }

    public static void x(View r02, float r12) {
        r02.setZ(r12);
    }

    public static boolean y(View r02, int r12) {
        return r02.startNestedScroll(r12);
    }

    public static void z(View r02) {
        r02.stopNestedScroll();
    }
}
