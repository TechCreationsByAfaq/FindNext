package E0;

import A.C0016j;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import k0.C1242b;
import k0.C1243c;
import l0.C1275c;
import l0.C1290s;
import o0.C1485b;

/* loaded from: classes.dex */
public final class l1 extends View implements D0.i0 {

    /* renamed from: u, reason: collision with root package name */
    public static final j1 f2070u = null;

    /* renamed from: v, reason: collision with root package name */
    public static Method f2071v;

    /* renamed from: w, reason: collision with root package name */
    public static Field f2072w;

    /* renamed from: x, reason: collision with root package name */
    public static boolean f2073x;

    /* renamed from: y, reason: collision with root package name */
    public static boolean f2074y;

    /* renamed from: a, reason: collision with root package name */
    public final B f2075a;

    /* renamed from: b, reason: collision with root package name */
    public final G0 f2076b;

    /* renamed from: c, reason: collision with root package name */
    public C0016j f2077c;

    /* renamed from: d, reason: collision with root package name */
    public B.J f2078d;

    /* renamed from: e, reason: collision with root package name */
    public final Q0 f2079e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f2080f;

    /* renamed from: l, reason: collision with root package name */
    public Rect f2081l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f2082m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f2083n;

    /* renamed from: o, reason: collision with root package name */
    public final C1290s f2084o;

    /* renamed from: p, reason: collision with root package name */
    public final N0 f2085p;

    /* renamed from: q, reason: collision with root package name */
    public long f2086q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f2087r;

    /* renamed from: s, reason: collision with root package name */
    public final long f2088s;

    /* renamed from: t, reason: collision with root package name */
    public int f2089t;

    static {
        f2070u = new j1(0);
    }

    public l1(B r22, G0 r32, C0016j r42, B.J r52) {
        super(r22.getContext());
        this.f2075a = r22;
        this.f2076b = r32;
        this.f2077c = r42;
        this.f2078d = r52;
        this.f2079e = new Q0();
        this.f2084o = new C1290s();
        this.f2085p = new N0(N.f1876e);
        this.f2086q = l0.W.f13035b;
        this.f2087r = true;
        setWillNotDraw(false);
        r32.addView(this);
        this.f2088s = View.generateViewId();
    }

    private final l0.L getManualClipPath() {
        if (getClipToOutline() == false) goto L8;
        Q0 r02 = this.f2079e;
        if (r02.g == false) goto L8;
        r02.d();
        return r02.f1924e;
    L8:
        return null;
    }

    private final void setInvalidated(boolean r22) {
        if (r22 == this.f2082m) goto L6;
        this.f2082m = r22;
        this.f2075a.y(this, r22);
        return;
    }

    @Override // D0.i0
    public final long a(long r22, boolean r42) {
        N0 r02 = this.f2085p;
        if (r42 == false) goto L9;
        float[] r43 = r02.a(this);
        if (r43 != null) goto L10;
        return 9187343241974906880L;
    L10:
        return l0.G.b(r22, r43);
    L9:
        return l0.G.b(r22, r02.b(this));
    }

    @Override // D0.i0
    public final void b(long r42) {
        int r02 = (int) (r42 >> 32);
        int r43 = (int) (r42 & 4294967295L);
        if (r02 == getWidth()) goto L5;
    L6:
        setPivotX(l0.W.a(this.f2086q) * r02);
        setPivotY(l0.W.b(this.f2086q) * r43);
        if (this.f2079e.b() == null) goto L9;
        j1 r52 = f2070u;
    L10:
        setOutlineProvider(r52);
        layout(getLeft(), getTop(), getLeft() + r02, getTop() + r43);
        m();
        this.f2085p.c();
        return;
    L9:
        r52 = null;
        goto L10
    L5:
        if (r43 != getHeight()) goto L6;
    }

