package D0;

import e0.AbstractC1005p;

/* renamed from: D0.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0132n extends AbstractC1005p {

    /* renamed from: s, reason: collision with root package name */
    public final int f1295s;

    /* renamed from: t, reason: collision with root package name */
    public AbstractC1005p f1296t;

    public AbstractC0132n() {
        this.f1295s = e0.f(this);
    }

    @Override // e0.AbstractC1005p
    public final void k0() {
        super.k0();
        AbstractC1005p r02 = this.f1296t;
    L3:
        if (r02 == null) goto L8;
        r02.t0(this.f11175m);
        if (r02.f11180r == true) goto L7;
        r02.k0();
    L7:
        r02 = r02.f11173f;
        goto L3
    }

    @Override // e0.AbstractC1005p
    public final void l0() {
        AbstractC1005p r02 = this.f1296t;
    L3:
        if (r02 == null) goto L5;
        r02.l0();
        r02 = r02.f11173f;
        goto L3
    L5:
        super.l0();
    }

    @Override // e0.AbstractC1005p
    public final void p0() {
        super.p0();
        AbstractC1005p r02 = this.f1296t;
    L3:
        if (r02 == null) goto L5;
        r02.p0();
        r02 = r02.f11173f;
        goto L3
    }

    @Override // e0.AbstractC1005p
    public final void q0() {
        AbstractC1005p r02 = this.f1296t;
    L3:
        if (r02 == null) goto L5;
        r02.q0();
        r02 = r02.f11173f;
        goto L3
    L5:
        super.q0();
    }

    @Override // e0.AbstractC1005p
    public final void r0() {
        super.r0();
        AbstractC1005p r02 = this.f1296t;
    L3:
        if (r02 == null) goto L5;
        r02.r0();
        r02 = r02.f11173f;
        goto L3
    }

    @Override // e0.AbstractC1005p
    public final void s0(AbstractC1005p r22) {
        this.f11168a = r22;
        AbstractC1005p r02 = this.f1296t;
    L3:
        if (r02 == null) goto L5;
        r02.s0(r22);
        r02 = r02.f11173f;
        goto L3
    }

    @Override // e0.AbstractC1005p
    public final void t0(d0 r22) {
        this.f11175m = r22;
        AbstractC1005p r02 = this.f1296t;
    L3:
        if (r02 == null) goto L5;
        r02.t0(r22);
        r02 = r02.f11173f;
        goto L3
    }

    public final void u0(InterfaceC0131m r7) {
        AbstractC1005p r02 = ((AbstractC1005p) r7).f11168a;
        AbstractC1005p r12 = null;
        if (r02 == r7) goto L18;
        if ((r7 instanceof AbstractC1005p) == false) goto L7;
        AbstractC1005p r72 = (AbstractC1005p) r7;
    L8:
        if (r72 == null) goto L11;
        r12 = r72.f11172e;
    L11:
        if (r02 != this.f11168a) goto L16;
        if (kotlin.jvm.internal.l.c(r12, this) == false) goto L16;
        return;
    L16:
        throw new IllegalStateException("Cannot delegate to an already delegated node");
    L7:
        r72 = null;
        goto L8
    L18:
        if (r02.f11180r == true) goto L38;
        r02.s0(this.f11168a);
        int r73 = this.f11170c;
        int r22 = e0.g(r02);
        r02.f11170c = r22;
        int r32 = this.f11170c;
        int r42 = r22 & 2;
        if (r42 != 0) goto L22;
    L28:
        r02.f11173f = this.f1296t;
        this.f1296t = r02;
        r02.f11172e = this;
        w0(r22 | r32, false);
        if (this.f11180r == false) goto L40;
        if (r42 != 0) goto L32;
    L35:
        t0(this.f11175m);
    L36:
        r02.k0();
        r02.q0();
        e0.a(r02);
        return;
    L32:
        if ((r73 & 2) != 0) goto L35;
        Y r74 = AbstractC0124f.v(this).f1052B;
        this.f11168a.t0(null);
        r74.k();
        goto L36
    L40:
        return;
    L22:
        if ((r32 & 2) == 0) goto L28;
        if ((this instanceof InterfaceC0142y) == true) goto L28;
        D5.b.P("Delegating to multiple LayoutModifierNodes without the delegating node implementing LayoutModifierNode itself is not allowed.\nDelegating Node: " + this + "\nDelegate Node: " + r02);
        throw null;
    L38:
        D5.b.P("Cannot delegate to an already attached node");
        throw null;
    }

    public final void v0(InterfaceC0131m r7) {
        AbstractC1005p r02 = this.f1296t;
        AbstractC1005p r22 = null;
    L3:
        if (r02 == null) goto L27;
        if (r02 == r7) goto L5;
        r22 = r02;
        r02 = r02.f11173f;
        goto L3
    L5:
        boolean r72 = r02.f11180r;
        if (r72 == false) goto L12;
        r.w r42 = e0.f1266a;
        if (r72 == false) goto L10;
        e0.b(r02, -1, 2);
        r02.r0();
        r02.l0();
        goto L12
    L10:
        D5.b.P("autoInvalidateRemovedNode called on unattached node");
        throw null;
    L12:
        r02.s0(r02);
        r02.f11171d = 0;
        if (r22 != null) goto L15;
        this.f1296t = r02.f11173f;
    L16:
        r02.f11173f = null;
        r02.f11172e = null;
        int r73 = this.f11170c;
        int r03 = e0.g(this);
        w0(r03, true);
        if (this.f11180r == true) goto L19;
        return;
    L19:
        if ((r73 & 2) != 0) goto L21;
        return;
    L21:
        if ((r03 & 2) != 0) goto L32;
        Y r74 = AbstractC0124f.v(this).f1052B;
        this.f11168a.t0(null);
        r74.k();
        return;
    L32:
        return;
    L15:
        r22.f11173f = r02.f11173f;
        goto L16
    L27:
        throw new IllegalStateException(("Could not find delegate: " + r7).toString());
    }

    public final void w0(int r42, boolean r52) {
        int r02 = this.f11170c;
        this.f11170c = r42;
        if (r02 == r42) goto L25;
        AbstractC1005p r03 = this.f11168a;
        if (r03 != this) goto L8;
        this.f11171d = r42;
    L8:
        if (this.f11180r == false) goto L29;
        AbstractC1005p r12 = this;
    L10:
        if (r12 == null) goto L14;
        r42 = r42 | r12.f11170c;
        r12.f11170c = r42;
        if (r12 == r03) goto L14;
        r12 = r12.f11172e;
    L14:
        if (r52 == false) goto L17;
        if (r12 != r03) goto L17;
        r42 = e0.g(r03);
        r03.f11170c = r42;
    L17:
        if (r12 == null) goto L21;
        AbstractC1005p r53 = r12.f11173f;
        if (r53 == null) goto L21;
        int r54 = r53.f11171d;
    L22:
        int r43 = r42 | r54;
    L23:
        if (r12 == null) goto L30;
        r43 = r43 | r12.f11170c;
        r12.f11171d = r43;
        r12 = r12.f11172e;
        goto L23
    L30:
        return;
    L21:
        r54 = 0;
        goto L22
    L29:
        return;
    }
}
