package e5;

import c5.AbstractC0808B;
import c5.AbstractC0817e;
import c5.AbstractC0833v;
import c5.AbstractC0834w;
import c5.C0815c;
import c5.C0827o;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class H0 extends AbstractC0833v {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0808B f11289a;

    /* renamed from: b, reason: collision with root package name */
    public final L0 f11290b;

    /* renamed from: c, reason: collision with root package name */
    public final Executor f11291c;

    /* renamed from: d, reason: collision with root package name */
    public final C.G f11292d;

    /* renamed from: e, reason: collision with root package name */
    public final C0827o f11293e;

    /* renamed from: f, reason: collision with root package name */
    public C0815c f11294f;
    public AbstractC0817e g;

    public H0(AbstractC0808B r12, L0 r22, Executor r32, C.G r42, C0815c r52) {
        this.f11289a = r12;
        this.f11290b = r22;
        this.f11292d = r42;
        Executor r13 = r52.f9936b;
        if (r13 == null) goto L6;
        r32 = r13;
    L6:
        this.f11291c = r32;
        D0.Y r14 = C0815c.b(r52);
        r14.f1202c = r32;
        this.f11294f = new C0815c(r14);
        this.f11293e = C0827o.b();
    }

    @Override // c5.AbstractC0833v, c5.AbstractC0817e
    public final void a(String r22, Throwable r32) {
        AbstractC0817e r02 = this.g;
        if (r02 == null) goto L6;
        r02.a(r22, r32);
        return;
    }

    @Override // c5.AbstractC0833v, c5.AbstractC0817e
    public final void e(AbstractC0834w r52, c5.Z r6) {
        C0815c r02 = this.f11294f;
        C.G r22 = this.f11292d;
        v0.c.t(r22, "method");
        v0.c.t(r02, "callOptions");
        I.v r03 = this.f11289a.a();
        c5.j0 r12 = (c5.j0) r03.f2902b;
        if (r12.e() == true) goto L6;
        G r04 = new G(this, r52, AbstractC1033d0.h(r12));
        this.f11291c.execute(r04);
        this.g = R0.f11405n0;
        return;
    L6:
        X0 r05 = (X0) r03.f2903c;
        r05.getClass();
        V0 r13 = (V0) r05.f11552b.get((String) r22.f724d);
        if (r13 != null) goto L9;
        r13 = (V0) r05.f11553c.get((String) r22.f725e);
    L9:
        if (r13 != null) goto L11;
        r13 = r05.f11551a;
    L11:
        if (r13 == null) goto L13;
        this.f11294f = this.f11294f.c(V0.g, r13);
    L13:
        AbstractC0817e r06 = this.f11290b.o(r22, this.f11294f);
        this.g = r06;
        r06.e(r52, r6);
    }

    @Override // c5.AbstractC0833v
    public final AbstractC0817e f() {
        return this.g;
    }
}
