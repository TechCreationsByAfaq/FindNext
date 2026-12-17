package p0;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import l0.AbstractC1276d;
import l0.r;

/* renamed from: p0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1518a extends ViewGroup {
    public final void a(r r12, View r22, long r32) {
        super.drawChild(AbstractC1276d.a(r12), r22, r32);
    }

    @Override // android.view.ViewGroup
    public int getChildCount() {
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ViewParent invalidateChildInParent(int[] r12, Rect r22) {
        return null;
    }

    @Override // android.view.View
    public final void onMeasure(int r12, int r22) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View
    public final void forceLayout() {
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r12, int r22, int r32, int r42, int r52) {
    }
}
