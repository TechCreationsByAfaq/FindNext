package s1;

import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;

/* loaded from: classes.dex */
public final class k extends j {
    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final void addExtraDataToAccessibilityNodeInfo(int r22, AccessibilityNodeInfo r32, String r42, Bundle r52) {
        i r02 = new i(r32);
        this.f15446a.d(r22, r02, r42, r52);
    }
}
