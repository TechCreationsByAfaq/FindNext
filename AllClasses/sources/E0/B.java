package E0;

import B.C0045n;
import B3.C0091p;
import B3.RunnableC0078c;
import B3.RunnableC0079d;
import C.C0110l;
import D0.AbstractC0124f;
import D0.AbstractC0132n;
import D0.C0136s;
import D0.C0138u;
import I.C0258e;
import S.C0464d;
import S.C0467e0;
import a.AbstractC0552a;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Trace;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AnimationUtils;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.compose.ui.semantics.EmptySemanticsElement;
import androidx.lifecycle.C0705v;
import androidx.lifecycle.InterfaceC0689e;
import androidx.lifecycle.InterfaceC0703t;
import c0.C0777b;
import e0.AbstractC1005p;
import e0.C1008s;
import e0.C1009t;
import e0.InterfaceC1006q;
import g0.C1118a;
import h0.InterfaceC1135b;
import j0.AbstractC1215d;
import j0.C1213b;
import j0.C1217f;
import j0.InterfaceC1218g;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import k0.C1243c;
import k0.C1244d;
import l0.C1275c;
import l0.C1278f;
import l0.C1290s;
import o5.C1514n;
import o5.InterfaceC1501a;
import p5.AbstractC1544j;
import p5.AbstractC1546l;
import r.C1585C;
import s5.InterfaceC1696j;
import t0.C1708b;
import t0.InterfaceC1707a;
import t5.EnumC1740a;
import u.AbstractC1756i;
import u0.C1773a;
import u0.C1775c;
import u0.InterfaceC1774b;
import u5.AbstractC1783c;
import x0.C1911A;
import x0.C1915d;
import x0.InterfaceC1924m;
import z0.C1983a;

/* loaded from: classes.dex */
public final class B extends ViewGroup implements D0.j0, D0.p0, InterfaceC0689e {

    /* renamed from: E0, reason: collision with root package name */
    public static Class f1720E0;
    public static Method F0;

    /* renamed from: A, reason: collision with root package name */
    public final C1915d f1721A;
    public final InterfaceC0216u0 A0;

    /* renamed from: B, reason: collision with root package name */
    public final O.D f1722B;

    /* renamed from: B0, reason: collision with root package name */
    public boolean f1723B0;

    /* renamed from: C, reason: collision with root package name */
    public B5.c f1724C;

    /* renamed from: C0, reason: collision with root package name */
    public final J0.k f1725C0;

    /* renamed from: D, reason: collision with root package name */
    public final f0.a f1726D;

    /* renamed from: D0, reason: collision with root package name */
    public final C0219w f1727D0;

    /* renamed from: E, reason: collision with root package name */
    public boolean f1728E;

    /* renamed from: F, reason: collision with root package name */
    public final C0190h f1729F;

    /* renamed from: G, reason: collision with root package name */
    public final D0.l0 f1730G;

    /* renamed from: H, reason: collision with root package name */
    public boolean f1731H;

    /* renamed from: I, reason: collision with root package name */
    public C0212s0 f1732I;

    /* renamed from: J, reason: collision with root package name */
    public G0 f1733J;

    /* renamed from: K, reason: collision with root package name */
    public Y0.a f1734K;
    public boolean L;
    public final D0.U M;
    public final C0207p0 N;

    /* renamed from: O, reason: collision with root package name */
    public long f1735O;

    /* renamed from: P, reason: collision with root package name */
    public final int[] f1736P;

    /* renamed from: Q, reason: collision with root package name */
    public final float[] f1737Q;

    /* renamed from: R, reason: collision with root package name */
    public final float[] f1738R;

    /* renamed from: S, reason: collision with root package name */
    public final float[] f1739S;

    /* renamed from: T, reason: collision with root package name */
    public long f1740T;

    /* renamed from: U, reason: collision with root package name */
    public boolean f1741U;

    /* renamed from: V, reason: collision with root package name */
    public long f1742V;

    /* renamed from: W, reason: collision with root package name */
    public boolean f1743W;

    /* renamed from: a, reason: collision with root package name */
    public long f1744a;

    /* renamed from: a0, reason: collision with root package name */
    public final C0467e0 f1745a0;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f1746b;

    /* renamed from: b0, reason: collision with root package name */
    public final S.C f1747b0;

    /* renamed from: c, reason: collision with root package name */
    public final D0.H f1748c;

    /* renamed from: c0, reason: collision with root package name */
    public B5.c f1749c0;

    /* renamed from: d, reason: collision with root package name */
    public final C0467e0 f1750d;

    /* renamed from: d0, reason: collision with root package name */
    public final ViewTreeObserverOnGlobalLayoutListenerC0194j f1751d0;

    /* renamed from: e, reason: collision with root package name */
    public final androidx.compose.ui.focus.b f1752e;

    /* renamed from: e0, reason: collision with root package name */
    public final ViewTreeObserverOnScrollChangedListenerC0196k f1753e0;

    /* renamed from: f, reason: collision with root package name */
    public InterfaceC1696j f1754f;

    /* renamed from: f0, reason: collision with root package name */
    public final ViewTreeObserverOnTouchModeChangeListenerC0198l f1755f0;

    /* renamed from: g0, reason: collision with root package name */
    public final S0.F f1756g0;

    /* renamed from: h0, reason: collision with root package name */
    public final S0.C f1757h0;

    /* renamed from: i0, reason: collision with root package name */
    public final AtomicReference f1758i0;

    /* renamed from: j0, reason: collision with root package name */
    public final B0 f1759j0;

    /* renamed from: k0, reason: collision with root package name */
    public final K0 f1760k0;

    /* renamed from: l, reason: collision with root package name */
    public final F0 f1761l;

    /* renamed from: l0, reason: collision with root package name */
    public final C0467e0 f1762l0;

    /* renamed from: m, reason: collision with root package name */
    public final q1 f1763m;

    /* renamed from: m0, reason: collision with root package name */
    public int f1764m0;

    /* renamed from: n, reason: collision with root package name */
    public final C1290s f1765n;

    /* renamed from: n0, reason: collision with root package name */
    public final C0467e0 f1766n0;

    /* renamed from: o, reason: collision with root package name */
    public final D0.F f1767o;

    /* renamed from: o0, reason: collision with root package name */
    public final C1708b f1768o0;

    /* renamed from: p, reason: collision with root package name */
    public final B f1769p;

    /* renamed from: p0, reason: collision with root package name */
    public final C1775c f1770p0;

    /* renamed from: q, reason: collision with root package name */
    public final K0.p f1771q;

    /* renamed from: q0, reason: collision with root package name */
    public final C0.c f1772q0;

    /* renamed from: r, reason: collision with root package name */
    public final O f1773r;

    /* renamed from: r0, reason: collision with root package name */
    public final C0191h0 f1774r0;

    /* renamed from: s, reason: collision with root package name */
    public g0.c f1775s;

    /* renamed from: s0, reason: collision with root package name */
    public MotionEvent f1776s0;

    /* renamed from: t, reason: collision with root package name */
    public final C0187g f1777t;

    /* renamed from: t0, reason: collision with root package name */
    public long f1778t0;

    /* renamed from: u, reason: collision with root package name */
    public final C1278f f1779u;

    /* renamed from: u0, reason: collision with root package name */
    public final I.v f1780u0;

    /* renamed from: v, reason: collision with root package name */
    public final f0.f f1781v;

    /* renamed from: v0, reason: collision with root package name */
    public final U.d f1782v0;

    /* renamed from: w, reason: collision with root package name */
    public final ArrayList f1783w;

    /* renamed from: w0, reason: collision with root package name */
    public final RunnableC0078c f1784w0;

    /* renamed from: x, reason: collision with root package name */
    public ArrayList f1785x;

    /* renamed from: x0, reason: collision with root package name */
    public final RunnableC0079d f1786x0;

    /* renamed from: y, reason: collision with root package name */
    public boolean f1787y;

    /* renamed from: y0, reason: collision with root package name */
    public boolean f1788y0;

    /* renamed from: z, reason: collision with root package name */
    public boolean f1789z;

    /* renamed from: z0, reason: collision with root package name */
    public final C0223y f1790z0;

    /* JADX WARN: Type inference failed for: r4v11, types: [E0.j] */
    /* JADX WARN: Type inference failed for: r4v12, types: [E0.k] */
    /* JADX WARN: Type inference failed for: r4v13, types: [E0.l] */
    public B(Context r21, InterfaceC1696j r22) {
        super(r21);
        this.f1744a = 9205357640488583168L;
        this.f1746b = true;
        this.f1748c = new D0.H();
        Y0.d r02 = T3.A.a(r21);
        S.Q r11 = S.Q.f6394d;
        this.f1750d = C0464d.M(r02, r11);
        K0.d r12 = new K0.d();
        EmptySemanticsElement r13 = new EmptySemanticsElement(r12);
        this.f1752e = new androidx.compose.ui.focus.b(new r(1, this, B.class, "registerOnEndApplyChangesListener", "registerOnEndApplyChangesListener(Lkotlin/jvm/functions/Function0;)V", 0, 0), new C0211s(2, 0, B.class, this, "onRequestFocusForOwner", "onRequestFocusForOwner-7o62pno(Landroidx/compose/ui/focus/FocusDirection;Landroidx/compose/ui/geometry/Rect;)Z"), new r(1, this, B.class, "onMoveFocusInChildren", "onMoveFocusInChildren-3ESFkO8(I)Z", 0, 1), new C0206p(0, this, B.class, "onClearFocusForOwner", "onClearFocusForOwner()V", 0, 1), new C0206p(0, this, B.class, "onFetchFocusRect", "onFetchFocusRect()Landroidx/compose/ui/geometry/Rect;", 0, 2), new C0213t(0, 0, B.class, this, "layoutDirection", "getLayoutDirection()Landroidx/compose/ui/unit/LayoutDirection;"));
        F0 r14 = new F0();
        this.f1754f = r22;
        this.f1761l = r14;
        this.f1763m = new q1();
        InterfaceC1006q r03 = androidx.compose.ui.input.key.a.a(new C0217v(this, 0));
        InterfaceC1006q r15 = androidx.compose.ui.input.rotary.a.a();
        this.f1765n = new C1290s();
        D0.F r23 = new D0.F(3);
        r23.Y(B0.T.f435b);
        r23.W(getDensity());
        r23.Z(S0.r.d(r13, r15).e(r03).e(((androidx.compose.ui.focus.b) getFocusOwner()).f9069i).e(r14.f1814c));
        this.f1767o = r23;
        this.f1769p = this;
        this.f1771q = new K0.p(getRoot(), r12);
        O r122 = new O(this);
        this.f1773r = r122;
        this.f1775s = new g0.c(this, new C0206p(0, this, Y.class, "getContentCaptureSessionCompat", "getContentCaptureSessionCompat(Landroid/view/View;)Landroidx/compose/ui/platform/coreshims/ContentCaptureSessionCompat;", 1, 0));
        this.f1777t = new C0187g(r21);
        this.f1779u = new C1278f(this);
        this.f1781v = new f0.f();
        this.f1783w = new ArrayList();
        this.f1721A = new C1915d();
        D0.F r16 = getRoot();
        O.D r04 = new O.D();
        r04.f4359b = r16;
        r04.f4360c = new C1278f((C0138u) r16.f1052B.f1202c);
        r04.f4361d = new x2.i(29);
        r04.f4362e = new C0136s();
        this.f1722B = r04;
        this.f1724C = C0204o.f2102b;
        J0.k r17 = null;
        if (l() == false) goto L5;
        f0.a r05 = new f0.a(this, getAutofillTree());
    L6:
        this.f1726D = r05;
        this.f1729F = new C0190h(r21);
        this.f1730G = new D0.l0(new C0217v(this, 1));
        this.M = new D0.U(getRoot());
        this.N = new C0207p0(ViewConfiguration.get(r21));
        this.f1735O = D5.b.a(com.google.android.gms.common.api.f.API_PRIORITY_OTHER, com.google.android.gms.common.api.f.API_PRIORITY_OTHER);
        this.f1736P = new int[]{0, 0};
        float[] r24 = l0.G.a();
        this.f1737Q = r24;
        this.f1738R = l0.G.a();
        this.f1739S = l0.G.a();
        this.f1740T = -1;
        this.f1742V = 9187343241974906880L;
        this.f1743W = true;
        S.Q r32 = S.Q.f6396f;
        this.f1745a0 = C0464d.M(null, r32);
        this.f1747b0 = C0464d.E(new C0223y(this, 1));
        this.f1751d0 = new ViewTreeObserverOnGlobalLayoutListenerC0194j(this);
        this.f1753e0 = new ViewTreeObserverOnScrollChangedListenerC0196k(this);
        this.f1755f0 = new ViewTreeObserverOnTouchModeChangeListenerC0198l(this);
        S0.F r42 = new S0.F(getView(), this);
        this.f1756g0 = r42;
        this.f1757h0 = new S0.C(r42);
        this.f1758i0 = new AtomicReference(null);
        this.f1759j0 = new B0(getTextInputService());
        this.f1760k0 = new K0();
        this.f1762l0 = C0464d.M(K2.h.t(r21), r11);
        Configuration r43 = r21.getResources().getConfiguration();
        int r52 = Build.VERSION.SDK_INT;
        if (r52 < 31) goto L9;
        int r44 = AbstractC0192i.a(r43);
    L10:
        this.f1764m0 = r44;
        int r45 = r21.getResources().getConfiguration().getLayoutDirection();
        Y0.k r7 = Y0.k.f7360a;
        if (r45 == 0) goto L15;
        if (r45 == 1) goto L14;
        Y0.k r46 = null;
    L16:
        if (r46 == null) goto L19;
        r7 = r46;
    L19:
        this.f1766n0 = C0464d.M(r7, r32);
        this.f1768o0 = new C1708b(this);
        if (isInTouchMode() == false) goto L22;
        int r47 = 1;
    L23:
        this.f1770p0 = new C1775c(r47);
        this.f1772q0 = new C0.c(this);
        this.f1774r0 = new C0191h0(this);
        this.f1780u0 = new I.v(9);
        this.f1782v0 = new U.d(new B5.a[16]);
        this.f1784w0 = new RunnableC0078c(this, 1);
        this.f1786x0 = new RunnableC0079d(this, 4);
        this.f1790z0 = new C0223y(this, 0);
        if (r52 >= 29) goto L26;
        InterfaceC0216u0 r48 = new C0218v0(r24);
    L27:
        this.A0 = r48;
        addOnAttachStateChangeListener(this.f1775s);
        setWillNotDraw(false);
        setFocusable(true);
        if (r52 < 26) goto L30;
        X.f1949a.a(this, 1, false);
    L30:
        setFocusableInTouchMode(true);
        setClipChildren(false);
        r1.N.h(this, r122);
        setOnDragListener(r14);
        getRoot().b(this);
        if (r52 < 29) goto L33;
        S.f1933a.a(this);
    L33:
        if (r52 < 31) goto L35;
        r17 = new J0.k();
    L35:
        this.f1725C0 = r17;
        this.f1727D0 = new C0219w(this);
        return;
    L26:
        r48 = new C0220w0();
        goto L27
    L22:
        r47 = 2;
        goto L23
    L14:
        r46 = Y0.k.f7361b;
        goto L16
    L15:
        r46 = r7;
        goto L16
    L9:
        r44 = 0;
        goto L10
    L5:
        r05 = null;
        goto L6
    }