    @Override // D0.i0
    public final void c(l0.O r18) {
        int r22 = r18.f13001a | this.f2089t;
        if ((r22 & 4096) == 0) goto L6;
        long r32 = r18.f13009n;
        this.f2086q = r32;
        setPivotX(l0.W.a(r32) * getWidth());
        setPivotY(l0.W.b(this.f2086q) * getHeight());
    L6:
        if ((r22 & 1) == 0) goto L9;
        setScaleX(r18.f13002b);
    L9:
        if ((r22 & 2) == 0) goto L12;
        setScaleY(r18.f13003c);
    L12:
        if ((r22 & 4) == 0) goto L15;
        setAlpha(r18.f13004d);
    L15:
        if ((r22 & 8) == 0) goto L18;
        setTranslationX(0.0f);
    L18:
        if ((r22 & 16) == 0) goto L21;
        setTranslationY(0.0f);
    L21:
        if ((r22 & 32) == 0) goto L24;
        setElevation(r18.f13005e);
    L24:
        if ((r22 & 1024) == 0) goto L27;
        setRotation(0.0f);
    L27:
        if ((r22 & 256) == 0) goto L30;
        setRotationX(0.0f);
    L30:
        if ((r22 & 512) == 0) goto L33;
        setRotationY(0.0f);
    L33:
        if ((r22 & 2048) == 0) goto L35;
        setCameraDistancePx(r18.f13008m);
    L35:
        boolean r52 = true;
        if (getManualClipPath() == null) goto L38;
        boolean r33 = true;
    L39:
        boolean r7 = r18.f13011p;
        D3.f r8 = l0.M.f12997a;
        if (r7 == true) goto L42;
    L44:
        boolean r13 = false;
    L46:
        if ((r22 & 24576) == 0) goto L53;
        if (r7 == true) goto L49;
    L51:
        boolean r72 = false;
    L52:
        this.f2080f = r72;
        m();
        setClipToOutline(r13);
        goto L53
    L49:
        if (r18.f13010o != r8) goto L51;
        r72 = true;
    L53:
        boolean r73 = this.f2079e.c(r18.f13015t, r18.f13004d, r13, r18.f13005e, r18.f13012q);
        Q0 r82 = this.f2079e;
        if (r82.f1925f == false) goto L61;
        if (r82.b() == null) goto L58;
        j1 r83 = f2070u;
    L59:
        setOutlineProvider(r83);
        goto L61
    L58:
        r83 = null;
    L61:
        if (getManualClipPath() == null) goto L63;
        boolean r84 = true;
    L64:
        if (r33 != r84) goto L67;
        if (r84 == false) goto L69;
        if (r73 == true) goto L67;
    L69:
        if (this.f2083n == true) goto L76;
        if (getElevation() <= 0.0f) goto L76;
        B.J r34 = this.f2078d;
        if (r34 == null) goto L76;
        r34.invoke();
    L76:
        if ((r22 & 7963) == 0) goto L78;
        this.f2085p.c();
    L78:
        int r35 = Build.VERSION.SDK_INT;
        if (r35 < 28) goto L87;
        int r42 = r22 & 64;
        n1 r74 = n1.f2101a;
        if (r42 == 0) goto L84;
        r74.a(this, l0.M.D(r18.f13006f));
    L84:
        if ((r22 & 128) == 0) goto L87;
        r74.b(this, l0.M.D(r18.f13007l));
    L87:
        if (r35 < 31) goto L92;
        if ((131072 & r22) == 0) goto L92;
        o1.f2108a.a(this, null);
    L92:
        if ((r22 & 32768) != 0) goto L94;
    L101:
        this.f2089t = r18.f13001a;
        return;
    L94:
        if (l0.M.o(1) == false) goto L97;
        setLayerType(2, null);
    L100:
        this.f2087r = r52;
        goto L101
    L97:
        if (l0.M.o(2) == false) goto L99;
        setLayerType(0, null);
        r52 = false;
        goto L100
    L99:
        setLayerType(0, null);
    L67:
        invalidate();
        goto L69
    L63:
        r84 = false;
        goto L64
    L42:
        if (r18.f13010o == r8) goto L44;
        r13 = true;
        goto L46
    L38:
        r33 = false;
        goto L39
    }

    @Override // D0.i0
    public final void d(C1242b r22, boolean r32) {
        N0 r02 = this.f2085p;
        if (r32 == false) goto L8;
        float[] r33 = r02.a(this);
        if (r33 == null) goto L7;
        l0.G.c(r33, r22);
        return;
    L7:
        r22.f12869a = 0.0f;
        r22.f12870b = 0.0f;
        r22.f12871c = 0.0f;
        r22.f12872d = 0.0f;
        return;
    L8:
        l0.G.c(r02.b(this), r22);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas r7) {
        C1290s r02 = this.f2084o;
        C1275c r12 = r02.f13064a;
        Canvas r22 = r12.f13040a;
        r12.f13040a = r7;
        if (getManualClipPath() == null) goto L5;
    L8:
        r12.p();
        this.f2079e.a(r12);
        boolean r72 = true;
    L9:
        C0016j r32 = this.f2077c;
        if (r32 == null) goto L12;
        r32.invoke(r12, null);
    L12:
        if (r72 == false) goto L14;
        r12.m();
    L14:
        r02.f13064a.f13040a = r22;
        setInvalidated(false);
        return;
    L5:
        if (r7.isHardwareAccelerated() == false) goto L8;
        r72 = false;
        goto L9
    }

