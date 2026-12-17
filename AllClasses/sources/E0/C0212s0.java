package E0;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: E0.s0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0212s0 extends ViewGroup {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f2115a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f2116b;

    public C0212s0(Context r12) {
        super(r12);
        setClipChildren(false);
        this.f2115a = new HashMap();
        this.f2116b = new HashMap();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent r12) {
        return true;
    }

    public final HashMap<b1.i, D0.F> getHolderToLayoutNode() {
        return this.f2115a;
    }

    public final HashMap<D0.F, b1.i> getLayoutNodeToHolder() {
        return this.f2116b;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final /* bridge */ /* synthetic */ ViewParent invalidateChildInParent(int[] r12, Rect r22) {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r22, int r32, int r42, int r52, int r6) {
        Iterator r23 = this.f2115a.keySet().iterator();
    L4:
        if (r23.hasNext() == false) goto L6;
        b1.i r33 = (b1.i) r23.next();
        r33.layout(r33.getLeft(), r33.getTop(), r33.getRight(), r33.getBottom());
        goto L4
    }

    @Override // android.view.View
    public final void onMeasure(int r6, int r7) {
        boolean r12 = false;
        if (View.MeasureSpec.getMode(r6) != 1073741824) goto L5;
        boolean r02 = true;
    L7:
        if (r02 == true) goto L9;
        D5.b.O("widthMeasureSpec should be EXACTLY");
        throw null;
    L9:
        if (View.MeasureSpec.getMode(r7) != 1073741824) goto L11;
        r12 = true;
    L11:
        if (r12 == false) goto L22;
        setMeasuredDimension(View.MeasureSpec.getSize(r6), View.MeasureSpec.getSize(r7));
        Iterator r62 = this.f2115a.keySet().iterator();
    L14:
        if (r62.hasNext() == false) goto L21;
        b1.i r72 = (b1.i) r62.next();
        int r03 = r72.f9507w;
        if (r03 == Integer.MIN_VALUE) goto L14;
        int r22 = r72.f9508x;
        if (r22 == Integer.MIN_VALUE) goto L14;
        r72.measure(r03, r22);
        goto L14
    L21:
        return;
    L22:
        D5.b.O("heightMeasureSpec should be EXACTLY");
        throw null;
    L5:
        r02 = false;
        goto L7
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        cleanupLayoutState(this);
        int r02 = getChildCount();
        int r22 = 0;
    L3:
        if (r22 >= r02) goto L9;
        View r32 = getChildAt(r22);
        D0.F r42 = (D0.F) this.f2115a.get(r32);
        if (r32.isLayoutRequested() == false) goto L8;
        if (r42 == null) goto L8;
        D0.F.T(r42, false, 7);
    L8:
        r22 = r22 + 1;
        goto L3
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas r12) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View r12, View r22) {
    }
}
