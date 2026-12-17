package s1;

import android.graphics.Rect;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.time.Duration;

/* loaded from: classes.dex */
public abstract class g {
    public static AccessibilityNodeInfo.AccessibilityAction a() {
        return AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_IN_DIRECTION;
    }

    public static void b(AccessibilityNodeInfo r02, Rect r12) {
        r02.getBoundsInWindow(r12);
    }

    public static CharSequence c(AccessibilityNodeInfo r02) {
        return r02.getContainerTitle();
    }

    public static long d(AccessibilityNodeInfo r22) {
        return r22.getMinDurationBetweenContentChanges().toMillis();
    }

    public static boolean e(AccessibilityNodeInfo r02) {
        return r02.hasRequestInitialAccessibilityFocus();
    }

    public static boolean f(AccessibilityNodeInfo r02) {
        return r02.isAccessibilityDataSensitive();
    }

    public static void g(AccessibilityNodeInfo r02, boolean r12) {
        r02.setAccessibilityDataSensitive(r12);
    }

    public static void h(AccessibilityNodeInfo r02, Rect r12) {
        r02.setBoundsInWindow(r12);
    }

    public static void i(AccessibilityNodeInfo r02, CharSequence r12) {
        r02.setContainerTitle(r12);
    }

    public static void j(AccessibilityNodeInfo r02, long r12) {
        r02.setMinDurationBetweenContentChanges(Duration.ofMillis(r12));
    }

    public static void k(AccessibilityNodeInfo r02, View r12, boolean r22) {
        r02.setQueryFromAppProcessEnabled(r12, r22);
    }

    public static void l(AccessibilityNodeInfo r02, boolean r12) {
        r02.setRequestInitialAccessibilityFocus(r12);
    }
}
