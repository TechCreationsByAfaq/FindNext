package s1;

import android.view.accessibility.AccessibilityNodeInfo;

/* renamed from: s1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC1676b {
    public static /* bridge */ /* synthetic */ AccessibilityNodeInfo.AccessibilityAction a() {
        return AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP;
    }

    public static /* bridge */ /* synthetic */ CharSequence b(AccessibilityNodeInfo r02) {
        return r02.getTooltipText();
    }

    public static /* bridge */ /* synthetic */ void c(AccessibilityNodeInfo r02, boolean r12) {
        r02.setHeading(r12);
    }

    public static /* bridge */ /* synthetic */ AccessibilityNodeInfo.AccessibilityAction d() {
        return AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP;
    }
}