    public static final void a(B r22, int r32, AccessibilityNodeInfo r42, String r52) {
        O r23 = r22.f1773r;
        if (kotlin.jvm.internal.l.c(r52, r23.f1889E) == false) goto L8;
        int r24 = r23.f1887C.e(r32);
        if (r24 == (-1)) goto L13;
        r42.getExtras().putInt(r52, r24);
        return;
    L13:
        return;
    L8:
        if (kotlin.jvm.internal.l.c(r52, r23.f1890F) == false) goto L15;
        int r25 = r23.f1888D.e(r32);
        if (r25 == (-1)) goto L16;
        r42.getExtras().putInt(r52, r25);
        return;
    L16:
        return;
    }

    public static final /* synthetic */ boolean g(B r02, KeyEvent r12) {
        return super.dispatchKeyEvent(r12);
    }

    private final C0200m get_viewTreeOwners() {
        return (C0200m) this.f1745a0.getValue();
    }

    public static final /* synthetic */ C0200m i(B r02) {
        return r02.get_viewTreeOwners();
    }

    public static final boolean j(B r12, C1213b r22, C1244d r32) {
        if (r12.isFocused() == false) goto L5;
    L16:
        return true;
    L5:
        if (r12.hasFocus() == true) goto L16;
        if (r22 == null) goto L11;
        Integer r23 = AbstractC1215d.J(r22.f12625a);
        if (r23 == null) goto L11;
        int r24 = r23.intValue();
    L12:
        if (r32 == null) goto L14;
        Rect r33 = l0.M.B(r32);
    L18:
        return super.requestFocus(r24, r33);
    L14:
        r33 = null;
    L11:
        r24 = 130;
        goto L12
    }

    public static boolean l() {
        if (Build.VERSION.SDK_INT < 26) goto L5;
        return true;
    L5:
        return false;
    }

    public static void m(ViewGroup r42) {
        int r02 = r42.getChildCount();
        int r12 = 0;
    L3:
        if (r12 >= r02) goto L11;
        View r22 = r42.getChildAt(r12);
        if ((r22 instanceof B) == false) goto L8;
        ((B) r22).z();
    L10:
        r12 = r12 + 1;
        goto L3
    L8:
        if ((r22 instanceof ViewGroup) == false) goto L10;
        m((ViewGroup) r22);
        goto L10
    }

    public static long n(int r42) {
        int r02 = View.MeasureSpec.getMode(r42);
        int r43 = View.MeasureSpec.getSize(r42);
        if (r02 == Integer.MIN_VALUE) goto L13;
        if (r02 != 0) goto L6;
        long r03 = 0 << 32;
        r43 = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
    L12:
        long r22 = r43;
    L14:
        return r03 | r22;
    L6:
        if (r02 != 1073741824) goto L10;
        r22 = r43;
        r03 = r22 << 32;
        goto L14
    L10:
        throw new IllegalStateException();
    L13:
        r03 = 0 << 32;
        goto L12
    }

    public static View o(View r42, int r52) {
        if (Build.VERSION.SDK_INT >= 29) goto L15;
        int r02 = 0;
        Method r12 = View.class.getDeclaredMethod("getAccessibilityViewId", new Class[0]);
        r12.setAccessible(true);
        if (kotlin.jvm.internal.l.c(r12.invoke(r42, new Object[0]), Integer.valueOf(r52)) == false) goto L8;
        return r42;
    L8:
        if ((r42 instanceof ViewGroup) == false) goto L19;
        ViewGroup r43 = (ViewGroup) r42;
        int r13 = r43.getChildCount();
    L10:
        if (r02 >= r13) goto L20;
        View r22 = o(r43.getChildAt(r02), r52);
        if (r22 != null) goto L13;
        r02 = r02 + 1;
        goto L10
    L13:
        return r22;
    L20:
        return null;
    L19:
        return null;
    L15:
        return null;
    }

    public static void q(D0.F r32) {
        r32.A();
        U.d r33 = r32.w();
        int r02 = r33.f6956c;
        if (r02 <= 0) goto L7;
        Object[] r34 = r33.f6954a;
        int r12 = 0;
    L5:
        q((D0.F) r34[r12]);
        r12 = r12 + 1;
        if (r12 < r02) goto L5;
        return;
    }

    public static boolean s(MotionEvent r6) {
        float r02 = r6.getX();
        if (Float.isInfinite(r02) == false) goto L5;
    L19:
        boolean r03 = true;
    L20:
        if (r03 == true) goto L40;
        int r12 = r6.getPointerCount();
        int r42 = 1;
    L22:
        if (r42 >= r12) goto L40;
        float r04 = r6.getX(r42);
        if (Float.isInfinite(r04) == false) goto L26;
    L37:
        r03 = true;
    L38:
        if (r03 == true) goto L40;
        r42 = r42 + 1;
        goto L22
    L26:
        if (Float.isNaN(r04) == true) goto L37;
        float r05 = r6.getY(r42);
        if (Float.isInfinite(r05) == true) goto L37;
        if (Float.isNaN(r05) == true) goto L37;
        if (Build.VERSION.SDK_INT >= 29) goto L34;
    L36:
        r03 = false;
        goto L38
    L34:
        if (P0.f1919a.a(r6, r42) == true) goto L36;
    L40:
        return r03;
    L5:
        if (Float.isNaN(r02) == true) goto L19;
        float r06 = r6.getY();
        if (Float.isInfinite(r06) == true) goto L19;
        if (Float.isNaN(r06) == true) goto L19;
        float r07 = r6.getRawX();
        if (Float.isInfinite(r07) == true) goto L19;
        if (Float.isNaN(r07) == true) goto L19;
        float r08 = r6.getRawY();
        if (Float.isInfinite(r08) == true) goto L19;
        if (Float.isNaN(r08) == true) goto L19;
        r03 = false;
        goto L20
    }

    private void setDensity(Y0.b r22) {
        this.f1750d.setValue(r22);
    }

    private void setFontFamilyResolver(R0.d r22) {
        this.f1762l0.setValue(r22);
    }

    private void setLayoutDirection(Y0.k r22) {
        this.f1766n0.setValue(r22);
    }

    private final void set_viewTreeOwners(C0200m r22) {
        this.f1745a0.setValue(r22);
    }

    public final C1244d A() {
        if (isFocused() == false) goto L7;
        j0.r r02 = AbstractC1215d.g(((androidx.compose.ui.focus.b) getFocusOwner()).f9067f);
        if (r02 != null) goto L12;
        return null;
    L12:
        return AbstractC1215d.j(r02);
    L7:
        View r03 = findFocus();
        if (r03 != null) goto L10;
        return null;
    L10:
        return AbstractC1215d.d(r03);
    }

    public final void B(D0.F r42) {
        O r02 = this.f1773r;
        r02.f1915y = true;
        if (r02.t() == false) goto L6;
        r02.v(r42);
    L6:
        g0.c r03 = this.f1775s;
        r03.f12123m = true;
        if (r03.i() == true) goto L9;
        return;
    L9:
        if (r03.f12124n.add(r42) == false) goto L13;
        C1514n r43 = C1514n.f14137a;
        r03.f12125o.g(r43);
        return;
    }

    public final void C(D0.F r52, boolean r6, boolean r7, boolean r8) {
        D0.U r02 = this.M;
        if (r6 == false) goto L59;
        r02.getClass();
        if (r52.f1064c == null) goto L56;
        D0.N r62 = r52.f1053C;
        int r12 = AbstractC1756i.e(r62.f1148c);
        if (r12 == 0) goto L55;
        if (r12 != 1) goto L10;
        return;
    L10:
        if (r12 == 2) goto L55;
        if (r12 == 3) goto L55;
        if (r12 != 4) goto L54;
        if (r62.g == false) goto L19;
        if (r7 == true) goto L19;
        return;
    L19:
        r62.g = true;
        r62.f1149d = true;
        if (r52.L == true) goto L71;
        boolean r72 = kotlin.jvm.internal.l.c(r52.G(), Boolean.TRUE);
        I.v r13 = r02.f1187b;
        if (r72 == false) goto L25;
    L34:
        D0.F r63 = r52.s();
        if (r63 != null) goto L37;
    L48:
        r13.p(r52, true);
    L50:
        if (r02.f1189d == true) goto L64;
        if (r8 == false) goto L65;
        H(r52);
        return;
    L65:
        return;
    L64:
        return;
    L37:
        if (r63.f1053C.g != true) goto L48;
    L39:
        if (r52.F() == false) goto L41;
    L42:
        D0.F r64 = r52.s();
        if (r64 != null) goto L45;
    L47:
        r13.p(r52, false);
        goto L50
    L45:
        if (r64.f1053C.f1149d != true) goto L47;
    L41:
        if (D0.U.h(r52) == false) goto L50;
    L25:
        if (r62.g == false) goto L39;
        if (r52.q() == 1) goto L34;
        D0.K r65 = r62.f1162s;
        if (r65 == null) goto L39;
        D0.G r66 = r65.f1111v;
        if (r66 == null) goto L39;
        if (r66.e() != true) goto L39;
    L71:
        return;
    L54:
        throw new I0.f();
    L55:
        D0.T r67 = new D0.T(r52, true, r7);
        r02.f1192h.b(r67);
        return;
    L56:
        D5.b.P("Error: requestLookaheadRemeasure cannot be called on a node outside LookaheadScope");
        throw null;
    L59:
        if (r02.p(r52, r7) == false) goto L68;
        if (r8 == false) goto L69;
        H(r52);
        return;
    L69:
        return;
    }

