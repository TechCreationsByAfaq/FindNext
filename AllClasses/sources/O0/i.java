package o0;

import E0.AbstractC0192i;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewParent;
import i0.C1180c;
import k0.C1243c;
import l0.AbstractC1276d;
import l0.C1275c;
import l0.C1290s;
import l0.C1292u;
import l0.M;
import l0.r;
import n0.C1387b;
import p0.AbstractC1518a;

/* loaded from: classes.dex */
public final class i implements InterfaceC1487d {

    /* renamed from: v, reason: collision with root package name */
    public static final h f14049v = null;

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC1518a f14050b;

    /* renamed from: c, reason: collision with root package name */
    public final C1290s f14051c;

    /* renamed from: d, reason: collision with root package name */
    public final p f14052d;

    /* renamed from: e, reason: collision with root package name */
    public final Resources f14053e;

    /* renamed from: f, reason: collision with root package name */
    public final Rect f14054f;
    public int g;

    /* renamed from: h, reason: collision with root package name */
    public int f14055h;

    /* renamed from: i, reason: collision with root package name */
    public long f14056i;
    public boolean j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f14057k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f14058l;

    /* renamed from: m, reason: collision with root package name */
    public final int f14059m;

    /* renamed from: n, reason: collision with root package name */
    public int f14060n;

    /* renamed from: o, reason: collision with root package name */
    public float f14061o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f14062p;

    /* renamed from: q, reason: collision with root package name */
    public float f14063q;

    /* renamed from: r, reason: collision with root package name */
    public float f14064r;

    /* renamed from: s, reason: collision with root package name */
    public float f14065s;

    /* renamed from: t, reason: collision with root package name */
    public long f14066t;

    /* renamed from: u, reason: collision with root package name */
    public long f14067u;

    static {
        f14049v = new h();
    }

    public i(AbstractC1518a r42) {
        C1290s r02 = new C1290s();
        C1387b r12 = new C1387b();
        this.f14050b = r42;
        this.f14051c = r02;
        p r22 = new p(r42, r02, r12);
        this.f14052d = r22;
        this.f14053e = r42.getResources();
        this.f14054f = new Rect();
        r42.addView(r22);
        r22.setClipBounds(null);
        this.f14056i = 0;
        View.generateViewId();
        this.f14059m = 3;
        this.f14060n = 0;
        this.f14061o = 1.0f;
        this.f14063q = 1.0f;
        this.f14064r = 1.0f;
        long r03 = C1292u.f13066b;
        this.f14066t = r03;
        this.f14067u = r03;
    }

    @Override // o0.InterfaceC1487d
    public final float A() {
        return 0.0f;
    }

    @Override // o0.InterfaceC1487d
    public final void B(int r32) {
        this.f14060n = r32;
        if (v0.c.F(r32, 1) == false) goto L5;
    L8:
        L(1);
        return;
    L5:
        if (M.p(this.f14059m, 3) == false) goto L8;
        L(this.f14060n);
    }

    @Override // o0.InterfaceC1487d
    public final void C(long r32) {
        if (Build.VERSION.SDK_INT < 28) goto L6;
        this.f14067u = r32;
        int r33 = M.D(r32);
        G2.d.r(this.f14052d, r33);
        return;
    }

    @Override // o0.InterfaceC1487d
    public final Matrix D() {
        return this.f14052d.getMatrix();
    }

    @Override // o0.InterfaceC1487d
    public final float E() {
        return 0.0f;
    }

    @Override // o0.InterfaceC1487d
    public final float F() {
        return this.f14065s;
    }

    @Override // o0.InterfaceC1487d
    public final float G() {
        return this.f14064r;
    }

    @Override // o0.InterfaceC1487d
    public final float H() {
        return 0.0f;
    }

    @Override // o0.InterfaceC1487d
    public final int I() {
        return this.f14059m;
    }

