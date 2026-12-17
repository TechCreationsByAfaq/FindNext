package s1;

import android.view.accessibility.AccessibilityNodeInfo;

/* renamed from: s1.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1679e {
    public static Object a(int r12, float r22, float r32, float r42) {
        return new AccessibilityNodeInfo.RangeInfo(r12, r22, r32, r42);
    }

    public static CharSequence b(AccessibilityNodeInfo r02) {
        return r02.getStateDescription();
    }

    public static void c(AccessibilityNodeInfo r02, CharSequence r12) {
        r02.setStateDescription(r12);
    }
}
