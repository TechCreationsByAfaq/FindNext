package androidx.appcompat.widget;

import B3.RunnableC0078c;
import C.y;
import C2.f;
import S0.r;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import com.neartrack.familygps.R;
import h.AbstractC1133a;
import i.ViewOnClickListenerC1152a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import l0.C1278f;
import m.h;
import n.l;
import n.n;
import o.C1439d0;
import o.C1448i;
import o.C1474v;
import o.C1476w;
import o.InterfaceC1461o0;
import o.S0;
import o.k1;
import o.l1;
import o.m1;
import o.n1;
import o.o1;
import o.p1;
import o.q1;
import o.r1;
import o.y1;
import r1.N;
import s5.AbstractC1693g;

/* loaded from: classes.dex */
public class Toolbar extends ViewGroup {

    /* renamed from: A, reason: collision with root package name */
    public int f8874A;

    /* renamed from: B, reason: collision with root package name */
    public final int f8875B;

    /* renamed from: C, reason: collision with root package name */
    public CharSequence f8876C;

    /* renamed from: D, reason: collision with root package name */
    public CharSequence f8877D;

    /* renamed from: E, reason: collision with root package name */
    public ColorStateList f8878E;

    /* renamed from: F, reason: collision with root package name */
    public ColorStateList f8879F;

    /* renamed from: G, reason: collision with root package name */
    public boolean f8880G;

    /* renamed from: H, reason: collision with root package name */
    public boolean f8881H;

    /* renamed from: I, reason: collision with root package name */
    public final ArrayList f8882I;

    /* renamed from: J, reason: collision with root package name */
    public final ArrayList f8883J;

    /* renamed from: K, reason: collision with root package name */
    public final int[] f8884K;
    public final y L;
    public ArrayList M;
    public final y N;

    /* renamed from: O, reason: collision with root package name */
    public r1 f8885O;

    /* renamed from: P, reason: collision with root package name */
    public C1448i f8886P;

    /* renamed from: Q, reason: collision with root package name */
    public m1 f8887Q;

    /* renamed from: R, reason: collision with root package name */
    public boolean f8888R;

    /* renamed from: S, reason: collision with root package name */
    public OnBackInvokedCallback f8889S;

    /* renamed from: T, reason: collision with root package name */
    public OnBackInvokedDispatcher f8890T;

    /* renamed from: U, reason: collision with root package name */
    public boolean f8891U;

    /* renamed from: V, reason: collision with root package name */
    public final RunnableC0078c f8892V;

    /* renamed from: a, reason: collision with root package name */
    public ActionMenuView f8893a;

    /* renamed from: b, reason: collision with root package name */
    public C1439d0 f8894b;

    /* renamed from: c, reason: collision with root package name */
    public C1439d0 f8895c;

    /* renamed from: d, reason: collision with root package name */
    public C1474v f8896d;

    /* renamed from: e, reason: collision with root package name */
    public C1476w f8897e;

    /* renamed from: f, reason: collision with root package name */
    public final Drawable f8898f;

    /* renamed from: l, reason: collision with root package name */
    public final CharSequence f8899l;

    /* renamed from: m, reason: collision with root package name */
    public C1474v f8900m;

    /* renamed from: n, reason: collision with root package name */
    public View f8901n;

    /* renamed from: o, reason: collision with root package name */
    public Context f8902o;

    /* renamed from: p, reason: collision with root package name */
    public int f8903p;

    /* renamed from: q, reason: collision with root package name */
    public int f8904q;

    /* renamed from: r, reason: collision with root package name */
    public int f8905r;

    /* renamed from: s, reason: collision with root package name */
    public final int f8906s;

    /* renamed from: t, reason: collision with root package name */
    public final int f8907t;

    /* renamed from: u, reason: collision with root package name */
    public int f8908u;

    /* renamed from: v, reason: collision with root package name */
    public int f8909v;

    /* renamed from: w, reason: collision with root package name */
    public int f8910w;

    /* renamed from: x, reason: collision with root package name */
    public int f8911x;

    /* renamed from: y, reason: collision with root package name */
    public S0 f8912y;

    /* renamed from: z, reason: collision with root package name */
    public int f8913z;

    public Toolbar(Context r10, AttributeSet r11) {
        super(r10, r11, R.attr.toolbarStyle);
        this.f8875B = 8388627;
        this.f8882I = new ArrayList();
        this.f8883J = new ArrayList();
        this.f8884K = new int[2];
        this.L = new y(new k1(this, 1));
        this.M = new ArrayList();
        this.N = new y(this, 19);
        this.f8892V = new RunnableC0078c(this, 26);
        Context r02 = getContext();
        int[] r22 = AbstractC1133a.f12226x;
        C1278f r8 = C1278f.A(r02, r11, r22, R.attr.toolbarStyle);
        N.g(this, r10, r22, r11, (TypedArray) r8.f13046b, R.attr.toolbarStyle);
        TypedArray r102 = (TypedArray) r8.f13046b;
        this.f8904q = r102.getResourceId(28, 0);
        this.f8905r = r102.getResourceId(19, 0);
        this.f8875B = r102.getInteger(0, 8388627);
        this.f8906s = r102.getInteger(2, 48);
        int r112 = r102.getDimensionPixelOffset(22, 0);
        if (r102.hasValue(27) == false) goto L5;
        r112 = r102.getDimensionPixelOffset(27, r112);
    L5:
        this.f8911x = r112;
        this.f8910w = r112;
        this.f8909v = r112;
        this.f8908u = r112;
        int r113 = r102.getDimensionPixelOffset(25, -1);
        if (r113 < 0) goto L8;
        this.f8908u = r113;
    L8:
        int r114 = r102.getDimensionPixelOffset(24, -1);
        if (r114 < 0) goto L11;
        this.f8909v = r114;
    L11:
        int r115 = r102.getDimensionPixelOffset(26, -1);
        if (r115 < 0) goto L14;
        this.f8910w = r115;
    L14:
        int r116 = r102.getDimensionPixelOffset(23, -1);
        if (r116 < 0) goto L17;
        this.f8911x = r116;
    L17:
        this.f8907t = r102.getDimensionPixelSize(13, -1);
        int r117 = r102.getDimensionPixelOffset(9, Integer.MIN_VALUE);
        int r23 = r102.getDimensionPixelOffset(5, Integer.MIN_VALUE);
        int r32 = r102.getDimensionPixelSize(7, 0);
        int r42 = r102.getDimensionPixelSize(8, 0);
        d();
        S0 r52 = this.f8912y;
        r52.f13747h = false;
        if (r32 == Integer.MIN_VALUE) goto L20;
        r52.f13745e = r32;
        r52.f13741a = r32;
    L20:
        if (r42 == Integer.MIN_VALUE) goto L22;
        r52.f13746f = r42;
        r52.f13742b = r42;
    L22:
        if (r117 != Integer.MIN_VALUE) goto L24;
        if (r23 != Integer.MIN_VALUE) goto L24;
    L25:
        this.f8913z = r102.getDimensionPixelOffset(10, Integer.MIN_VALUE);
        this.f8874A = r102.getDimensionPixelOffset(6, Integer.MIN_VALUE);
        this.f8898f = r8.t(4);
        this.f8899l = r102.getText(3);
        CharSequence r118 = r102.getText(21);
        if (TextUtils.isEmpty(r118) == true) goto L28;
        setTitle(r118);
    L28:
        CharSequence r119 = r102.getText(18);
        if (TextUtils.isEmpty(r119) == true) goto L31;
        setSubtitle(r119);
    L31:
        this.f8902o = getContext();
        setPopupTheme(r102.getResourceId(17, 0));
        Drawable r1110 = r8.t(16);
        if (r1110 == null) goto L34;
        setNavigationIcon(r1110);
    L34:
        CharSequence r1111 = r102.getText(15);
        if (TextUtils.isEmpty(r1111) == true) goto L37;
        setNavigationContentDescription(r1111);
    L37:
        Drawable r1112 = r8.t(11);
        if (r1112 == null) goto L40;
        setLogo(r1112);
    L40:
        CharSequence r1113 = r102.getText(12);
        if (TextUtils.isEmpty(r1113) == true) goto L44;
        setLogoDescription(r1113);
    L44:
        if (r102.hasValue(29) == false) goto L47;
        setTitleTextColor(r8.p(29));
    L47:
        if (r102.hasValue(20) == false) goto L50;
        setSubtitleTextColor(r8.p(20));
    L50:
        if (r102.hasValue(14) == false) goto L52;
        int r103 = r102.getResourceId(14, 0);
        getMenuInflater().inflate(r103, getMenu());
    L52:
        r8.G();
        return;
    L24:
        r52.a(r117, r23);
        goto L25
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> r02 = new ArrayList();
        Menu r12 = getMenu();
        int r22 = 0;
    L4:
        if (r22 >= r12.size()) goto L6;
        r02.add(r12.getItem(r22));
        r22 = r22 + 1;
        goto L4
    L6:
        return r02;
    }

