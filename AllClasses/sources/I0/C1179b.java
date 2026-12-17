package i0;

import C.C0110l;
import C.y;
import D0.AbstractC0124f;
import D0.H;
import D0.InterfaceC0133o;
import D0.f0;
import Y0.k;
import e0.AbstractC1005p;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* renamed from: i0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1179b extends AbstractC1005p implements f0, InterfaceC1178a, InterfaceC0133o {

    /* renamed from: s, reason: collision with root package name */
    public final C1181d f12474s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f12475t;

    /* renamed from: u, reason: collision with root package name */
    public B5.c f12476u;

    public C1179b(C1181d r12, B5.c r22) {
        this.f12474s = r12;
        this.f12476u = r22;
        r12.f12479a = this;
    }

    @Override // D0.f0
    public final void A() {
        u0();
    }

    @Override // D0.InterfaceC0133o
    public final void a0() {
        u0();
    }

    @Override // i0.InterfaceC1178a
    public final Y0.b b() {
        return AbstractC0124f.v(this).f1079w;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [B5.c, kotlin.jvm.internal.m] */
    @Override // D0.InterfaceC0133o
    public final void c(H r52) {
        boolean r02 = this.f12475t;
        C1181d r12 = this.f12474s;
        if (r02 == true) goto L9;
        r12.f12480b = null;
        AbstractC0124f.s(this, new C0110l(20, this, r12));
        if (r12.f12480b == null) goto L7;
        this.f12475t = true;
        goto L9
    L7:
        D5.b.Q("DrawResult not defined, did you forget to call onDraw?");
        throw null;
    L9:
        y r03 = r12.f12480b;
        l.d(r03);
        ((m) r03.f877b).invoke(r52);
    }

    @Override // i0.InterfaceC1178a
    public final long e() {
        return I2.b.V(AbstractC0124f.t(this, 128).f425c);
    }

    @Override // i0.InterfaceC1178a
    public final k getLayoutDirection() {
        return AbstractC0124f.v(this).f1080x;
    }

    public final void u0() {
        this.f12475t = false;
        this.f12474s.f12480b = null;
        AbstractC0124f.n(this);
    }

    @Override // e0.AbstractC1005p
    public final void n0() {
    }
}