    public final void D(D0.F r8, boolean r9, boolean r10) {
        D0.U r52 = this.M;
        if (r9 == false) goto L47;
        r52.getClass();
        int r92 = AbstractC1756i.e(r8.f1053C.f1148c);
        if (r92 == 0) goto L13;
        if (r92 == 1) goto L82;
        if (r92 == 2) goto L13;
        if (r92 == 3) goto L83;
        if (r92 == 4) goto L13;
        throw new I0.f();
    L83:
        return;
    L82:
        return;
    L13:
        D0.N r93 = r8.f1053C;
        if (r93.g == false) goto L16;
    L17:
        if (r10 == false) goto L94;
    L19:
        r93.f1152h = true;
        r93.f1153i = true;
        r93.f1150e = true;
        r93.f1151f = true;
        if (r8.L == true) goto L95;
        D0.F r94 = r8.s();
        boolean r102 = kotlin.jvm.internal.l.c(r8.G(), Boolean.TRUE);
        I.v r12 = r52.f1187b;
        if (r102 == false) goto L34;
        if (r94 != null) goto L26;
    L28:
        if (r94 != null) goto L30;
    L32:
        r12.p(r8, true);
    L45:
        if (r52.f1189d == true) goto L84;
        H(null);
        return;
    L84:
        return;
    L30:
        if (r94.f1053C.f1152h != true) goto L32;
    L26:
        if (r94.f1053C.g != true) goto L28;
    L34:
        if (r8.F() == false) goto L45;
        if (r94 != null) goto L37;
    L39:
        if (r94 != null) goto L41;
    L43:
        r12.p(r8, false);
        goto L45
    L41:
        if (r94.f1053C.f1149d != true) goto L43;
    L37:
        if (r94.f1053C.f1150e != true) goto L39;
    L95:
        return;
    L94:
        return;
    L16:
        if (r93.f1152h == false) goto L19;
    L47:
        r52.getClass();
        int r95 = AbstractC1756i.e(r8.f1053C.f1148c);
        if (r95 == 0) goto L86;
        if (r95 == 1) goto L87;
        if (r95 == 2) goto L88;
        if (r95 == 3) goto L89;
        if (r95 != 4) goto L81;
        D0.N r96 = r8.f1053C;
        if (r10 == false) goto L56;
    L62:
        r96.f1150e = true;
        r96.f1151f = true;
        if (r8.L == false) goto L66;
        return;
    L66:
        if (r96.f1161r.f1140x == false) goto L91;
        D0.F r97 = r8.s();
        if (r97 != null) goto L70;
    L72:
        if (r97 != null) goto L74;
    L76:
        r52.f1187b.p(r8, false);
    L78:
        if (r52.f1189d == true) goto L92;
        H(null);
        return;
    L92:
        return;
    L74:
        if (r97.f1053C.f1149d != true) goto L76;
    L70:
        if (r97.f1053C.f1150e != true) goto L72;
    L91:
        return;
    L56:
        if (r8.F() != r96.f1161r.f1140x) goto L62;
        if (r96.f1149d == false) goto L60;
        return;
    L60:
        if (r96.f1150e == false) goto L62;
        return;
    L81:
        throw new I0.f();
    L89:
        return;
    L88:
        return;
    L87:
        return;
    }

    public final void E() {
        O r02 = this.f1773r;
        r02.f1915y = true;
        if (r02.t() == true) goto L5;
    L7:
        g0.c r03 = this.f1775s;
        r03.f12123m = true;
        if (r03.i() == true) goto L10;
        return;
    L10:
        if (r03.f12131u == true) goto L14;
        r03.f12131u = true;
        r03.f12126p.post(r03.f12132v);
        return;
    L14:
        return;
    L5:
        if (r02.f1894J == true) goto L7;
        r02.f1894J = true;
        r02.f1902l.post(r02.f1895K);
        goto L7
    }

    public final void F() {
        if (this.f1741U == true) goto L13;
        long r02 = AnimationUtils.currentAnimationTimeMillis();
        if (r02 == this.f1740T) goto L14;
        this.f1740T = r02;
        InterfaceC0216u0 r03 = this.A0;
        float[] r12 = this.f1738R;
        r03.a(this, r12);
        Y.r(r12, this.f1739S);
        ViewParent r04 = getParent();
        View r13 = this;
    L8:
        if ((r04 instanceof ViewGroup) == false) goto L10;
        r13 = (View) r04;
        r04 = ((ViewGroup) r13).getParent();
        goto L8
    L10:
        int[] r05 = this.f1736P;
        r13.getLocationOnScreen(r05);
        float r32 = r05[0];
        float r52 = r05[1];
        r13.getLocationInWindow(r05);
        this.f1742V = I2.b.j(r32 - r05[0], r52 - r05[1]);
        return;
    L14:
        return;
    }

    public final void G(D0.i0 r42) {
        if (this.f1733J == null) goto L5;
        j1 r02 = l1.f2070u;
    L5:
        I.v r03 = this.f1780u0;
        Reference r12 = ((ReferenceQueue) r03.f2903c).poll();
        U.d r22 = (U.d) r03.f2902b;
        if (r12 == null) goto L8;
        r22.n(r12);
    L8:
        if (r12 != null) goto L5;
        r22.b(new WeakReference(r42, (ReferenceQueue) r03.f2903c));
    }

    public final void H(D0.F r42) {
        if (isLayoutRequested() == false) goto L5;
        return;
    L5:
        if (isAttachedToWindow() == false) goto L40;
        if (r42 == null) goto L25;
    L7:
        if (r42 == null) goto L21;
        if (r42.f1053C.f1161r.f1132p != 1) goto L21;
        if (this.L == true) goto L19;
        D0.F r02 = r42.s();
        if (r02 == null) goto L21;
        long r03 = ((C0138u) r02.f1052B.f1202c).f426d;
        if (Y0.a.f(r03) == false) goto L19;
        if (Y0.a.e(r03) == true) goto L21;
    L19:
        r42 = r42.s();
    L21:
        if (r42 != getRoot()) goto L25;
        requestLayout();
        return;
    L25:
        if (getWidth() != 0) goto L27;
    L30:
        requestLayout();
        return;
    L27:
        if (getHeight() == 0) goto L30;
        invalidate();
        return;
    }

    public final long I(long r42) {
        F();
        float r02 = C1243c.d(r42) - C1243c.d(this.f1742V);
        float r43 = C1243c.e(r42) - C1243c.e(this.f1742V);
        float[] r52 = this.f1739S;
        return l0.G.b(I2.b.j(r02, r43), r52);
    }

    public final int J(MotionEvent r8) {
        int r12 = 0;
        if (this.f1723B0 == false) goto L5;
        this.f1723B0 = false;
        int r02 = r8.getMetaState();
        this.f1763m.getClass();
        q1.f2111b.setValue(new x0.u(r02));
    L5:
        C1915d r03 = this.f1721A;
        c5.p0 r22 = r03.a(r8, this);
        O.D r32 = this.f1722B;
        if (r22 == null) goto L27;
        ArrayList r13 = (ArrayList) r22.f10032b;
        int r42 = r13.size() - 1;
        if (r42 < 0) goto L15;
    L9:
        int r52 = r42 - 1;
        Object r43 = r13.get(r42);
        if (((x0.r) r43).f16766e == true) goto L16;
        if (r52 < 0) goto L15;
        r42 = r52;
    L16:
        x0.r r44 = (x0.r) r43;
        if (r44 == null) goto L19;
        this.f1744a = r44.f16765d;
    L19:
        r12 = r32.j(r22, this, t(r8));
        int r23 = r8.getActionMasked();
        if (r23 == 0) goto L24;
        if (r23 == 5) goto L24;
    L28:
        return r12;
    L24:
        if ((r12 & 1) != 0) goto L28;
        int r82 = r8.getPointerId(r8.getActionIndex());
        r03.f16721c.delete(r82);
        r03.f16720b.delete(r82);
    L15:
        r43 = null;
        goto L16
    L27:
        r32.k();
        goto L28
    }

    public final void K(MotionEvent r19, int r20, long r21, boolean r23) {
        int r22 = r19.getActionMasked();
        int r32 = -1;
        if (r22 == 1) goto L9;
        if (r22 != 6) goto L13;
        r32 = r19.getActionIndex();
    L13:
        int r24 = r19.getPointerCount();
        if (r32 < 0) goto L16;
        int r6 = 1;
    L17:
        int r62 = r24 - r6;
        if (r62 != 0) goto L20;
        return;
    L20:
        MotionEvent.PointerProperties[] r7 = new MotionEvent.PointerProperties[r62];
        int r25 = 0;
    L21:
        if (r25 >= r62) goto L23;
        r7[r25] = new MotionEvent.PointerProperties();
        r25 = r25 + 1;
        goto L21
    L23:
        MotionEvent.PointerCoords[] r8 = new MotionEvent.PointerCoords[r62];
        int r26 = 0;
    L24:
        if (r26 >= r62) goto L26;
        r8[r26] = new MotionEvent.PointerCoords();
        r26 = r26 + 1;
        goto L24
    L26:
        int r27 = 0;
    L27:
        if (r27 >= r62) goto L34;
        if (r32 < 0) goto L32;
        if (r27 < r32) goto L32;
        int r9 = 1;
    L33:
        int r92 = r9 + r27;
        r19.getPointerProperties(r92, r7[r27]);
        MotionEvent.PointerCoords r10 = r8[r27];
        r19.getPointerCoords(r92, r10);
        long r11 = v(I2.b.j(r10.x, r10.y));
        r10.x = C1243c.d(r11);
        r10.y = C1243c.e(r11);
        r27 = r27 + 1;
    L32:
        r9 = 0;
        goto L33
    L34:
        if (r23 == false) goto L36;
        int r102 = 0;
    L38:
        if (r19.getDownTime() != r19.getEventTime()) goto L40;
        long r28 = r21;
    L41:
        MotionEvent r12 = MotionEvent.obtain(r28, r21, r20, r62, r7, r8, r19.getMetaState(), r102, r19.getXPrecision(), r19.getYPrecision(), r19.getDeviceId(), r19.getEdgeFlags(), r19.getSource(), r19.getFlags());
        c5.p0 r29 = this.f1721A.a(r12, this);
        kotlin.jvm.internal.l.d(r29);
        this.f1722B.j(r29, this, true);
        r12.recycle();
        return;
    L40:
        r28 = r19.getDownTime();
        goto L41
    L36:
        r102 = r19.getButtonState();
        goto L38
    L16:
        r6 = 0;
        goto L17
    L9:
        if (r20 == 9) goto L13;
        if (r20 == 10) goto L13;
        r32 = 0;
        goto L13
    }

    public final void L(C0258e r6, AbstractC1783c r7) {
        if ((r7 instanceof A) == false) goto L7;
        A r02 = (A) r7;
        int r12 = r02.f1700c;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f1700c = r12 - Integer.MIN_VALUE;
    L8:
        Object r72 = r02.f1698a;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r22 = r02.f1700c;
        if (r22 == 0) goto L14;
        if (r22 != 1) goto L12;
        K2.h.R(r72);
    L18:
        throw new I0.f();
    L12:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        K2.h.R(r72);
        AtomicReference r73 = this.f1758i0;
        C0217v r23 = new C0217v(this, 2);
        r02.f1700c = 1;
        if (L5.F.h(new C1009t(r23, r73, r6, null), r02) != r13) goto L18;
        return;
    L7:
        r02 = new A(this, r7);
        goto L8
    }

    public final void M() {
        int[] r02 = this.f1736P;
        getLocationOnScreen(r02);
        long r12 = this.f1735O;
        int r32 = (int) (r12 >> 32);
        int r13 = (int) (r12 & 4294967295L);
        boolean r22 = false;
        int r42 = r02[0];
        if (r32 == r42) goto L5;
    L6:
        this.f1735O = D5.b.a(r42, r02[1]);
        if (r32 == Integer.MAX_VALUE) goto L10;
        if (r13 == Integer.MAX_VALUE) goto L10;
        getRoot().f1053C.f1161r.j0();
        r22 = true;
    L10:
        this.M.a(r22);
        return;
    L5:
        if (r13 == r02[1]) goto L10;
        goto L6
    }

    @Override // android.view.ViewGroup
    public final void addView(View r22) {
        addView(r22, -1);
    }

    @Override // android.view.View
    public final void autofill(SparseArray r8) {
        if (l() == false) goto L28;
        f0.a r02 = this.f1726D;
        if (r02 == null) goto L36;
        int r12 = r8.size();
        int r22 = 0;
    L7:
        if (r22 >= r12) goto L37;
        int r32 = r8.keyAt(r22);
        AutofillValue r42 = com.mapbox.common.location.e.i(r8.get(r32));
        f0.d r52 = f0.d.f11890a;
        if (r52.d(r42) == false) goto L16;
        r52.i(r42).toString();
        if (r02.f11887b.f11892a.get(Integer.valueOf(r32)) == null) goto L21;
        throw new ClassCastException();
    L21:
        r22 = r22 + 1;
        goto L7
    L16:
        if (r52.b(r42) == true) goto L27;
        if (r52.c(r42) == true) goto L25;
        if (r52.e(r42) == false) goto L21;
        throw new A5.a("An operation is not implemented: b/138604541:  Add onFill() callback for toggle");
    L25:
        throw new A5.a("An operation is not implemented: b/138604541: Add onFill() callback for list");
    L27:
        throw new A5.a("An operation is not implemented: b/138604541: Add onFill() callback for date");
    L37:
        return;
    L36:
        return;
    }

