package M1;

import android.animation.LayoutTransition;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import com.neartrack.familygps.R;
import java.util.ArrayList;
import java.util.WeakHashMap;
import r1.AbstractC1641B;
import r1.N;
import r1.u0;

/* loaded from: classes.dex */
public final class q extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    public ArrayList f3996a;

    /* renamed from: b, reason: collision with root package name */
    public ArrayList f3997b;

    /* renamed from: c, reason: collision with root package name */
    public View.OnApplyWindowInsetsListener f3998c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f3999d;

    public final void a(View r22) {
        ArrayList r02 = this.f3997b;
        if (r02 != null) goto L5;
        return;
    L5:
        if (r02.contains(r22) == true) goto L7;
        return;
    L7:
        if (this.f3996a != null) goto L9;
        this.f3996a = new ArrayList();
    L9:
        this.f3996a.add(r22);
    }

    @Override // android.view.ViewGroup
    public final void addView(View r32, int r42, ViewGroup.LayoutParams r52) {
        Object r02 = r32.getTag(R.id.fragment_container_view_tag);
        if ((r02 instanceof l) == false) goto L5;
        l r03 = (l) r02;
    L6:
        if (r03 == null) goto L10;
        super.addView(r32, r42, r52);
        return;
    L10:
        throw new IllegalStateException("Views added to a FragmentContainerView must be associated with a Fragment. View " + r32 + " is not associated with a Fragment.");
    L5:
        r03 = null;
        goto L6
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View r32, int r42, ViewGroup.LayoutParams r52, boolean r6) {
        Object r02 = r32.getTag(R.id.fragment_container_view_tag);
        if ((r02 instanceof l) == false) goto L5;
        l r03 = (l) r02;
    L6:
        if (r03 == null) goto L10;
        return super.addViewInLayout(r32, r42, r52, r6);
    L10:
        throw new IllegalStateException("Views added to a FragmentContainerView must be associated with a Fragment. View " + r32 + " is not associated with a Fragment.");
    L5:
        r03 = null;
        goto L6
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets r7) {
        u0 r12 = u0.c(null, r7);
        View.OnApplyWindowInsetsListener r22 = this.f3998c;
        if (r22 == null) goto L5;
        u0 r02 = u0.c(null, r22.onApplyWindowInsets(this, r7));
    L12:
        if (r02.f15355a.n() == true) goto L21;
        int r13 = getChildCount();
        int r23 = 0;
    L14:
        if (r23 >= r13) goto L21;
        View r32 = getChildAt(r23);
        WeakHashMap r42 = N.f15274a;
        WindowInsets r43 = r02.b();
        if (r43 == null) goto L20;
        WindowInsets r52 = AbstractC1641B.a(r32, r43);
        if (r52.equals(r43) == true) goto L20;
        u0.c(r32, r52);
    L20:
        r23 = r23 + 1;
    L21:
        return r7;
    L5:
        WeakHashMap r03 = N.f15274a;
        WindowInsets r04 = r12.b();
        if (r04 == null) goto L10;
        WindowInsets r24 = AbstractC1641B.b(this, r04);
        if (r24.equals(r04) == true) goto L10;
        r12 = u0.c(this, r24);
    L10:
        r02 = r12;
        goto L12
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas r52) {
        if (this.f3999d == true) goto L5;
    L10:
        super.dispatchDraw(r52);
        return;
    L5:
        if (this.f3996a == null) goto L10;
        int r02 = 0;
    L8:
        if (r02 >= this.f3996a.size()) goto L10;
        super.drawChild(r52, (View) this.f3996a.get(r02), getDrawingTime());
        r02 = r02 + 1;
        goto L8
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas r22, View r32, long r42) {
        if (this.f3999d == false) goto L13;
        ArrayList r02 = this.f3996a;
        if (r02 == null) goto L13;
        if (r02.size() <= 0) goto L13;
        if (this.f3996a.contains(r32) == false) goto L13;
        return false;
    L13:
        return super.drawChild(r22, r32, r42);
    }

    @Override // android.view.ViewGroup
    public final void endViewTransition(View r22) {
        ArrayList r02 = this.f3997b;
        if (r02 == null) goto L9;
        r02.remove(r22);
        ArrayList r03 = this.f3996a;
        if (r03 == null) goto L9;
        if (r03.remove(r22) == false) goto L9;
        this.f3999d = true;
    L9:
        super.endViewTransition(r22);
    }

    @Override // android.view.ViewGroup
    public final void removeAllViewsInLayout() {
        int r02 = getChildCount() - 1;
    L3:
        if (r02 < 0) goto L5;
        a(getChildAt(r02));
        r02 = r02 - 1;
        goto L3
    L5:
        super.removeAllViewsInLayout();
    }

    @Override // android.view.ViewGroup
    public final void removeDetachedView(View r12, boolean r22) {
        if (r22 == false) goto L4;
        a(r12);
    L4:
        super.removeDetachedView(r12, r22);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View r12) {
        a(r12);
        super.removeView(r12);
    }

    @Override // android.view.ViewGroup
    public final void removeViewAt(int r22) {
        a(getChildAt(r22));
        super.removeViewAt(r22);
    }

    @Override // android.view.ViewGroup
    public final void removeViewInLayout(View r12) {
        a(r12);
        super.removeViewInLayout(r12);
    }

    @Override // android.view.ViewGroup
    public final void removeViews(int r32, int r42) {
        int r02 = r32;
    L4:
        if (r02 >= (r32 + r42)) goto L6;
        a(getChildAt(r02));
        r02 = r02 + 1;
        goto L4
    L6:
        super.removeViews(r32, r42);
    }

    @Override // android.view.ViewGroup
    public final void removeViewsInLayout(int r32, int r42) {
        int r02 = r32;
    L4:
        if (r02 >= (r32 + r42)) goto L6;
        a(getChildAt(r02));
        r02 = r02 + 1;
        goto L4
    L6:
        super.removeViewsInLayout(r32, r42);
    }

    public void setDrawDisappearingViewsLast(boolean r12) {
        this.f3999d = r12;
    }

    @Override // android.view.ViewGroup
    public void setLayoutTransition(LayoutTransition r22) {
        throw new UnsupportedOperationException("FragmentContainerView does not support Layout Transitions or animateLayoutChanges=\"true\".");
    }

    @Override // android.view.View
    public void setOnApplyWindowInsetsListener(View.OnApplyWindowInsetsListener r12) {
        this.f3998c = r12;
    }

    @Override // android.view.ViewGroup
    public final void startViewTransition(View r22) {
        if (r22.getParent() == this) goto L5;
    L8:
        super.startViewTransition(r22);
        return;
    L5:
        if (this.f3997b != null) goto L7;
        this.f3997b = new ArrayList();
    L7:
        this.f3997b.add(r22);
        goto L8
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets r12) {
        return r12;
    }
}