    @Override // o0.InterfaceC1487d
    public final void J(long r7) {
        boolean r02 = I2.b.J(r7);
        p r12 = this.f14052d;
        if (r02 == true) goto L5;
        this.f14062p = false;
        r12.setPivotX(C1243c.d(r7));
        r12.setPivotY(C1243c.e(r7));
        return;
    L5:
        if (Build.VERSION.SDK_INT < 28) goto L7;
        G2.d.q(r12);
        return;
    L7:
        this.f14062p = true;
        r12.setPivotX(((int) (this.f14056i >> 32)) / 2.0f);
        r12.setPivotY(((int) (this.f14056i & 4294967295L)) / 2.0f);
    }

    @Override // o0.InterfaceC1487d
    public final long K() {
        return this.f14066t;
    }

    public final void L(int r6) {
        boolean r02 = true;
        boolean r12 = v0.c.F(r6, 1);
        p r42 = this.f14052d;
        if (r12 == false) goto L6;
        r42.setLayerType(2, null);
    L9:
        r42.setCanUseCompositingLayer$ui_graphics_release(r02);
        return;
    L6:
        if (v0.c.F(r6, 2) == false) goto L8;
        r42.setLayerType(0, null);
        r02 = false;
        goto L9
    L8:
        r42.setLayerType(0, null);
        goto L9
    }

    public final boolean M() {
        if (this.f14058l == false) goto L5;
    L8:
        return true;
    L5:
        if (this.f14052d.getClipToOutline() == true) goto L8;
        return false;
    }

    @Override // o0.InterfaceC1487d
    public final float a() {
        return this.f14061o;
    }

    @Override // o0.InterfaceC1487d
    public final void b() {
        this.f14052d.setRotationX(0.0f);
    }

    @Override // o0.InterfaceC1487d
    public final void c(float r22) {
        this.f14061o = r22;
        this.f14052d.setAlpha(r22);
    }

    @Override // o0.InterfaceC1487d
    public final void d() {
        if (Build.VERSION.SDK_INT < 31) goto L6;
        AbstractC0192i.D(this.f14052d);
        return;
    }

    @Override // o0.InterfaceC1487d
    public final float e() {
        return this.f14063q;
    }

    @Override // o0.InterfaceC1487d
    public final void f() {
        this.f14052d.setTranslationY(0.0f);
    }

    @Override // o0.InterfaceC1487d
    public final void g(float r22) {
        this.f14065s = r22;
        this.f14052d.setElevation(r22);
    }

    @Override // o0.InterfaceC1487d
    public final void h() {
        this.f14052d.setRotationY(0.0f);
    }

    @Override // o0.InterfaceC1487d
    public final void i(float r22) {
        this.f14063q = r22;
        this.f14052d.setScaleX(r22);
    }

    @Override // o0.InterfaceC1487d
    public final void j() {
        this.f14050b.removeViewInLayout(this.f14052d);
    }

    @Override // o0.InterfaceC1487d
    public final void k() {
        this.f14052d.setTranslationX(0.0f);
    }

    @Override // o0.InterfaceC1487d
    public final void l() {
        this.f14052d.setRotation(0.0f);
    }

    @Override // o0.InterfaceC1487d
    public final void m(float r22) {
        this.f14064r = r22;
        this.f14052d.setScaleY(r22);
    }

    @Override // o0.InterfaceC1487d
    public final float n() {
        return 0.0f;
    }

    @Override // o0.InterfaceC1487d
    public final void o(r r52) {
        boolean r02 = this.j;
        p r12 = this.f14052d;
        if (r02 == false) goto L12;
        if (M() == true) goto L7;
    L9:
        Rect r03 = null;
    L10:
        r12.setClipBounds(r03);
        goto L12
    L7:
        if (this.f14057k == true) goto L9;
        r03 = this.f14054f;
        r03.left = 0;
        r03.top = 0;
        r03.right = r12.getWidth();
        r03.bottom = r12.getHeight();
    L12:
        if (AbstractC1276d.a(r52).isHardwareAccelerated() == false) goto L15;
        long r22 = r12.getDrawingTime();
        this.f14050b.a(r52, r12, r22);
        return;
    }

    @Override // o0.InterfaceC1487d
    public final void p(float r22) {
        this.f14052d.setCameraDistance(r22 * this.f14053e.getDisplayMetrics().densityDpi);
    }

    @Override // o0.InterfaceC1487d
    public final /* synthetic */ boolean q() {
        return true;
    }