    private MenuInflater getMenuInflater() {
        return new h(getContext());
    }

    public static n1 h() {
        n1 r02 = new n1(-2, -2);
        r02.f13878b = 0;
        r02.f13877a = 8388627;
        return r02;
    }

    public static n1 i(ViewGroup.LayoutParams r22) {
        boolean r02 = r22 instanceof n1;
        if (r02 == false) goto L6;
        n1 r23 = (n1) r22;
        n1 r03 = new n1(r23);
        r03.f13878b = 0;
        r03.f13878b = r23.f13878b;
        return r03;
    L6:
        if (r02 == false) goto L10;
        n1 r04 = new n1((n1) r22);
        r04.f13878b = 0;
        return r04;
    L10:
        if ((r22 instanceof ViewGroup.MarginLayoutParams) == false) goto L13;
        ViewGroup.MarginLayoutParams r24 = (ViewGroup.MarginLayoutParams) r22;
        n1 r05 = new n1(r24);
        r05.f13878b = 0;
        ((ViewGroup.MarginLayoutParams) r05).leftMargin = r24.leftMargin;
        ((ViewGroup.MarginLayoutParams) r05).topMargin = r24.topMargin;
        ((ViewGroup.MarginLayoutParams) r05).rightMargin = r24.rightMargin;
        ((ViewGroup.MarginLayoutParams) r05).bottomMargin = r24.bottomMargin;
        return r05;
    L13:
        n1 r06 = new n1(r22);
        r06.f13878b = 0;
        return r06;
    }

    public static int l(View r12) {
        ViewGroup.MarginLayoutParams r13 = (ViewGroup.MarginLayoutParams) r12.getLayoutParams();
        int r02 = r13.getMarginStart();
        return r13.getMarginEnd() + r02;
    }

    public static int m(View r12) {
        ViewGroup.MarginLayoutParams r13 = (ViewGroup.MarginLayoutParams) r12.getLayoutParams();
        return r13.topMargin + r13.bottomMargin;
    }

    public final void a(int r7, ArrayList r8) {
        WeakHashMap r12 = N.f15274a;
        int r22 = 0;
        if (getLayoutDirection() != 1) goto L5;
        boolean r13 = true;
    L6:
        int r32 = getChildCount();
        int r72 = Gravity.getAbsoluteGravity(r7, getLayoutDirection());
        r8.clear();
        if (r13 == false) goto L18;
        int r33 = r32 - 1;
    L9:
        if (r33 < 0) goto L27;
        View r02 = getChildAt(r33);
        n1 r14 = (n1) r02.getLayoutParams();
        if (r14.f13878b != 0) goto L17;
        if (t(r02) == false) goto L17;
        if (j(r14.f13877a) != r72) goto L17;
        r8.add(r02);
    L17:
        r33 = r33 - 1;
        goto L9
    L27:
        return;
    L18:
        if (r22 >= r32) goto L38;
        View r15 = getChildAt(r22);
        n1 r42 = (n1) r15.getLayoutParams();
        if (r42.f13878b != 0) goto L26;
        if (t(r15) == false) goto L26;
        if (j(r42.f13877a) != r72) goto L26;
        r8.add(r15);
    L26:
        r22 = r22 + 1;
        goto L18
    L38:
        return;
    L5:
        r13 = false;
        goto L6
    }

    public final void b(View r32, boolean r42) {
        ViewGroup.LayoutParams r02 = r32.getLayoutParams();
        if (r02 != null) goto L6;
        n1 r03 = h();
    L9:
        r03.f13878b = 1;
        if (r42 == true) goto L12;
    L14:
        addView(r32, r03);
        return;
    L12:
        if (this.f8901n == null) goto L14;
        r32.setLayoutParams(r03);
        this.f8883J.add(r32);
        return;
    L6:
        if (checkLayoutParams(r02) == true) goto L8;
        r03 = i(r02);
        goto L9
    L8:
        r03 = (n1) r02;
        goto L9
    }

    public final void c() {
        if (this.f8900m != null) goto L6;
        C1474v r02 = new C1474v(getContext(), null, R.attr.toolbarNavigationButtonStyle);
        this.f8900m = r02;
        r02.setImageDrawable(this.f8898f);
        this.f8900m.setContentDescription(this.f8899l);
        n1 r03 = h();
        r03.f13877a = (this.f8906s & 112) | 8388611;
        r03.f13878b = 2;
        this.f8900m.setLayoutParams(r03);
        this.f8900m.setOnClickListener(new ViewOnClickListenerC1152a(this, 2));
        return;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams r22) {
        if (super.checkLayoutParams(r22) == true) goto L5;
    L7:
        return false;
    L5:
        if ((r22 instanceof n1) == false) goto L7;
        return true;
    }

    public final void d() {
        if (this.f8912y != null) goto L6;
        S0 r02 = new S0();
        r02.f13741a = 0;
        r02.f13742b = 0;
        r02.f13743c = Integer.MIN_VALUE;
        r02.f13744d = Integer.MIN_VALUE;
        r02.f13745e = 0;
        r02.f13746f = 0;
        r02.g = false;
        r02.f13747h = false;
        this.f8912y = r02;
        return;
    }

    public final void e() {
        f();
        ActionMenuView r02 = this.f8893a;
        if (r02.f8814u != null) goto L9;
        l r03 = (l) r02.getMenu();
        if (this.f8887Q != null) goto L7;
        this.f8887Q = new m1(this);
    L7:
        this.f8893a.setExpandedActionViewsExclusive(true);
        r03.b(this.f8887Q, this.f8902o);
        u();
        return;
    }

    public final void f() {
        if (this.f8893a != null) goto L6;
        ActionMenuView r02 = new ActionMenuView(getContext(), null);
        this.f8893a = r02;
        r02.setPopupTheme(this.f8903p);
        this.f8893a.setOnMenuItemClickListener(this.N);
        ActionMenuView r03 = this.f8893a;
        f r12 = new f(this, 21);
        r03.getClass();
        r03.f8819z = r12;
        n1 r04 = h();
        r04.f13877a = (this.f8906s & 112) | 8388613;
        this.f8893a.setLayoutParams(r04);
        b(this.f8893a, false);
        return;
    }

