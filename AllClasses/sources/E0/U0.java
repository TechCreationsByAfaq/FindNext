package E0;

import B.C0045n;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.os.Build;
import android.view.DisplayListCanvas;
import android.view.RenderNode;
import l0.C1275c;
import l0.C1290s;

/* loaded from: classes.dex */
public final class U0 implements C0 {
    public static boolean g = true;

    /* renamed from: a, reason: collision with root package name */
    public final RenderNode f1939a;

    /* renamed from: b, reason: collision with root package name */
    public int f1940b;

    /* renamed from: c, reason: collision with root package name */
    public int f1941c;

    /* renamed from: d, reason: collision with root package name */
    public int f1942d;

    /* renamed from: e, reason: collision with root package name */
    public int f1943e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f1944f;

    public U0(B r52) {
        RenderNode r53 = RenderNode.create("Compose", r52);
        this.f1939a = r53;
        if (g == false) goto L13;
        r53.setScaleX(r53.getScaleX());
        r53.setScaleY(r53.getScaleY());
        r53.setTranslationX(r53.getTranslationX());
        r53.setTranslationY(r53.getTranslationY());
        r53.setElevation(r53.getElevation());
        r53.setRotation(r53.getRotation());
        r53.setRotationX(r53.getRotationX());
        r53.setRotationY(r53.getRotationY());
        r53.setCameraDistance(r53.getCameraDistance());
        r53.setPivotX(r53.getPivotX());
        r53.setPivotY(r53.getPivotY());
        r53.setClipToOutline(r53.getClipToOutline());
        r53.setClipToBounds(false);
        r53.setAlpha(r53.getAlpha());
        r53.isValid();
        r53.setLeftTopRightBottom(0, 0, 0, 0);
        r53.offsetLeftAndRight(0);
        r53.offsetTopAndBottom(0);
        int r12 = Build.VERSION.SDK_INT;
        if (r12 < 28) goto L8;
        C0171a1 r22 = C0171a1.f2007a;
        r22.c(r53, r22.a(r53));
        r22.d(r53, r22.b(r53));
    L8:
        if (r12 < 24) goto L10;
        Z0.f1996a.a(r53);
    L11:
        r53.setLayerType(0);
        r53.setHasOverlappingRendering(r53.hasOverlappingRendering());
        g = false;
        return;
    L10:
        Y0.f1965a.a(r53);
        goto L11
    }

    @Override // E0.C0
    public final void A() {
        if (l0.M.o(1) == false) goto L6;
        this.f1939a.setLayerType(2);
        this.f1939a.setHasOverlappingRendering(true);
        return;
    L6:
        if (l0.M.o(2) == false) goto L8;
        this.f1939a.setLayerType(0);
        this.f1939a.setHasOverlappingRendering(false);
        return;
    L8:
        this.f1939a.setLayerType(0);
        this.f1939a.setHasOverlappingRendering(true);
    }

    @Override // E0.C0
    public final void B(int r32) {
        if (Build.VERSION.SDK_INT < 28) goto L6;
        C0171a1.f2007a.c(this.f1939a, r32);
        return;
    }

    @Override // E0.C0
    public final void C(float r22) {
        this.f1939a.setPivotY(r22);
    }

    @Override // E0.C0
    public final void D(float r22) {
        this.f1939a.setElevation(r22);
    }

    @Override // E0.C0
    public final boolean E() {
        return this.f1939a.getClipToOutline();
    }

    @Override // E0.C0
    public final void F(int r22) {
        this.f1941c += r22;
        this.f1943e += r22;
        this.f1939a.offsetTopAndBottom(r22);
    }

    @Override // E0.C0
    public final void G(boolean r22) {
        this.f1939a.setClipToOutline(r22);
    }

    @Override // E0.C0
    public final void H(Outline r22) {
        this.f1939a.setOutline(r22);
    }

    @Override // E0.C0
    public final void I(int r32) {
        if (Build.VERSION.SDK_INT < 28) goto L6;
        C0171a1.f2007a.d(this.f1939a, r32);
        return;
    }

