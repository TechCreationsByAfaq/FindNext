package r1;

import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.accessibility.AccessibilityNodeInfo;

/* loaded from: classes.dex */
public abstract /* synthetic */ class s0 {
    public static /* bridge */ /* synthetic */ int a() {
        return WindowInsets.Type.systemGestures();
    }

    public static /* bridge */ /* synthetic */ WindowInsetsController b(Window r02) {
        return r02.getInsetsController();
    }

    public static /* bridge */ /* synthetic */ AccessibilityNodeInfo.AccessibilityAction c() {
        return AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD;
    }

    public static /* bridge */ /* synthetic */ void d(WindowInsetsController r12) {
        r12.setSystemBarsAppearance(8, 8);
    }

    public static /* bridge */ /* synthetic */ int e() {
        return WindowInsets.Type.mandatorySystemGestures();
    }

    public static /* bridge */ /* synthetic */ AccessibilityNodeInfo.AccessibilityAction f() {
        return AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER;
    }

    public static /* bridge */ /* synthetic */ void g(WindowInsetsController r22) {
        r22.setSystemBarsAppearance(0, 8);
    }

    public static /* bridge */ /* synthetic */ int h() {
        return WindowInsets.Type.tappableElement();
    }

    public static /* bridge */ /* synthetic */ void i(WindowInsetsController r12) {
        r12.setSystemBarsAppearance(16, 16);
    }

    public static /* bridge */ /* synthetic */ int j() {
        return WindowInsets.Type.displayCutout();
    }

    public static /* bridge */ /* synthetic */ void k(WindowInsetsController r22) {
        r22.setSystemBarsAppearance(0, 16);
    }
}