    @Override // o0.InterfaceC1487d
    public final long r() {
        return this.f14067u;
    }

    @Override // o0.InterfaceC1487d
    public final void s(long r32) {
        if (Build.VERSION.SDK_INT < 28) goto L6;
        this.f14066t = r32;
        int r33 = M.D(r32);
        G2.d.B(this.f14052d, r33);
        return;
    }

    @Override // o0.InterfaceC1487d
    public final void t(Outline r32, long r42) {
        p r43 = this.f14052d;
        r43.f14079e = r32;
        r43.invalidateOutline();
        boolean r02 = false;
        if (M() == false) goto L8;
        if (r32 == null) goto L8;
        r43.setClipToOutline(true);
        if (this.f14058l == false) goto L8;
        this.f14058l = false;
        this.j = true;
    L8:
        if (r32 == null) goto L10;
        r02 = true;
    L10:
        this.f14057k = r02;
    }

    @Override // o0.InterfaceC1487d
    public final void u(Y0.b r6, Y0.k r7, C1485b r8, C1180c r9) {
        p r02 = this.f14052d;
        ViewParent r12 = r02.getParent();
        AbstractC1518a r22 = this.f14050b;
        if (r12 != null) goto L5;
        r22.addView(r02);
    L5:
        r02.f14081l = r6;
        r02.f14082m = r7;
        r02.f14083n = r9;
        r02.f14084o = r8;
        if (r02.isAttachedToWindow() == false) goto L13;
        r02.setVisibility(4);
        r02.setVisibility(0);
        C1290s r62 = this.f14051c;     // Catch: Throwable -> L10
        h r72 = f14049v;     // Catch: Throwable -> L10
        C1275c r82 = r62.f13064a;     // Catch: Throwable -> L10
        Canvas r92 = r82.f13040a;     // Catch: Throwable -> L10
        r82.f13040a = r72;     // Catch: Throwable -> L10
        r22.a(r82, r02, r02.getDrawingTime());     // Catch: Throwable -> L10
        r62.f13064a.f13040a = r92;     // Catch: Throwable -> L10
        return;
    L14:
        return;
    }

    @Override // o0.InterfaceC1487d
    public final float v() {
        return this.f14052d.getCameraDistance() / this.f14053e.getDisplayMetrics().densityDpi;
    }

    @Override // o0.InterfaceC1487d
    public final void w(int r6, long r7, int r9) {
        boolean r02 = Y0.j.a(this.f14056i, r7);
        p r12 = this.f14052d;
        if (r02 == false) goto L5;
        int r72 = this.g;
        if (r72 == r6) goto L13;
        r12.offsetLeftAndRight(r6 - r72);
    L13:
        int r73 = this.f14055h;
        if (r73 == r9) goto L16;
        r12.offsetTopAndBottom(r9 - r73);
    L16:
        this.g = r6;
        this.f14055h = r9;
        return;
    L5:
        if (M() == false) goto L7;
        this.j = true;
    L7:
        int r03 = (int) (r7 >> 32);
        int r32 = (int) (4294967295L & r7);
        r12.layout(r6, r9, r6 + r03, r9 + r32);
        this.f14056i = r7;
        if (this.f14062p == false) goto L16;
        r12.setPivotX(r03 / 2.0f);
        r12.setPivotY(r32 / 2.0f);
        goto L16
    }

    @Override // o0.InterfaceC1487d
    public final float x() {
        return 0.0f;
    }

    @Override // o0.InterfaceC1487d
    public final void y(boolean r42) {
        boolean r02 = false;
        if (r42 == true) goto L5;
    L7:
        boolean r22 = false;
    L8:
        this.f14058l = r22;
        this.j = true;
        if (r42 == true) goto L11;
    L13:
        this.f14052d.setClipToOutline(r02);
        return;
    L11:
        if (this.f14057k == false) goto L13;
        r02 = true;
        goto L13
    L5:
        if (this.f14057k == true) goto L7;
        r22 = true;
        goto L8
    }

    @Override // o0.InterfaceC1487d
    public final int z() {
        return this.f14060n;
    }
}
