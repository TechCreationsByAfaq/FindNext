package s1;

import android.view.accessibility.AccessibilityNodeInfo;

/* renamed from: s1.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1680f {
    public static h a(boolean r22, int r32, int r42, int r52, int r6, boolean r7, String r8, String r9) {
        new AccessibilityNodeInfo.CollectionItemInfo.Builder().setHeading(r22).setColumnIndex(r32).setRowIndex(r42).setColumnSpan(r52).setRowSpan(r6).setSelected(r7).setRowTitle(r8).setColumnTitle(r9).build();
        return new h();
    }

    public static i b(AccessibilityNodeInfo r02, int r12, int r22) {
        AccessibilityNodeInfo r03 = r02.getChild(r12, r22);
        if (r03 != null) goto L7;
        return null;
    L7:
        return new i(r03, 0);
    }

    public static String c(Object r02) {
        return ((AccessibilityNodeInfo.CollectionItemInfo) r02).getColumnTitle();
    }

    public static String d(Object r02) {
        return ((AccessibilityNodeInfo.CollectionItemInfo) r02).getRowTitle();
    }

    public static AccessibilityNodeInfo.ExtraRenderingInfo e(AccessibilityNodeInfo r02) {
        return r02.getExtraRenderingInfo();
    }

    public static i f(AccessibilityNodeInfo r12, int r22) {
        AccessibilityNodeInfo r13 = r12.getParent(r22);
        if (r13 != null) goto L7;
        return null;
    L7:
        return new i(r13, 0);
    }

    public static String g(AccessibilityNodeInfo r02) {
        return r02.getUniqueId();
    }

    public static boolean h(AccessibilityNodeInfo r02) {
        return r02.isTextSelectable();
    }

    public static void i(AccessibilityNodeInfo r02, boolean r12) {
        r02.setTextSelectable(r12);
    }

    public static void j(AccessibilityNodeInfo r02, String r12) {
        r02.setUniqueId(r12);
    }
}
