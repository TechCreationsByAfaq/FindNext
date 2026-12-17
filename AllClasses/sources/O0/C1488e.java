package o0;

import E0.B;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.os.Build;
import android.view.DisplayListCanvas;
import android.view.RenderNode;
import i0.C1180c;
import java.util.concurrent.atomic.AtomicBoolean;
import k0.C1243c;
import l0.AbstractC1276d;
import l0.C1275c;
import l0.C1278f;
import l0.C1290s;
import l0.C1292u;
import l0.M;
import l0.r;
import n0.C1387b;

/* renamed from: o0.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1488e implements InterfaceC1487d {

    /* renamed from: v, reason: collision with root package name */
    public static final AtomicBoolean f14014v = null;

    /* renamed from: b, reason: collision with root package name */
    public final C1290s f14015b;

    /* renamed from: c, reason: collision with root package name */
    public final C1387b f14016c;

    /* renamed from: d, reason: collision with root package name */
    public final RenderNode f14017d;

    /* renamed from: e, reason: collision with root package name */
    public long f14018e;

    /* renamed from: f, reason: collision with root package name */
    public Matrix f14019f;
    public boolean g;

    /* renamed from: h, reason: collision with root package name */
    public long f14020h;

    /* renamed from: i, reason: collision with root package name */
    public int f14021i;
    public final int j;

    /* renamed from: k, reason: collision with root package name */
    public float f14022k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f14023l;

    /* renamed from: m, reason: collision with root package name */
    public float f14024m;

    /* renamed from: n, reason: collision with root package name */
    public float f14025n;

    /* renamed from: o, reason: collision with root package name */
    public float f14026o;

    /* renamed from: p, reason: collision with root package name */
    public long f14027p;

    /* renamed from: q, reason: collision with root package name */
    public long f14028q;

    /* renamed from: r, reason: collision with root package name */
    public float f14029r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f14030s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f14031t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f14032u;

    static {
        f14014v = new AtomicBoolean(true);
    }

    public C1488e(B r32, C1290s r42, C1387b r52) {
        this.f14015b = r42;
        this.f14016c = r52;
        RenderNode r33 = RenderNode.create("Compose", r32);
        this.f14017d = r33;
        this.f14018e = 0;
        this.f14020h = 0;
        if (f14014v.getAndSet(false) == false) goto L12;
        r33.setScaleX(r33.getScaleX());
        r33.setScaleY(r33.getScaleY());
        r33.setTranslationX(r33.getTranslationX());
        r33.setTranslationY(r33.getTranslationY());
        r33.setElevation(r33.getElevation());
        r33.setRotation(r33.getRotation());
        r33.setRotationX(r33.getRotationX());
        r33.setRotationY(r33.getRotationY());
        r33.setCameraDistance(r33.getCameraDistance());
        r33.setPivotX(r33.getPivotX());
        r33.setPivotY(r33.getPivotY());
        r33.setClipToOutline(r33.getClipToOutline());
        r33.setClipToBounds(false);
        r33.setAlpha(r33.getAlpha());
        r33.isValid();
        r33.setLeftTopRightBottom(0, 0, 0, 0);
        r33.offsetLeftAndRight(0);
        r33.offsetTopAndBottom(0);
        int r43 = Build.VERSION.SDK_INT;
        if (r43 < 28) goto L8;
        n r02 = n.f14072a;
        r02.c(r33, r02.a(r33));
        r02.d(r33, r02.b(r33));
    L8:
        if (r43 < 24) goto L10;
        m.f14071a.a(r33);
    L11:
        r33.setLayerType(0);
        r33.setHasOverlappingRendering(r33.hasOverlappingRendering());
        goto L12
    L10:
        l.f14070a.a(r33);
    L12:
        r33.setClipToBounds(false);
        M(0);
        this.f14021i = 0;
        this.j = 3;
        this.f14022k = 1.0f;
        this.f14024m = 1.0f;
        this.f14025n = 1.0f;
        int r34 = C1292u.f13071h;
        this.f14027p = M.u();
        this.f14028q = M.u();
        this.f14029r = 8.0f;
    }

    @Override // o0.InterfaceC1487d
    public final float A() {
        return 0.0f;
    }

    @Override // o0.InterfaceC1487d
    public final void B(int r32) {
        this.f14021i = r32;
        if (v0.c.F(r32, 1) == false) goto L5;
    L7:
        M(1);
        return;
    L5:
        if (M.p(this.j, 3) == false) goto L7;
        M(this.f14021i);
    }

    @Override // o0.InterfaceC1487d
    public final void C(long r32) {
        if (Build.VERSION.SDK_INT < 28) goto L6;
        this.f14028q = r32;
        n.f14072a.d(this.f14017d, M.D(r32));
        return;
    }

    @Override // o0.InterfaceC1487d
    public final Matrix D() {
        Matrix r02 = this.f14019f;
        if (r02 != null) goto L5;
        r02 = new Matrix();
        this.f14019f = r02;
    L5:
        this.f14017d.getMatrix(r02);
        return r02;
    }

    @Override // o0.InterfaceC1487d
    public final float E() {
        return 0.0f;
    }

    @Override // o0.InterfaceC1487d
    public final float F() {
        return this.f14026o;
    }

    @Override // o0.InterfaceC1487d
    public final float G() {
        return this.f14025n;
    }

    @Override // o0.InterfaceC1487d
    public final float H() {
        return 0.0f;
    }

    @Override // o0.InterfaceC1487d
    public final int I() {
        return this.j;
    }

    @Override // o0.InterfaceC1487d
    public final void J(long r42) {
        if (I2.b.J(r42) == false) goto L5;
        this.f14023l = true;
        this.f14017d.setPivotX(Y0.j.c(this.f14018e) / 2.0f);
        this.f14017d.setPivotY(Y0.j.b(this.f14018e) / 2.0f);
        return;
    L5:
        this.f14023l = false;
        this.f14017d.setPivotX(C1243c.d(r42));
        this.f14017d.setPivotY(C1243c.e(r42));
    }

    @Override // o0.InterfaceC1487d
    public final long K() {
        return this.f14027p;
    }

    public final void L() {
        boolean r02 = this.f14030s;
        boolean r12 = false;
        if (r02 == true) goto L5;
    L7:
        boolean r32 = false;
    L8:
        if (r02 == false) goto L13;
        if (this.g == false) goto L13;
        r12 = true;
    L13:
        if (r32 == this.f14031t) goto L16;
        this.f14031t = r32;
        this.f14017d.setClipToBounds(r32);
    L16:
        if (r12 == this.f14032u) goto L19;
        this.f14032u = r12;
        this.f14017d.setClipToOutline(r12);
        return;
    L19:
        return;
    L5:
        if (this.g == true) goto L7;
        r32 = true;
        goto L8
    }

    public final void M(int r6) {
        RenderNode r02 = this.f14017d;
        if (v0.c.F(r6, 1) == false) goto L6;
        r02.setLayerType(2);
        r02.setLayerPaint(null);
        r02.setHasOverlappingRendering(true);
        return;
    L6:
        if (v0.c.F(r6, 2) == false) goto L8;
        r02.setLayerType(0);
        r02.setLayerPaint(null);
        r02.setHasOverlappingRendering(false);
        return;
    L8:
        r02.setLayerType(0);
        r02.setLayerPaint(null);
        r02.setHasOverlappingRendering(true);
    }

    @Override // o0.InterfaceC1487d
    public final float a() {
        return this.f14022k;
    }

    @Override // o0.InterfaceC1487d
    public final void b() {
        this.f14017d.setRotationX(0.0f);
    }

    @Override // o0.InterfaceC1487d
    public final void c(float r22) {
        this.f14022k = r22;
        this.f14017d.setAlpha(r22);
    }

    @Override // o0.InterfaceC1487d
    public final float e() {
        return this.f14024m;
    }

    @Override // o0.InterfaceC1487d
    public final void f() {
        this.f14017d.setTranslationY(0.0f);
    }

    @Override // o0.InterfaceC1487d
    public final void g(float r22) {
        this.f14026o = r22;
        this.f14017d.setElevation(r22);
    }

    @Override // o0.InterfaceC1487d
    public final void h() {
        this.f14017d.setRotationY(0.0f);
    }

    @Override // o0.InterfaceC1487d
    public final void i(float r22) {
        this.f14024m = r22;
        this.f14017d.setScaleX(r22);
    }

    @Override // o0.InterfaceC1487d
    public final void j() {
        if (Build.VERSION.SDK_INT < 24) goto L5;
        m.f14071a.a(this.f14017d);
        return;
    L5:
        l.f14070a.a(this.f14017d);
    }

    @Override // o0.InterfaceC1487d
    public final void k() {
        this.f14017d.setTranslationX(0.0f);
    }

    @Override // o0.InterfaceC1487d
    public final void l() {
        this.f14017d.setRotation(0.0f);
    }

    @Override // o0.InterfaceC1487d
    public final void m(float r22) {
        this.f14025n = r22;
        this.f14017d.setScaleY(r22);
    }

    @Override // o0.InterfaceC1487d
    public final float n() {
        return 0.0f;
    }

    @Override // o0.InterfaceC1487d
    public final void o(r r22) {
        DisplayListCanvas r23 = AbstractC1276d.a(r22);
        kotlin.jvm.internal.l.e(r23, "null cannot be cast to non-null type android.view.DisplayListCanvas");
        r23.drawRenderNode(this.f14017d);
    }

    @Override // o0.InterfaceC1487d
    public final void p(float r22) {
        this.f14029r = r22;
        this.f14017d.setCameraDistance(-r22);
    }

    @Override // o0.InterfaceC1487d
    public final boolean q() {
        return this.f14017d.isValid();
    }

    @Override // o0.InterfaceC1487d
    public final long r() {
        return this.f14028q;
    }

    @Override // o0.InterfaceC1487d
    public final void s(long r32) {
        if (Build.VERSION.SDK_INT < 28) goto L6;
        this.f14027p = r32;
        n.f14072a.c(this.f14017d, M.D(r32));
        return;
    }

    @Override // o0.InterfaceC1487d
    public final void t(Outline r12, long r22) {
        this.f14020h = r22;
        this.f14017d.setOutline(r12);
        if (r12 == null) goto L5;
        boolean r13 = true;
    L6:
        this.g = r13;
        L();
        return;
    L5:
        r13 = false;
        goto L6
    }

    @Override // o0.InterfaceC1487d
    public final void u(Y0.b r17, Y0.k r18, C1485b r19, C1180c r20) {
        Canvas r22 = this.f14017d.start(Math.max(Y0.j.c(this.f14018e), Y0.j.c(this.f14020h)), Math.max(Y0.j.b(this.f14018e), Y0.j.b(this.f14020h)));
        C1290s r02 = this.f14015b;     // Catch: Throwable -> L9
        Canvas r32 = r02.a().v();     // Catch: Throwable -> L9
        r02.a().w(r22);     // Catch: Throwable -> L9
        C1275c r42 = r02.a();     // Catch: Throwable -> L9
        C1387b r52 = this.f14016c;     // Catch: Throwable -> L9
        long r6 = I2.b.V(this.f14018e);     // Catch: Throwable -> L9
        Y0.b r8 = r52.w().q();     // Catch: Throwable -> L9
        Y0.k r9 = r52.w().x();     // Catch: Throwable -> L9
        r r10 = r52.w().o();     // Catch: Throwable -> L9
        long r11 = r52.w().z();     // Catch: Throwable -> L9
        C1485b r13 = r52.w().w();     // Catch: Throwable -> L9
        C1278f r14 = r52.w();     // Catch: Throwable -> L9
        r14.K(r17);     // Catch: Throwable -> L9
        r14.M(r18);     // Catch: Throwable -> L9
        r14.J(r42);     // Catch: Throwable -> L9
        r14.N(r6);     // Catch: Throwable -> L9
        r14.L(r19);     // Catch: Throwable -> L9
        r42.p();     // Catch: Throwable -> L9
        r20.invoke(r52);     // Catch: Throwable -> L11
        r42.m();     // Catch: Throwable -> L9
        C1278f r43 = r52.w();     // Catch: Throwable -> L9
        r43.K(r8);     // Catch: Throwable -> L9
        r43.M(r9);     // Catch: Throwable -> L9
        r43.J(r10);     // Catch: Throwable -> L9
        r43.N(r11);     // Catch: Throwable -> L9
        r43.L(r13);     // Catch: Throwable -> L9
        r02.a().w(r32);     // Catch: Throwable -> L9
        this.f14017d.end(r22);
        return;
    L11:
        th = move-exception;
        r42.m();     // Catch: Throwable -> L9
        C1278f r03 = r52.w();     // Catch: Throwable -> L9
        r03.K(r8);     // Catch: Throwable -> L9
        r03.M(r9);     // Catch: Throwable -> L9
        r03.J(r10);     // Catch: Throwable -> L9
        r03.N(r11);     // Catch: Throwable -> L9
        r03.L(r13);     // Catch: Throwable -> L9
        throw th;     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        this.f14017d.end(r22);
        throw th;
    }

    @Override // o0.InterfaceC1487d
    public final float v() {
        return this.f14029r;
    }

    @Override // o0.InterfaceC1487d
    public final void w(int r42, long r52, int r7) {
        this.f14017d.setLeftTopRightBottom(r42, r7, Y0.j.c(r52) + r42, Y0.j.b(r52) + r7);
        if (Y0.j.a(this.f14018e, r52) == false) goto L5;
        return;
    L5:
        if (this.f14023l == false) goto L7;
        this.f14017d.setPivotX(Y0.j.c(r52) / 2.0f);
        this.f14017d.setPivotY(Y0.j.b(r52) / 2.0f);
    L7:
        this.f14018e = r52;
    }

    @Override // o0.InterfaceC1487d
    public final float x() {
        return 0.0f;
    }

    @Override // o0.InterfaceC1487d
    public final void y(boolean r12) {
        this.f14030s = r12;
        L();
    }

    @Override // o0.InterfaceC1487d
    public final int z() {
        return this.f14021i;
    }

    @Override // o0.InterfaceC1487d
    public final void d() {
    }
}