    public final void g() {
        if (this.f8896d != null) goto L6;
        this.f8896d = new C1474v(getContext(), null, R.attr.toolbarNavigationButtonStyle);
        n1 r02 = h();
        r02.f13877a = (this.f8906s & 112) | 8388611;
        this.f8896d.setLayoutParams(r02);
        return;
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return h();
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams r12) {
        return i(r12);
    }

    public CharSequence getCollapseContentDescription() {
        C1474v r02 = this.f8900m;
        if (r02 != null) goto L7;
        return null;
    L7:
        return r02.getContentDescription();
    }

    public Drawable getCollapseIcon() {
        C1474v r02 = this.f8900m;
        if (r02 != null) goto L7;
        return null;
    L7:
        return r02.getDrawable();
    }

    public int getContentInsetEnd() {
        S0 r02 = this.f8912y;
        if (r02 != null) goto L5;
        return 0;
    L5:
        if (r02.g == false) goto L11;
        return r02.f13741a;
    L11:
        return r02.f13742b;
    }

    public int getContentInsetEndWithActions() {
        int r02 = this.f8874A;
        if (r02 == Integer.MIN_VALUE) goto L6;
        return r02;
    L6:
        return getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        S0 r02 = this.f8912y;
        if (r02 != null) goto L7;
        return 0;
    L7:
        return r02.f13741a;
    }

    public int getContentInsetRight() {
        S0 r02 = this.f8912y;
        if (r02 != null) goto L7;
        return 0;
    L7:
        return r02.f13742b;
    }

    public int getContentInsetStart() {
        S0 r02 = this.f8912y;
        if (r02 != null) goto L5;
        return 0;
    L5:
        if (r02.g == false) goto L11;
        return r02.f13742b;
    L11:
        return r02.f13741a;
    }

    public int getContentInsetStartWithNavigation() {
        int r02 = this.f8913z;
        if (r02 == Integer.MIN_VALUE) goto L6;
        return r02;
    L6:
        return getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        ActionMenuView r02 = this.f8893a;
        if (r02 == null) goto L10;
        l r03 = r02.f8814u;
        if (r03 == null) goto L10;
        if (r03.hasVisibleItems() == false) goto L10;
        return Math.max(getContentInsetEnd(), Math.max(this.f8874A, 0));
    L10:
        return getContentInsetEnd();
    }

    public int getCurrentContentInsetLeft() {
        WeakHashMap r02 = N.f15274a;
        if (getLayoutDirection() != 1) goto L6;
        return getCurrentContentInsetEnd();
    L6:
        return getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        WeakHashMap r02 = N.f15274a;
        if (getLayoutDirection() != 1) goto L6;
        return getCurrentContentInsetStart();
    L6:
        return getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        if (getNavigationIcon() == null) goto L6;
        return Math.max(getContentInsetStart(), Math.max(this.f8913z, 0));
    L6:
        return getContentInsetStart();
    }

    public Drawable getLogo() {
        C1476w r02 = this.f8897e;
        if (r02 != null) goto L7;
        return null;
    L7:
        return r02.getDrawable();
    }

    public CharSequence getLogoDescription() {
        C1476w r02 = this.f8897e;
        if (r02 != null) goto L7;
        return null;
    L7:
        return r02.getContentDescription();
    }

    public Menu getMenu() {
        e();
        return this.f8893a.getMenu();
    }

    public View getNavButtonView() {
        return this.f8896d;
    }

    public CharSequence getNavigationContentDescription() {
        C1474v r02 = this.f8896d;
        if (r02 != null) goto L7;
        return null;
    L7:
        return r02.getContentDescription();
    }

    public Drawable getNavigationIcon() {
        C1474v r02 = this.f8896d;
        if (r02 != null) goto L7;
        return null;
    L7:
        return r02.getDrawable();
    }

    public C1448i getOuterActionMenuPresenter() {
        return this.f8886P;
    }

    public Drawable getOverflowIcon() {
        e();
        return this.f8893a.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.f8902o;
    }

    public int getPopupTheme() {
        return this.f8903p;
    }

    public CharSequence getSubtitle() {
        return this.f8877D;
    }

    public final TextView getSubtitleTextView() {
        return this.f8895c;
    }

    public CharSequence getTitle() {
        return this.f8876C;
    }

    public int getTitleMarginBottom() {
        return this.f8911x;
    }

    public int getTitleMarginEnd() {
        return this.f8909v;
    }

    public int getTitleMarginStart() {
        return this.f8908u;
    }

    public int getTitleMarginTop() {
        return this.f8910w;
    }

    public final TextView getTitleTextView() {
        return this.f8894b;
    }

    public InterfaceC1461o0 getWrapper() {
        if (this.f8885O != null) goto L79;
        r1 r02 = new r1();
        r02.f13914n = 0;
        r02.f13903a = this;
        r02.f13909h = getTitle();
        r02.f13910i = getSubtitle();
        if (r02.f13909h == null) goto L7;
        boolean r22 = true;
    L8:
        r02.g = r22;
        r02.f13908f = getNavigationIcon();
        String r6 = null;
        C1278f r23 = C1278f.A(getContext(), null, AbstractC1133a.f12205a, R.attr.actionBarStyle);
        r02.f13915o = r23.t(15);
        TypedArray r52 = (TypedArray) r23.f13046b;
        CharSequence r42 = r52.getText(27);
        if (TextUtils.isEmpty(r42) == true) goto L15;
        r02.g = true;
        r02.f13909h = r42;
        if ((r02.f13904b & 8) == 0) goto L15;
        Toolbar r32 = r02.f13903a;
        r32.setTitle(r42);
        if (r02.g == false) goto L15;
        N.i(r32.getRootView(), r42);
    L15:
        CharSequence r33 = r52.getText(25);
        if (TextUtils.isEmpty(r33) == true) goto L20;
        r02.f13910i = r33;
        if ((r02.f13904b & 8) == 0) goto L20;
        setSubtitle(r33);
    L20:
        Drawable r34 = r23.t(20);
        if (r34 == null) goto L23;
        r02.f13907e = r34;
        r02.c();
    L23:
        Drawable r35 = r23.t(17);
        if (r35 == null) goto L27;
        r02.f13906d = r35;
        r02.c();
    L27:
        if (r02.f13908f != null) goto L34;
        Drawable r36 = r02.f13915o;
        if (r36 == null) goto L34;
        r02.f13908f = r36;
        int r43 = r02.f13904b & 4;
        Toolbar r7 = r02.f13903a;
        if (r43 == 0) goto L33;
        r7.setNavigationIcon(r36);
        goto L34
    L33:
        r7.setNavigationIcon(null);
    L34:
        r02.a(r52.getInt(10, 0));
        int r37 = r52.getResourceId(9, 0);
        if (r37 == 0) goto L47;
        View r38 = LayoutInflater.from(getContext()).inflate(r37, this, false);
        View r44 = r02.f13905c;
        if (r44 != null) goto L39;
    L41:
        r02.f13905c = r38;
        if (r38 != null) goto L44;
    L46:
        r02.a(r02.f13904b | 16);
        goto L47
    L44:
        if ((r02.f13904b & 16) == 0) goto L46;
        addView(r38);
        goto L46
    L39:
        if ((r02.f13904b & 16) == 0) goto L41;
        removeView(r44);
    L47:
        int r39 = r52.getLayoutDimension(13, 0);
        if (r39 <= 0) goto L50;
        ViewGroup.LayoutParams r45 = getLayoutParams();
        r45.height = r39;
        setLayoutParams(r45);
    L50:
        int r310 = r52.getDimensionPixelOffset(7, -1);
        int r46 = r52.getDimensionPixelOffset(3, -1);
        if (r310 >= 0) goto L53;
        if (r46 >= 0) goto L53;
    L54:
        int r311 = r52.getResourceId(28, 0);
        if (r311 == 0) goto L59;
        Context r47 = getContext();
        this.f8904q = r311;
        C1439d0 r72 = this.f8894b;
        if (r72 == null) goto L59;
        r72.setTextAppearance(r47, r311);
    L59:
        int r312 = r52.getResourceId(26, 0);
        if (r312 == 0) goto L64;
        Context r48 = getContext();
        this.f8905r = r312;
        C1439d0 r73 = this.f8895c;
        if (r73 == null) goto L64;
        r73.setTextAppearance(r48, r312);
    L64:
        int r12 = r52.getResourceId(22, 0);
        if (r12 == 0) goto L67;
        setPopupTheme(r12);
    L67:
        r23.G();
        if (R.string.abc_action_bar_up_description == r02.f13914n) goto L77;
        r02.f13914n = R.string.abc_action_bar_up_description;
        if (TextUtils.isEmpty(getNavigationContentDescription()) == false) goto L77;
        int r13 = r02.f13914n;
        if (r13 == 0) goto L76;
        r6 = getContext().getString(r13);
    L76:
        r02.j = r6;
        r02.b();
    L77:
        r02.j = getNavigationContentDescription();
        setNavigationOnClickListener(new q1(r02));
        this.f8885O = r02;
    L53:
        int r313 = Math.max(r310, 0);
        int r49 = Math.max(r46, 0);
        d();
        this.f8912y.a(r313, r49);
        goto L54
    L7:
        r22 = false;
    L79:
        return this.f8885O;
    }

