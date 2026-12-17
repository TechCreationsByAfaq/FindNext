package s1;

import C.y;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.List;

/* loaded from: classes.dex */
public class j extends AccessibilityNodeProvider {

    /* renamed from: a, reason: collision with root package name */
    public final y f15446a;

    public j(y r12) {
        this.f15446a = r12;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final AccessibilityNodeInfo createAccessibilityNodeInfo(int r22) {
        i r23 = this.f15446a.s(r22);
        if (r23 != null) goto L7;
        return null;
    L7:
        return r23.f15443a;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final List findAccessibilityNodeInfosByText(String r12, int r22) {
        this.f15446a.getClass();
        return null;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final AccessibilityNodeInfo findFocus(int r12) {
        i r13 = this.f15446a.t();
        if (r13 != null) goto L7;
        return null;
    L7:
        return r13.f15443a;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final boolean performAction(int r22, int r32, Bundle r42) {
        return this.f15446a.v(r22, r32, r42);
    }
}
