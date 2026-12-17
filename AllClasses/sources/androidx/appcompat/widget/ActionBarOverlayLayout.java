package androidx.appcompat.widget;

import D4.f;
import G.A0;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import androidx.core.widget.NestedScrollView;
import com.neartrack.familygps.R;
import i.C1151A;
import j1.C1226c;
import java.util.WeakHashMap;
import m.j;
import n.l;
import n.x;
import o.C1438d;
import o.C1448i;
import o.InterfaceC1436c;
import o.InterfaceC1459n0;
import o.InterfaceC1461o0;
import o.RunnableC1434b;
import o.m1;
import o.r1;
import r1.AbstractC1641B;
import r1.D;
import r1.InterfaceC1656n;
import r1.InterfaceC1657o;
import r1.N;
import r1.h0;
import r1.j0;
import r1.k0;
import r1.l0;
import r1.r0;
import r1.u0;
import s5.AbstractC1693g;

/* loaded from: classes.dex */
public class ActionBarOverlayLayout extends ViewGroup implements InterfaceC1459n0, InterfaceC1656n, InterfaceC1657o {

    /* renamed from: G, reason: collision with root package name */
    public static final int[] f8781G = null;

    /* renamed from: A, reason: collision with root package name */
    public OverScroller f8782A;

    /* renamed from: B, reason: collision with root package name */
    public ViewPropertyAnimator f8783B;

    /* renamed from: C, reason: collision with root package name */
    public final f f8784C;

    /* renamed from: D, reason: collision with root package name */
    public final RunnableC1434b f8785D;

    /* renamed from: E, reason: collision with root package name */
    public final RunnableC1434b f8786E;

    /* renamed from: F, reason: collision with root package name */
    public final A0 f8787F;

    /* renamed from: a, reason: collision with root package name */
    public int f8788a;

    /* renamed from: b, reason: collision with root package name */
    public int f8789b;

    /* renamed from: c, reason: collision with root package name */
    public ContentFrameLayout f8790c;

    /* renamed from: d, reason: collision with root package name */
    public ActionBarContainer f8791d;

    /* renamed from: e, reason: collision with root package name */
    public InterfaceC1461o0 f8792e;

    /* renamed from: f, reason: collision with root package name */
    public Drawable f8793f;

    /* renamed from: l, reason: collision with root package name */
    public boolean f8794l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f8795m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f8796n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f8797o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f8798p;

    /* renamed from: q, reason: collision with root package name */
    public int f8799q;

    /* renamed from: r, reason: collision with root package name */
    public int f8800r;

    /* renamed from: s, reason: collision with root package name */
    public final Rect f8801s;

    /* renamed from: t, reason: collision with root package name */
    public final Rect f8802t;

    /* renamed from: u, reason: collision with root package name */
    public final Rect f8803u;

    /* renamed from: v, reason: collision with root package name */
    public u0 f8804v;

    /* renamed from: w, reason: collision with root package name */
    public u0 f8805w;

    /* renamed from: x, reason: collision with root package name */
    public u0 f8806x;

    /* renamed from: y, reason: collision with root package name */
    public u0 f8807y;

    /* renamed from: z, reason: collision with root package name */
    public InterfaceC1436c f8808z;

    static {
        f8781G = new int[]{R.attr.actionBarSize, android.R.attr.windowContentOverlay};
    }

    public ActionBarOverlayLayout(Context r22, AttributeSet r32) {
        super(r22, r32);
        this.f8789b = 0;
        this.f8801s = new Rect();
        this.f8802t = new Rect();
        this.f8803u = new Rect();
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        u0 r33 = u0.f15354b;
        this.f8804v = r33;
        this.f8805w = r33;
        this.f8806x = r33;
        this.f8807y = r33;
        this.f8784C = new f(this, 3);
        this.f8785D = new RunnableC1434b(this, 0);
        this.f8786E = new RunnableC1434b(this, 1);
        h(r22);
        this.f8787F = new A0();
    }

