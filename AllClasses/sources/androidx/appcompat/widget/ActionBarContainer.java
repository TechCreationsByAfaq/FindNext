package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.neartrack.familygps.R;
import h.AbstractC1133a;
import java.util.WeakHashMap;
import o.C1432a;
import o.T0;
import r1.N;

/* loaded from: classes.dex */
public class ActionBarContainer extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    public boolean f8752a;

    /* renamed from: b, reason: collision with root package name */
    public View f8753b;

    /* renamed from: c, reason: collision with root package name */
    public View f8754c;

    /* renamed from: d, reason: collision with root package name */
    public Drawable f8755d;

    /* renamed from: e, reason: collision with root package name */
    public Drawable f8756e;

    /* renamed from: f, reason: collision with root package name */
    public Drawable f8757f;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f8758l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f8759m;

    /* renamed from: n, reason: collision with root package name */
    public final int f8760n;

    public ActionBarContainer(Context r42, AttributeSet r52) {
        super(r42, r52);
        C1432a r02 = new C1432a(this);
        WeakHashMap r12 = N.f15274a;
        setBackground(r02);
        TypedArray r43 = r42.obtainStyledAttributes(r52, AbstractC1133a.f12205a);
        boolean r53 = false;
        this.f8755d = r43.getDrawable(0);
        this.f8756e = r43.getDrawable(2);
        this.f8760n = r43.getDimensionPixelSize(13, -1);
        if (getId() != R.id.split_action_bar) goto L5;
        this.f8758l = true;
        this.f8757f = r43.getDrawable(1);
    L5:
        r43.recycle();
        if (this.f8758l == false) goto L11;
        if (this.f8757f != null) goto L15;
    L9:
        r53 = true;
    L15:
        setWillNotDraw(r53);
        return;
    L11:
        if (this.f8755d != null) goto L15;
        if (this.f8756e != null) goto L15;
        goto L15
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable r02 = this.f8755d;
        if (r02 != null) goto L5;
    L7:
        Drawable r03 = this.f8756e;
        if (r03 != null) goto L10;
    L12:
        Drawable r04 = this.f8757f;
        if (r04 != null) goto L15;
        return;
    L15:
        if (r04.isStateful() == false) goto L19;
        this.f8757f.setState(getDrawableState());
        return;
    L19:
        return;
    L10:
        if (r03.isStateful() == false) goto L12;
        this.f8756e.setState(getDrawableState());
        goto L12
    L5:
        if (r02.isStateful() == false) goto L7;
        this.f8755d.setState(getDrawableState());
        goto L7
    }

    public View getTabContainer() {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable r02 = this.f8755d;
        if (r02 == null) goto L5;
        r02.jumpToCurrentState();
    L5:
        Drawable r03 = this.f8756e;
        if (r03 == null) goto L8;
        r03.jumpToCurrentState();
    L8:
        Drawable r04 = this.f8757f;
        if (r04 == null) goto L12;
        r04.jumpToCurrentState();
        return;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f8753b = findViewById(R.id.action_bar);
        this.f8754c = findViewById(R.id.action_context_bar);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent r12) {
        super.onHoverEvent(r12);
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent r22) {
        if (this.f8752a == false) goto L5;
    L8:
        return true;
    L5:
        if (super.onInterceptTouchEvent(r22) == true) goto L8;
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r32, int r42, int r52, int r6, int r7) {
        super.onLayout(r32, r42, r52, r6, r7);
        boolean r43 = true;
        if (this.f8758l == false) goto L9;
        Drawable r33 = this.f8757f;
        if (r33 == null) goto L7;
        r33.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
    L21:
        if (r43 == false) goto L24;
        invalidate();
        return;
    L24:
        return;
    L7:
        r43 = false;
        goto L21
    L9:
        if (this.f8755d != null) goto L11;
        r43 = false;
    L20:
        this.f8759m = false;
        goto L21
    L11:
        if (this.f8753b.getVisibility() != 0) goto L13;
        this.f8755d.setBounds(this.f8753b.getLeft(), this.f8753b.getTop(), this.f8753b.getRight(), this.f8753b.getBottom());
        goto L20
    L13:
        View r34 = this.f8754c;
        if (r34 != null) goto L16;
    L18:
        this.f8755d.setBounds(0, 0, 0, 0);
        goto L20
    L16:
        if (r34.getVisibility() != 0) goto L18;
        this.f8755d.setBounds(this.f8754c.getLeft(), this.f8754c.getTop(), this.f8754c.getRight(), this.f8754c.getBottom());
        goto L20
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int r32, int r42) {
        if (this.f8753b == null) goto L5;
    L9:
        super.onMeasure(r32, r42);
        if (this.f8753b != null) goto L12;
        return;
    L12:
        View.MeasureSpec.getMode(r42);
        return;
    L5:
        if (View.MeasureSpec.getMode(r42) != Integer.MIN_VALUE) goto L9;
        int r02 = this.f8760n;
        if (r02 < 0) goto L9;
        r42 = View.MeasureSpec.makeMeasureSpec(Math.min(r02, View.MeasureSpec.getSize(r42)), Integer.MIN_VALUE);
        goto L9
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent r12) {
        super.onTouchEvent(r12);
        return true;
    }

    public void setPrimaryBackground(Drawable r52) {
        Drawable r02 = this.f8755d;
        if (r02 == null) goto L5;
        r02.setCallback(null);
        unscheduleDrawable(this.f8755d);
    L5:
        this.f8755d = r52;
        if (r52 == null) goto L10;
        r52.setCallback(this);
        View r53 = this.f8753b;
        if (r53 == null) goto L10;
        this.f8755d.setBounds(r53.getLeft(), this.f8753b.getTop(), this.f8753b.getRight(), this.f8753b.getBottom());
    L10:
        boolean r03 = false;
        if (this.f8758l == false) goto L16;
        if (this.f8757f != null) goto L20;
    L14:
        r03 = true;
    L20:
        setWillNotDraw(r03);
        invalidate();
        invalidateOutline();
        return;
    L16:
        if (this.f8755d != null) goto L20;
        if (this.f8756e != null) goto L20;
        goto L20
    }

    public void setSplitBackground(Drawable r52) {
        Drawable r02 = this.f8757f;
        if (r02 == null) goto L5;
        r02.setCallback(null);
        unscheduleDrawable(this.f8757f);
    L5:
        this.f8757f = r52;
        boolean r03 = this.f8758l;
        boolean r12 = false;
        if (r52 == null) goto L13;
        r52.setCallback(this);
        if (r03 == false) goto L13;
        Drawable r53 = this.f8757f;
        if (r53 == null) goto L13;
        r53.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
    L13:
        if (r03 == false) goto L18;
        if (this.f8757f != null) goto L22;
    L16:
        r12 = true;
    L22:
        setWillNotDraw(r12);
        invalidate();
        invalidateOutline();
        return;
    L18:
        if (this.f8755d != null) goto L22;
        if (this.f8756e != null) goto L22;
        goto L22
    }

    public void setStackedBackground(Drawable r32) {
        Drawable r02 = this.f8756e;
        if (r02 == null) goto L5;
        r02.setCallback(null);
        unscheduleDrawable(this.f8756e);
    L5:
        this.f8756e = r32;
        if (r32 == null) goto L13;
        r32.setCallback(this);
        if (this.f8759m == false) goto L13;
        if (this.f8756e == null) goto L13;
        throw null;
    L13:
        boolean r03 = false;
        if (this.f8758l == false) goto L19;
        if (this.f8757f != null) goto L23;
    L17:
        r03 = true;
    L23:
        setWillNotDraw(r03);
        invalidate();
        invalidateOutline();
        return;
    L19:
        if (this.f8755d != null) goto L23;
        if (this.f8756e != null) goto L23;
        goto L23
    }

    public void setTransitioning(boolean r12) {
        this.f8752a = r12;
        if (r12 == false) goto L5;
        int r13 = 393216;
    L6:
        setDescendantFocusability(r13);
        return;
    L5:
        r13 = 262144;
        goto L6
    }

    @Override // android.view.View
    public void setVisibility(int r32) {
        super.setVisibility(r32);
        if (r32 != 0) goto L5;
        boolean r33 = true;
    L6:
        Drawable r12 = this.f8755d;
        if (r12 == null) goto L9;
        r12.setVisible(r33, false);
    L9:
        Drawable r13 = this.f8756e;
        if (r13 == null) goto L12;
        r13.setVisible(r33, false);
    L12:
        Drawable r14 = this.f8757f;
        if (r14 == null) goto L16;
        r14.setVisible(r33, false);
        return;
    L16:
        return;
    L5:
        r33 = false;
        goto L6
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View r12, ActionMode.Callback r22) {
        return null;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable r32) {
        Drawable r02 = this.f8755d;
        boolean r12 = this.f8758l;
        if (r32 != r02) goto L6;
        if (r12 == true) goto L6;
    L14:
        return true;
    L6:
        if (r32 != this.f8756e) goto L10;
        if (this.f8759m == true) goto L14;
    L10:
        if (r32 != this.f8757f) goto L13;
        if (r12 == true) goto L14;
    L13:
        if (super.verifyDrawable(r32) == true) goto L14;
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View r12, ActionMode.Callback r22, int r32) {
        if (r32 != 0) goto L4;
        return null;
    L4:
        return super.startActionModeForChild(r12, r22, r32);
    }

    public void setTabContainer(T0 r12) {
    }
}
