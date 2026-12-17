package androidx.core.widget;

import G.A0;
import O.D;
import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.InputDevice;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import com.google.android.gms.common.api.f;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;
import r1.AbstractC1663v;
import r1.AbstractC1664w;
import r1.C1650h;
import r1.C1665x;
import r1.InterfaceC1656n;
import r1.InterfaceC1657o;
import r1.N;
import r1.Q;
import r1.S;
import r1.U;
import u.q0;
import v.AbstractC1817x;
import x1.e;
import x1.h;
import x1.i;
import x1.j;
import x1.k;

/* loaded from: classes.dex */
public class NestedScrollView extends FrameLayout implements InterfaceC1657o {

    /* renamed from: G, reason: collision with root package name */
    public static final float f9117G = 0.0f;

    /* renamed from: H, reason: collision with root package name */
    public static final h f9118H = null;

    /* renamed from: I, reason: collision with root package name */
    public static final int[] f9119I = null;

    /* renamed from: A, reason: collision with root package name */
    public int f9120A;

    /* renamed from: B, reason: collision with root package name */
    public k f9121B;

    /* renamed from: C, reason: collision with root package name */
    public final A0 f9122C;

    /* renamed from: D, reason: collision with root package name */
    public final D f9123D;

    /* renamed from: E, reason: collision with root package name */
    public float f9124E;

    /* renamed from: F, reason: collision with root package name */
    public final C1650h f9125F;

    /* renamed from: a, reason: collision with root package name */
    public final float f9126a;

    /* renamed from: b, reason: collision with root package name */
    public long f9127b;

    /* renamed from: c, reason: collision with root package name */
    public final Rect f9128c;

    /* renamed from: d, reason: collision with root package name */
    public final OverScroller f9129d;

    /* renamed from: e, reason: collision with root package name */
    public final EdgeEffect f9130e;

    /* renamed from: f, reason: collision with root package name */
    public final EdgeEffect f9131f;

    /* renamed from: l, reason: collision with root package name */
    public int f9132l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9133m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f9134n;

    /* renamed from: o, reason: collision with root package name */
    public View f9135o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f9136p;

    /* renamed from: q, reason: collision with root package name */
    public VelocityTracker f9137q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f9138r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f9139s;

    /* renamed from: t, reason: collision with root package name */
    public final int f9140t;

    /* renamed from: u, reason: collision with root package name */
    public final int f9141u;

    /* renamed from: v, reason: collision with root package name */
    public final int f9142v;

    /* renamed from: w, reason: collision with root package name */
    public int f9143w;

    /* renamed from: x, reason: collision with root package name */
    public final int[] f9144x;

    /* renamed from: y, reason: collision with root package name */
    public final int[] f9145y;

    /* renamed from: z, reason: collision with root package name */
    public int f9146z;

    static {
        f9117G = (float) (Math.log(0.78d) / Math.log(0.9d));
        f9118H = new h();
        f9119I = new int[]{R.attr.fillViewport};
    }

    public NestedScrollView(Context r7, AttributeSet r8) {
        super(r7, r8, com.neartrack.familygps.R.attr.nestedScrollViewStyle);
        this.f9128c = new Rect();
        this.f9133m = true;
        this.f9134n = false;
        this.f9135o = null;
        this.f9136p = false;
        this.f9139s = true;
        this.f9143w = -1;
        this.f9144x = new int[2];
        this.f9145y = new int[2];
        q0 r32 = new q0(this);
        this.f9125F = new C1650h(getContext(), r32);
        int r33 = Build.VERSION.SDK_INT;
        if (r33 < 31) goto L5;
        EdgeEffect r52 = e.a(r7, r8);
    L6:
        this.f9130e = r52;
        if (r33 < 31) goto L9;
        EdgeEffect r34 = e.a(r7, r8);
    L10:
        this.f9131f = r34;
        this.f9126a = ((r7.getResources().getDisplayMetrics().density * 160.0f) * 386.0878f) * 0.84f;
        this.f9129d = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration r35 = ViewConfiguration.get(getContext());
        this.f9140t = r35.getScaledTouchSlop();
        this.f9141u = r35.getScaledMinimumFlingVelocity();
        this.f9142v = r35.getScaledMaximumFlingVelocity();
        TypedArray r72 = r7.obtainStyledAttributes(r8, f9119I, com.neartrack.familygps.R.attr.nestedScrollViewStyle, 0);
        setFillViewport(r72.getBoolean(0, false));
        r72.recycle();
        this.f9122C = new A0();
        D r73 = new D();
        r73.f4361d = this;
        this.f9123D = r73;
        setNestedScrollingEnabled(true);
        N.h(this, f9118H);
        return;
    L9:
        r34 = new EdgeEffect(r7);
        goto L10
    L5:
        r52 = new EdgeEffect(r7);
        goto L6
    }

    public static boolean m(View r22, NestedScrollView r32) {
        if (r22 != r32) goto L5;
        return true;
    L5:
        Object r23 = r22.getParent();
        if ((r23 instanceof ViewGroup) == true) goto L8;
    L10:
        return false;
    L8:
        if (m((View) r23, r32) == false) goto L10;
        return true;
    }

    @Override // r1.InterfaceC1656n
    public final void a(View r12, View r22, int r32, int r42) {
        A0 r23 = this.f9122C;
        if (r42 != 1) goto L5;
        r23.f2318b = r32;
    L6:
        w(2, r42);
        return;
    L5:
        r23.f2317a = r32;
        goto L6
    }