    public static boolean e(View r42, Rect r52, boolean r6) {
        C1438d r43 = (C1438d) r42.getLayoutParams();
        int r02 = ((ViewGroup.MarginLayoutParams) r43).leftMargin;
        int r12 = r52.left;
        if (r02 == r12) goto L5;
        ((ViewGroup.MarginLayoutParams) r43).leftMargin = r12;
        boolean r03 = true;
    L6:
        int r13 = ((ViewGroup.MarginLayoutParams) r43).topMargin;
        int r32 = r52.top;
        if (r13 == r32) goto L9;
        ((ViewGroup.MarginLayoutParams) r43).topMargin = r32;
        r03 = true;
    L9:
        int r14 = ((ViewGroup.MarginLayoutParams) r43).rightMargin;
        int r33 = r52.right;
        if (r14 == r33) goto L12;
        ((ViewGroup.MarginLayoutParams) r43).rightMargin = r33;
        r03 = true;
    L12:
        if (r6 == false) goto L17;
        int r62 = ((ViewGroup.MarginLayoutParams) r43).bottomMargin;
        int r53 = r52.bottom;
        if (r62 == r53) goto L17;
        ((ViewGroup.MarginLayoutParams) r43).bottomMargin = r53;
        return true;
    L17:
        return r03;
    L5:
        r03 = false;
        goto L6
    }

    @Override // r1.InterfaceC1656n
    public final void a(View r12, View r22, int r32, int r42) {
        if (r42 != 0) goto L5;
        onNestedScrollAccepted(r12, r22, r32);
        return;
    }

    @Override // r1.InterfaceC1656n
    public final void b(View r12, int r22) {
        if (r22 != 0) goto L5;
        onStopNestedScroll(r12);
        return;
    }

    @Override // r1.InterfaceC1657o
    public final void c(NestedScrollView r12, int r22, int r32, int r42, int r52, int r6, int[] r7) {
        f(r12, r22, r32, r42, r52, r6);
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams r12) {
        return r12 instanceof C1438d;
    }

    @Override // android.view.View
    public final void draw(Canvas r6) {
        super.draw(r6);
        if (this.f8793f != null) goto L5;
        return;
    L5:
        if (this.f8794l == false) goto L7;
        return;
    L7:
        if (this.f8791d.getVisibility() != 0) goto L9;
        int r02 = (int) ((this.f8791d.getTranslationY() + this.f8791d.getBottom()) + 0.5f);
    L10:
        this.f8793f.setBounds(0, r02, getWidth(), this.f8793f.getIntrinsicHeight() + r02);
        this.f8793f.draw(r6);
        return;
    L9:
        r02 = 0;
        goto L10
    }

    @Override // r1.InterfaceC1656n
    public final void f(NestedScrollView r12, int r22, int r32, int r42, int r52, int r6) {
        if (r6 != 0) goto L5;
        onNestedScroll(r12, r22, r32, r42, r52);
        return;
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect r12) {
        return super.fitSystemWindows(r12);
    }