    public final int j(int r52) {
        WeakHashMap r02 = N.f15274a;
        int r03 = getLayoutDirection();
        int r53 = Gravity.getAbsoluteGravity(r52, r03) & 7;
        if (r53 != 1) goto L5;
    L11:
        return r53;
    L5:
        if (r53 == 3) goto L11;
        if (r53 == 5) goto L11;
        if (r03 == 1) goto L10;
        return 3;
    L10:
        return 5;
    }

    public final int k(View r7, int r8) {
        n1 r02 = (n1) r7.getLayoutParams();
        int r72 = r7.getMeasuredHeight();
        if (r8 <= 0) goto L5;
        int r82 = (r72 - r8) / 2;
    L6:
        int r22 = r02.f13877a & 112;
        if (r22 == 16) goto L11;
        if (r22 == 48) goto L11;
        if (r22 == 80) goto L11;
        r22 = this.f8875B & 112;
    L11:
        if (r22 == 48) goto L24;
        if (r22 == 80) goto L22;
        int r83 = getPaddingTop();
        int r23 = getPaddingBottom();
        int r32 = getHeight();
        int r42 = (((r32 - r83) - r23) - r72) / 2;
        int r52 = ((ViewGroup.MarginLayoutParams) r02).topMargin;
        if (r42 >= r52) goto L16;
        r42 = r52;
    L20:
        return r83 + r42;
    L16:
        int r33 = (((r32 - r23) - r72) - r42) - r83;
        int r73 = ((ViewGroup.MarginLayoutParams) r02).bottomMargin;
        if (r33 >= r73) goto L20;
        r42 = Math.max(0, r42 - (r73 - r33));
        goto L20
    L22:
        return (((getHeight() - getPaddingBottom()) - r72) - ((ViewGroup.MarginLayoutParams) r02).bottomMargin) - r82;
    L24:
        return getPaddingTop() - r82;
    L5:
        r82 = 0;
        goto L6
    }

    public final void n() {
        Iterator r02 = this.M.iterator();
    L4:
        if (r02.hasNext() == false) goto L6;
        MenuItem r12 = (MenuItem) r02.next();
        getMenu().removeItem(r12.getItemId());
        goto L4
    L6:
        getMenu();
        ArrayList<MenuItem> r03 = getCurrentMenuItems();
        getMenuInflater();
        Iterator r13 = ((CopyOnWriteArrayList) this.L.f877b).iterator();
        if (r13.hasNext() == true) goto L11;
        ArrayList<MenuItem> r14 = getCurrentMenuItems();
        r14.removeAll(r03);
        this.M = r14;
        return;
    L11:
        throw r.o(r13);
    }

