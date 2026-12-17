package z3;

import c3.C0803o;
import java.util.HashMap;
import java.util.List;
import y3.C1969h;
import y3.C1972k;
import y3.C1973l;
import y3.C1975n;

/* loaded from: classes.dex */
public final class o extends h {

    /* renamed from: d, reason: collision with root package name */
    public final C1973l f17159d;

    public o(C1969h r12, C1973l r22, m r32, List r42) {
        super(r12, r32, r42);
        this.f17159d = r22;
    }

    @Override // z3.h
    public final f a(C1972k r22, f r32, C0803o r42) {
        j(r22);
        if (this.f17144b.a(r22) == true) goto L5;
        return r32;
    L5:
        HashMap r33 = h(r42, r22);
        C1973l r43 = new C1973l(this.f17159d.b());
        r43.j(r33);
        r22.a(r22.f17079c, r43);
        r22.f17082f = 1;
        r22.f17079c = C1975n.f17088b;
        return null;
    }

    @Override // z3.h
    public final void b(C1972k r32, j r42) {
        j(r32);
        C1973l r02 = new C1973l(this.f17159d.b());
        r02.j(i(r32, r42.f17151b));
        r32.a(r42.f17150a, r02);
        r32.f17082f = 2;
    }

    @Override // z3.h
    public final f d() {
        return null;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L19:
        return false;
    L8:
        if (o.class != r52.getClass()) goto L19;
        o r53 = (o) r52;
        if (e(r53) == false) goto L18;
        if (this.f17159d.equals(r53.f17159d) == false) goto L18;
        if (this.f17145c.equals(r53.f17145c) == false) goto L18;
        return true;
    L18:
        return false;
    }

    public final int hashCode() {
        int r02 = f() * 31;
        return this.f17159d.hashCode() + r02;
    }

    public final String toString() {
        return "SetMutation{" + g() + ", value=" + this.f17159d + "}";
    }
}
