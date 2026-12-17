package e0;

import D0.AbstractC0124f;
import D0.InterfaceC0131m;
import D0.d0;
import D0.g0;
import E0.B;
import L5.A;
import L5.C0306l0;
import L5.D;
import L5.F;
import L5.InterfaceC0302j0;
import v.I;

/* renamed from: e0.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1005p implements InterfaceC0131m {

    /* renamed from: a, reason: collision with root package name */
    public AbstractC1005p f11168a;

    /* renamed from: b, reason: collision with root package name */
    public Q5.c f11169b;

    /* renamed from: c, reason: collision with root package name */
    public int f11170c;

    /* renamed from: d, reason: collision with root package name */
    public int f11171d;

    /* renamed from: e, reason: collision with root package name */
    public AbstractC1005p f11172e;

    /* renamed from: f, reason: collision with root package name */
    public AbstractC1005p f11173f;

    /* renamed from: l, reason: collision with root package name */
    public g0 f11174l;

    /* renamed from: m, reason: collision with root package name */
    public d0 f11175m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f11176n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f11177o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f11178p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f11179q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f11180r;

    public AbstractC1005p() {
        this.f11168a = this;
        this.f11171d = -1;
    }

    public final D i0() {
        Q5.c r02 = this.f11169b;
        if (r02 != null) goto L6;
        Q5.c r03 = F.b(((B) AbstractC0124f.w(this)).getCoroutineContext().plus(new C0306l0((InterfaceC0302j0) ((B) AbstractC0124f.w(this)).getCoroutineContext().get(A.f3530b))));
        this.f11169b = r03;
        return r03;
    L6:
        return r02;
    }

    public boolean j0() {
        return !(this instanceof I);
    }

    public void k0() {
        if (this.f11180r == false) goto L5;
        D5.b.P("node attached multiple times");
        throw null;
    L5:
        if (this.f11175m == null) goto L8;
        this.f11180r = true;
        this.f11178p = true;
        return;
    L8:
        D5.b.P("attach invoked on a node without a coordinator");
        throw null;
    }

    public void l0() {
        if (this.f11180r == true) goto L5;
        D5.b.P("Cannot detach a node that is not attached");
        throw null;
    L5:
        if (this.f11178p == false) goto L7;
        D5.b.P("Must run runAttachLifecycle() before markAsDetached()");
        throw null;
    L7:
        if (this.f11179q == true) goto L12;
        this.f11180r = false;
        Q5.c r02 = this.f11169b;
        if (r02 == null) goto L18;
        F.f(r02, new P5.o("The Modifier.Node was detached", 2));
        this.f11169b = null;
        return;
    L18:
        return;
    L12:
        D5.b.P("Must run runDetachLifecycle() before markAsDetached()");
        throw null;
    }

    public void p0() {
        if (this.f11180r == false) goto L6;
        o0();
        return;
    L6:
        D5.b.P("reset() called on an unattached node");
        throw null;
    }

    public void q0() {
        if (this.f11180r == true) goto L5;
        D5.b.P("Must run markAsAttached() prior to runAttachLifecycle");
        throw null;
    L5:
        if (this.f11178p == false) goto L8;
        this.f11178p = false;
        m0();
        this.f11179q = true;
        return;
    L8:
        D5.b.P("Must run runAttachLifecycle() only once after markAsAttached()");
        throw null;
    }

    public void r0() {
        if (this.f11180r == true) goto L5;
        D5.b.P("node detached multiple times");
        throw null;
    L5:
        if (this.f11175m != null) goto L7;
        D5.b.P("detach invoked on a node without a coordinator");
        throw null;
    L7:
        if (this.f11179q == false) goto L10;
        this.f11179q = false;
        n0();
        return;
    L10:
        D5.b.P("Must run runDetachLifecycle() once after runAttachLifecycle() and before markAsDetached()");
        throw null;
    }

    public void s0(AbstractC1005p r12) {
        this.f11168a = r12;
    }

    public void t0(d0 r12) {
        this.f11175m = r12;
    }

    public void m0() {
    }

    public void n0() {
    }

    public void o0() {
    }
}