    public final boolean o(View r22) {
        if (r22.getParent() != this) goto L5;
    L8:
        return true;
    L5:
        if (this.f8883J.contains(r22) == true) goto L8;
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        u();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f8892V);
        u();
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent r6) {
        int r02 = r6.getActionMasked();
        if (r02 != 9) goto L6;
        this.f8881H = false;
    L6:
        if (this.f8881H == true) goto L12;
        boolean r62 = super.onHoverEvent(r6);
        if (r02 != 9) goto L12;
        if (r62 == true) goto L12;
        this.f8881H = true;
    L12:
        if (r02 != 10) goto L14;
    L15:
        this.f8881H = false;
    L16:
        return true;
    L14:
        if (r02 != 3) goto L16;
        goto L15
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r19, int r20, int r21, int r22, int r23) {
        WeakHashMap r24 = N.f15274a;
        if (getLayoutDirection() != 1) goto L5;
        boolean r25 = true;
    L6:
        int r42 = getWidth();
        int r52 = getHeight();
        int r6 = getPaddingLeft();
        int r7 = getPaddingRight();
        int r8 = getPaddingTop();
        int r9 = getPaddingBottom();
        int r10 = r42 - r7;
        int[] r11 = this.f8884K;
        r11[1] = 0;
        r11[0] = 0;
        int r12 = getMinimumHeight();
        if (r12 < 0) goto L9;
        int r122 = Math.min(r12, r23 - r21);
    L11:
        if (t(this.f8896d) == false) goto L16;
        if (r25 == false) goto L14;
        int r14 = q(this.f8896d, r10, r122, r11);
        int r13 = r6;
    L18:
        if (t(this.f8900m) == false) goto L23;
        if (r25 == false) goto L21;
        r14 = q(this.f8900m, r14, r122, r11);
        goto L23
    L21:
        r13 = p(this.f8900m, r13, r122, r11);
    L23:
        if (t(this.f8893a) == false) goto L27;
        if (r25 == false) goto L26;
        r13 = p(this.f8893a, r13, r122, r11);
        goto L27
    L26:
        r14 = q(this.f8893a, r14, r122, r11);
    L27:
        int r15 = getCurrentContentInsetLeft();
        int r16 = getCurrentContentInsetRight();
        r11[0] = Math.max(0, r15 - r13);
        r11[1] = Math.max(0, r16 - (r10 - r14));
        int r17 = Math.max(r13, r15);
        int r102 = Math.min(r14, r10 - r16);
        if (t(this.f8901n) == false) goto L33;
        if (r25 == false) goto L31;
        r102 = q(this.f8901n, r102, r122, r11);
        goto L33
    L31:
        r17 = p(this.f8901n, r17, r122, r11);
    L33:
        if (t(this.f8897e) == false) goto L37;
        if (r25 == false) goto L36;
        r102 = q(this.f8897e, r102, r122, r11);
        goto L37
    L36:
        r17 = p(this.f8897e, r17, r122, r11);
    L37:
        boolean r132 = t(this.f8894b);
        boolean r142 = t(this.f8895c);
        if (r132 == false) goto L40;
        n1 r152 = (n1) this.f8894b.getLayoutParams();
        int r222 = r7;
        int r32 = ((ViewGroup.MarginLayoutParams) r152).bottomMargin + (this.f8894b.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) r152).topMargin);
    L41:
        if (r142 == false) goto L43;
        n1 r72 = (n1) this.f8895c.getLayoutParams();
        int r162 = r42;
        r32 = r32 + ((this.f8895c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) r72).topMargin) + ((ViewGroup.MarginLayoutParams) r72).bottomMargin);
    L44:
        if (r132 == true) goto L48;
        if (r142 == true) goto L48;
        int r172 = r6;
        int r212 = r122;
    L105:
        ArrayList r26 = this.f8882I;
        a(3, r26);
        int r33 = r26.size();
        int r43 = r17;
        int r18 = 0;
    L106:
        if (r18 >= r33) goto L108;
        r43 = p((View) r26.get(r18), r43, r212, r11);
        r18 = r18 + 1;
        goto L106
    L108:
        int r123 = r212;
        a(5, r26);
        int r110 = r26.size();
        int r34 = 0;
    L109:
        if (r34 >= r110) goto L111;
        r102 = q((View) r26.get(r34), r102, r123, r11);
        r34 = r34 + 1;
        goto L109
    L111:
        a(1, r26);
        int r35 = r11[0];
        int r111 = r11[1];
        int r53 = r26.size();
        int r62 = r111;
        int r73 = r35;
        int r112 = 0;
        int r36 = 0;
    L112:
        if (r112 >= r53) goto L114;
        View r82 = (View) r26.get(r112);
        n1 r92 = (n1) r82.getLayoutParams();
        int r133 = ((ViewGroup.MarginLayoutParams) r92).leftMargin - r73;
        int r74 = ((ViewGroup.MarginLayoutParams) r92).rightMargin - r62;
        int r93 = Math.max(0, r133);
        int r143 = Math.max(0, r74);
        int r134 = Math.max(0, -r133);
        int r75 = Math.max(0, -r74);
        r36 = r36 + ((r82.getMeasuredWidth() + r93) + r143);
        r112 = r112 + 1;
        r62 = r75;
        r73 = r134;
        goto L112
    L114:
        int r113 = ((((r162 - r172) - r222) / 2) + r172) - (r36 / 2);
        int r37 = r36 + r113;
        if (r113 < r43) goto L120;
        if (r37 <= r102) goto L119;
        r43 = r113 - (r37 - r102);
        goto L120
    L119:
        r43 = r113;
    L120:
        int r114 = r26.size();
        int r38 = 0;
    L121:
        if (r38 >= r114) goto L123;
        r43 = p((View) r26.get(r38), r43, r123, r11);
        r38 = r38 + 1;
        goto L121
    L123:
        r26.clear();
        return;
    L48:
        if (r132 == false) goto L50;
        C1439d0 r44 = this.f8894b;
    L51:
        if (r142 == false) goto L53;
        C1439d0 r76 = this.f8895c;
    L54:
        n1 r45 = (n1) r44.getLayoutParams();
        n1 r77 = (n1) r76.getLayoutParams();
        if (r132 == true) goto L57;
    L58:
        if (r142 == true) goto L60;
    L62:
        r172 = r6;
        boolean r153 = false;
    L63:
        int r63 = this.f8875B & 112;
        r212 = r122;
        if (r63 != 48) goto L66;
        int r232 = r17;
        int r83 = (getPaddingTop() + ((ViewGroup.MarginLayoutParams) r45).topMargin) + this.f8910w;
    L76:
        if (r25 == false) goto L91;
        if (r153 == false) goto L80;
        int r115 = this.f8908u;
    L81:
        int r116 = r115 - r11[1];
        r102 = r102 - Math.max(0, r116);
        r11[1] = Math.max(0, -r116);
        if (r132 == false) goto L84;
        n1 r117 = (n1) this.f8894b.getLayoutParams();
        int r27 = r102 - this.f8894b.getMeasuredWidth();
        int r39 = this.f8894b.getMeasuredHeight() + r83;
        this.f8894b.layout(r27, r83, r102, r39);
        int r28 = r27 - this.f8909v;
        r83 = r39 + ((ViewGroup.MarginLayoutParams) r117).bottomMargin;
    L85:
        if (r142 == false) goto L87;
        int r84 = r83 + ((ViewGroup.MarginLayoutParams) ((n1) this.f8895c.getLayoutParams())).topMargin;
        this.f8895c.layout(r102 - this.f8895c.getMeasuredWidth(), r84, r102, this.f8895c.getMeasuredHeight() + r84);
        int r118 = r102 - this.f8909v;
    L88:
        if (r153 == false) goto L90;
        r102 = Math.min(r28, r118);
    L90:
        r17 = r232;
        goto L105
    L87:
        r118 = r102;
        goto L88
    L84:
        r28 = r102;
        goto L85
    L80:
        r115 = 0;
        goto L81
    L91:
        if (r153 == false) goto L94;
        int r119 = this.f8908u;
    L95:
        int r120 = r119 - r11[0];
        int r310 = Math.max(0, r120) + r232;
        r11[0] = Math.max(0, -r120);
        if (r132 == false) goto L98;
        n1 r121 = (n1) this.f8894b.getLayoutParams();
        int r29 = this.f8894b.getMeasuredWidth() + r310;
        int r46 = this.f8894b.getMeasuredHeight() + r83;
        this.f8894b.layout(r310, r83, r29, r46);
        int r210 = r29 + this.f8909v;
        r83 = r46 + ((ViewGroup.MarginLayoutParams) r121).bottomMargin;
    L99:
        if (r142 == false) goto L101;
        int r85 = r83 + ((ViewGroup.MarginLayoutParams) ((n1) this.f8895c.getLayoutParams())).topMargin;
        int r124 = this.f8895c.getMeasuredWidth() + r310;
        this.f8895c.layout(r310, r85, r124, this.f8895c.getMeasuredHeight() + r85);
        int r125 = r124 + this.f8909v;
    L102:
        if (r153 == false) goto L104;
        r17 = Math.max(r210, r125);
        goto L105
    L104:
        r17 = r310;
        goto L105
    L101:
        r125 = r310;
        goto L102
    L98:
        r210 = r310;
        goto L99
    L94:
        r119 = 0;
        goto L95
    L66:
        if (r63 == 80) goto L74;
        int r64 = (((r52 - r8) - r9) - r32) / 2;
        r232 = r17;
        int r126 = ((ViewGroup.MarginLayoutParams) r45).topMargin + this.f8910w;
        if (r64 >= r126) goto L70;
        r64 = r126;
    L73:
        r83 = r8 + r64;
        goto L76
    L70:
        int r54 = (((r52 - r9) - r32) - r64) - r8;
        int r127 = ((ViewGroup.MarginLayoutParams) r45).bottomMargin;
        int r311 = this.f8911x;
        if (r54 >= (r127 + r311)) goto L73;
        r64 = Math.max(0, r64 - ((((ViewGroup.MarginLayoutParams) r77).bottomMargin + r311) - r54));
        goto L73
    L74:
        r232 = r17;
        r83 = (((r52 - r9) - ((ViewGroup.MarginLayoutParams) r77).bottomMargin) - this.f8911x) - r32;
        goto L76
    L60:
        if (this.f8895c.getMeasuredWidth() <= 0) goto L62;
    L61:
        r172 = r6;
        r153 = true;
        goto L63
    L57:
        if (this.f8894b.getMeasuredWidth() > 0) goto L61;
    L53:
        r76 = this.f8894b;
        goto L54
    L50:
        r44 = this.f8895c;
        goto L51
    L43:
        r162 = r42;
        goto L44
    L40:
        r222 = r7;
        r32 = 0;
        goto L41
    L14:
        r13 = p(this.f8896d, r6, r122, r11);
    L15:
        r14 = r10;
        goto L18
    L16:
        r13 = r6;
        goto L15
    L9:
        r122 = 0;
        goto L11
    L5:
        r25 = false;
        goto L6
    }

    @Override // android.view.View
    public final void onMeasure(int r17, int r18) {
        boolean r6 = y1.a(this);
        int r8 = !r6 ? 1 : 0;
        int r9 = 0;
        if (t(this.f8896d) == false) goto L5;
        s(this.f8896d, r17, 0, r18, this.f8907t);
        int r12 = l(this.f8896d) + this.f8896d.getMeasuredWidth();
        int r11 = Math.max(0, m(this.f8896d) + this.f8896d.getMeasuredHeight());
        int r122 = View.combineMeasuredStates(0, this.f8896d.getMeasuredState());
    L7:
        if (t(this.f8900m) == false) goto L9;
        s(this.f8900m, r17, 0, r18, this.f8907t);
        r12 = l(this.f8900m) + this.f8900m.getMeasuredWidth();
        r11 = Math.max(r11, m(this.f8900m) + this.f8900m.getMeasuredHeight());
        r122 = View.combineMeasuredStates(r122, this.f8900m.getMeasuredState());
    L9:
        int r02 = getCurrentContentInsetStart();
        int r10 = Math.max(r02, r12);
        int r03 = Math.max(0, r02 - r12);
        int[] r13 = this.f8884K;
        r13[r6 ? 1 : 0] = r03;
        if (t(this.f8893a) == false) goto L12;
        s(this.f8893a, r17, r10, r18, this.f8907t);
        int r14 = l(this.f8893a) + this.f8893a.getMeasuredWidth();
        r11 = Math.max(r11, m(this.f8893a) + this.f8893a.getMeasuredHeight());
        r122 = View.combineMeasuredStates(r122, this.f8893a.getMeasuredState());
    L13:
        int r04 = getCurrentContentInsetEnd();
        int r102 = r10 + Math.max(r04, r14);
        r13[r8] = Math.max(0, r04 - r14);
        if (t(this.f8901n) == false) goto L17;
        r102 = r102 + r(this.f8901n, r17, r102, r18, 0, r13);
        r11 = Math.max(r11, m(this.f8901n) + this.f8901n.getMeasuredHeight());
        r122 = View.combineMeasuredStates(r122, this.f8901n.getMeasuredState());
    L17:
        if (t(this.f8897e) == false) goto L19;
        r102 = r102 + r(this.f8897e, r17, r102, r18, 0, r13);
        r11 = Math.max(r11, m(this.f8897e) + this.f8897e.getMeasuredHeight());
        r122 = View.combineMeasuredStates(r122, this.f8897e.getMeasuredState());
    L19:
        int r82 = getChildCount();
        int r142 = 0;
    L20:
        if (r142 >= r82) goto L28;
        View r15 = getChildAt(r142);
        if (((n1) r15.getLayoutParams()).f13878b != 0) goto L27;
        if (t(r15) == false) goto L27;
        r102 = r102 + r(r15, r17, r102, r18, 0, r13);
        r11 = Math.max(r11, m(r15) + r15.getMeasuredHeight());
        r122 = View.combineMeasuredStates(r122, r15.getMeasuredState());
    L27:
        r142 = r142 + 1;
        goto L20
    L28:
        int r83 = this.f8910w + this.f8911x;
        int r143 = this.f8908u + this.f8909v;
        if (t(this.f8894b) == false) goto L31;
        r(this.f8894b, r17, r102 + r143, r18, r83, r13);
        int r16 = l(this.f8894b) + this.f8894b.getMeasuredWidth();
        int r152 = m(this.f8894b) + this.f8894b.getMeasuredHeight();
        int r62 = View.combineMeasuredStates(r122, this.f8894b.getMeasuredState());
        int r123 = r16;
    L33:
        if (t(this.f8895c) == false) goto L36;
        r123 = Math.max(r123, r(this.f8895c, r17, r102 + r143, r18, r152 + r83, r13));
        r152 = r152 + (m(this.f8895c) + this.f8895c.getMeasuredHeight());
        r62 = View.combineMeasuredStates(r62, this.f8895c.getMeasuredState());
    L36:
        int r05 = Math.max(r11, r152);
        int r22 = getPaddingRight() + getPaddingLeft();
        int r32 = (getPaddingBottom() + getPaddingTop()) + r05;
        int r06 = View.resolveSizeAndState(Math.max(r22 + (r102 + r123), getSuggestedMinimumWidth()), r17, (-16777216) & r62);
        int r19 = View.resolveSizeAndState(Math.max(r32, getSuggestedMinimumHeight()), r18, r62 << 16);
        if (this.f8888R == false) goto L47;
        int r23 = getChildCount();
        int r33 = 0;
    L40:
        if (r33 >= r23) goto L49;
        View r42 = getChildAt(r33);
        if (t(r42) == false) goto L48;
        if (r42.getMeasuredWidth() <= 0) goto L48;
        if (r42.getMeasuredHeight() > 0) goto L47;
    L48:
        r33 = r33 + 1;
    L49:
        setMeasuredDimension(r06, r9);
        return;
    L47:
        r9 = r19;
        goto L49
    L31:
        r152 = 0;
        r62 = r122;
        r123 = 0;
        goto L33
    L12:
        r14 = 0;
        goto L13
    L5:
        r12 = 0;
        r11 = 0;
        r122 = 0;
        goto L7
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable r42) {
        if ((r42 instanceof p1) == true) goto L6;
        super.onRestoreInstanceState(r42);
        return;
    L6:
        p1 r43 = (p1) r42;
        super.onRestoreInstanceState(r43.f891a);
        ActionMenuView r02 = this.f8893a;
        if (r02 == null) goto L9;
        l r03 = r02.f8814u;
    L10:
        int r12 = r43.f13888c;
        if (r12 == 0) goto L19;
        if (this.f8887Q == null) goto L19;
        if (r03 == null) goto L19;
        MenuItem r04 = r03.findItem(r12);
        if (r04 == null) goto L19;
        r04.expandActionView();
    L19:
        if (r43.f13889d == false) goto L22;
        RunnableC0078c r44 = this.f8892V;
        removeCallbacks(r44);
        post(r44);
        return;
    L22:
        return;
    L9:
        r03 = null;
        goto L10
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int r32) {
        super.onRtlPropertiesChanged(r32);
        d();
        S0 r02 = this.f8912y;
        boolean r12 = true;
        if (r32 == 1) goto L7;
        r12 = false;
    L7:
        if (r12 == r02.g) goto L35;
        r02.g = r12;
        if (r02.f13747h == true) goto L12;
        r02.f13741a = r02.f13745e;
        r02.f13742b = r02.f13746f;
        return;
    L12:
        if (r12 == false) goto L22;
        int r13 = r02.f13744d;
        if (r13 != Integer.MIN_VALUE) goto L17;
        r13 = r02.f13745e;
    L17:
        r02.f13741a = r13;
        int r14 = r02.f13743c;
        if (r14 != Integer.MIN_VALUE) goto L21;
        r14 = r02.f13746f;
    L21:
        r02.f13742b = r14;
        return;
    L22:
        int r15 = r02.f13743c;
        if (r15 != Integer.MIN_VALUE) goto L26;
        r15 = r02.f13745e;
    L26:
        r02.f13741a = r15;
        int r16 = r02.f13744d;
        if (r16 != Integer.MIN_VALUE) goto L30;
        r16 = r02.f13746f;
    L30:
        r02.f13742b = r16;
        return;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        p1 r02 = new p1(super.onSaveInstanceState());
        m1 r12 = this.f8887Q;
        if (r12 == null) goto L7;
        n r13 = r12.f13869b;
        if (r13 == null) goto L7;
        r02.f13888c = r13.f13548a;
    L7:
        ActionMenuView r14 = this.f8893a;
        if (r14 == null) goto L14;
        C1448i r15 = r14.f8818y;
        if (r15 == null) goto L14;
        if (r15.e() == false) goto L14;
        boolean r16 = true;
    L15:
        r02.f13889d = r16;
        return r02;
    L14:
        r16 = false;
        goto L15
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent r52) {
        int r02 = r52.getActionMasked();
        if (r02 != 0) goto L6;
        this.f8880G = false;
    L6:
        if (this.f8880G == true) goto L11;
        boolean r53 = super.onTouchEvent(r52);
        if (r02 != 0) goto L11;
        if (r53 == true) goto L11;
        this.f8880G = true;
    L11:
        if (r02 != 1) goto L13;
    L14:
        this.f8880G = false;
    L15:
        return true;
    L13:
        if (r02 != 3) goto L15;
        goto L14
    }

    public final int p(View r52, int r6, int r7, int[] r8) {
        n1 r02 = (n1) r52.getLayoutParams();
        int r12 = ((ViewGroup.MarginLayoutParams) r02).leftMargin - r8[0];
        int r32 = Math.max(0, r12) + r6;
        r8[0] = Math.max(0, -r12);
        int r62 = k(r52, r7);
        int r72 = r52.getMeasuredWidth();
        r52.layout(r32, r62, r32 + r72, r52.getMeasuredHeight() + r62);
        return (r72 + ((ViewGroup.MarginLayoutParams) r02).rightMargin) + r32;
    }

    public final int q(View r6, int r7, int r8, int[] r9) {
        n1 r02 = (n1) r6.getLayoutParams();
        int r12 = ((ViewGroup.MarginLayoutParams) r02).rightMargin - r9[1];
        int r72 = r7 - Math.max(0, r12);
        r9[1] = Math.max(0, -r12);
        int r82 = k(r6, r8);
        int r92 = r6.getMeasuredWidth();
        r6.layout(r72 - r92, r82, r72, r6.getMeasuredHeight() + r82);
        return r72 - (r92 + ((ViewGroup.MarginLayoutParams) r02).leftMargin);
    }

    public final int r(View r8, int r9, int r10, int r11, int r12, int[] r13) {
        ViewGroup.MarginLayoutParams r02 = (ViewGroup.MarginLayoutParams) r8.getLayoutParams();
        int r14 = r02.leftMargin - r13[0];
        int r32 = r02.rightMargin - r13[1];
        int r52 = Math.max(0, r14);
        int r6 = Math.max(0, r32) + r52;
        r13[0] = Math.max(0, -r14);
        r13[1] = Math.max(0, -r32);
        int r132 = getPaddingLeft();
        int r92 = ViewGroup.getChildMeasureSpec(r9, ((getPaddingRight() + r132) + r6) + r10, r02.width);
        int r102 = getPaddingTop();
        r8.measure(r92, ViewGroup.getChildMeasureSpec(r11, (((getPaddingBottom() + r102) + r02.topMargin) + r02.bottomMargin) + r12, r02.height));
        return r8.getMeasuredWidth() + r6;
    }

    public final void s(View r42, int r52, int r6, int r7, int r8) {
        ViewGroup.MarginLayoutParams r02 = (ViewGroup.MarginLayoutParams) r42.getLayoutParams();
        int r12 = getPaddingLeft();
        int r53 = ViewGroup.getChildMeasureSpec(r52, (((getPaddingRight() + r12) + r02.leftMargin) + r02.rightMargin) + r6, r02.width);
        int r62 = getPaddingTop();
        int r63 = ViewGroup.getChildMeasureSpec(r7, ((getPaddingBottom() + r62) + r02.topMargin) + r02.bottomMargin, r02.height);
        int r72 = View.MeasureSpec.getMode(r63);
        if (r72 == 1073741824) goto L8;
        if (r8 < 0) goto L8;
        if (r72 == 0) goto L7;
        r8 = Math.min(View.MeasureSpec.getSize(r63), r8);
    L7:
        r63 = View.MeasureSpec.makeMeasureSpec(r8, 1073741824);
    L8:
        r42.measure(r53, r63);
    }

    public void setBackInvokedCallbackEnabled(boolean r22) {
        if (this.f8891U == r22) goto L6;
        this.f8891U = r22;
        u();
        return;
    }

    public void setCollapseContentDescription(int r22) {
        if (r22 == 0) goto L4;
        CharSequence r23 = getContext().getText(r22);
    L5:
        setCollapseContentDescription(r23);
        return;
    L4:
        r23 = null;
        goto L5
    }

    public void setCollapseIcon(int r22) {
        setCollapseIcon(AbstractC1693g.C(getContext(), r22));
    }

    public void setCollapsible(boolean r12) {
        this.f8888R = r12;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int r22) {
        if (r22 >= 0) goto L5;
        r22 = Integer.MIN_VALUE;
    L5:
        if (r22 == this.f8874A) goto L10;
        this.f8874A = r22;
        if (getNavigationIcon() == null) goto L11;
        requestLayout();
        return;
    L11:
        return;
    }

    public void setContentInsetStartWithNavigation(int r22) {
        if (r22 >= 0) goto L5;
        r22 = Integer.MIN_VALUE;
    L5:
        if (r22 == this.f8913z) goto L10;
        this.f8913z = r22;
        if (getNavigationIcon() == null) goto L11;
        requestLayout();
        return;
    L11:
        return;
    }

    public void setLogo(int r22) {
        setLogo(AbstractC1693g.C(getContext(), r22));
    }

    public void setLogoDescription(int r22) {
        setLogoDescription(getContext().getText(r22));
    }

    public void setNavigationContentDescription(int r22) {
        if (r22 == 0) goto L4;
        CharSequence r23 = getContext().getText(r22);
    L5:
        setNavigationContentDescription(r23);
        return;
    L4:
        r23 = null;
        goto L5
    }

    public void setNavigationIcon(int r22) {
        setNavigationIcon(AbstractC1693g.C(getContext(), r22));
    }

    public void setNavigationOnClickListener(View.OnClickListener r22) {
        g();
        this.f8896d.setOnClickListener(r22);
    }

    public void setOverflowIcon(Drawable r22) {
        e();
        this.f8893a.setOverflowIcon(r22);
    }

    public void setPopupTheme(int r32) {
        if (this.f8903p == r32) goto L9;
        this.f8903p = r32;
        if (r32 != 0) goto L7;
        this.f8902o = getContext();
        return;
    L7:
        this.f8902o = new ContextThemeWrapper(getContext(), r32);
        return;
    }

    public void setSubtitle(int r22) {
        setSubtitle(getContext().getText(r22));
    }

    public void setSubtitleTextColor(int r12) {
        setSubtitleTextColor(ColorStateList.valueOf(r12));
    }

    public void setTitle(int r22) {
        setTitle(getContext().getText(r22));
    }

    public void setTitleMarginBottom(int r12) {
        this.f8911x = r12;
        requestLayout();
    }

    public void setTitleMarginEnd(int r12) {
        this.f8909v = r12;
        requestLayout();
    }

    public void setTitleMarginStart(int r12) {
        this.f8908u = r12;
        requestLayout();
    }

    public void setTitleMarginTop(int r12) {
        this.f8910w = r12;
        requestLayout();
    }

    public void setTitleTextColor(int r12) {
        setTitleTextColor(ColorStateList.valueOf(r12));
    }

    public final boolean t(View r22) {
        if (r22 != null) goto L4;
    L8:
        return false;
    L4:
        if (r22.getParent() != this) goto L8;
        if (r22.getVisibility() == 8) goto L8;
        return true;
    }

    public final void u() {
        int r02 = 0;
        if (Build.VERSION.SDK_INT < 33) goto L27;
        OnBackInvokedDispatcher r12 = l1.a(this);
        m1 r22 = this.f8887Q;
        if (r22 != null) goto L7;
    L14:
        boolean r23 = false;
    L15:
        if (r23 == true) goto L17;
    L22:
        if (r23 == true) goto L29;
        OnBackInvokedDispatcher r03 = this.f8890T;
        if (r03 == null) goto L30;
        l1.d(r03, this.f8889S);
        this.f8890T = null;
        return;
    L30:
        return;
    L29:
        return;
    L17:
        if (this.f8890T != null) goto L22;
        if (this.f8889S != null) goto L21;
        this.f8889S = l1.b(new k1(this, r02));
    L21:
        l1.c(r12, this.f8889S);
        this.f8890T = r12;
        return;
    L7:
        if (r22.f13869b == null) goto L14;
        if (r12 == null) goto L14;
        WeakHashMap r24 = N.f15274a;
        if (isAttachedToWindow() == false) goto L14;
        if (this.f8891U == false) goto L14;
        r23 = true;
        goto L15
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet r52) {
        Context r12 = getContext();
        n1 r02 = new n1(r12, r52);
        r02.f13877a = 0;
        TypedArray r53 = r12.obtainStyledAttributes(r52, AbstractC1133a.f12206b);
        r02.f13877a = r53.getInt(0, 0);
        r53.recycle();
        r02.f13878b = 0;
        return r02;
    }

    public void setCollapseContentDescription(CharSequence r22) {
        if (TextUtils.isEmpty(r22) == true) goto L5;
        c();
    L5:
        C1474v r02 = this.f8900m;
        if (r02 == null) goto L9;
        r02.setContentDescription(r22);
        return;
    }

    public void setCollapseIcon(Drawable r22) {
        if (r22 == null) goto L4;
        c();
        this.f8900m.setImageDrawable(r22);
        return;
    L4:
        C1474v r23 = this.f8900m;
        if (r23 == null) goto L9;
        r23.setImageDrawable(this.f8898f);
        return;
    }

    public void setLogo(Drawable r32) {
        if (r32 != null) goto L4;
        C1476w r02 = this.f8897e;
        if (r02 != null) goto L12;
    L14:
        C1476w r03 = this.f8897e;
        if (r03 == null) goto L18;
        r03.setImageDrawable(r32);
        return;
    L18:
        return;
    L12:
        if (o(r02) == false) goto L14;
        removeView(this.f8897e);
        this.f8883J.remove(this.f8897e);
        goto L14
    L4:
        if (this.f8897e != null) goto L7;
        this.f8897e = new C1476w(getContext());
    L7:
        if (o(this.f8897e) == true) goto L14;
        b(this.f8897e, true);
        goto L14
    }

    public void setLogoDescription(CharSequence r32) {
        if (TextUtils.isEmpty(r32) == false) goto L5;
    L7:
        C1476w r02 = this.f8897e;
        if (r02 == null) goto L11;
        r02.setContentDescription(r32);
        return;
    L11:
        return;
    L5:
        if (this.f8897e != null) goto L7;
        this.f8897e = new C1476w(getContext());
        goto L7
    }

    public void setNavigationContentDescription(CharSequence r22) {
        if (TextUtils.isEmpty(r22) == true) goto L5;
        g();
    L5:
        C1474v r02 = this.f8896d;
        if (r02 == null) goto L9;
        r02.setContentDescription(r22);
        AbstractC1693g.P(this.f8896d, r22);
        return;
    }

    public void setNavigationIcon(Drawable r32) {
        if (r32 == null) goto L6;
        g();
        if (o(this.f8896d) == true) goto L11;
        b(this.f8896d, true);
    L11:
        C1474v r02 = this.f8896d;
        if (r02 == null) goto L15;
        r02.setImageDrawable(r32);
        return;
    L15:
        return;
    L6:
        C1474v r03 = this.f8896d;
        if (r03 == null) goto L11;
        if (o(r03) == false) goto L11;
        removeView(this.f8896d);
        this.f8883J.remove(this.f8896d);
        goto L11
    }

    public void setSubtitle(CharSequence r42) {
        if (TextUtils.isEmpty(r42) == false) goto L5;
        C1439d0 r02 = this.f8895c;
        if (r02 != null) goto L18;
    L20:
        C1439d0 r03 = this.f8895c;
        if (r03 == null) goto L23;
        r03.setText(r42);
    L23:
        this.f8877D = r42;
        return;
    L18:
        if (o(r02) == false) goto L20;
        removeView(this.f8895c);
        this.f8883J.remove(this.f8895c);
        goto L20
    L5:
        if (this.f8895c != null) goto L13;
        Context r04 = getContext();
        C1439d0 r12 = new C1439d0(r04, null);
        this.f8895c = r12;
        r12.setSingleLine();
        this.f8895c.setEllipsize(TextUtils.TruncateAt.END);
        int r13 = this.f8905r;
        if (r13 == 0) goto L9;
        this.f8895c.setTextAppearance(r04, r13);
    L9:
        ColorStateList r05 = this.f8879F;
        if (r05 == null) goto L13;
        this.f8895c.setTextColor(r05);
    L13:
        if (o(this.f8895c) == true) goto L20;
        b(this.f8895c, true);
        goto L20
    }

    public void setSubtitleTextColor(ColorStateList r22) {
        this.f8879F = r22;
        C1439d0 r02 = this.f8895c;
        if (r02 == null) goto L6;
        r02.setTextColor(r22);
        return;
    }

    public void setTitle(CharSequence r42) {
        if (TextUtils.isEmpty(r42) == false) goto L5;
        C1439d0 r02 = this.f8894b;
        if (r02 != null) goto L18;
    L20:
        C1439d0 r03 = this.f8894b;
        if (r03 == null) goto L23;
        r03.setText(r42);
    L23:
        this.f8876C = r42;
        return;
    L18:
        if (o(r02) == false) goto L20;
        removeView(this.f8894b);
        this.f8883J.remove(this.f8894b);
        goto L20
    L5:
        if (this.f8894b != null) goto L13;
        Context r04 = getContext();
        C1439d0 r12 = new C1439d0(r04, null);
        this.f8894b = r12;
        r12.setSingleLine();
        this.f8894b.setEllipsize(TextUtils.TruncateAt.END);
        int r13 = this.f8904q;
        if (r13 == 0) goto L9;
        this.f8894b.setTextAppearance(r04, r13);
    L9:
        ColorStateList r05 = this.f8878E;
        if (r05 == null) goto L13;
        this.f8894b.setTextColor(r05);
    L13:
        if (o(this.f8894b) == true) goto L20;
        b(this.f8894b, true);
        goto L20
    }

    public void setTitleTextColor(ColorStateList r22) {
        this.f8878E = r22;
        C1439d0 r02 = this.f8894b;
        if (r02 == null) goto L6;
        r02.setTextColor(r22);
        return;
    }

    public void setOnMenuItemClickListener(o1 r12) {
    }
}
