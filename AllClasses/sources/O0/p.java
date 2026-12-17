package o0;

import E0.j1;
import a.AbstractC0552a;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.view.View;
import l0.C1275c;
import l0.C1278f;
import l0.C1290s;
import l0.r;
import n0.AbstractC1388c;
import n0.C1387b;
import p0.AbstractC1518a;

/* loaded from: classes.dex */
public final class p extends View {

    /* renamed from: p, reason: collision with root package name */
    public static final j1 f14074p = null;

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC1518a f14075a;

    /* renamed from: b, reason: collision with root package name */
    public final C1290s f14076b;

    /* renamed from: c, reason: collision with root package name */
    public final C1387b f14077c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f14078d;

    /* renamed from: e, reason: collision with root package name */
    public Outline f14079e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f14080f;

    /* renamed from: l, reason: collision with root package name */
    public Y0.b f14081l;

    /* renamed from: m, reason: collision with root package name */
    public Y0.k f14082m;

    /* renamed from: n, reason: collision with root package name */
    public kotlin.jvm.internal.m f14083n;

    /* renamed from: o, reason: collision with root package name */
    public C1485b f14084o;

    static {
        f14074p = new j1(3);
    }

    public p(AbstractC1518a r22, C1290s r32, C1387b r42) {
        super(r22.getContext());
        this.f14075a = r22;
        this.f14076b = r32;
        this.f14077c = r42;
        setOutlineProvider(f14074p);
        this.f14080f = true;
        this.f14081l = AbstractC1388c.f13601a;
        this.f14082m = Y0.k.f7360a;
        InterfaceC1487d.f14013a.getClass();
        this.f14083n = C1484a.f13989c;
        setWillNotDraw(false);
        setClipBounds(null);
    }

    /* JADX WARN: Type inference failed for: r9v0, types: [B5.c, kotlin.jvm.internal.m] */
    @Override // android.view.View
    public final void dispatchDraw(Canvas r17) {
        C1290s r02 = this.f14076b;
        C1275c r22 = r02.f13064a;
        Canvas r32 = r22.f13040a;
        r22.f13040a = r17;
        Y0.b r42 = this.f14081l;
        Y0.k r52 = this.f14082m;
        long r6 = AbstractC0552a.r(getWidth(), getHeight());
        C1485b r8 = this.f14084o;
        ?? r9 = this.f14083n;
        C1387b r10 = this.f14077c;
        Y0.b r11 = r10.f13598b.q();
        C1278f r12 = r10.f13598b;
        Y0.k r13 = r12.x();
        r r14 = r12.o();
        long r142 = r12.z();
        C1485b r15 = (C1485b) r12.f13046b;
        r12.K(r42);
        r12.M(r52);
        r12.J(r22);
        r12.N(r6);
        r12.f13046b = r8;
        r22.p();
        r9.invoke(r10);     // Catch: Throwable -> L6
        r22.m();
        r12.K(r11);
        r12.M(r13);
        r12.J(r14);
        r12.N(r142);
        r12.f13046b = r15;
        r02.f13064a.f13040a = r32;
        this.f14078d = false;
        return;
    L6:
        th = move-exception;
        r22.m();
        r12.K(r11);
        r12.M(r13);
        r12.J(r14);
        r12.N(r142);
        r12.f13046b = r15;
        throw th;
    }

    public final boolean getCanUseCompositingLayer$ui_graphics_release() {
        return this.f14080f;
    }

    public final C1290s getCanvasHolder() {
        return this.f14076b;
    }

    public final View getOwnerView() {
        return this.f14075a;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return this.f14080f;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.f14078d == true) goto L6;
        this.f14078d = true;
        super.invalidate();
        return;
    }

    public final void setCanUseCompositingLayer$ui_graphics_release(boolean r22) {
        if (this.f14080f == r22) goto L6;
        this.f14080f = r22;
        invalidate();
        return;
    }

    public final void setInvalidated(boolean r12) {
        this.f14078d = r12;
    }

    @Override // android.view.View
    public final void forceLayout() {
    }

    @Override // android.view.View
    public final void onLayout(boolean r12, int r22, int r32, int r42, int r52) {
    }
}