    @Override // E0.C0
    public final boolean J() {
        return this.f1939a.setHasOverlappingRendering(true);
    }

    @Override // E0.C0
    public final void K(Matrix r22) {
        this.f1939a.getMatrix(r22);
    }

    @Override // E0.C0
    public final float L() {
        return this.f1939a.getElevation();
    }

    @Override // E0.C0
    public final float a() {
        return this.f1939a.getAlpha();
    }

    @Override // E0.C0
    public final void b() {
        this.f1939a.setRotationX(0.0f);
    }

    @Override // E0.C0
    public final void c(float r22) {
        this.f1939a.setAlpha(r22);
    }

    @Override // E0.C0
    public final int e() {
        return this.f1940b;
    }

    @Override // E0.C0
    public final void f() {
        this.f1939a.setTranslationY(0.0f);
    }

    @Override // E0.C0
    public final int g() {
        return this.f1943e - this.f1941c;
    }

    @Override // E0.C0
    public final void h() {
        this.f1939a.setRotationY(0.0f);
    }

    @Override // E0.C0
    public final void i(float r22) {
        this.f1939a.setScaleX(r22);
    }

    @Override // E0.C0
    public final void j() {
        if (Build.VERSION.SDK_INT < 24) goto L5;
        Z0.f1996a.a(this.f1939a);
        return;
    L5:
        Y0.f1965a.a(this.f1939a);
    }

    @Override // E0.C0
    public final void k() {
        this.f1939a.setTranslationX(0.0f);
    }

    @Override // E0.C0
    public final void l() {
        this.f1939a.setRotation(0.0f);
    }

    @Override // E0.C0
    public final void m(float r22) {
        this.f1939a.setScaleY(r22);
    }

    @Override // E0.C0
    public final int n() {
        return this.f1942d;
    }

    @Override // E0.C0
    public final int o() {
        return this.f1942d - this.f1940b;
    }

    @Override // E0.C0
    public final void p(float r22) {
        this.f1939a.setCameraDistance(-r22);
    }

    @Override // E0.C0
    public final boolean q() {
        return this.f1939a.isValid();
    }

    @Override // E0.C0
    public final void r(int r22) {
        this.f1940b += r22;
        this.f1942d += r22;
        this.f1939a.offsetLeftAndRight(r22);
    }

    @Override // E0.C0
    public final int s() {
        return this.f1943e;
    }

    @Override // E0.C0
    public final boolean t() {
        return this.f1944f;
    }

    @Override // E0.C0
    public final void u(Canvas r22) {
        ((DisplayListCanvas) r22).drawRenderNode(this.f1939a);
    }

    @Override // E0.C0
    public final int v() {
        return this.f1941c;
    }

    @Override // E0.C0
    public final void w(C1290s r52, l0.L r6, C0045n r7) {
        DisplayListCanvas r02 = this.f1939a.start(o(), g());
        Canvas r12 = r52.a().v();
        r52.a().w((Canvas) r02);
        C1275c r22 = r52.a();
        if (r6 == null) goto L5;
        r22.p();
        f5.f.e(r22, r6);
    L5:
        r7.invoke(r22);
        if (r6 == null) goto L8;
        r22.m();
    L8:
        r52.a().w(r12);
        this.f1939a.end(r02);
    }

    @Override // E0.C0
    public final void x(float r22) {
        this.f1939a.setPivotX(r22);
    }

    @Override // E0.C0
    public final void y(boolean r22) {
        this.f1944f = r22;
        this.f1939a.setClipToBounds(r22);
    }

    @Override // E0.C0
    public final boolean z(int r22, int r32, int r42, int r52) {
        this.f1940b = r22;
        this.f1941c = r32;
        this.f1942d = r42;
        this.f1943e = r52;
        return this.f1939a.setLeftTopRightBottom(r22, r32, r42, r52);
    }

    @Override // E0.C0
    public final void d() {
    }
}
