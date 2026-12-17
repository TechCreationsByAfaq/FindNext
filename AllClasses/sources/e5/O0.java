package e5;

import c5.AbstractC0808B;
import c5.AbstractC0816d;
import c5.AbstractC0817e;
import c5.C0815c;
import c5.C0827o;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class O0 extends AbstractC0816d {

    /* renamed from: d, reason: collision with root package name */
    public final AtomicReference f11376d;

    /* renamed from: e, reason: collision with root package name */
    public final String f11377e;

    /* renamed from: f, reason: collision with root package name */
    public final L0 f11378f;
    public final /* synthetic */ R0 g;

    public O0(R0 r22, String r32) {
        this.g = r22;
        this.f11376d = new AtomicReference(R0.f11404m0);
        this.f11378f = new L0(this);
        v0.c.t(r32, "authority");
        this.f11377e = r32;
    }

    @Override // c5.AbstractC0816d
    public final AbstractC0817e o(C.G r7, C0815c r8) {
        AtomicReference r02 = this.f11376d;
        Object r12 = r02.get();
        C0 r22 = R0.f11404m0;
        if (r12 != r22) goto L5;
        R0 r13 = this.g;
        r13.f11445p.execute(new M0(this, 2));
        if (r02.get() == r22) goto L11;
        return u(r7, r8);
    L11:
        if (r13.f11415J.get() == true) goto L13;
        N0 r23 = new N0(this, C0827o.b(), r7, r8);
        D r72 = new D(this, r23);
        r13.f11445p.execute(r72);
        return r23;
    L13:
        return new F(2);
    L5:
        return u(r7, r8);
    }

    public final AbstractC0817e u(C.G r8, C0815c r9) {
        AbstractC0808B r22 = (AbstractC0808B) this.f11376d.get();
        L0 r32 = this.f11378f;
        if (r22 != null) goto L7;
        return r32.o(r8, r9);
    L7:
        if ((r22 instanceof W0) == false) goto L18;
        X0 r02 = ((W0) r22).f11545b;
        r02.getClass();
        String r12 = (String) r8.f724d;
        V0 r13 = (V0) r02.f11552b.get(r12);
        if (r13 != null) goto L11;
        r13 = (V0) r02.f11553c.get((String) r8.f725e);
    L11:
        if (r13 != null) goto L13;
        r13 = r02.f11551a;
    L13:
        if (r13 == null) goto L16;
        r9 = r9.c(V0.g, r13);
    L16:
        return r32.o(r8, r9);
    L18:
        return new H0(r22, r32, this.g.f11440k, r8, r9);
    }

    public final void v(AbstractC0808B r32) {
        AtomicReference r02 = this.f11376d;
        AbstractC0808B r12 = (AbstractC0808B) r02.get();
        r02.set(r32);
        if (r12 != R0.f11404m0) goto L10;
        LinkedHashSet r33 = this.g.f11410E;
        if (r33 == null) goto L12;
        Iterator r34 = r33.iterator();
    L8:
        if (r34.hasNext() == false) goto L13;
        ((N0) r34.next()).i();
        goto L8
    L13:
        return;
    L12:
        return;
    }
}