    public final void g() {
        removeCallbacks(this.f8785D);
        removeCallbacks(this.f8786E);
        ViewPropertyAnimator r02 = this.f8783B;
        if (r02 == null) goto L6;
        r02.cancel();
        return;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C1438d(-1, -1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet r32) {
        return new C1438d(getContext(), r32);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer r02 = this.f8791d;
        if (r02 != null) goto L7;
        return 0;
    L7:
        return -((int) r02.getTranslationY());
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        A0 r02 = this.f8787F;
        int r12 = r02.f2317a;
        return r02.f2318b | r12;
    }

    public CharSequence getTitle() {
        k();
        return ((r1) this.f8792e).f13903a.getTitle();
    }

    public final void h(Context r52) {
        TypedArray r02 = getContext().getTheme().obtainStyledAttributes(f8781G);
        boolean r12 = false;
        this.f8788a = r02.getDimensionPixelSize(0, 0);
        Drawable r32 = r02.getDrawable(1);
        this.f8793f = r32;
        if (r32 != null) goto L5;
        boolean r33 = true;
    L6:
        setWillNotDraw(r33);
        r02.recycle();
        if (r52.getApplicationInfo().targetSdkVersion >= 19) goto L9;
        r12 = true;
    L9:
        this.f8794l = r12;
        this.f8782A = new OverScroller(r52);
        return;
    L5:
        r33 = false;
        goto L6
    }

    @Override // r1.InterfaceC1656n
    public final boolean i(View r12, View r22, int r32, int r42) {
        if (r42 == 0) goto L4;
    L6:
        return false;
    L4:
        if (onStartNestedScroll(r12, r22, r32) == false) goto L6;
        return true;
    }

    public final void j(int r42) {
        k();
        if (r42 != 2) goto L5;
        ((r1) this.f8792e).getClass();
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        return;
    L5:
        if (r42 != 5) goto L7;
        ((r1) this.f8792e).getClass();
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        return;
    L7:
        if (r42 != 109) goto L15;
        setOverlayMode(true);
        return;
    }

    public final void k() {
        if (this.f8790c != null) goto L13;
        this.f8790c = (ContentFrameLayout) findViewById(R.id.action_bar_activity_content);
        this.f8791d = (ActionBarContainer) findViewById(R.id.action_bar_container);
        KeyEvent.Callback r02 = findViewById(R.id.action_bar);
        if ((r02 instanceof InterfaceC1461o0) == false) goto L8;
        InterfaceC1461o0 r03 = (InterfaceC1461o0) r02;
    L10:
        this.f8792e = r03;
        return;
    L8:
        if ((r02 instanceof Toolbar) == false) goto L12;
        r03 = ((Toolbar) r02).getWrapper();
        goto L10
    L12:
        throw new IllegalStateException("Can't make a decor toolbar out of ".concat(r02.getClass().getSimpleName()));
    }

    public final void l(l r52, x r6) {
        k();
        r1 r02 = (r1) this.f8792e;
        C1448i r12 = r02.f13913m;
        Toolbar r22 = r02.f13903a;
        if (r12 != null) goto L5;
        r02.f13913m = new C1448i(r22.getContext());
    L5:
        C1448i r03 = r02.f13913m;
        r03.f13824e = r6;
        if (r52 == null) goto L8;
    L10:
        r22.f();
        l r62 = r22.f8893a.f8814u;
        if (r62 == r52) goto L25;
        if (r62 == null) goto L16;
        r62.r(r22.f8886P);
        r62.r(r22.f8887Q);
    L16:
        if (r22.f8887Q != null) goto L18;
        r22.f8887Q = new m1(r22);
    L18:
        r03.f13836v = true;
        if (r52 == null) goto L21;
        r52.b(r03, r22.f8902o);
        r52.b(r22.f8887Q, r22.f8902o);
    L22:
        r22.f8893a.setPopupTheme(r22.f8903p);
        r22.f8893a.setPresenter(r03);
        r22.f8886P = r03;
        r22.u();
        return;
    L21:
        r03.g(r22.f8902o, null);
        r22.f8887Q.g(r22.f8902o, null);
        r03.d();
        r22.f8887Q.d();
        goto L22
    L25:
        return;
    L8:
        if (r22.f8893a != null) goto L10;
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets r7) {
        k();
        u0 r72 = u0.c(this, r7);
        r0 r12 = r72.f15355a;
        boolean r02 = e(this.f8791d, new Rect(r12.k().f12668a, r12.k().f12669b, r12.k().f12670c, r12.k().f12671d), false);
        WeakHashMap r22 = N.f15274a;
        Rect r23 = this.f8801s;
        D.b(this, r72, r23);
        u0 r73 = r12.m(r23.left, r23.top, r23.right, r23.bottom);
        this.f8804v = r73;
        boolean r32 = true;
        if (this.f8805w.equals(r73) == true) goto L5;
        this.f8805w = this.f8804v;
        r02 = true;
    L5:
        Rect r74 = this.f8802t;
        if (r74.equals(r23) == true) goto L8;
        r74.set(r23);
    L9:
        if (r32 == false) goto L12;
        requestLayout();
    L12:
        return r12.a().f15355a.c().f15355a.b().b();
    L8:
        r32 = r02;
        goto L9
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration r12) {
        super.onConfigurationChanged(r12);
        h(getContext());
        WeakHashMap r13 = N.f15274a;
        AbstractC1641B.c(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        g();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r52, int r6, int r7, int r8, int r9) {
        int r53 = getChildCount();
        int r62 = getPaddingLeft();
        int r72 = getPaddingTop();
        int r82 = 0;
    L3:
        if (r82 >= r53) goto L8;
        View r92 = getChildAt(r82);
        if (r92.getVisibility() == 8) goto L7;
        C1438d r02 = (C1438d) r92.getLayoutParams();
        int r12 = r92.getMeasuredWidth();
        int r22 = r92.getMeasuredHeight();
        int r32 = ((ViewGroup.MarginLayoutParams) r02).leftMargin + r62;
        int r03 = ((ViewGroup.MarginLayoutParams) r02).topMargin + r72;
        r92.layout(r32, r03, r12 + r32, r22 + r03);
    L7:
        r82 = r82 + 1;
        goto L3
    }

    @Override // android.view.View
    public final void onMeasure(int r13, int r14) {
        k();
        measureChildWithMargins(this.f8791d, r13, 0, r14, 0);
        C1438d r02 = (C1438d) this.f8791d.getLayoutParams();
        int r12 = Math.max(0, (this.f8791d.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) r02).leftMargin) + ((ViewGroup.MarginLayoutParams) r02).rightMargin);
        int r03 = Math.max(0, (this.f8791d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) r02).topMargin) + ((ViewGroup.MarginLayoutParams) r02).bottomMargin);
        int r32 = View.combineMeasuredStates(0, this.f8791d.getMeasuredState());
        WeakHashMap r42 = N.f15274a;
        if ((getWindowSystemUiVisibility() & 256) == 0) goto L5;
        boolean r43 = true;
    L6:
        if (r43 == false) goto L13;
        int r6 = this.f8788a;
        if (this.f8796n == true) goto L10;
    L16:
        Rect r7 = this.f8801s;
        Rect r8 = this.f8803u;
        r8.set(r7);
        u0 r72 = this.f8804v;
        this.f8806x = r72;
        if (this.f8795m == true) goto L20;
        if (r43 == true) goto L20;
        r8.top += r6;
        r8.bottom = r8.bottom;
        this.f8806x = r72.f15355a.m(0, r6, 0, 0);
    L28:
        e(this.f8790c, r8, true);
        if (this.f8807y.equals(this.f8806x) == true) goto L35;
        u0 r22 = this.f8806x;
        this.f8807y = r22;
        ContentFrameLayout r44 = this.f8790c;
        WindowInsets r23 = r22.b();
        if (r23 == null) goto L35;
        WindowInsets r52 = AbstractC1641B.a(r44, r23);
        if (r52.equals(r23) == true) goto L35;
        u0.c(r44, r52);
    L35:
        measureChildWithMargins(this.f8790c, r13, 0, r14, 0);
        C1438d r24 = (C1438d) this.f8790c.getLayoutParams();
        int r15 = Math.max(r12, (this.f8790c.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) r24).leftMargin) + ((ViewGroup.MarginLayoutParams) r24).rightMargin);
        int r04 = Math.max(r03, (this.f8790c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) r24).topMargin) + ((ViewGroup.MarginLayoutParams) r24).bottomMargin);
        int r25 = View.combineMeasuredStates(r32, this.f8790c.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max((getPaddingRight() + getPaddingLeft()) + r15, getSuggestedMinimumWidth()), r13, r25), View.resolveSizeAndState(Math.max((getPaddingBottom() + getPaddingTop()) + r04, getSuggestedMinimumHeight()), r14, r25 << 16));
        return;
    L20:
        C1226c r26 = C1226c.b(r72.f15355a.k().f12668a, this.f8806x.f15355a.k().f12669b + r6, this.f8806x.f15355a.k().f12670c, this.f8806x.f15355a.k().f12671d);
        u0 r45 = this.f8806x;
        int r62 = Build.VERSION.SDK_INT;
        if (r62 < 30) goto L24;
        l0 r63 = new k0(r45);
    L27:
        r63.g(r26);
        this.f8806x = r63.b();
        goto L28
    L24:
        if (r62 < 29) goto L26;
        r63 = new j0(r45);
        goto L27
    L26:
        r63 = new h0(r45);
        goto L27
    L10:
        if (this.f8791d.getTabContainer() == null) goto L16;
        r6 = r6 + this.f8788a;
        goto L16
    L13:
        if (this.f8791d.getVisibility() == 8) goto L15;
        r6 = this.f8791d.getMeasuredHeight();
        goto L16
    L15:
        r6 = 0;
        goto L16
    L5:
        r43 = false;
        goto L6
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View r10, float r11, float r12, boolean r13) {
        if (this.f8797o == false) goto L12;
        if (r13 == false) goto L14;
        this.f8782A.fling(0, 0, 0, (int) r12, 0, 0, Integer.MIN_VALUE, com.google.android.gms.common.api.f.API_PRIORITY_OTHER);
        if (this.f8782A.getFinalY() <= this.f8791d.getHeight()) goto L9;
        g();
        this.f8786E.run();
    L10:
        this.f8798p = true;
        return true;
    L9:
        g();
        this.f8785D.run();
        goto L10
    L14:
        return false;
    L12:
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View r12, float r22, float r32) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View r12, int r22, int r32, int[] r42) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View r12, int r22, int r32, int r42, int r52) {
        int r13 = this.f8799q + r32;
        this.f8799q = r13;
        setActionBarHideOffset(r13);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View r12, View r22, int r32) {
        this.f8787F.f2317a = r32;
        this.f8799q = getActionBarHideOffset();
        g();
        InterfaceC1436c r13 = this.f8808z;
        if (r13 == null) goto L8;
        C1151A r14 = (C1151A) r13;
        j r23 = r14.f12321y;
        if (r23 == null) goto L9;
        r23.a();
        r14.f12321y = null;
        return;
    L9:
        return;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View r12, View r22, int r32) {
        if ((r32 & 2) != 0) goto L5;
        return false;
    L5:
        if (this.f8791d.getVisibility() == 0) goto L8;
        return false;
    L8:
        return this.f8797o;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View r42) {
        if (this.f8797o == true) goto L5;
        return;
    L5:
        if (this.f8798p == false) goto L7;
        return;
    L7:
        if (this.f8799q > this.f8791d.getHeight()) goto L9;
        g();
        postDelayed(this.f8785D, 600);
        return;
    L9:
        g();
        postDelayed(this.f8786E, 600);
    }

    @Override // android.view.View
    public final void onWindowSystemUiVisibilityChanged(int r7) {
        super.onWindowSystemUiVisibilityChanged(r7);
        k();
        int r12 = this.f8800r ^ r7;
        this.f8800r = r7;
        if ((r7 & 4) != 0) goto L5;
        boolean r22 = true;
    L7:
        if ((r7 & 256) == 0) goto L9;
        boolean r72 = true;
    L10:
        InterfaceC1436c r42 = this.f8808z;
        if (r42 == null) goto L23;
        C1151A r43 = (C1151A) r42;
        r43.f12317u = !r72;
        if (r22 == true) goto L20;
        if (r72 == false) goto L20;
        if (r43.f12318v == true) goto L23;
        r43.f12318v = true;
        r43.b0(true);
    L20:
        if (r43.f12318v == false) goto L23;
        r43.f12318v = false;
        r43.b0(true);
    L23:
        if ((r12 & 256) != 0) goto L25;
        return;
    L25:
        if (this.f8808z == null) goto L29;
        WeakHashMap r73 = N.f15274a;
        AbstractC1641B.c(this);
        return;
    L29:
        return;
    L9:
        r72 = false;
        goto L10
    L5:
        r22 = false;
        goto L7
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int r22) {
        super.onWindowVisibilityChanged(r22);
        this.f8789b = r22;
        InterfaceC1436c r02 = this.f8808z;
        if (r02 == null) goto L6;
        ((C1151A) r02).f12316t = r22;
        return;
    }

    public void setActionBarHideOffset(int r32) {
        g();
        int r33 = Math.max(0, Math.min(r32, this.f8791d.getHeight()));
        this.f8791d.setTranslationY(-r33);
    }

    public void setActionBarVisibilityCallback(InterfaceC1436c r22) {
        this.f8808z = r22;
        if (getWindowToken() == null) goto L8;
        InterfaceC1436c r23 = this.f8808z;
        ((C1151A) r23).f12316t = this.f8789b;
        int r24 = this.f8800r;
        if (r24 == 0) goto L9;
        onWindowSystemUiVisibilityChanged(r24);
        WeakHashMap r25 = N.f15274a;
        AbstractC1641B.c(this);
        return;
    L9:
        return;
    }

    public void setHasNonEmbeddedTabs(boolean r12) {
        this.f8796n = r12;
    }

    public void setHideOnContentScrollEnabled(boolean r22) {
        if (r22 == this.f8797o) goto L8;
        this.f8797o = r22;
        if (r22 == true) goto L9;
        g();
        setActionBarHideOffset(0);
        return;
    L9:
        return;
    }

    public void setIcon(int r32) {
        k();
        r1 r02 = (r1) this.f8792e;
        if (r32 == 0) goto L5;
        Drawable r33 = AbstractC1693g.C(r02.f13903a.getContext(), r32);
    L6:
        r02.f13906d = r33;
        r02.c();
        return;
    L5:
        r33 = null;
        goto L6
    }

    public void setLogo(int r32) {
        k();
        r1 r02 = (r1) this.f8792e;
        if (r32 == 0) goto L5;
        Drawable r33 = AbstractC1693g.C(r02.f13903a.getContext(), r32);
    L6:
        r02.f13907e = r33;
        r02.c();
        return;
    L5:
        r33 = null;
        goto L6
    }

    public void setOverlayMode(boolean r22) {
        this.f8795m = r22;
        if (r22 == true) goto L5;
    L7:
        boolean r23 = false;
    L8:
        this.f8794l = r23;
        return;
    L5:
        if (getContext().getApplicationInfo().targetSdkVersion >= 19) goto L7;
        r23 = true;
        goto L8
    }

    public void setShowingForActionMode(boolean r12) {
    }

    public void setUiOptions(int r12) {
    }

    @Override // o.InterfaceC1459n0
    public void setWindowCallback(Window.Callback r22) {
        k();
        ((r1) this.f8792e).f13911k = r22;
    }

    @Override // o.InterfaceC1459n0
    public void setWindowTitle(CharSequence r32) {
        k();
        r1 r02 = (r1) this.f8792e;
        if (r02.g == true) goto L10;
        r02.f13909h = r32;
        if ((r02.f13904b & 8) == 0) goto L11;
        Toolbar r12 = r02.f13903a;
        r12.setTitle(r32);
        if (r02.g == false) goto L12;
        N.i(r12.getRootView(), r32);
        return;
    L12:
        return;
    L11:
        return;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams r22) {
        return new C1438d(r22);
    }

    public void setIcon(Drawable r22) {
        k();
        r1 r02 = (r1) this.f8792e;
        r02.f13906d = r22;
        r02.c();
    }

    @Override // r1.InterfaceC1656n
    public final void d(int r12, int r22, int[] r32, int r42) {
    }
}
