package x1;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ScrollView;
import androidx.core.widget.NestedScrollView;
import r1.C1644b;
import s1.C1678d;

/* loaded from: classes.dex */
public final class h extends C1644b {
    @Override // r1.C1644b
    public final void b(View r22, AccessibilityEvent r32) {
        super.b(r22, r32);
        NestedScrollView r23 = (NestedScrollView) r22;
        r32.setClassName(ScrollView.class.getName());
        if (r23.getScrollRange() <= 0) goto L5;
        boolean r02 = true;
    L6:
        r32.setScrollable(r02);
        r32.setScrollX(r23.getScrollX());
        r32.setScrollY(r23.getScrollY());
        r32.setMaxScrollX(r23.getScrollX());
        r32.setMaxScrollY(r23.getScrollRange());
        return;
    L5:
        r02 = false;
        goto L6
    }

    @Override // r1.C1644b
    public final void c(View r42, s1.i r52) {
        View.AccessibilityDelegate r02 = this.f15293a;
        AccessibilityNodeInfo r12 = r52.f15443a;
        r02.onInitializeAccessibilityNodeInfo(r42, r12);
        NestedScrollView r43 = (NestedScrollView) r42;
        r52.f("android.widget.ScrollView");
        if (r43.isEnabled() == false) goto L13;
        int r03 = r43.getScrollRange();
        if (r03 <= 0) goto L14;
        r12.setScrollable(true);
        if (r43.getScrollY() <= 0) goto L10;
        r52.a(C1678d.f15437f);
        r52.a(C1678d.g);
    L10:
        if (r43.getScrollY() >= r03) goto L15;
        r52.a(C1678d.f15436e);
        r52.a(C1678d.f15439i);
        return;
    L15:
        return;
    L14:
        return;
    }

    @Override // r1.C1644b
    public final boolean d(View r52, int r6, Bundle r7) {
        if (super.d(r52, r6, r7) == false) goto L5;
        return true;
    L5:
        NestedScrollView r53 = (NestedScrollView) r52;
        if (r53.isEnabled() == true) goto L8;
        return false;
    L8:
        int r72 = r53.getHeight();
        Rect r22 = new Rect();
        if (r53.getMatrix().isIdentity() == false) goto L14;
        if (r53.getGlobalVisibleRect(r22) == false) goto L14;
        r72 = r22.height();
    L14:
        if (r6 != 4096) goto L16;
    L27:
        int r73 = (r72 - r53.getPaddingBottom()) - r53.getPaddingTop();
        int r62 = Math.min(r53.getScrollY() + r73, r53.getScrollRange());
        if (r62 == r53.getScrollY()) goto L31;
        r53.v(0 - r53.getScrollX(), r62 - r53.getScrollY(), true);
        return true;
    L31:
        return false;
    L16:
        if (r6 != 8192) goto L18;
    L22:
        int r74 = (r72 - r53.getPaddingBottom()) - r53.getPaddingTop();
        int r63 = Math.max(r53.getScrollY() - r74, 0);
        if (r63 == r53.getScrollY()) goto L26;
        r53.v(0 - r53.getScrollX(), r63 - r53.getScrollY(), true);
        return true;
    L26:
        return false;
    L18:
        if (r6 == 16908344) goto L22;
        if (r6 == 16908346) goto L27;
        return false;
    }
}