    @Override // android.view.ViewGroup
    public final void addView(View r22) {
        if (getChildCount() > 0) goto L7;
        super.addView(r22);
        return;
    L7:
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // r1.InterfaceC1656n
    public final void b(View r32, int r42) {
        A0 r33 = this.f9122C;
        if (r42 != 1) goto L5;
        r33.f2318b = 0;
    L6:
        y(r42);
        return;
    L5:
        r33.f2317a = 0;
        goto L6
    }

    @Override // r1.InterfaceC1657o
    public final void c(NestedScrollView r12, int r22, int r32, int r42, int r52, int r6, int[] r7) {
        o(r52, r6, r7);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    @Override // android.view.View
    public final void computeScroll() {
        if (this.f9129d.isFinished() == false) goto L5;
        return;
    L5:
        this.f9129d.computeScrollOffset();
        int r02 = this.f9129d.getCurrY();
        int r12 = r02 - this.f9120A;
        int r22 = getHeight();
        EdgeEffect r32 = this.f9131f;
        EdgeEffect r42 = this.f9130e;
        if (r12 > 0) goto L8;
    L13:
        if (r12 < 0) goto L15;
    L19:
        this.f9120A = r02;
        int[] r03 = this.f9145y;
        r03[1] = 0;
        h(0, r12, 1, r03, null);
        int r13 = r12 - r03[1];
        int r132 = getScrollRange();
        if (r13 == 0) goto L22;
        int r52 = getScrollY();
        q(r13, getScrollX(), r52, r132);
        int r7 = getScrollY() - r52;
        int r14 = r13 - r7;
        r03[1] = 0;
        this.f9123D.f(0, r7, 0, r14, this.f9144x, 1, r03);
        r13 = r14 - r03[1];
    L22:
        if (r13 == 0) goto L36;
        int r04 = getOverScrollMode();
        if (r04 == 0) goto L27;
        if (r04 != 1) goto L34;
        if (r132 > 0) goto L27;
    L34:
        this.f9129d.abortAnimation();
        y(1);
    L27:
        if (r13 >= 0) goto L32;
        if (r42.isFinished() == false) goto L34;
        r42.onAbsorb((int) this.f9129d.getCurrVelocity());
        goto L34
    L32:
        if (r32.isFinished() == false) goto L34;
        r32.onAbsorb((int) this.f9129d.getCurrVelocity());
    L36:
        if (this.f9129d.isFinished() == true) goto L38;
        postInvalidateOnAnimation();
        return;
    L38:
        y(1);
        return;
    L15:
        if (AbstractC1817x.d(r32) == 0.0f) goto L19;
        float r23 = r22;
        int r24 = Math.round(AbstractC1817x.h(r32, (r12 * 4.0f) / r23, 0.5f) * (r23 / 4.0f));
        if (r24 != r12) goto L18;
    L12:
        r12 = r12 - r24;
        goto L19
    L18:
        r32.finish();
        goto L12
    L8:
        if (AbstractC1817x.d(r42) == 0.0f) goto L13;
        r24 = Math.round(AbstractC1817x.h(r42, ((-r12) * 4.0f) / r22, 0.5f) * ((-r22) / 4.0f));
        if (r24 == r12) goto L12;
        r42.finish();
        goto L12
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        int r02 = getChildCount();
        int r12 = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (r02 != 0) goto L5;
        return r12;
    L5:
        View r22 = getChildAt(0);
        FrameLayout.LayoutParams r32 = (FrameLayout.LayoutParams) r22.getLayoutParams();
        int r23 = r22.getBottom() + r32.bottomMargin;
        int r33 = getScrollY();
        int r03 = Math.max(0, r23 - r12);
        if (r33 < 0) goto L11;
        if (r33 > r03) goto L10;
        return r23;
    L10:
        return r23 + (r33 - r03);
    L11:
        return r23 - r33;
    }

    @Override // r1.InterfaceC1656n
    public final void d(int r7, int r8, int[] r9, int r10) {
        h(r7, r8, r10, r9, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent r22) {
        if (super.dispatchKeyEvent(r22) == false) goto L5;
    L8:
        return true;
    L5:
        if (j(r22) == true) goto L8;
        return false;
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float r42, float r52, boolean r6) {
        D r02 = this.f9123D;
        if (r02.f4358a == false) goto L14;
        ViewParent r12 = r02.h(0);
        if (r12 != null) goto L12;
        return false;
    L12:
        return U.a(r12, (NestedScrollView) r02.f4361d, r42, r52, r6);
    L9:
        e = move-exception;
        Log.e("ViewParentCompat", "ViewParent " + r12 + " does not implement interface method onNestedFling", e);
        return false;
    L14:
        return false;
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float r22, float r32) {
        return this.f9123D.e(r22, r32);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int r7, int r8, int[] r9, int[] r10) {
        return h(r7, r8, 0, r9, r10);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int r9, int r10, int r11, int r12, int[] r13) {
        return this.f9123D.f(r9, r10, r11, r12, r13, 0, null);
    }

    @Override // android.view.View
    public final void draw(Canvas r11) {
        super.draw(r11);
        int r02 = getScrollY();
        EdgeEffect r12 = this.f9130e;
        int r32 = 0;
        if (r12.isFinished() == true) goto L15;
        int r22 = r11.save();
        int r42 = getWidth();
        int r52 = getHeight();
        int r6 = Math.min(0, r02);
        if (i.a(this) == false) goto L7;
        r42 = r42 - (getPaddingRight() + getPaddingLeft());
        int r7 = getPaddingLeft();
    L9:
        if (i.a(this) == false) goto L11;
        r52 = r52 - (getPaddingBottom() + getPaddingTop());
        r6 = r6 + getPaddingTop();
    L11:
        r11.translate(r7, r6);
        r12.setSize(r42, r52);
        if (r12.draw(r11) == false) goto L14;
        postInvalidateOnAnimation();
    L14:
        r11.restoreToCount(r22);
        goto L15
    L7:
        r7 = 0;
    L15:
        EdgeEffect r13 = this.f9131f;
        if (r13.isFinished() == true) goto L28;
        int r23 = r11.save();
        int r43 = getWidth();
        int r53 = getHeight();
        int r03 = Math.max(getScrollRange(), r02) + r53;
        if (i.a(this) == false) goto L21;
        r43 = r43 - (getPaddingRight() + getPaddingLeft());
        r32 = getPaddingLeft();
    L21:
        if (i.a(this) == false) goto L23;
        r53 = r53 - (getPaddingBottom() + getPaddingTop());
        r03 = r03 - getPaddingBottom();
    L23:
        r11.translate(r32 - r43, r03);
        r11.rotate(180.0f, r43, 0.0f);
        r13.setSize(r43, r53);
        if (r13.draw(r11) == false) goto L26;
        postInvalidateOnAnimation();
    L26:
        r11.restoreToCount(r23);
        return;
    }

    public final boolean e(int r9) {
        View r02 = findFocus();
        if (r02 != this) goto L5;
        r02 = null;
    L5:
        View r12 = FocusFinder.getInstance().findNextFocus(this, r02, r9);
        int r22 = getMaxScrollAmount();
        if (r12 == null) goto L11;
        if (n(r12, r22, getHeight()) == false) goto L11;
        Rect r23 = this.f9128c;
        r12.getDrawingRect(r23);
        offsetDescendantRectToMyCoords(r12, r23);
        t(g(r23), 0, 1, true);
        r12.requestFocus(r9);
    L25:
        if (r02 != null) goto L27;
    L31:
        return true;
    L27:
        if (r02.isFocused() == false) goto L31;
        if (n(r02, 0, getHeight()) == true) goto L31;
        int r92 = getDescendantFocusability();
        setDescendantFocusability(131072);
        requestFocus();
        setDescendantFocusability(r92);
    L11:
        if (r9 == 33) goto L13;
    L15:
        if (r9 == 130) goto L17;
    L19:
        if (r22 != 0) goto L21;
        return false;
    L21:
        if (r9 == 130) goto L24;
        r22 = -r22;
    L24:
        t(r22, 0, 1, true);
        goto L25
    L17:
        if (getChildCount() <= 0) goto L19;
        View r13 = getChildAt(0);
        FrameLayout.LayoutParams r6 = (FrameLayout.LayoutParams) r13.getLayoutParams();
        int r14 = r13.getBottom() + r6.bottomMargin;
        int r62 = getScrollY();
        r22 = Math.min(r14 - ((getHeight() + r62) - getPaddingBottom()), r22);
        goto L19
    L13:
        if (getScrollY() >= r22) goto L15;
        r22 = getScrollY();
        goto L19
    }

    @Override // r1.InterfaceC1656n
    public final void f(NestedScrollView r12, int r22, int r32, int r42, int r52, int r6) {
        o(r52, r6, null);
    }

    public final int g(Rect r11) {
        if (getChildCount() != 0) goto L5;
        return 0;
    L5:
        int r02 = getHeight();
        int r22 = getScrollY();
        int r32 = r22 + r02;
        int r42 = getVerticalFadingEdgeLength();
        if (r11.top <= 0) goto L8;
        r22 = r22 + r42;
    L8:
        View r52 = getChildAt(0);
        FrameLayout.LayoutParams r6 = (FrameLayout.LayoutParams) r52.getLayoutParams();
        if (r11.bottom >= ((r52.getHeight() + r6.topMargin) + r6.bottomMargin)) goto L11;
        int r43 = r32 - r42;
    L12:
        int r7 = r11.bottom;
        if (r7 <= r43) goto L22;
        if (r11.top <= r22) goto L22;
        if (r11.height() <= r02) goto L19;
        int r112 = r11.top - r22;
    L30:
        return Math.min(r112, (r52.getBottom() + r6.bottomMargin) - r32);
    L19:
        r112 = r11.bottom - r43;
    L22:
        if (r11.top >= r22) goto L31;
        if (r7 < r43) goto L25;
        return 0;
    L25:
        if (r11.height() <= r02) goto L27;
        int r12 = 0 - (r43 - r11.bottom);
    L29:
        return Math.max(r12, -getScrollY());
    L27:
        r12 = 0 - (r22 - r11.top);
        goto L29
    L31:
        return 0;
    L11:
        r43 = r32;
        goto L12
    }

    @Override // android.view.View
    public float getBottomFadingEdgeStrength() {
        if (getChildCount() != 0) goto L6;
        return 0.0f;
    L6:
        View r02 = getChildAt(0);
        FrameLayout.LayoutParams r12 = (FrameLayout.LayoutParams) r02.getLayoutParams();
        int r22 = getVerticalFadingEdgeLength();
        int r03 = ((r02.getBottom() + r12.bottomMargin) - getScrollY()) - (getHeight() - getPaddingBottom());
        if (r03 < r22) goto L9;
        return 1.0f;
    L9:
        return r03 / r22;
    }

    public int getMaxScrollAmount() {
        return (int) (getHeight() * 0.5f);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        A0 r02 = this.f9122C;
        int r12 = r02.f2317a;
        return r02.f2318b | r12;
    }

    public int getScrollRange() {
        if (getChildCount() <= 0) goto L6;
        View r02 = getChildAt(0);
        FrameLayout.LayoutParams r22 = (FrameLayout.LayoutParams) r02.getLayoutParams();
        return Math.max(0, ((r02.getHeight() + r22.topMargin) + r22.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    L6:
        return 0;
    }

    @Override // android.view.View
    public float getTopFadingEdgeStrength() {
        if (getChildCount() != 0) goto L6;
        return 0.0f;
    L6:
        int r02 = getVerticalFadingEdgeLength();
        int r12 = getScrollY();
        if (r12 < r02) goto L9;
        return 1.0f;
    L9:
        return r12 / r02;
    }

    public float getVerticalScrollFactorCompat() {
        if (this.f9124E != 0.0f) goto L10;
        TypedValue r02 = new TypedValue();
        Context r12 = getContext();
        if (r12.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, r02, true) == false) goto L8;
        this.f9124E = r02.getDimension(r12.getResources().getDisplayMetrics());
        goto L10
    L8:
        throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
    L10:
        return this.f9124E;
    }

    public final boolean h(int r8, int r9, int r10, int[] r11, int[] r12) {
        D r02 = this.f9123D;
        if (r02.f4358a == false) goto L40;
        ViewParent r13 = r02.h(r10);
        if (r13 != null) goto L8;
        return false;
    L8:
        if (r8 != 0) goto L13;
        if (r9 != 0) goto L13;
        if (r12 == null) goto L41;
        r12[0] = 0;
        r12[1] = 0;
        return false;
    L41:
        return false;
    L13:
        NestedScrollView r42 = (NestedScrollView) r02.f4361d;
        if (r12 == null) goto L16;
        r42.getLocationInWindow(r12);
        int r52 = r12[0];
        int r6 = r12[1];
    L17:
        if (r11 == null) goto L19;
    L22:
        r11[0] = 0;
        r11[1] = 0;
        if ((r13 instanceof InterfaceC1656n) == false) goto L25;
        ((InterfaceC1656n) r13).d(r8, r9, r11, r10);
    L30:
        if (r12 == null) goto L33;
        r42.getLocationInWindow(r12);
        r12[0] = r12[0] - r52;
        r12[1] = r12[1] - r6;
    L33:
        if (r11[0] != 0) goto L37;
        if (r11[1] != 0) goto L37;
        return false;
    L37:
        return true;
    L25:
        if (r10 != 0) goto L30;
        U.c(r13, r42, r8, r9, r11);     // Catch: AbstractMethodError -> L28
    L28:
        e = move-exception;
        Log.e("ViewParentCompat", "ViewParent " + r13 + " does not implement interface method onNestedPreScroll", e);
        goto L30
    L19:
        if (((int[]) r02.f4362e) != null) goto L21;
        r02.f4362e = new int[2];
    L21:
        r11 = (int[]) r02.f4362e;
        goto L22
    L16:
        r52 = 0;
        r6 = 0;
        goto L17
    L40:
        return false;
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        if (this.f9123D.h(0) == null) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // r1.InterfaceC1656n
    public final boolean i(View r12, View r22, int r32, int r42) {
        if ((r32 & 2) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.f9123D.f4358a;
    }

    public final boolean j(KeyEvent r6) {
        this.f9128c.setEmpty();
        int r22 = 130;
        if (getChildCount() <= 0) goto L41;
        View r02 = getChildAt(0);
        FrameLayout.LayoutParams r32 = (FrameLayout.LayoutParams) r02.getLayoutParams();
        if (((r02.getHeight() + r32.topMargin) + r32.bottomMargin) <= ((getHeight() - getPaddingTop()) - getPaddingBottom())) goto L41;
        if (r6.getAction() != 0) goto L54;
        int r03 = r6.getKeyCode();
        if (r03 == 19) goto L36;
        if (r03 == 20) goto L32;
        if (r03 == 62) goto L28;
        if (r03 == 92) goto L58;
        if (r03 == 93) goto L57;
        if (r03 != 122) goto L21;
        r(33);
        return false;
    L21:
        if (r03 != 123) goto L63;
        r(130);
        return false;
    L63:
        return false;
    L57:
        return l(130);
    L58:
        return l(33);
    L28:
        if (r6.isShiftPressed() == false) goto L30;
        r22 = 33;
    L30:
        r(r22);
        return false;
    L32:
        if (r6.isAltPressed() == false) goto L61;
        return l(130);
    L61:
        return e(130);
    L36:
        if (r6.isAltPressed() == false) goto L39;
        return l(33);
    L39:
        return e(33);
    L54:
        return false;
    L41:
        if (isFocused() == true) goto L43;
        return false;
    L43:
        if (r6.getKeyCode() == 4) goto L65;
        View r62 = findFocus();
        if (r62 != this) goto L47;
        r62 = null;
    L47:
        View r63 = FocusFinder.getInstance().findNextFocus(this, r62, 130);
        if (r63 == null) goto L66;
        if (r63 != this) goto L51;
        return false;
    L51:
        if (r63.requestFocus(130) == false) goto L68;
        return true;
    L68:
        return false;
    L66:
        return false;
    L65:
        return false;
    }

    public final void k(int r13) {
        if (getChildCount() <= 0) goto L6;
        this.f9129d.fling(getScrollX(), getScrollY(), 0, r13, 0, 0, Integer.MIN_VALUE, f.API_PRIORITY_OTHER, 0, 0);
        w(2, 1);
        this.f9120A = getScrollY();
        postInvalidateOnAnimation();
        return;
    }

    public final boolean l(int r6) {
        if (r6 != 130) goto L5;
        boolean r02 = true;
    L6:
        int r32 = getHeight();
        Rect r42 = this.f9128c;
        r42.top = 0;
        r42.bottom = r32;
        if (r02 == false) goto L12;
        int r03 = getChildCount();
        if (r03 <= 0) goto L12;
        View r04 = getChildAt(r03 - 1);
        int r12 = getPaddingBottom() + (r04.getBottom() + ((FrameLayout.LayoutParams) r04.getLayoutParams()).bottomMargin);
        r42.bottom = r12;
        r42.top = r12 - r32;
    L12:
        return s(r6, r42.top, r42.bottom);
    L5:
        r02 = false;
        goto L6
    }

    @Override // android.view.ViewGroup
    public final void measureChild(View r32, int r42, int r52) {
        ViewGroup.LayoutParams r53 = r32.getLayoutParams();
        int r02 = getPaddingLeft();
        r32.measure(ViewGroup.getChildMeasureSpec(r42, getPaddingRight() + r02, r53.width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.ViewGroup
    public final void measureChildWithMargins(View r22, int r32, int r42, int r52, int r6) {
        ViewGroup.MarginLayoutParams r53 = (ViewGroup.MarginLayoutParams) r22.getLayoutParams();
        int r62 = getPaddingLeft();
        r22.measure(ViewGroup.getChildMeasureSpec(r32, (((getPaddingRight() + r62) + r53.leftMargin) + r53.rightMargin) + r42, r53.width), View.MeasureSpec.makeMeasureSpec(r53.topMargin + r53.bottomMargin, 0));
    }

    public final boolean n(View r32, int r42, int r52) {
        Rect r02 = this.f9128c;
        r32.getDrawingRect(r02);
        offsetDescendantRectToMyCoords(r32, r02);
        if ((r02.bottom + r42) >= getScrollY()) goto L5;
    L7:
        return false;
    L5:
        if ((r02.top - r42) > (getScrollY() + r52)) goto L7;
        return true;
    }

    public final void o(int r11, int r12, int[] r13) {
        int r02 = getScrollY();
        scrollBy(0, r11);
        int r42 = getScrollY() - r02;
        if (r13 == null) goto L5;
        r13[1] = r13[1] + r42;
    L5:
        D r22 = this.f9123D;
        r22.f(0, r42, 0, r11 - r42, null, r12, r13);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f9134n = false;
    }

    @Override // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent r27) {
        if (r27.getAction() == 8) goto L5;
        return false;
    L5:
        if (this.f9136p == false) goto L7;
        return false;
    L7:
        if ((r27.getSource() & 2) != 2) goto L9;
        boolean r42 = true;
    L11:
        if (r42 == false) goto L14;
        int r43 = 9;
        float r10 = r27.getAxisValue(9);
        int r11 = (int) r27.getX();
    L18:
        if (r10 == 0.0f) goto L195;
        int r102 = (int) (getVerticalScrollFactorCompat() * r10);
        if ((r27.getSource() & 8194) != 8194) goto L22;
        boolean r12 = true;
    L23:
        t(-r102, r11, 1, r12);
        if (r43 == 0) goto L186;
        C1650h r103 = this.f9125F;
        r103.getClass();
        int r112 = r27.getSource();
        int r122 = r27.getDeviceId();
        int r13 = r103.f15323f;
        int[] r14 = r103.f15324h;
        if (r13 == r112) goto L28;
    L33:
        Context r132 = r103.f15318a;
        ViewConfiguration r22 = ViewConfiguration.get(r132);
        int r7 = r27.getDeviceId();
        int r15 = r27.getSource();
        int r32 = Build.VERSION.SDK_INT;
        if (r32 < 34) goto L37;
        Method r21 = S.f15279a;
        int r72 = Q.b(r22, r7, r43, r15);
    L36:
        char r52 = 0;
    L57:
        r14[r52] = r72;
        int r53 = r27.getDeviceId();
        int r73 = r27.getSource();
        if (r32 < 34) goto L61;
        int r23 = Q.a(r22, r53, r43, r73);
    L84:
        r14[1] = r23;
        r103.f15323f = r112;
        r103.g = r122;
        r103.f15322e = r43;
        char r24 = 0;
        boolean r6 = true;
    L86:
        if (r14[r24] != Integer.MAX_VALUE) goto L91;
        VelocityTracker r16 = r103.f15320c;
        if (r16 == null) goto L184;
        r16.recycle();
        r103.f15320c = null;
    L184:
        return true;
    L91:
        if (r103.f15320c != null) goto L93;
        r103.f15320c = VelocityTracker.obtain();
    L93:
        VelocityTracker r25 = r103.f15320c;
        Map r33 = AbstractC1664w.f15356a;
        r25.addMovement(r27);
        if (Build.VERSION.SDK_INT < 34) goto L97;
    L110:
        r25.computeCurrentVelocity(1000, Float.MAX_VALUE);
        C1665x r54 = (C1665x) AbstractC1664w.f15356a.get(r25);
        if (r54 == null) goto L152;
        int r74 = r54.f15360d;
        if (r74 >= 2) goto L115;
    L114:
        VelocityTracker r242 = r25;
        int r26 = 1000;
        float r17 = 0.0f;
    L146:
        float r18 = r17 * r26;
        r54.f15359c = r18;
        if (r18 >= (-Math.abs(Float.MAX_VALUE))) goto L150;
        r54.f15359c = -Math.abs(Float.MAX_VALUE);
    L154:
        if (Build.VERSION.SDK_INT < 34) goto L156;
        float r19 = AbstractC1663v.a(r242, r43);
    L169:
        NestedScrollView r28 = (NestedScrollView) r103.f15319b.f15815a;
        float r110 = r19 * (-r28.getVerticalScrollFactorCompat());
        float r34 = Math.signum(r110);
        if (r6 == false) goto L172;
    L175:
        r28.f9129d.abortAnimation();
    L177:
        if (Math.abs(r110) < r14[0]) goto L184;
        float r111 = Math.max(-r4, Math.min(r110, r14[1]));
        if (r111 != 0.0f) goto L182;
        float r75 = 0.0f;
    L183:
        r103.f15321d = r75;
        goto L184
    L182:
        r28.f9129d.abortAnimation();
        r28.k((int) r111);
        r75 = r111;
        goto L183
    L172:
        if (r34 == Math.signum(r103.f15321d)) goto L177;
        if (r34 == 0.0f) goto L177;
    L156:
        VelocityTracker r113 = r242;
        if (r43 != 0) goto L160;
        r19 = r113.getXVelocity();
        goto L169
    L160:
        if (r43 != 1) goto L162;
        r19 = r113.getYVelocity();
        goto L169
    L162:
        C1665x r114 = (C1665x) AbstractC1664w.f15356a.get(r113);
        if (r114 != null) goto L165;
    L168:
        r19 = 0.0f;
        goto L169
    L165:
        if (r43 != 26) goto L168;
        r19 = r114.f15359c;
        goto L169
    L150:
        if (r54.f15359c <= Math.abs(Float.MAX_VALUE)) goto L154;
        r54.f15359c = Math.abs(Float.MAX_VALUE);
        goto L154
    L115:
        int r8 = r54.f15361e;
        int r115 = ((r8 + 20) - (r74 - 1)) % 20;
        long[] r76 = r54.f15358b;
        long r82 = r76[r8];
    L116:
        long r123 = r76[r115];
        if ((r82 - r123) <= 100) goto L119;
        r54.f15360d--;
        r115 = (r115 + 1) % 20;
        goto L116
    L119:
        int r83 = r54.f15360d;
        if (r83 < 2) goto L114;
        float[] r35 = r54.f15357a;
        if (r83 != 2) goto L128;
        int r116 = (r115 + 1) % 20;
        if (r123 == r76[r116]) goto L114;
        r242 = r25;
        r26 = 1000;
        r17 = r35[r116] / (r8 - r123);
        goto L146
    L128:
        float r84 = 0.0f;
        int r9 = 0;
        int r124 = 0;
    L129:
        float r182 = 1.0f;
        if (r9 >= (r54.f15360d - 1)) goto L142;
        int r133 = r9 + r115;
        long r222 = r76[r133 % 20];
        int r134 = (r133 + 1) % 20;
        if (r76[r134] != r222) goto L134;
        VelocityTracker r243 = r25;
        float[] r135 = r35;
        int r29 = 1;
    L141:
        r9 = r9 + r29;
        r35 = r135;
        r25 = r243;
        goto L129
    L134:
        r124 = r124 + 1;
        if (r84 >= 0.0f) goto L137;
        r182 = -1.0f;
    L137:
        r243 = r25;
        float r183 = r182 * ((float) Math.sqrt(Math.abs(r84) * 2.0f));
        float r117 = r35[r134];
        long r152 = r76[r134];
        r135 = r35;
        float r118 = r117 / (r152 - r222);
        float r119 = (Math.abs(r118) * (r118 - r183)) + r84;
        r29 = 1;
        if (r124 != 1) goto L140;
        r119 = r119 * 0.5f;
    L140:
        r84 = r119;
        goto L141
    L142:
        r242 = r25;
        if (r84 >= 0.0f) goto L145;
        r182 = -1.0f;
    L145:
        r17 = ((float) Math.sqrt(Math.abs(r84) * 2.0f)) * r182;
        r26 = 1000;
        goto L146
    L152:
        r242 = r25;
        goto L154
    L97:
        if (r27.getSource() != 4194304) goto L110;
        Map r36 = AbstractC1664w.f15356a;
        if (r36.containsKey(r25) == true) goto L101;
        r36.put(r25, new C1665x());
    L101:
        C1665x r37 = (C1665x) r36.get(r25);
        r37.getClass();
        long r77 = r27.getEventTime();
        int r55 = r37.f15360d;
        long[] r92 = r37.f15358b;
        if (r55 != 0) goto L104;
    L106:
        int r56 = (r37.f15361e + 1) % 20;
        r37.f15361e = r56;
        int r136 = r37.f15360d;
        if (r136 == 20) goto L109;
        r37.f15360d = r136 + 1;
    L109:
        r37.f15357a[r56] = r27.getAxisValue(26);
        r92[r37.f15361e] = r77;
        goto L110
    L104:
        if ((r77 - r92[r37.f15361e]) <= 40) goto L106;
        r37.f15360d = 0;
        r37.f15359c = 0.0f;
        goto L106
    L61:
        InputDevice r38 = InputDevice.getDevice(r53);
        if (r38 != null) goto L64;
    L66:
        boolean r39 = false;
    L67:
        int r57 = Integer.MIN_VALUE;
        if (r39 == true) goto L70;
    L69:
        r23 = r57;
        goto L84
    L70:
        Resources r310 = r132.getResources();
        if (r73 == 4194304) goto L73;
    L75:
        int r62 = -1;
    L76:
        Objects.requireNonNull(r22);
        if (r62 == (-1)) goto L83;
        if (r62 == 0) goto L69;
        int r210 = r310.getDimensionPixelSize(r62);
        if (r210 < 0) goto L69;
        r57 = r210;
        goto L69
    L83:
        r23 = r22.getScaledMaximumFlingVelocity();
        goto L84
    L73:
        if (r43 != 26) goto L75;
        r62 = r310.getIdentifier("config_viewMaxRotaryEncoderFlingVelocity", "dimen", "android");
        goto L76
    L64:
        if (r38.getMotionRange(r43, r73) == null) goto L66;
        r39 = true;
        goto L67
    L37:
        Method r212 = S.f15279a;
        InputDevice r78 = InputDevice.getDevice(r7);
        if (r78 != null) goto L40;
    L56:
        r52 = 0;
        r72 = f.API_PRIORITY_OTHER;
        goto L57
    L40:
        if (r78.getMotionRange(r43, r15) == null) goto L56;
        Resources r79 = r132.getResources();
        if (r15 == 4194304) goto L44;
    L46:
        int r58 = -1;
    L47:
        Objects.requireNonNull(r22);
        if (r58 == (-1)) goto L55;
        if (r58 == 0) goto L54;
        int r59 = r79.getDimensionPixelSize(r58);
        if (r59 >= 0) goto L53;
        r59 = f.API_PRIORITY_OTHER;
    L53:
        r72 = r59;
        goto L36
    L54:
        r72 = f.API_PRIORITY_OTHER;
        goto L36
    L55:
        r59 = r22.getScaledMinimumFlingVelocity();
        goto L53
    L44:
        if (r43 != 26) goto L46;
        r58 = r79.getIdentifier("config_viewMinRotaryEncoderFlingVelocity", "dimen", "android");
        goto L47
    L28:
        if (r103.g != r122) goto L33;
        if (r103.f15322e != r43) goto L33;
        r24 = 0;
        r6 = false;
        goto L86
    L186:
        return true;
    L22:
        r12 = false;
        goto L23
    L195:
        return false;
    L14:
        if ((r27.getSource() & 4194304) != 4194304) goto L16;
        r10 = r27.getAxisValue(26);
        r11 = getWidth() / 2;
        r43 = 26;
        goto L18
    L16:
        r10 = 0.0f;
        r43 = 0;
        r11 = 0;
        goto L18
    L9:
        r42 = false;
        goto L11
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent r13) {
        int r02 = r13.getAction();
        boolean r12 = true;
        if (r02 == 2) goto L5;
    L7:
        int r03 = r02 & 255;
        if (r03 != 0) goto L10;
        int r04 = (int) r13.getY();
        int r52 = (int) r13.getX();
        if (getChildCount() <= 0) goto L63;
        int r6 = getScrollY();
        View r7 = getChildAt(0);
        if (r04 < (r7.getTop() - r6)) goto L63;
        if (r04 >= (r7.getBottom() - r6)) goto L63;
        if (r52 < r7.getLeft()) goto L63;
        if (r52 >= r7.getRight()) goto L63;
        this.f9132l = r04;
        this.f9143w = r13.getPointerId(0);
        VelocityTracker r05 = this.f9137q;
        if (r05 != null) goto L54;
        this.f9137q = VelocityTracker.obtain();
    L55:
        this.f9137q.addMovement(r13);
        this.f9129d.computeScrollOffset();
        if (x(r13) == false) goto L58;
    L61:
        this.f9136p = r12;
        w(2, 0);
    L72:
        return this.f9136p;
    L58:
        if (this.f9129d.isFinished() == false) goto L61;
        r12 = false;
        goto L61
    L54:
        r05.clear();
    L63:
        if (x(r13) == false) goto L65;
    L68:
        this.f9136p = r12;
        VelocityTracker r132 = this.f9137q;
        if (r132 == null) goto L72;
        r132.recycle();
        this.f9137q = null;
        goto L72
    L65:
        if (this.f9129d.isFinished() == false) goto L68;
        r12 = false;
        goto L68
    L10:
        if (r03 == 1) goto L34;
        if (r03 != 2) goto L13;
        int r06 = this.f9143w;
        if (r06 == (-1)) goto L72;
        int r32 = r13.findPointerIndex(r06);
        if (r32 != (-1)) goto L24;
        Log.e("NestedScrollView", "Invalid pointerId=" + r06 + " in onInterceptTouchEvent");
        goto L72
    L24:
        int r07 = (int) r13.getY(r32);
        if (Math.abs(r07 - this.f9132l) <= this.f9140t) goto L72;
        if ((2 & getNestedScrollAxes()) != 0) goto L72;
        this.f9136p = true;
        this.f9132l = r07;
        if (this.f9137q != null) goto L31;
        this.f9137q = VelocityTracker.obtain();
    L31:
        this.f9137q.addMovement(r13);
        this.f9146z = 0;
        ViewParent r133 = getParent();
        if (r133 == null) goto L72;
        r133.requestDisallowInterceptTouchEvent(true);
        goto L72
    L13:
        if (r03 == 3) goto L34;
        if (r03 != 6) goto L72;
        p(r13);
    L34:
        this.f9136p = false;
        this.f9143w = -1;
        VelocityTracker r134 = this.f9137q;
        if (r134 == null) goto L38;
        r134.recycle();
        this.f9137q = null;
    L38:
        if (this.f9129d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange()) == false) goto L40;
        postInvalidateOnAnimation();
    L40:
        y(0);
        goto L72
    L5:
        if (this.f9136p == false) goto L7;
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r22, int r32, int r42, int r52, int r6) {
        super.onLayout(r22, r32, r42, r52, r6);
        int r23 = 0;
        this.f9133m = false;
        View r33 = this.f9135o;
        if (r33 != null) goto L5;
    L9:
        this.f9135o = null;
        if (this.f9134n == false) goto L12;
    L28:
        scrollTo(getScrollX(), getScrollY());
        this.f9134n = true;
        return;
    L12:
        if (this.f9121B == null) goto L15;
        scrollTo(getScrollX(), this.f9121B.f16819a);
        this.f9121B = null;
    L15:
        if (getChildCount() <= 0) goto L17;
        View r34 = getChildAt(0);
        FrameLayout.LayoutParams r53 = (FrameLayout.LayoutParams) r34.getLayoutParams();
        int r35 = (r34.getMeasuredHeight() + r53.topMargin) + r53.bottomMargin;
    L18:
        int r62 = ((r6 - r42) - getPaddingTop()) - getPaddingBottom();
        int r43 = getScrollY();
        if (r62 >= r35) goto L26;
        if (r43 < 0) goto L26;
        if ((r62 + r43) <= r35) goto L25;
        r23 = r35 - r62;
        goto L26
    L25:
        r23 = r43;
    L26:
        if (r23 == r43) goto L28;
        scrollTo(getScrollX(), r23);
        goto L28
    L17:
        r35 = 0;
        goto L18
    L5:
        if (m(r33, this) == false) goto L9;
        View r36 = this.f9135o;
        Rect r54 = this.f9128c;
        r36.getDrawingRect(r54);
        offsetDescendantRectToMyCoords(r36, r54);
        int r37 = g(r54);
        if (r37 == 0) goto L9;
        scrollBy(0, r37);
        goto L9
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int r52, int r6) {
        super.onMeasure(r52, r6);
        if (this.f9138r == true) goto L6;
        return;
    L6:
        if (View.MeasureSpec.getMode(r6) != 0) goto L9;
        return;
    L9:
        if (getChildCount() <= 0) goto L14;
        View r62 = getChildAt(0);
        FrameLayout.LayoutParams r02 = (FrameLayout.LayoutParams) r62.getLayoutParams();
        int r12 = r62.getMeasuredHeight();
        int r22 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - r02.topMargin) - r02.bottomMargin;
        if (r12 >= r22) goto L15;
        int r13 = getPaddingLeft();
        r62.measure(ViewGroup.getChildMeasureSpec(r52, ((getPaddingRight() + r13) + r02.leftMargin) + r02.rightMargin, r02.width), View.MeasureSpec.makeMeasureSpec(r22, 1073741824));
        return;
    L15:
        return;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View r12, float r22, float r32, boolean r42) {
        if (r42 == true) goto L5;
        dispatchNestedFling(0.0f, r32, true);
        k((int) r32);
        return true;
    L5:
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View r12, float r22, float r32) {
        return this.f9123D.e(r22, r32);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View r7, int r8, int r9, int[] r10) {
        h(r8, r9, 0, r10, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View r12, int r22, int r32, int r42, int r52) {
        o(r52, 0, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View r22, View r32, int r42) {
        a(r22, r32, r42, 0);
    }

    @Override // android.view.View
    public final void onOverScrolled(int r12, int r22, boolean r32, boolean r42) {
        super.scrollTo(r12, r22);
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int r42, Rect r52) {
        if (r42 != 2) goto L6;
        r42 = 130;
    L8:
        if (r52 != null) goto L10;
        View r02 = FocusFinder.getInstance().findNextFocus(this, null, r42);
    L12:
        if (r02 != null) goto L15;
        return false;
    L15:
        if (n(r02, 0, getHeight()) == true) goto L18;
        return false;
    L18:
        return r02.requestFocus(r42, r52);
    L10:
        r02 = FocusFinder.getInstance().findNextFocusFromRect(this, r52, r42);
        goto L12
    L6:
        if (r42 != 1) goto L8;
        r42 = 33;
        goto L8
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable r22) {
        if ((r22 instanceof k) == true) goto L6;
        super.onRestoreInstanceState(r22);
        return;
    L6:
        k r23 = (k) r22;
        super.onRestoreInstanceState(r23.getSuperState());
        this.f9121B = r23;
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        k r12 = new k(super.onSaveInstanceState());
        r12.f16819a = getScrollY();
        return r12;
    }

    @Override // android.view.View
    public final void onScrollChanged(int r12, int r22, int r32, int r42) {
        super.onScrollChanged(r12, r22, r32, r42);
    }

    @Override // android.view.View
    public final void onSizeChanged(int r12, int r22, int r32, int r42) {
        super.onSizeChanged(r12, r22, r32, r42);
        View r13 = findFocus();
        if (r13 == null) goto L15;
        if (this != r13) goto L7;
        return;
    L7:
        if (n(r13, 0, r42) == false) goto L16;
        Rect r33 = this.f9128c;
        r13.getDrawingRect(r33);
        offsetDescendantRectToMyCoords(r13, r33);
        int r14 = g(r33);
        if (r14 != 0) goto L11;
        return;
    L11:
        if (this.f9139s == false) goto L13;
        v(0, r14, false);
        return;
    L13:
        scrollBy(0, r14);
        return;
    L16:
        return;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View r22, View r32, int r42) {
        return i(r22, r32, r42, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View r22) {
        b(r22, 0);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent r20) {
        if (this.f9137q != null) goto L5;
        this.f9137q = VelocityTracker.obtain();
    L5:
        int r22 = r20.getActionMasked();
        if (r22 != 0) goto L8;
        this.f9146z = 0;
    L8:
        MotionEvent r42 = MotionEvent.obtain(r20);
        float r6 = 0.0f;
        r42.offsetLocation(0.0f, this.f9146z);
        if (r22 == 0) goto L90;
        EdgeEffect r8 = this.f9131f;
        EdgeEffect r9 = this.f9130e;
        if (r22 == 1) goto L65;
        if (r22 != 2) goto L14;
        int r23 = r20.findPointerIndex(this.f9143w);
        if (r23 != (-1)) goto L36;
        Log.e("NestedScrollView", "Invalid pointerId=" + this.f9143w + " in onTouchEvent");
    L101:
        VelocityTracker r12 = this.f9137q;
        if (r12 == null) goto L104;
        r12.addMovement(r42);
    L104:
        r42.recycle();
        return true;
    L36:
        int r7 = (int) r20.getY(r23);
        int r10 = this.f9132l - r7;
        float r11 = r20.getX(r23) / getWidth();
        float r122 = r10 / getHeight();
        if (AbstractC1817x.d(r9) == 0.0f) goto L43;
        float r82 = -AbstractC1817x.h(r9, -r122, r11);
        if (AbstractC1817x.d(r9) != 0.0f) goto L41;
        r9.onRelease();
    L41:
        r6 = r82;
    L48:
        int r62 = Math.round(r6 * getHeight());
        if (r62 == 0) goto L51;
        invalidate();
    L51:
        int r102 = r10 - r62;
        if (this.f9136p == true) goto L63;
        if (Math.abs(r102) <= this.f9140t) goto L63;
        ViewParent r63 = getParent();
        if (r63 == null) goto L58;
        r63.requestDisallowInterceptTouchEvent(true);
    L58:
        this.f9136p = true;
        if (r102 <= 0) goto L61;
        r102 = r102 - this.f9140t;
        goto L63
    L61:
        r102 = r102 + this.f9140t;
    L63:
        if (this.f9136p == false) goto L101;
        int r13 = t(r102, (int) r20.getX(r23), 0, false);
        this.f9132l = r7 - r13;
        this.f9146z += r13;
        goto L101
    L43:
        if (AbstractC1817x.d(r8) == 0.0f) goto L48;
        float r92 = AbstractC1817x.h(r8, r122, 1.0f - r11);
        if (AbstractC1817x.d(r8) != 0.0f) goto L47;
        r8.onRelease();
    L47:
        r6 = r92;
        goto L48
    L14:
        if (r22 == 3) goto L23;
        if (r22 != 5) goto L18;
        int r24 = r20.getActionIndex();
        this.f9132l = (int) r20.getY(r24);
        this.f9143w = r20.getPointerId(r24);
        goto L101
    L18:
        if (r22 != 6) goto L101;
        p(r20);
        this.f9132l = (int) r20.getY(r20.findPointerIndex(this.f9143w));
        goto L101
    L23:
        if (this.f9136p == true) goto L25;
    L29:
        this.f9143w = -1;
        this.f9136p = false;
        VelocityTracker r14 = this.f9137q;
        if (r14 == null) goto L32;
        r14.recycle();
        this.f9137q = null;
    L32:
        y(0);
        this.f9130e.onRelease();
        this.f9131f.onRelease();
        goto L101
    L25:
        if (getChildCount() <= 0) goto L29;
        if (this.f9129d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange()) == false) goto L29;
        postInvalidateOnAnimation();
        goto L29
    L65:
        VelocityTracker r15 = this.f9137q;
        r15.computeCurrentVelocity(1000, this.f9142v);
        int r16 = (int) r15.getYVelocity(this.f9143w);
        if (Math.abs(r16) < this.f9141u) goto L83;
        if (AbstractC1817x.d(r9) == 0.0f) goto L74;
        if (u(r9, r16) == false) goto L72;
        r9.onAbsorb(r16);
    L85:
        this.f9143w = -1;
        this.f9136p = false;
        VelocityTracker r17 = this.f9137q;
        if (r17 == null) goto L88;
        r17.recycle();
        this.f9137q = null;
    L88:
        y(0);
        this.f9130e.onRelease();
        this.f9131f.onRelease();
        goto L101
    L72:
        k(-r16);
        goto L85
    L74:
        if (AbstractC1817x.d(r8) == 0.0f) goto L79;
        int r18 = -r16;
        if (u(r8, r18) == false) goto L78;
        r8.onAbsorb(r18);
        goto L85
    L78:
        k(r18);
        goto L85
    L79:
        int r19 = -r16;
        float r25 = r19;
        if (this.f9123D.e(0.0f, r25) == true) goto L85;
        dispatchNestedFling(0.0f, r25, true);
        k(r19);
        goto L85
    L83:
        if (this.f9129d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange()) == false) goto L85;
        postInvalidateOnAnimation();
        goto L85
    L90:
        if (getChildCount() != 0) goto L93;
        return false;
    L93:
        if (this.f9136p == false) goto L98;
        ViewParent r26 = getParent();
        if (r26 == null) goto L98;
        r26.requestDisallowInterceptTouchEvent(true);
    L98:
        if (this.f9129d.isFinished() == true) goto L100;
        this.f9129d.abortAnimation();
        y(1);
    L100:
        int r27 = (int) r20.getY();
        int r110 = r20.getPointerId(0);
        this.f9132l = r27;
        this.f9143w = r110;
        w(2, 0);
        goto L101
    }

    public final void p(MotionEvent r42) {
        int r02 = r42.getActionIndex();
        if (r42.getPointerId(r02) != this.f9143w) goto L11;
        if (r02 != 0) goto L6;
        int r03 = 1;
    L7:
        this.f9132l = (int) r42.getY(r03);
        this.f9143w = r42.getPointerId(r03);
        VelocityTracker r43 = this.f9137q;
        if (r43 == null) goto L12;
        r43.clear();
        return;
    L12:
        return;
    L6:
        r03 = 0;
        goto L7
    }

    public final boolean q(int r10, int r11, int r12, int r13) {
        getOverScrollMode();
        super.computeHorizontalScrollRange();
        super.computeHorizontalScrollExtent();
        computeVerticalScrollRange();
        super.computeVerticalScrollExtent();
        int r122 = r12 + r10;
        if (r11 <= 0) goto L5;
    L4:
        r11 = 0;
        boolean r02 = true;
    L8:
        if (r122 <= r13) goto L10;
    L9:
        boolean r123 = true;
    L13:
        if (r123 == true) goto L15;
    L18:
        super.scrollTo(r11, r13);
        if (r02 == true) goto L24;
        if (r123 == false) goto L23;
        return true;
    L23:
        return false;
    L24:
        return true;
    L15:
        if (this.f9123D.h(1) != null) goto L18;
        this.f9129d.springBack(r11, r13, 0, 0, 0, getScrollRange());
        goto L18
    L10:
        if (r122 >= 0) goto L12;
        r13 = 0;
        goto L9
    L12:
        r13 = r122;
        r123 = false;
        goto L13
    L5:
        if (r11 < 0) goto L4;
        r02 = false;
        goto L8
    }

    public final void r(int r6) {
        if (r6 != 130) goto L5;
        boolean r02 = true;
    L6:
        int r32 = getHeight();
        Rect r42 = this.f9128c;
        if (r02 == false) goto L13;
        r42.top = getScrollY() + r32;
        int r03 = getChildCount();
        if (r03 <= 0) goto L16;
        View r04 = getChildAt(r03 - 1);
        int r12 = getPaddingBottom() + (r04.getBottom() + ((FrameLayout.LayoutParams) r04.getLayoutParams()).bottomMargin);
        if ((r42.top + r32) <= r12) goto L16;
        r42.top = r12 - r32;
    L16:
        int r05 = r42.top;
        int r33 = r32 + r05;
        r42.bottom = r33;
        s(r6, r05, r33);
        return;
    L13:
        int r06 = getScrollY() - r32;
        r42.top = r06;
        if (r06 >= 0) goto L16;
        r42.top = 0;
        goto L16
    L5:
        r02 = false;
        goto L6
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View r32, View r42) {
        if (this.f9133m == true) goto L7;
        Rect r02 = this.f9128c;
        r42.getDrawingRect(r02);
        offsetDescendantRectToMyCoords(r42, r02);
        int r03 = g(r02);
        if (r03 == 0) goto L8;
        scrollBy(0, r03);
    L8:
        super.requestChildFocus(r32, r42);
        return;
    L7:
        this.f9135o = r42;
        goto L8
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View r32, Rect r42, boolean r52) {
        r42.offset(r32.getLeft() - r32.getScrollX(), r32.getTop() - r32.getScrollY());
        int r33 = g(r42);
        if (r33 == 0) goto L5;
        boolean r02 = true;
    L6:
        if (r02 == false) goto L10;
        if (r52 == false) goto L9;
        scrollBy(0, r33);
        goto L10
    L9:
        v(0, r33, false);
    L10:
        return r02;
    L5:
        r02 = false;
        goto L6
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean r22) {
        if (r22 == false) goto L6;
        VelocityTracker r02 = this.f9137q;
        if (r02 == null) goto L6;
        r02.recycle();
        this.f9137q = null;
    L6:
        super.requestDisallowInterceptTouchEvent(r22);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.f9133m = true;
        super.requestLayout();
    }

    public final boolean s(int r18, int r19, int r20) {
        int r42 = getHeight();
        int r52 = getScrollY();
        int r43 = r42 + r52;
        if (r18 != 33) goto L5;
        boolean r6 = true;
    L6:
        ArrayList<View> r9 = getFocusables(2);
        int r10 = r9.size();
        View r11 = null;
        int r12 = 0;
        boolean r13 = false;
    L7:
        if (r12 >= r10) goto L34;
        View r14 = r9.get(r12);
        int r15 = r14.getTop();
        int r7 = r14.getBottom();
        if (r19 >= r7) goto L33;
        if (r15 >= r20) goto L33;
        if (r19 >= r15) goto L14;
        if (r7 >= r20) goto L14;
        boolean r16 = true;
    L15:
        if (r11 != null) goto L17;
        r11 = r14;
        r13 = r16;
        goto L33
    L17:
        if (r6 == true) goto L19;
    L20:
        if (r6 == false) goto L22;
    L24:
        boolean r72 = false;
    L25:
        if (r13 == false) goto L29;
        if (r16 == false) goto L33;
        if (r72 == false) goto L33;
    L32:
        r11 = r14;
        goto L33
    L29:
        if (r16 == false) goto L31;
        r11 = r14;
        r13 = true;
        goto L33
    L31:
        if (r72 == false) goto L33;
    L22:
        if (r7 <= r11.getBottom()) goto L24;
    L23:
        r72 = true;
        goto L25
    L19:
        if (r15 < r11.getTop()) goto L23;
    L14:
        r16 = false;
    L33:
        r12 = r12 + 1;
        goto L7
    L34:
        if (r11 != null) goto L36;
        r11 = this;
    L36:
        if (r19 < r52) goto L39;
        if (r20 > r43) goto L39;
        boolean r73 = false;
    L45:
        if (r11 == findFocus()) goto L47;
        r11.requestFocus(r18);
    L47:
        return r73;
    L39:
        if (r6 == false) goto L42;
        int r22 = r19 - r52;
    L43:
        t(r22, 0, 1, true);
        r73 = true;
        goto L45
    L42:
        r22 = r20 - r43;
        goto L43
    L5:
        r6 = false;
        goto L6
    }

    @Override // android.view.View
    public final void scrollTo(int r8, int r9) {
        if (getChildCount() <= 0) goto L25;
        View r12 = getChildAt(0);
        FrameLayout.LayoutParams r22 = (FrameLayout.LayoutParams) r12.getLayoutParams();
        int r32 = (getWidth() - getPaddingLeft()) - getPaddingRight();
        int r42 = (r12.getWidth() + r22.leftMargin) + r22.rightMargin;
        int r52 = (getHeight() - getPaddingTop()) - getPaddingBottom();
        int r13 = (r12.getHeight() + r22.topMargin) + r22.bottomMargin;
        if (r32 >= r42) goto L11;
        if (r8 < 0) goto L11;
        if ((r32 + r8) <= r42) goto L12;
        r8 = r42 - r32;
    L12:
        if (r52 >= r13) goto L18;
        if (r9 < 0) goto L18;
        if ((r52 + r9) <= r13) goto L20;
        r9 = r13 - r52;
    L20:
        if (r8 == getScrollX()) goto L22;
    L23:
        super.scrollTo(r8, r9);
        return;
    L22:
        if (r9 != getScrollY()) goto L23;
        return;
    L18:
        r9 = 0;
    L11:
        r8 = 0;
        goto L12
    }

    public void setFillViewport(boolean r22) {
        if (r22 == this.f9138r) goto L6;
        this.f9138r = r22;
        requestLayout();
        return;
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean r32) {
        D r02 = this.f9123D;
        if (r02.f4358a == false) goto L5;
        WeakHashMap r12 = N.f15274a;
        r1.D.z((NestedScrollView) r02.f4361d);
    L5:
        r02.f4358a = r32;
    }

    public void setSmoothScrollingEnabled(boolean r12) {
        this.f9139s = r12;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int r22) {
        return w(r22, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        y(0);
    }

    public final int t(int r20, int r21, int r22, boolean r23) {
        if (r22 != 1) goto L5;
        w(2, r22);
    L5:
        boolean r02 = h(0, r20, r22, this.f9145y, this.f9144x);
        int[] r24 = this.f9145y;
        int[] r32 = this.f9144x;
        if (r02 == false) goto L8;
        int r03 = r20 - r24[1];
        int r42 = r32[1];
    L9:
        int r52 = getScrollY();
        int r13 = getScrollRange();
        int r8 = getOverScrollMode();
        if (r8 == 0) goto L14;
        if (r8 == 1) goto L13;
    L16:
        boolean r16 = false;
    L18:
        if (q(r03, 0, r52, r13) == true) goto L20;
    L23:
        boolean r17 = false;
    L24:
        int r10 = getScrollY() - r52;
        r24[1] = 0;
        this.f9123D.f(0, r10, 0, r03 - r10, this.f9144x, r22, r24);
        int r43 = r42 + r32[1];
        int r04 = r03 - r24[1];
        int r53 = r52 + r04;
        EdgeEffect r25 = this.f9131f;
        EdgeEffect r33 = this.f9130e;
        if (r53 >= 0) goto L31;
        if (r16 == false) goto L37;
        AbstractC1817x.h(r33, (-r04) / getHeight(), r21 / getWidth());
        if (r25.isFinished() == true) goto L37;
        r25.onRelease();
    L37:
        if (r33.isFinished() == true) goto L39;
    L40:
        postInvalidateOnAnimation();
        r17 = false;
    L42:
        if (r17 == false) goto L47;
        if (r22 != 0) goto L47;
        VelocityTracker r54 = this.f9137q;
        if (r54 == null) goto L47;
        r54.clear();
    L47:
        if (r22 != 1) goto L49;
        y(r22);
        r33.onRelease();
        r25.onRelease();
    L49:
        return r43;
    L39:
        if (r25.isFinished() == true) goto L42;
    L31:
        if (r53 <= r13) goto L37;
        if (r16 == false) goto L37;
        AbstractC1817x.h(r25, r04 / getHeight(), 1.0f - (r21 / getWidth()));
        if (r33.isFinished() == true) goto L37;
        r33.onRelease();
        goto L37
    L20:
        if (this.f9123D.h(r22) != null) goto L23;
        r17 = true;
        goto L24
    L13:
        if (getScrollRange() <= 0) goto L16;
    L14:
        if (r23 == true) goto L16;
        r16 = true;
        goto L18
    L8:
        r03 = r20;
        r42 = 0;
        goto L9
    }

    public final boolean u(EdgeEffect r11, int r12) {
        if (r12 <= 0) goto L5;
        return true;
    L5:
        float r112 = AbstractC1817x.d(r11) * getHeight();
        float r122 = Math.abs(-r12) * 0.35f;
        float r13 = this.f9126a * 0.015f;
        double r22 = Math.log(r122 / r13);
        double r42 = f9117G;
        if (((float) (Math.exp((r42 / (r42 - 1.0d)) * r22) * r13)) < r112) goto L10;
        return false;
    L10:
        return true;
    }

    public final void v(int r10, int r11, boolean r12) {
        if (getChildCount() != 0) goto L6;
        return;
    L6:
        if ((AnimationUtils.currentAnimationTimeMillis() - this.f9127b) <= 250) goto L13;
        View r02 = getChildAt(0);
        FrameLayout.LayoutParams r22 = (FrameLayout.LayoutParams) r02.getLayoutParams();
        int r03 = (r02.getHeight() + r22.topMargin) + r22.bottomMargin;
        int r23 = (getHeight() - getPaddingTop()) - getPaddingBottom();
        int r52 = getScrollY();
        int r112 = r11 + r52;
        int r7 = Math.max(0, Math.min(r112, Math.max(0, r03 - r23))) - r52;
        this.f9129d.startScroll(getScrollX(), r52, 0, r7, 250);
        if (r12 == false) goto L10;
        w(2, 1);
    L11:
        this.f9120A = getScrollY();
        postInvalidateOnAnimation();
    L16:
        this.f9127b = AnimationUtils.currentAnimationTimeMillis();
        return;
    L10:
        y(1);
        goto L11
    L13:
        if (this.f9129d.isFinished() == true) goto L15;
        this.f9129d.abortAnimation();
        y(1);
    L15:
        scrollBy(r10, r11);
        goto L16
    }

    public final boolean w(int r13, int r14) {
        D r02 = this.f9123D;
        if (r02.h(r14) == null) goto L5;
        boolean r12 = true;
    L6:
        if (r12 == false) goto L9;
    L38:
        return true;
    L9:
        if (r02.f4358a == false) goto L47;
        NestedScrollView r15 = (NestedScrollView) r02.f4361d;
        ViewParent r42 = r15.getParent();
        View r52 = r15;
    L11:
        if (r42 == null) goto L48;
        boolean r6 = r42 instanceof InterfaceC1656n;
        if (r6 == false) goto L15;
        boolean r9 = ((InterfaceC1656n) r42).i(r52, r15, r13, r14);
    L21:
        if (r9 == true) goto L22;
        if ((r42 instanceof View) == false) goto L37;
        r52 = (View) r42;
    L37:
        r42 = r42.getParent();
        goto L11
    L22:
        if (r14 == 0) goto L26;
        if (r14 != 1) goto L27;
        r02.f4360c = r42;
    L27:
        if (r6 == false) goto L29;
        ((InterfaceC1656n) r42).a(r52, r15, r13, r14);
        goto L38
    L29:
        if (r14 != 0) goto L38;
        U.e(r42, r52, r15, r13);     // Catch: AbstractMethodError -> L32
    L32:
        e = move-exception;
        Log.e("ViewParentCompat", "ViewParent " + r42 + " does not implement interface method onNestedScrollAccepted", e);
        goto L38
    L26:
        r02.f4359b = r42;
        goto L27
    L15:
        if (r14 == 0) goto L39;
    L20:
        r9 = false;
        goto L21
    L39:
        r9 = U.f(r42, r52, r15, r13);     // Catch: AbstractMethodError -> L18
    L18:
        e = move-exception;
        Log.e("ViewParentCompat", "ViewParent " + r42 + " does not implement interface method onStartNestedScroll", e);
        goto L20
    L48:
        return false;
    L47:
        return false;
    L5:
        r12 = false;
        goto L6
    }

    public final boolean x(MotionEvent r6) {
        EdgeEffect r02 = this.f9130e;
        if (AbstractC1817x.d(r02) == 0.0f) goto L5;
        AbstractC1817x.h(r02, 0.0f, r6.getX() / getWidth());
        boolean r03 = true;
    L6:
        EdgeEffect r12 = this.f9131f;
        if (AbstractC1817x.d(r12) == 0.0f) goto L10;
        AbstractC1817x.h(r12, 0.0f, 1.0f - (r6.getX() / getWidth()));
        return true;
    L10:
        return r03;
    L5:
        r03 = false;
        goto L6
    }

    public final void y(int r6) {
        D r02 = this.f9123D;
        ViewParent r12 = r02.h(r6);
        if (r12 == null) goto L22;
        boolean r22 = r12 instanceof InterfaceC1656n;
        NestedScrollView r32 = (NestedScrollView) r02.f4361d;
        if (r22 == false) goto L7;
        ((InterfaceC1656n) r12).b(r32, r6);
    L13:
        if (r6 != 0) goto L15;
        r02.f4359b = null;
        return;
    L15:
        if (r6 != 1) goto L24;
        r02.f4360c = null;
        return;
    L24:
        return;
    L7:
        if (r6 != 0) goto L13;
        U.g(r12, r32);     // Catch: AbstractMethodError -> L10
    L10:
        e = move-exception;
        Log.e("ViewParentCompat", "ViewParent " + r12 + " does not implement interface method onStopNestedScroll", e);
        goto L13
    }

    @Override // android.view.ViewGroup
    public final void addView(View r22, int r32) {
        if (getChildCount() > 0) goto L7;
        super.addView(r22, r32);
        return;
    L7:
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View r22, ViewGroup.LayoutParams r32) {
        if (getChildCount() > 0) goto L7;
        super.addView(r22, r32);
        return;
    L7:
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup
    public final void addView(View r22, int r32, ViewGroup.LayoutParams r42) {
        if (getChildCount() > 0) goto L7;
        super.addView(r22, r32, r42);
        return;
    L7:
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    public void setOnScrollChangeListener(j r12) {
    }
}