    @Override // androidx.lifecycle.InterfaceC0689e
    public final void b(InterfaceC0703t r12) {
        setShowLayoutBounds(K0.a());
    }

    @Override // androidx.lifecycle.InterfaceC0689e
    public final /* synthetic */ void c(InterfaceC0703t r12) {
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int r52) {
        long r12 = this.f1744a;
        return this.f1773r.h(false, r52, r12);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int r52) {
        long r12 = this.f1744a;
        return this.f1773r.h(true, r52, r12);
    }

    @Override // androidx.lifecycle.InterfaceC0689e
    public final /* synthetic */ void d(InterfaceC0703t r12) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas r7) {
        if (isAttachedToWindow() == true) goto L5;
        q(getRoot());
    L5:
        w(true);
        Object r12 = c0.m.f9689b;
        monitor-enter(r12);
        C1585C r22 = ((C0777b) c0.m.f9695i.get()).f9658h;     // Catch: Throwable -> L13
        if (r22 == null) goto L12;
        if (r22.h() != true) goto L12;
        boolean r23 = true;
    L15:
        monitor-exit(r12);
        if (r23 == false) goto L18;
        c0.m.a();
    L18:
        this.f1787y = true;
        C1290s r02 = this.f1765n;
        C1275c r13 = r02.f13064a;
        Canvas r24 = r13.f13040a;
        r13.f13040a = r7;
        getRoot().j(r13, null);
        r02.f13064a.f13040a = r24;
        if (this.f1783w.isEmpty() == true) goto L24;
        int r03 = this.f1783w.size();
        int r14 = 0;
    L21:
        if (r14 >= r03) goto L24;
        ((D0.i0) this.f1783w.get(r14)).j();
        r14 = r14 + 1;
    L24:
        if (l1.f2074y == false) goto L26;
        int r04 = r7.save();
        r7.clipRect(0.0f, 0.0f, 0.0f, 0.0f);
        super.dispatchDraw(r7);
        r7.restoreToCount(r04);
    L26:
        this.f1783w.clear();
        this.f1787y = false;
        ArrayList r72 = this.f1785x;
        if (r72 == null) goto L35;
        this.f1783w.addAll(r72);
        r72.clear();
        return;
    L35:
        return;
    L12:
        r23 = false;
    L13:
        th = move-exception;
        throw th;
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent r13) {
        boolean r02 = true;
        if (this.f1788y0 == false) goto L9;
        RunnableC0079d r12 = this.f1786x0;
        removeCallbacks(r12);
        if (r13.getActionMasked() != 8) goto L7;
        this.f1788y0 = false;
        goto L9
    L7:
        r12.run();
    L9:
        if (r13.getActionMasked() != 8) goto L191;
        if (s(r13) == true) goto L263;
        if (isAttachedToWindow() == false) goto L263;
        if (r13.isFromSource(4194304) == false) goto L185;
        ViewConfiguration r14 = ViewConfiguration.get(getContext());
        r13.getAxisValue(26);
        Context r42 = getContext();
        int r52 = Build.VERSION.SDK_INT;
        if (r52 < 26) goto L20;
        Method r43 = r1.S.f15279a;
        r1.O.b(r14);
    L21:
        Context r44 = getContext();
        if (r52 < 26) goto L24;
        r1.O.a(r14);
    L25:
        r13.getEventTime();
        r13.getDeviceId();
        androidx.compose.ui.focus.b r132 = (androidx.compose.ui.focus.b) getFocusOwner();
        if (r132.g.a() == true) goto L183;
        j0.r r133 = AbstractC1215d.g(r132.f9067f);
        if (r133 == null) goto L74;
        AbstractC1005p r53 = r133.f11168a;
        if (r53.f11180r == false) goto L73;
        D0.F r134 = AbstractC0124f.v(r133);
    L32:
        if (r134 == null) goto L70;
        if ((((AbstractC1005p) r134.f1052B.f1205f).f11171d & 16384) == 0) goto L64;
    L35:
        if (r53 == null) goto L64;
        if ((r53.f11170c & 16384) == 0) goto L63;
        U.d r7 = null;
        AbstractC1005p r6 = r53;
    L39:
        if (r6 == null) goto L63;
        if ((r6 instanceof C1983a) == true) goto L71;
        if ((r6.f11170c & 16384) == 0) goto L62;
        if ((r6 instanceof AbstractC0132n) == false) goto L62;
        AbstractC1005p r8 = ((AbstractC0132n) r6).f1296t;
        int r9 = 0;
    L48:
        if (r8 == null) goto L60;
        if ((r8.f11170c & 16384) == 0) goto L59;
        r9 = r9 + 1;
        if (r9 != 1) goto L54;
        r6 = r8;
        goto L59
    L54:
        if (r7 != null) goto L56;
        r7 = new U.d(new AbstractC1005p[16]);
    L56:
        if (r6 == null) goto L58;
        r7.b(r6);
        r6 = null;
    L58:
        r7.b(r8);
    L59:
        r8 = r8.f11173f;
        goto L48
    L60:
        if (r9 == 1) goto L39;
    L62:
        r6 = AbstractC0124f.f(r7);
    L71:
        C1983a r62 = (C1983a) r6;
    L75:
        if (r62 == null) goto L260;
        C1983a r135 = r62;
        AbstractC1005p r54 = r135.f11168a;
        if (r54.f11180r == false) goto L181;
        AbstractC1005p r15 = r54.f11172e;
        D0.F r55 = AbstractC0124f.v(r62);
        ArrayList r63 = null;
    L79:
        if (r55 == null) goto L119;
        if ((((AbstractC1005p) r55.f1052B.f1205f).f11171d & 16384) == 0) goto L113;
    L82:
        if (r15 == null) goto L113;
        if ((r15.f11170c & 16384) == 0) goto L112;
        AbstractC1005p r72 = r15;
        U.d r82 = null;
    L86:
        if (r72 == null) goto L112;
        if ((r72 instanceof C1983a) == true) goto L89;
        if ((r72.f11170c & 16384) == 0) goto L111;
        if ((r72 instanceof AbstractC0132n) == false) goto L111;
        AbstractC1005p r92 = ((AbstractC0132n) r72).f1296t;
        int r10 = 0;
    L97:
        if (r92 == null) goto L109;
        if ((r92.f11170c & 16384) == 0) goto L108;
        r10 = r10 + 1;
        if (r10 != 1) goto L103;
        r72 = r92;
        goto L108
    L103:
        if (r82 != null) goto L105;
        r82 = new U.d(new AbstractC1005p[16]);
    L105:
        if (r72 == null) goto L107;
        r82.b(r72);
        r72 = null;
    L107:
        r82.b(r92);
    L108:
        r92 = r92.f11173f;
        goto L97
    L109:
        if (r10 == 1) goto L86;
    L111:
        r72 = AbstractC0124f.f(r82);
        goto L86
    L89:
        if (r63 != null) goto L91;
        r63 = new ArrayList();
    L91:
        r63.add(r72);
    L112:
        r15 = r15.f11172e;
    L113:
        r55 = r55.s();
        if (r55 == null) goto L118;
        D0.Y r16 = r55.f1052B;
        if (r16 == null) goto L118;
        r15 = (D0.r0) r16.f1204e;
    L118:
        r15 = null;
        goto L79
    L119:
        if (r63 == null) goto L126;
        int r17 = r63.size() - 1;
        if (r17 < 0) goto L126;
    L122:
        int r56 = r17 - 1;
        ((C1983a) r63.get(r17)).getClass();
        if (r56 < 0) goto L126;
        r17 = r56;
    L126:
        AbstractC1005p r18 = r135.f11168a;
        U.d r57 = null;
    L127:
        if (r18 == null) goto L151;
        if ((r18 instanceof C1983a) == true) goto L130;
        if ((r18.f11170c & 16384) == 0) goto L150;
        if ((r18 instanceof AbstractC0132n) == false) goto L150;
        AbstractC1005p r73 = ((AbstractC0132n) r18).f1296t;
        int r83 = 0;
    L136:
        if (r73 == null) goto L148;
        if ((r73.f11170c & 16384) == 0) goto L147;
        r83 = r83 + 1;
        if (r83 != 1) goto L142;
        r18 = r73;
        goto L147
    L142:
        if (r57 != null) goto L144;
        r57 = new U.d(new AbstractC1005p[16]);
    L144:
        if (r18 == null) goto L146;
        r57.b(r18);
        r18 = null;
    L146:
        r57.b(r73);
    L147:
        r73 = r73.f11173f;
        goto L136
    L148:
        if (r83 == 1) goto L127;
    L150:
        r18 = AbstractC0124f.f(r57);
        goto L127
    L130:
        C1983a r19 = (C1983a) r18;
        goto L150
    L151:
        AbstractC1005p r136 = r135.f11168a;
        U.d r110 = null;
    L152:
        if (r136 == null) goto L176;
        if ((r136 instanceof C1983a) == true) goto L155;
        if ((r136.f11170c & 16384) == 0) goto L175;
        if ((r136 instanceof AbstractC0132n) == false) goto L175;
        AbstractC1005p r58 = ((AbstractC0132n) r136).f1296t;
        int r74 = 0;
    L161:
        if (r58 == null) goto L173;
        if ((r58.f11170c & 16384) == 0) goto L172;
        r74 = r74 + 1;
        if (r74 != 1) goto L167;
        r136 = r58;
        goto L172
    L167:
        if (r110 != null) goto L169;
        r110 = new U.d(new AbstractC1005p[16]);
    L169:
        if (r136 == null) goto L171;
        r110.b(r136);
        r136 = null;
    L171:
        r110.b(r58);
    L172:
        r58 = r58.f11173f;
        goto L161
    L173:
        if (r74 == 1) goto L152;
    L175:
        r136 = AbstractC0124f.f(r110);
        goto L152
    L155:
        C1983a r137 = (C1983a) r136;
        goto L175
    L176:
        if (r63 == null) goto L261;
        int r138 = r63.size();
        int r111 = 0;
    L178:
        if (r111 >= r138) goto L264;
        C0204o r32 = ((C1983a) r63.get(r111)).f17132s;
        r111 = r111 + 1;
        goto L178
    L264:
        return false;
    L261:
        return false;
    L181:
        throw new IllegalStateException("visitAncestors called on an unattached node");
    L260:
        return false;
    L63:
        r53 = r53.f11172e;
    L64:
        r134 = r134.s();
        if (r134 == null) goto L69;
        D0.Y r59 = r134.f1052B;
        if (r59 == null) goto L69;
        r53 = (D0.r0) r59.f1204e;
    L69:
        r53 = null;
        goto L32
    L70:
        r6 = null;
        goto L71
    L73:
        throw new IllegalStateException("visitAncestors called on an unattached node");
    L74:
        r62 = null;
        goto L75
    L183:
        throw new IllegalStateException("Dispatching rotary event while focus system is invalidated.");
    L24:
        r1.S.a(r14, r44);
        goto L25
    L20:
        r1.S.a(r14, r42);
        goto L21
    L185:
        if ((p(r13) & 1) != 0) goto L262;
        r02 = false;
    L262:
        return r02;
    L263:
        return super.dispatchGenericMotionEvent(r13);
    L191:
        return super.dispatchGenericMotionEvent(r13);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent r24) {
        boolean r32 = this.f1788y0;
        RunnableC0079d r42 = this.f1786x0;
        if (r32 == false) goto L6;
        removeCallbacks(r42);
        r42.run();
    L6:
        if (s(r24) == false) goto L8;
        return false;
    L8:
        if (isAttachedToWindow() == false) goto L77;
        O r33 = this.f1773r;
        AccessibilityManager r6 = r33.g;
        if (r6.isEnabled() == true) goto L13;
    L15:
        boolean r62 = false;
    L17:
        if (r62 == false) goto L47;
        int r63 = r24.getAction();
        B r14 = r33.f1896d;
        if (r63 != 7) goto L22;
    L31:
        float r64 = r24.getX();
        float r9 = r24.getY();
        r14.w(true);
        C0136s r15 = new C0136s();
        D0.F r8 = r14.getRoot();
        long r10 = I2.b.j(r64, r9);
        D0.Y r65 = r8.f1052B;
        D0.d0 r82 = (D0.d0) r65.f1203d;
        l0.O r92 = D0.d0.f1231J;
        ((D0.d0) r65.f1203d).H0(D0.d0.N, r82.A0(r10), r15, true, true);
        int r66 = AbstractC1546l.d0(r15);
    L32:
        if ((-1) >= r66) goto L35;
        Object r83 = r15.f1308a[r66];
        kotlin.jvm.internal.l.e(r83, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
        D0.F r84 = AbstractC0124f.v((AbstractC1005p) r83);
        if (r14.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().get(r84) != null) goto L35;
        if (r84.f1052B.f(8) == false) goto L41;
        int r93 = r33.z(r84.f1063b);
        if (Y.s(AbstractC0552a.o(r84, false)) == false) goto L41;
        int r152 = r93;
    L43:
        r14.getAndroidViewsHandler$ui_release().dispatchGenericMotionEvent(r24);
        int r22 = r33.f1897e;
        if (r22 == r152) goto L47;
        r33.f1897e = r152;
        O.D(r33, r152, 128, null, 12);
        O.D(r33, r22, 256, null, 12);
    L41:
        r66 = r66 - 1;
    L35:
        r152 = Integer.MIN_VALUE;
        goto L43
    L22:
        if (r63 == 9) goto L31;
        if (r63 != 10) goto L47;
        int r23 = r33.f1897e;
        if (r23 == Integer.MIN_VALUE) goto L30;
        if (r23 == Integer.MIN_VALUE) goto L47;
        r33.f1897e = Integer.MIN_VALUE;
        O.D(r33, Integer.MIN_VALUE, 128, null, 12);
        O.D(r33, r23, 256, null, 12);
        goto L47
    L30:
        r14.getAndroidViewsHandler$ui_release().dispatchGenericMotionEvent(r24);
    L47:
        int r25 = r24.getActionMasked();
        if (r25 == 7) goto L63;
        if (r25 == 10) goto L52;
    L50:
        int r26 = 1;
    L67:
        if ((p(r24) & r26) != 0) goto L69;
        return false;
    L69:
        return r26;
    L52:
        if (t(r24) == false) goto L50;
        if (r24.getToolType(0) == 3) goto L56;
    L58:
        MotionEvent r27 = this.f1776s0;
        if (r27 == null) goto L61;
        r27.recycle();
    L61:
        this.f1776s0 = MotionEvent.obtainNoHistory(r24);
        this.f1788y0 = true;
        postDelayed(r42, 8);
        return false;
    L56:
        if (r24.getButtonState() == 0) goto L58;
        return false;
    L63:
        r26 = 1;
        if (u(r24) == true) goto L67;
        return false;
    L13:
        if (r6.isTouchExplorationEnabled() == false) goto L15;
        r62 = true;
        goto L17
    L77:
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent r42) {
        if (isFocused() == false) goto L11;
        int r02 = r42.getMetaState();
        this.f1763m.getClass();
        x0.u r12 = new x0.u(r02);
        q1.f2111b.setValue(r12);
        InterfaceC1218g r03 = getFocusOwner();
        androidx.compose.ui.focus.b r04 = (androidx.compose.ui.focus.b) r03;
        if (r04.b(r42, C1217f.f12633b) == false) goto L7;
    L10:
        return true;
    L7:
        if (super.dispatchKeyEvent(r42) == true) goto L10;
        return false;
    L11:
        InterfaceC1218g r05 = getFocusOwner();
        androidx.compose.ui.focus.b r06 = (androidx.compose.ui.focus.b) r05;
        return r06.b(r42, new C0110l(6, this, r42));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent r11) {
        if (isFocused() == false) goto L51;
        androidx.compose.ui.focus.b r02 = (androidx.compose.ui.focus.b) getFocusOwner();
        if (r02.g.a() == false) goto L7;
        System.out.println("FocusRelatedWarning: Dispatching intercepted soft keyboard event while the focus system is invalidated.");
        goto L51
    L7:
        j0.r r03 = AbstractC1215d.g(r02.f9067f);
        if (r03 == null) goto L51;
        AbstractC1005p r12 = r03.f11168a;
        if (r12.f11180r == false) goto L49;
        D0.F r04 = AbstractC0124f.v(r03);
    L12:
        if (r04 == null) goto L51;
        if ((((AbstractC1005p) r04.f1052B.f1205f).f11171d & 131072) == 0) goto L42;
    L15:
        if (r12 == null) goto L42;
        if ((r12.f11170c & 131072) == 0) goto L41;
        AbstractC1005p r22 = r12;
        U.d r52 = null;
    L19:
        if (r22 == null) goto L41;
        if ((r22.f11170c & 131072) == 0) goto L40;
        if ((r22 instanceof AbstractC0132n) == false) goto L40;
        AbstractC1005p r6 = ((AbstractC0132n) r22).f1296t;
        int r7 = 0;
    L26:
        if (r6 == null) goto L38;
        if ((r6.f11170c & 131072) == 0) goto L37;
        r7 = r7 + 1;
        if (r7 != 1) goto L32;
        r22 = r6;
        goto L37
    L32:
        if (r52 != null) goto L34;
        r52 = new U.d(new AbstractC1005p[16]);
    L34:
        if (r22 == null) goto L36;
        r52.b(r22);
        r22 = null;
    L36:
        r52.b(r6);
    L37:
        r6 = r6.f11173f;
        goto L26
    L38:
        if (r7 == 1) goto L19;
    L40:
        r22 = AbstractC0124f.f(r52);
    L41:
        r12 = r12.f11172e;
    L42:
        r04 = r04.s();
        if (r04 == null) goto L47;
        D0.Y r13 = r04.f1052B;
        if (r13 == null) goto L47;
        r12 = (D0.r0) r13.f1204e;
    L47:
        r12 = null;
        goto L12
    L49:
        throw new IllegalStateException("visitAncestors called on an unattached node");
    L51:
        return super.dispatchKeyEventPreIme(r11);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchProvideStructure(ViewStructure r32) {
        if (Build.VERSION.SDK_INT >= 28) goto L5;
        P.f1918a.a(r32, getView());
        return;
    L5:
        super.dispatchProvideStructure(r32);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent r6) {
        if (this.f1788y0 == false) goto L14;
        RunnableC0079d r02 = this.f1786x0;
        removeCallbacks(r02);
        MotionEvent r22 = this.f1776s0;
        kotlin.jvm.internal.l.d(r22);
        if (r6.getActionMasked() == 0) goto L7;
    L12:
        r02.run();
        goto L14
    L7:
        if (r22.getSource() != r6.getSource()) goto L12;
        if (r22.getToolType(0) != r6.getToolType(0)) goto L12;
        this.f1788y0 = false;
    L14:
        if (s(r6) == false) goto L16;
        return false;
    L16:
        if (isAttachedToWindow() == true) goto L19;
        return false;
    L19:
        if (r6.getActionMasked() == 2) goto L21;
    L23:
        int r62 = p(r6);
        if ((r62 & 2) == 0) goto L27;
        getParent().requestDisallowInterceptTouchEvent(true);
    L27:
        if ((r62 & 1) != 0) goto L29;
        return false;
    L29:
        return true;
    L21:
        if (u(r6) == true) goto L23;
        return false;
    }

    @Override // androidx.lifecycle.InterfaceC0689e
    public final /* synthetic */ void f(InterfaceC0703t r12) {
    }

    public final View findViewByAccessibilityIdTraversal(int r8) {
        View r22 = null;
        if (Build.VERSION.SDK_INT < 29) goto L8;
        Method r32 = View.class.getDeclaredMethod("findViewByAccessibilityIdTraversal", new Class[]{Integer.TYPE});     // Catch: NoSuchMethodException -> L10
        r32.setAccessible(true);     // Catch: NoSuchMethodException -> L10
        Object r82 = r32.invoke(this, new Object[]{Integer.valueOf(r8)});     // Catch: NoSuchMethodException -> L10
        if ((r82 instanceof View) == false) goto L11;
        r22 = (View) r82;     // Catch: NoSuchMethodException -> L10
    L11:
        goto L9
    L8:
        r22 = o(this, r8);     // Catch: NoSuchMethodException -> L10
    L9:
        return r22;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final View focusSearch(View r52, int r6) {
        if (r52 == null) goto L11;
        C1244d r02 = AbstractC1215d.d(r52);
        C1213b r12 = AbstractC1215d.K(r6);
        if (r12 == null) goto L6;
        int r13 = r12.f12625a;
    L7:
        InterfaceC1218g r22 = getFocusOwner();
        androidx.compose.ui.focus.b r23 = (androidx.compose.ui.focus.b) r22;
        if (kotlin.jvm.internal.l.c(r23.c(r13, r02, C0204o.f2103c), Boolean.TRUE) == false) goto L11;
        return this;
    L6:
        r13 = 6;
    L11:
        return super.focusSearch(r52, r6);
    }

    public /* bridge */ /* synthetic */ InterfaceC0184f getAccessibilityManager() {
        return m0getAccessibilityManager();
    }

    public final C0212s0 getAndroidViewsHandler$ui_release() {
        if (this.f1732I != null) goto L5;
        C0212s0 r02 = new C0212s0(getContext());
        this.f1732I = r02;
        addView(r02, -1);
        requestLayout();
    L5:
        C0212s0 r03 = this.f1732I;
        kotlin.jvm.internal.l.d(r03);
        return r03;
    }

    public f0.b getAutofill() {
        return this.f1726D;
    }

    public f0.f getAutofillTree() {
        return this.f1781v;
    }

    /* renamed from: getClipboardManager, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ InterfaceC0222x0 m1getClipboardManager() {
        return getClipboardManager();
    }

    public final B5.c getConfigurationChangeObserver() {
        return this.f1724C;
    }

    public final g0.c getContentCaptureManager$ui_release() {
        return this.f1775s;
    }

    public InterfaceC1696j getCoroutineContext() {
        return this.f1754f;
    }

    public Y0.b getDensity() {
        return (Y0.b) this.f1750d.getValue();
    }

    public InterfaceC1135b getDragAndDropManager() {
        return this.f1761l;
    }

    public InterfaceC1218g getFocusOwner() {
        return this.f1752e;
    }

    @Override // android.view.View
    public final void getFocusedRect(Rect r32) {
        C1244d r02 = A();
        if (r02 == null) goto L5;
        r32.left = Math.round(r02.f12875a);
        r32.top = Math.round(r02.f12876b);
        r32.right = Math.round(r02.f12877c);
        r32.bottom = Math.round(r02.f12878d);
        C1514n r03 = C1514n.f14137a;
    L6:
        if (r03 != null) goto L9;
        super.getFocusedRect(r32);
        return;
    L9:
        return;
    L5:
        r03 = null;
        goto L6
    }

    public R0.d getFontFamilyResolver() {
        return (R0.d) this.f1762l0.getValue();
    }

    public R0.c getFontLoader() {
        return this.f1760k0;
    }

    public l0.C getGraphicsContext() {
        return this.f1779u;
    }

    public InterfaceC1707a getHapticFeedBack() {
        return this.f1768o0;
    }

    public boolean getHasPendingMeasureOrLayout() {
        return this.M.f1187b.O();
    }

    public InterfaceC1774b getInputModeManager() {
        return this.f1770p0;
    }

    public final long getLastMatrixRecalculationAnimationTime$ui_release() {
        return this.f1740T;
    }

    @Override // android.view.View, android.view.ViewParent
    public Y0.k getLayoutDirection() {
        return (Y0.k) this.f1766n0.getValue();
    }

    public long getMeasureIteration() {
        D0.U r02 = this.M;
        if (r02.f1188c == true) goto L5;
        D5.b.O("measureIteration should be only used during the measure/layout pass");
        throw null;
    L5:
        return r02.g;
    }

    public C0.c getModifierLocalManager() {
        return this.f1772q0;
    }

    public B0.N getPlacementScope() {
        int r02 = B0.Q.f432b;
        return new B0.C(this, 1);
    }

    public InterfaceC1924m getPointerIconService() {
        return this.f1727D0;
    }

    public D0.F getRoot() {
        return this.f1767o;
    }

    public D0.p0 getRootForTest() {
        return this.f1769p;
    }

    public final boolean getScrollCaptureInProgress$ui_release() {
        if (Build.VERSION.SDK_INT < 31) goto L8;
        J0.k r02 = this.f1725C0;
        if (r02 != null) goto L7;
        return false;
    L7:
        return ((Boolean) r02.f3102a.getValue()).booleanValue();
    L8:
        return false;
    }

    public K0.p getSemanticsOwner() {
        return this.f1771q;
    }

    public D0.H getSharedDrawScope() {
        return this.f1748c;
    }

    public boolean getShowLayoutBounds() {
        return this.f1731H;
    }

    public D0.l0 getSnapshotObserver() {
        return this.f1730G;
    }

    public InterfaceC0183e1 getSoftwareKeyboardController() {
        return this.f1759j0;
    }

    public S0.C getTextInputService() {
        return this.f1757h0;
    }

    public InterfaceC0186f1 getTextToolbar() {
        return this.f1774r0;
    }

    public i1 getViewConfiguration() {
        return this.N;
    }

    public final C0200m getViewTreeOwners() {
        return (C0200m) this.f1747b0.getValue();
    }

    public p1 getWindowInfo() {
        return this.f1763m;
    }

    @Override // androidx.lifecycle.InterfaceC0689e
    public final /* synthetic */ void h(InterfaceC0703t r12) {
    }

    @Override // androidx.lifecycle.InterfaceC0689e
    public final /* synthetic */ void k(InterfaceC0703t r12) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f1763m.f2112a.setValue(Boolean.valueOf(hasWindowFocus()));
        r(getRoot());
        q(getRoot());
        getSnapshotObserver().f1288a.d();
        if (l() == false) goto L7;
        f0.a r02 = this.f1726D;
        if (r02 == null) goto L7;
        f0.e.f11891a.a(r02);
    L7:
        InterfaceC0703t r03 = androidx.lifecycle.Q.d(this);
        V1.e r12 = K2.h.x(this);
        C0200m r22 = getViewTreeOwners();
        if (r22 == null) goto L14;
        if (r03 == null) goto L25;
        if (r12 == null) goto L25;
        InterfaceC0703t r42 = r22.f2090a;
        if (r03 != r42) goto L14;
        if (r12 != r42) goto L14;
    L25:
        if (isInTouchMode() == false) goto L27;
        int r04 = 1;
    L28:
        C1775c r13 = this.f1770p0;
        r13.getClass();
        r13.f15865a.setValue(new C1773a(r04));
        C0200m r05 = getViewTreeOwners();
        if (r05 == null) goto L31;
        C0705v r06 = r05.f2090a.h();
    L32:
        if (r06 == null) goto L37;
        r06.a(this);
        r06.a(this.f1775s);
        getViewTreeObserver().addOnGlobalLayoutListener(this.f1751d0);
        getViewTreeObserver().addOnScrollChangedListener(this.f1753e0);
        getViewTreeObserver().addOnTouchModeChangeListener(this.f1755f0);
        if (Build.VERSION.SDK_INT < 31) goto L43;
        V.f1945a.b(this);
        return;
    L43:
        return;
    L37:
        D5.b.Q("No lifecycle owner exists");
        throw null;
    L31:
        r06 = null;
        goto L32
    L27:
        r04 = 2;
    L14:
        if (r03 == null) goto L42;
        if (r12 == null) goto L40;
        if (r22 == null) goto L20;
        C0705v r23 = r22.f2090a.h();
        if (r23 == null) goto L20;
        r23.f(this);
    L20:
        r03.h().a(this);
        C0200m r24 = new C0200m(r03, r12);
        set_viewTreeOwners(r24);
        B5.c r07 = this.f1749c0;
        if (r07 == null) goto L23;
        r07.invoke(r24);
    L23:
        this.f1749c0 = null;
        goto L25
    L40:
        throw new IllegalStateException("Composed into the View which doesn't propagateViewTreeSavedStateRegistryOwner!");
    L42:
        throw new IllegalStateException("Composed into the View which doesn't propagate ViewTreeLifecycleOwner!");
    }

    @Override // android.view.View
    public final boolean onCheckIsTextEditor() {
        C1008s r02 = (C1008s) this.f1758i0.get();
        Object r12 = null;
        if (r02 == null) goto L5;
        Object r03 = r02.f11182b;
    L6:
        C0188g0 r04 = (C0188g0) r03;
        if (r04 == null) goto L9;
        C1008s r05 = (C1008s) r04.f2045d.get();
        if (r05 == null) goto L14;
        r12 = r05.f11182b;
    L14:
        if (((L0) r12) != null) goto L16;
        return false;
    L16:
        if ((!r1.f1869e) == true) goto L18;
        return false;
    L18:
        return true;
    L9:
        return this.f1756g0.f6640d;
    L5:
        r03 = null;
        goto L6
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration r6) {
        super.onConfigurationChanged(r6);
        setDensity(T3.A.a(getContext()));
        int r02 = Build.VERSION.SDK_INT;
        int r12 = 0;
        if (r02 < 31) goto L5;
        int r32 = AbstractC0192i.a(r6);
    L7:
        if (r32 == this.f1764m0) goto L11;
        if (r02 < 31) goto L10;
        r12 = AbstractC0192i.a(r6);
    L10:
        this.f1764m0 = r12;
        setFontFamilyResolver(K2.h.t(getContext()));
    L11:
        this.f1724C.invoke(r6);
        return;
    L5:
        r32 = 0;
        goto L7
    }

    @Override // android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo r15) {
        int r02 = 7;
        C1008s r22 = (C1008s) this.f1758i0.get();
        InputConnection r32 = null;
        if (r22 == null) goto L5;
        Object r23 = r22.f11182b;
    L6:
        C0188g0 r24 = (C0188g0) r23;
        if (r24 != null) goto L93;
        S0.F r25 = this.f1756g0;
        if (r25.f6640d == false) goto L124;
        S0.m r33 = r25.f6643h;
        S0.B r42 = r25.g;
        int r52 = r33.f6696e;
        boolean r6 = S0.l.a(r52, 1);
        boolean r7 = r33.f6692a;
        int r8 = 0;
        if (r6 == false) goto L16;
        if (r7 == false) goto L36;
    L14:
        r8 = 6;
    L36:
        r15.imeOptions = r8;
        int r53 = r33.f6695d;
        if (S0.o.a(r53, 1) == false) goto L40;
        r15.inputType = 1;
    L63:
        if (r7 == true) goto L70;
        int r54 = r15.inputType;
        if ((r54 & 1) != 1) goto L70;
        r15.inputType = r54 | 131072;
        if (S0.l.a(r33.f6696e, 1) == false) goto L70;
        r15.imeOptions |= 1073741824;
    L70:
        if ((r15.inputType & 1) != 1) goto L83;
        int r55 = r33.f6693b;
        if (S0.n.a(r55, 1) == false) goto L75;
        r15.inputType |= 4096;
    L81:
        if (r33.f6694c == false) goto L83;
        r15.inputType |= 32768;
        goto L83
    L75:
        if (S0.n.a(r55, 2) == false) goto L78;
        r15.inputType |= 8192;
        goto L81
    L78:
        if (S0.n.a(r55, 3) == false) goto L81;
        r15.inputType |= 16384;
    L83:
        long r56 = r42.f6626b;
        int r12 = M0.I.f3713c;
        r15.initialSelStart = (int) (r56 >> 32);
        r15.initialSelEnd = (int) (r56 & 4294967295L);
        w1.c.a(r15, r42.f6625a.f3739a);
        r15.imeOptions |= 33554432;
        if (I1.j.c() == false) goto L87;
        I1.j.a().h(r15);
    L87:
        S0.x r03 = new S0.x(r25.g, new C2.f(r25, r02), r25.f6643h.f6694c);
        r25.f6644i.add(new WeakReference(r03));
        return r03;
    L40:
        if (S0.o.a(r53, 2) == false) goto L43;
        r15.inputType = 1;
        r15.imeOptions |= Integer.MIN_VALUE;
        goto L63
    L43:
        if (S0.o.a(r53, 3) == false) goto L46;
        r15.inputType = 2;
        goto L63
    L46:
        if (S0.o.a(r53, 4) == false) goto L49;
        r15.inputType = 3;
        goto L63
    L49:
        if (S0.o.a(r53, 5) == false) goto L52;
        r15.inputType = 17;
        goto L63
    L52:
        if (S0.o.a(r53, 6) == false) goto L55;
        r15.inputType = 33;
        goto L63
    L55:
        if (S0.o.a(r53, 7) == false) goto L58;
        r15.inputType = 129;
        goto L63
    L58:
        if (S0.o.a(r53, 8) == false) goto L61;
        r15.inputType = 18;
        goto L63
    L61:
        if (S0.o.a(r53, 9) == false) goto L90;
        r15.inputType = 8194;
        goto L63
    L90:
        throw new IllegalStateException("Invalid Keyboard Type");
    L16:
        if (S0.l.a(r52, 0) == false) goto L19;
        r8 = 1;
        goto L36
    L19:
        if (S0.l.a(r52, 2) == false) goto L22;
        r8 = 2;
        goto L36
    L22:
        if (S0.l.a(r52, 6) == false) goto L25;
        r8 = 5;
        goto L36
    L25:
        if (S0.l.a(r52, 5) == false) goto L28;
        r8 = 7;
        goto L36
    L28:
        if (S0.l.a(r52, 3) == false) goto L31;
        r8 = 3;
        goto L36
    L31:
        if (S0.l.a(r52, 4) == false) goto L34;
        r8 = 4;
        goto L36
    L34:
        if (S0.l.a(r52, 7) == true) goto L14;
        throw new IllegalStateException("invalid ImeAction");
    L124:
        return null;
    L93:
        C1008s r04 = (C1008s) r24.f2045d.get();
        if (r04 == null) goto L96;
        Object r05 = r04.f11182b;
    L97:
        L0 r06 = (L0) r05;
        if (r06 == null) goto L121;
        Object r13 = r06.f1867c;
        monitor-enter(r13);
    L118:
        th = move-exception;
        throw th;
    L102:
        if (r06.f1869e == false) goto L105;
        monitor-exit(r13);
        goto L121
    L105:
        I.D r152 = r06.f1865a.a(r15);     // Catch: Throwable -> L118
        C0045n r26 = new C0045n(r06, 10);     // Catch: Throwable -> L118
        int r34 = Build.VERSION.SDK_INT;     // Catch: Throwable -> L118
        if (r34 < 34) goto L109;
        r32 = new S0.t(r152, r26);     // Catch: Throwable -> L118
    L115:
        r06.f1868d.b(new WeakReference(r32));     // Catch: Throwable -> L118
        monitor-exit(r13);
        goto L121
    L109:
        if (r34 < 25) goto L112;
        r32 = new S0.s(r152, r26);     // Catch: Throwable -> L118
        goto L115
    L112:
        if (r34 < 24) goto L114;
        r32 = new S0.q(r152, r26);     // Catch: Throwable -> L118
        goto L115
    L114:
        r32 = new S0.p(r152, r26);     // Catch: Throwable -> L118
    L121:
        return r32;
    L96:
        r05 = null;
        goto L97
    L5:
        r23 = null;
        goto L6
    }

    @Override // android.view.View
    public final void onCreateVirtualViewTranslationRequests(long[] r32, int[] r42, Consumer r52) {
        g0.c r02 = this.f1775s;
        r02.getClass();
        C1118a.f12110a.b(r02, r32, r42, r52);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c0.v r02 = getSnapshotObserver().f1288a;
        C0091p r12 = r02.g;
        if (r12 == null) goto L5;
        r12.d();
    L5:
        r02.b();
        C0200m r03 = getViewTreeOwners();
        if (r03 == null) goto L8;
        C0705v r04 = r03.f2090a.h();
    L9:
        if (r04 == null) goto L19;
        r04.f(this.f1775s);
        r04.f(this);
        if (l() == false) goto L15;
        f0.a r05 = this.f1726D;
        if (r05 == null) goto L15;
        f0.e.f11891a.b(r05);
    L15:
        getViewTreeObserver().removeOnGlobalLayoutListener(this.f1751d0);
        getViewTreeObserver().removeOnScrollChangedListener(this.f1753e0);
        getViewTreeObserver().removeOnTouchModeChangeListener(this.f1755f0);
        if (Build.VERSION.SDK_INT < 31) goto L21;
        V.f1945a.a(this);
        return;
    L21:
        return;
    L19:
        D5.b.Q("No lifecycle owner exists");
        throw null;
    L8:
        r04 = null;
        goto L9
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean r22, int r32, Rect r42) {
        super.onFocusChanged(r22, r32, r42);
        if (r22 == false) goto L5;
        return;
    L5:
        if (hasFocus() == true) goto L17;
        androidx.compose.ui.focus.b r23 = (androidx.compose.ui.focus.b) getFocusOwner();
        K.K r33 = r23.f9068h;
        boolean r43 = r33.f3186b;
        j0.r r24 = r23.f9067f;
        if (r43 == false) goto L15;
        AbstractC1215d.e(r24, true);
        return;
    L15:
        r33.f3186b = true;     // Catch: Throwable -> L11
        AbstractC1215d.e(r24, true);     // Catch: Throwable -> L11
        K.K.b(r33);
        return;
    L11:
        th = move-exception;
        K.K.b(r33);
        throw th;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r22, int r32, int r42, int r52, int r6) {
        C0223y r23 = this.f1790z0;
        this.M.j(r23);
        this.f1734K = null;
        M();
        if (this.f1732I == null) goto L6;
        getAndroidViewsHandler$ui_release().layout(0, 0, r52 - r32, r6 - r42);
        return;
    }

    @Override // android.view.View
    public final void onMeasure(int r9, int r10) {
        D0.U r02 = this.M;
        Trace.beginSection("AndroidOwner:onMeasure");
    L6:
        th = move-exception;
        Trace.endSection();
        throw th;
    L4:
        if (isAttachedToWindow() == true) goto L8;
        r(getRoot());     // Catch: Throwable -> L6
    L8:
        long r12 = n(r9);     // Catch: Throwable -> L6
        int r32 = (int) (r12 >>> 32);     // Catch: Throwable -> L6
        int r13 = (int) (r12 & 4294967295L);     // Catch: Throwable -> L6
        long r6 = n(r10);     // Catch: Throwable -> L6
        int r102 = (int) (4294967295L & r6);     // Catch: Throwable -> L6
        int r92 = Math.min((int) (r6 >>> 32), 262142);     // Catch: Throwable -> L6
        int r42 = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
        if (r102 != Integer.MAX_VALUE) goto L11;
        int r103 = Integer.MAX_VALUE;
    L12:
        if (r103 != Integer.MAX_VALUE) goto L14;
        int r22 = r92;
    L15:
        int r23 = AbstractC0552a.t(r22);     // Catch: Throwable -> L6
        if (r13 == Integer.MAX_VALUE) goto L19;
        r42 = Math.min(r23, r13);     // Catch: Throwable -> L6
    L19:
        long r93 = AbstractC0552a.k(Math.min(r23, r32), r42, r92, r103);     // Catch: Throwable -> L6
        Y0.a r14 = this.f1734K;     // Catch: Throwable -> L6
        if (r14 != null) goto L23;
        this.f1734K = new Y0.a(r93);     // Catch: Throwable -> L6
        this.L = false;     // Catch: Throwable -> L6
    L25:
        r02.q(r93);     // Catch: Throwable -> L6
        r02.l();     // Catch: Throwable -> L6
        setMeasuredDimension(getRoot().f1053C.f1161r.f423a, getRoot().f1053C.f1161r.f424b);     // Catch: Throwable -> L6
        if (this.f1732I == null) goto L28;
        getAndroidViewsHandler$ui_release().measure(View.MeasureSpec.makeMeasureSpec(getRoot().f1053C.f1161r.f423a, 1073741824), View.MeasureSpec.makeMeasureSpec(getRoot().f1053C.f1161r.f424b, 1073741824));     // Catch: Throwable -> L6
    L28:
        Trace.endSection();
        return;
    L23:
        if (Y0.a.b(r14.f7344a, r93) == true) goto L25;
        this.L = true;     // Catch: Throwable -> L6
        goto L25
    L14:
        r22 = r103;
        goto L15
    L11:
        r103 = Math.min(r102, 262142);     // Catch: Throwable -> L6
        goto L12
    }

    @Override // android.view.View
    public final void onProvideAutofillVirtualStructure(ViewStructure r9, int r10) {
        if (l() == false) goto L19;
        if (r9 == null) goto L23;
        f0.a r102 = this.f1726D;
        if (r102 == null) goto L24;
        f0.c r02 = f0.c.f11889a;
        f0.f r12 = r102.f11887b;
        int r22 = r02.a(r9, r12.f11892a.size());
        Iterator r13 = r12.f11892a.entrySet().iterator();
    L9:
        if (r13.hasNext() == false) goto L25;
        Map.Entry r32 = (Map.Entry) r13.next();
        int r42 = ((Number) r32.getKey()).intValue();
        if (r32.getValue() != null) goto L18;
        ViewStructure r6 = r02.b(r9, r22);
        if (r6 != null) goto L15;
        r22 = r22 + 1;
        goto L9
    L15:
        f0.d r7 = f0.d.f11890a;
        AutofillId r92 = r7.a(r9);
        kotlin.jvm.internal.l.d(r92);
        r7.g(r6, r92, r42);
        r02.d(r6, r42, r102.f11886a.getContext().getPackageName(), null, null);
        r7.h(r6, 1);
        throw null;
    L18:
        throw new ClassCastException();
    L25:
        return;
    L24:
        return;
    L23:
        return;
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int r32) {
        if (this.f1746b == false) goto L16;
        Y0.k r02 = Y0.k.f7360a;
        if (r32 != 0) goto L7;
        Y0.k r33 = r02;
    L11:
        if (r33 == null) goto L14;
        r02 = r33;
    L14:
        setLayoutDirection(r02);
        return;
    L7:
        if (r32 == 1) goto L9;
        r33 = null;
        goto L11
    L9:
        r33 = Y0.k.f7361b;
        goto L11
    }

    @Override // android.view.View
    public final void onScrollCaptureSearch(Rect r22, Point r32, Consumer r42) {
        if (Build.VERSION.SDK_INT < 31) goto L8;
        J0.k r23 = this.f1725C0;
        if (r23 == null) goto L9;
        r23.a(this, getSemanticsOwner(), getCoroutineContext(), r42);
        return;
    L9:
        return;
    }

    @Override // android.view.View
    public final void onVirtualViewTranslationResponses(LongSparseArray r32) {
        g0.c r02 = this.f1775s;
        r02.getClass();
        C1118a.f12110a.c(r02, r32);
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean r32) {
        Boolean r02 = Boolean.valueOf(r32);
        this.f1763m.f2112a.setValue(r02);
        this.f1723B0 = true;
        super.onWindowFocusChanged(r32);
        if (r32 == false) goto L8;
        boolean r33 = K0.a();
        if (getShowLayoutBounds() == r33) goto L9;
        setShowLayoutBounds(r33);
        q(getRoot());
        return;
    L9:
        return;
    }

    public final int p(MotionEvent r17) {
        float[] r12 = this.f1738R;
        removeCallbacks(this.f1784w0);
        this.f1740T = AnimationUtils.currentAnimationTimeMillis();     // Catch: Throwable -> L100
        this.A0.a(this, r12);     // Catch: Throwable -> L100
        Y.r(r12, this.f1739S);     // Catch: Throwable -> L100
        long r13 = l0.G.b(I2.b.j(r17.getX(), r17.getY()), r12);     // Catch: Throwable -> L100
        this.f1742V = I2.b.j(r17.getRawX() - C1243c.d(r13), r17.getRawY() - C1243c.e(r13));     // Catch: Throwable -> L100
        boolean r9 = true;
        this.f1741U = true;     // Catch: Throwable -> L100
        w(false);     // Catch: Throwable -> L100
        Trace.beginSection("AndroidOwner:onTouch");     // Catch: Throwable -> L100
        int r10 = r17.getActionMasked();     // Catch: Throwable -> L10
        MotionEvent r11 = this.f1776s0;     // Catch: Throwable -> L10
        if (r11 != null) goto L7;
    L9:
        boolean r132 = false;
    L12:
        O.D r15 = this.f1722B;
        if (r11 == null) goto L37;
        if (r11.getSource() == r17.getSource()) goto L17;
    L20:
        boolean r14 = true;
    L21:
        if (r14 == false) goto L37;
        if (r11.getButtonState() != 0) goto L35;
        int r16 = r11.getActionMasked();     // Catch: Throwable -> L10
        if (r16 == 0) goto L35;
        if (r16 == 2) goto L35;
        if (r16 == 6) goto L35;
        if (r11.getActionMasked() == 10) goto L37;
        if (r132 == false) goto L37;
        K(r11, 10, r11.getEventTime(), true);     // Catch: Throwable -> L10
    L35:
        r15.k();     // Catch: Throwable -> L10
        goto L37
    L17:
        if (r11.getToolType(0) != r17.getToolType(0)) goto L20;
        r14 = false;
    L37:
        if (r17.getToolType(0) != 3) goto L39;
        boolean r18 = true;
    L41:
        if (r132 == true) goto L48;
        if (r18 == false) goto L48;
        if (r10 == 3) goto L48;
        if (r10 == 9) goto L48;
        if (t(r17) == false) goto L48;
        int r122 = 9;
        K(r17, 9, r17.getEventTime(), true);     // Catch: Throwable -> L10
    L49:
        if (r11 == null) goto L51;
        r11.recycle();     // Catch: Throwable -> L10
    L51:
        MotionEvent r19 = this.f1776s0;     // Catch: Throwable -> L10
        if (r19 != null) goto L54;
    L96:
        this.f1776s0 = MotionEvent.obtainNoHistory(r17);     // Catch: Throwable -> L10
        int r02 = J(r17);     // Catch: Throwable -> L10
        Trace.endSection();     // Catch: Throwable -> L100
        this.f1741U = false;
        return r02;
    L54:
        if (r19.getAction() != 10) goto L96;
        MotionEvent r110 = this.f1776s0;     // Catch: Throwable -> L10
        if (r110 == null) goto L58;
        int r111 = r110.getPointerId(0);     // Catch: Throwable -> L10
    L59:
        int r22 = r17.getAction();     // Catch: Throwable -> L10
        C1915d r32 = this.f1721A;
        if (r22 != r122) goto L67;
        if (r17.getHistorySize() != 0) goto L67;
        if (r111 < 0) goto L96;
        r32.f16721c.delete(r111);     // Catch: Throwable -> L10
        r32.f16720b.delete(r111);     // Catch: Throwable -> L10
    L67:
        if (r17.getAction() != 0) goto L96;
        if (r17.getHistorySize() != 0) goto L96;
        MotionEvent r23 = this.f1776s0;     // Catch: Throwable -> L10
        float r42 = Float.NaN;
        if (r23 == null) goto L73;
        float r24 = r23.getX();     // Catch: Throwable -> L10
    L74:
        MotionEvent r52 = this.f1776s0;     // Catch: Throwable -> L10
        if (r52 == null) goto L77;
        r42 = r52.getY();     // Catch: Throwable -> L10
    L77:
        float r53 = r17.getX();     // Catch: Throwable -> L10
        float r6 = r17.getY();     // Catch: Throwable -> L10
        if (r24 == r53) goto L80;
    L82:
        boolean r25 = true;
    L83:
        MotionEvent r43 = this.f1776s0;     // Catch: Throwable -> L10
        if (r43 == null) goto L86;
        long r44 = r43.getEventTime();     // Catch: Throwable -> L10
    L88:
        if (r44 != r17.getEventTime()) goto L91;
        r9 = false;
    L91:
        if (r25 == true) goto L93;
        if (r9 == false) goto L96;
    L93:
        if (r111 < 0) goto L95;
        r32.f16721c.delete(r111);     // Catch: Throwable -> L10
        r32.f16720b.delete(r111);     // Catch: Throwable -> L10
    L95:
        ((U.d) ((C2.f) ((C1278f) r15.f4360c).f13046b).f898b).h();     // Catch: Throwable -> L10
        goto L96
    L86:
        r44 = -1;
        goto L88
    L80:
        if (r42 != r6) goto L82;
        r25 = false;
        goto L83
    L73:
        r24 = Float.NaN;
        goto L74
    L58:
        r111 = -1;
    L48:
        r122 = 9;
        goto L49
    L39:
        r18 = false;
        goto L41
    L7:
        if (r11.getToolType(0) != 3) goto L9;
        r132 = true;
    L10:
        th = move-exception;
        Trace.endSection();     // Catch: Throwable -> L100
        throw th;     // Catch: Throwable -> L100
    L100:
        th = move-exception;
        this.f1741U = false;
        throw th;
    }

    public final void r(D0.F r42) {
        int r12 = 0;
        this.M.p(r42, false);
        U.d r43 = r42.w();
        int r02 = r43.f6956c;
        if (r02 <= 0) goto L7;
        Object[] r44 = r43.f6954a;
    L5:
        r((D0.F) r44[r12]);
        r12 = r12 + 1;
        if (r12 < r02) goto L5;
        return;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int r6, Rect r7) {
        if (isFocused() == false) goto L5;
        return true;
    L5:
        int r02 = ((androidx.compose.ui.focus.b) getFocusOwner()).f9067f.v0().ordinal();
        if (r02 == 0) goto L28;
        if (r02 == 1) goto L28;
        if (r02 == 2) goto L28;
        if (r02 != 3) goto L26;
        C1213b r62 = AbstractC1215d.K(r6);
        if (r62 == null) goto L15;
        int r63 = r62.f12625a;
    L16:
        InterfaceC1218g r03 = getFocusOwner();
        if (r7 == null) goto L19;
        C1244d r12 = new C1244d(r7.left, r7.top, r7.right, r7.bottom);
    L20:
        Boolean r64 = ((androidx.compose.ui.focus.b) r03).c(r63, r12, new C0221x(r63, 0));
        if (r64 != null) goto L29;
        return false;
    L29:
        return r64.booleanValue();
    L19:
        r12 = null;
        goto L20
    L15:
        r63 = 7;
        goto L16
    L26:
        throw new I0.f();
    L28:
        return super.requestFocus(r6, r7);
    }

    public void setAccessibilityEventBatchIntervalMillis(long r22) {
        this.f1773r.f1899h = r22;
    }

    public final void setConfigurationChangeObserver(B5.c r12) {
        this.f1724C = r12;
    }

    public final void setContentCaptureManager$ui_release(g0.c r12) {
        this.f1775s = r12;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r7v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [U.d] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [U.d] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public void setCoroutineContext(InterfaceC1696j r14) {
        this.f1754f = r14;
        AbstractC1005p r142 = (AbstractC1005p) getRoot().f1052B.f1205f;
        if ((r142 instanceof C1911A) == false) goto L5;
        ((C1911A) r142).w0();
    L5:
        AbstractC1005p r02 = r142.f11168a;
        if (r02.f11180r == false) goto L66;
        AbstractC1005p r03 = r02.f11173f;
        D0.F r143 = AbstractC0124f.v(r142);
        int[] r32 = new int[16];
        U.d[] r42 = new U.d[16];
        int r6 = 0;
    L8:
        if (r143 == null) goto L65;
        if (r03 != null) goto L12;
        r03 = (AbstractC1005p) r143.f1052B.f1205f;
    L12:
        if ((r03.f11171d & 16) == 0) goto L44;
    L13:
        if (r03 == null) goto L44;
        if ((r03.f11170c & 16) == 0) goto L43;
        AbstractC0132n r7 = r03;
        ?? r9 = 0;
    L17:
        if (r7 == 0) goto L43;
        if ((r7 instanceof D0.o0) == true) goto L20;
        if ((r7.f11170c & 16) == 0) goto L42;
        if ((r7 instanceof AbstractC0132n) == false) goto L42;
        AbstractC1005p r10 = r7.f1296t;
        int r11 = 0;
        r7 = r7;
        r9 = r9;
    L28:
        if (r10 == null) goto L40;
        if ((r10.f11170c & 16) == 0) goto L39;
        r11 = r11 + 1;
        r9 = r9;
        if (r11 != 1) goto L34;
        r7 = r10;
        goto L39
    L34:
        if (r9 != 0) goto L36;
        r9 = new U.d(new AbstractC1005p[16]);
    L36:
        if (r7 == 0) goto L38;
        r9.b(r7);
        r7 = 0;
    L38:
        r9.b(r10);
    L39:
        r10 = r10.f11173f;
        r7 = r7;
        r9 = r9;
        goto L28
    L40:
        if (r11 == 1) goto L17;
    L42:
        r7 = AbstractC0124f.f(r9);
        goto L17
    L20:
        D0.o0 r72 = (D0.o0) r7;
        if ((r72 instanceof C1911A) == false) goto L42;
        ((C1911A) r72).w0();
    L43:
        r03 = r03.f11173f;
    L44:
        U.d r144 = r143.w();
        if (r144.l() == false) goto L48;
    L51:
        if (r6 <= 0) goto L63;
        int r145 = r6 - 1;
        int r04 = r32[r145];
        if (r04 < 0) goto L63;
        if (r6 <= 0) goto L62;
        U.d r73 = r42[r145];
        kotlin.jvm.internal.l.d(r73);
        if (r04 <= 0) goto L58;
        r32[r145] = r32[r145] - 1;
    L60:
        r143 = (D0.F) r73.f6954a[r04];
    L64:
        r03 = null;
        goto L8
    L58:
        if (r04 != 0) goto L60;
        r42[r145] = null;
        r6 = r6 - 1;
        goto L60
    L62:
        throw new IllegalStateException("Cannot call pop() on an empty stack. Guard with a call to isNotEmpty()");
    L63:
        r143 = null;
        goto L64
    L48:
        if (r6 < r32.length) goto L50;
        r32 = Arrays.copyOf(r32, r32.length * 2);
        kotlin.jvm.internal.l.f(r32, "copyOf(this, newSize)");
        Object[] r43 = Arrays.copyOf(r42, r42.length * 2);
        kotlin.jvm.internal.l.f(r43, "copyOf(this, newSize)");
        r42 = (U.d[]) r43;
    L50:
        r32[r6] = r144.f6956c - 1;
        r42[r6] = r144;
        r6 = r6 + 1;
        goto L51
    L65:
        return;
    L66:
        D5.b.P("visitSubtree called on an unattached node");
        throw null;
    }

    public final void setLastMatrixRecalculationAnimationTime$ui_release(long r12) {
        this.f1740T = r12;
    }

    public final void setOnViewTreeOwnersAvailable(B5.c r22) {
        C0200m r02 = getViewTreeOwners();
        if (r02 == null) goto L6;
        r22.invoke(r02);
    L6:
        if (isAttachedToWindow() == true) goto L9;
        this.f1749c0 = r22;
        return;
    }

    public void setShowLayoutBounds(boolean r12) {
        this.f1731H = r12;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public final boolean t(MotionEvent r42) {
        float r02 = r42.getX();
        float r43 = r42.getY();
        if (0.0f <= r02) goto L5;
    L11:
        return false;
    L5:
        if (r02 > getWidth()) goto L11;
        if (0.0f > r43) goto L11;
        if (r43 > getHeight()) goto L11;
        return true;
    }

    public final boolean u(MotionEvent r52) {
        if (r52.getPointerCount() == 1) goto L5;
        return true;
    L5:
        MotionEvent r02 = this.f1776s0;
        if (r02 != null) goto L8;
        return true;
    L8:
        if (r02.getPointerCount() == r52.getPointerCount()) goto L10;
        return true;
    L10:
        if (r52.getRawX() == r02.getRawX()) goto L12;
        return true;
    L12:
        if (r52.getRawY() != r02.getRawY()) goto L18;
        return false;
    L18:
        return true;
    }

    public final long v(long r52) {
        F();
        long r53 = l0.G.b(r52, this.f1738R);
        float r02 = C1243c.d(r53);
        float r12 = C1243c.d(this.f1742V) + r02;
        float r54 = C1243c.e(r53);
        return I2.b.j(r12, C1243c.e(this.f1742V) + r54);
    }

    public final void w(boolean r32) {
        D0.U r02 = this.M;
        if (r02.f1187b.O() == false) goto L5;
    L6:
        Trace.beginSection("AndroidOwner:measureAndLayout");
        if (r32 == true) goto L22;
        C0223y r33 = null;
    L13:
        if (r02.j(r33) == false) goto L15;
        requestLayout();     // Catch: Throwable -> L9
    L15:
        r02.a(false);     // Catch: Throwable -> L9
        if (this.f1789z == false) goto L18;
        getViewTreeObserver().dispatchOnGlobalLayout();     // Catch: Throwable -> L9
        this.f1789z = false;     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        Trace.endSection();
        throw th;
    L18:
        Trace.endSection();
        return;
    L22:
        r33 = this.f1790z0;     // Catch: Throwable -> L9
        goto L13
    L5:
        if (((U.d) r02.f1190e.f2902b).m() == true) goto L6;
    }

    public final void x(D0.F r32, long r42) {
        D0.U r02 = this.M;
        Trace.beginSection("AndroidOwner:measureAndLayout");
        r02.k(r32, r42);     // Catch: Throwable -> L10
        if (r02.f1187b.O() == true) goto L8;
        r02.a(false);     // Catch: Throwable -> L10
        if (this.f1789z == false) goto L8;
        getViewTreeObserver().dispatchOnGlobalLayout();     // Catch: Throwable -> L10
        this.f1789z = false;     // Catch: Throwable -> L10
    L8:
        Trace.endSection();
        return;
    L10:
        th = move-exception;
        Trace.endSection();
        throw th;
    }

    public final void y(D0.i0 r22, boolean r32) {
        ArrayList r02 = this.f1783w;
        if (r32 == true) goto L10;
        if (this.f1787y == true) goto L17;
        r02.remove(r22);
        ArrayList r33 = this.f1785x;
        if (r33 == null) goto L18;
        r33.remove(r22);
        return;
    L18:
        return;
    L17:
        return;
    L10:
        if (this.f1787y == true) goto L12;
        r02.add(r22);
        return;
    L12:
        ArrayList r34 = this.f1785x;
        if (r34 != null) goto L15;
        r34 = new ArrayList();
        this.f1785x = r34;
    L15:
        r34.add(r22);
    }

    public final void z() {
        if (this.f1728E == false) goto L24;
        c0.v r02 = getSnapshotObserver().f1288a;
        U.d r22 = r02.f9726f;
        monitor-enter(r22);
        U.d r03 = r02.f9726f;     // Catch: Throwable -> L16
        int r32 = r03.f6956c;     // Catch: Throwable -> L16
        int r42 = 0;
        int r52 = 0;
    L7:
        if (r42 >= r32) goto L19;
        c0.u r6 = (c0.u) r03.f6954a[r42];     // Catch: Throwable -> L16
        r6.e();     // Catch: Throwable -> L16
        if (r6.f9716f.f15093e == 0) goto L11;
        boolean r62 = true;
    L12:
        if (r62 == true) goto L14;
        r52 = r52 + 1;     // Catch: Throwable -> L16
    L18:
        r42 = r42 + 1;     // Catch: Throwable -> L16
        goto L7
    L14:
        if (r52 <= 0) goto L18;
        Object[] r63 = r03.f6954a;     // Catch: Throwable -> L16
        r63[r42 - r52] = r63[r42];     // Catch: Throwable -> L16
        goto L18
    L11:
        r62 = false;
        goto L12
    L19:
        int r53 = r32 - r52;     // Catch: Throwable -> L16
        AbstractC1544j.c0(r03.f6954a, r53, r32);     // Catch: Throwable -> L16
        r03.f6956c = r53;     // Catch: Throwable -> L16
        monitor-exit(r22);
        this.f1728E = false;
    L16:
        th = move-exception;
        throw th;
    L24:
        C0212s0 r04 = this.f1732I;
        if (r04 == null) goto L28;
        m(r04);
    L28:
        if (this.f1782v0.m() == false) goto L36;
        int r05 = this.f1782v0.f6956c;
        int r23 = 0;
    L30:
        if (r23 >= r05) goto L35;
        Object[] r33 = this.f1782v0.f6954a;
        B5.a r43 = (B5.a) r33[r23];
        r33[r23] = null;
        if (r43 == null) goto L34;
        r43.invoke();
    L34:
        r23 = r23 + 1;
        goto L30
    L35:
        this.f1782v0.p(0, r05);
        goto L28
    }

    @Override // android.view.ViewGroup
    public final void addView(View r32, int r42) {
        kotlin.jvm.internal.l.d(r32);
        ViewGroup.LayoutParams r02 = r32.getLayoutParams();
        if (r02 != null) goto L5;
        r02 = generateDefaultLayoutParams();
    L5:
        addViewInLayout(r32, r42, r02, true);
    }

    /* renamed from: getAccessibilityManager, reason: collision with other method in class */
    public C0187g m0getAccessibilityManager() {
        return this.f1777t;
    }

    public C0190h getClipboardManager() {
        return this.f1729F;
    }

    @Override // android.view.ViewGroup
    public final void addView(View r22, int r32, int r42) {
        ViewGroup.LayoutParams r02 = generateDefaultLayoutParams();
        r02.width = r32;
        r02.height = r42;
        addViewInLayout(r22, -1, r02, true);
    }

    @Override // android.view.ViewGroup
    public final void addView(View r22, int r32, ViewGroup.LayoutParams r42) {
        addViewInLayout(r22, r32, r42, true);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View r32, ViewGroup.LayoutParams r42) {
        addViewInLayout(r32, -1, r42, true);
    }

    static {
    }

    @InterfaceC1501a
    public static /* synthetic */ void getFontLoader$annotations() {
    }

    public static /* synthetic */ void getLastMatrixRecalculationAnimationTime$ui_release$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    public View getView() {
        return this;
    }

    @Override // android.view.View
    public final void onDraw(Canvas r12) {
    }
}