    @Override // D0.i0
    public final void e(float[] r22) {
        l0.G.g(r22, this.f2085p.b(this));
    }

    @Override // D0.i0
    public final void f(l0.r r32, C1485b r42) {
        if (getElevation() <= 0.0f) goto L5;
        boolean r43 = true;
    L6:
        this.f2083n = r43;
        if (r43 == false) goto L9;
        r32.u();
    L9:
        this.f2076b.a(r32, this, getDrawingTime());
        if (this.f2083n == false) goto L13;
        r32.q();
        return;
    L13:
        return;
    L5:
        r43 = false;
        goto L6
    }

    @Override // D0.i0
    public final void g(float[] r22) {
        float[] r02 = this.f2085p.a(this);
        if (r02 == null) goto L6;
        l0.G.g(r22, r02);
        return;
    }

    public final float getCameraDistancePx() {
        return getCameraDistance() / getResources().getDisplayMetrics().densityDpi;
    }

    public final G0 getContainer() {
        return this.f2076b;
    }

    public long getLayerId() {
        return this.f2088s;
    }

    public final B getOwnerView() {
        return this.f2075a;
    }

    public long getOwnerViewId() {
        if (Build.VERSION.SDK_INT >= 29) goto L7;
        return -1;
    L7:
        return k1.a(this.f2075a);
    }

    @Override // D0.i0
    public final void h() {
        setInvalidated(false);
        B r02 = this.f2075a;
        r02.f1728E = true;
        this.f2077c = null;
        this.f2078d = null;
        r02.G(this);
        this.f2076b.removeViewInLayout(this);
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return this.f2087r;
    }

    @Override // D0.i0
    public final void i(long r42) {
        int r02 = (int) (r42 >> 32);
        int r12 = getLeft();
        N0 r22 = this.f2085p;
        if (r02 == r12) goto L5;
        offsetLeftAndRight(r02 - getLeft());
        r22.c();
    L5:
        int r43 = (int) (r42 & 4294967295L);
        if (r43 == getTop()) goto L9;
        offsetTopAndBottom(r43 - getTop());
        r22.c();
        return;
    }

    @Override // android.view.View, D0.i0
    public final void invalidate() {
        if (this.f2082m == true) goto L6;
        setInvalidated(true);
        super.invalidate();
        this.f2075a.invalidate();
        return;
    }

    @Override // D0.i0
    public final void j() {
        if (this.f2082m == true) goto L5;
        return;
    L5:
        if (f2074y == true) goto L9;
        Y.B(this);
        setInvalidated(false);
        return;
    }

    @Override // D0.i0
    public final void k(C0016j r32, B.J r42) {
        this.f2076b.addView(this);
        this.f2080f = false;
        this.f2083n = false;
        this.f2086q = l0.W.f13035b;
        this.f2077c = r32;
        this.f2078d = r42;
    }

    @Override // D0.i0
    public final boolean l(long r52) {
        float r02 = C1243c.d(r52);
        float r12 = C1243c.e(r52);
        if (this.f2080f == false) goto L16;
        if (0.0f <= r02) goto L7;
    L13:
        return false;
    L7:
        if (r02 >= getWidth()) goto L13;
        if (0.0f > r12) goto L13;
        if (r12 >= getHeight()) goto L13;
        return true;
    L16:
        if (getClipToOutline() == false) goto L26;
        Q0 r03 = this.f2079e;
        if (r03.f1930m == false) goto L27;
        l0.K r04 = r03.f1922c;
        if (r04 != null) goto L24;
        return true;
    L24:
        return Y.t(r04, C1243c.d(r52), C1243c.e(r52));
    L27:
        return true;
    L26:
        return true;
    }

    public final void m() {
        if (this.f2080f == false) goto L9;
        Rect r02 = this.f2081l;
        if (r02 != null) goto L7;
        this.f2081l = new Rect(0, 0, getWidth(), getHeight());
    L8:
        Rect r03 = this.f2081l;
    L10:
        setClipBounds(r03);
        return;
    L7:
        kotlin.jvm.internal.l.d(r02);
        r02.set(0, 0, getWidth(), getHeight());
        goto L8
    L9:
        r03 = null;
        goto L10
    }

    public final void setCameraDistancePx(float r22) {
        setCameraDistance(r22 * getResources().getDisplayMetrics().densityDpi);
    }

    @Override // android.view.View
    public final void forceLayout() {
    }

    @Override // android.view.View
    public final void onLayout(boolean r12, int r22, int r32, int r42, int r52) {
    }
}
