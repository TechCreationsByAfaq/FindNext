package z3;

import c3.C0803o;
import y3.C1972k;
import y3.C1975n;

/* loaded from: classes.dex */
public final class e extends h {
    @Override // z3.h
    public final f a(C1972k r12, f r22, C0803o r32) {
        j(r12);
        if (this.f17144b.a(r12) == false) goto L6;
        r12.b(r12.f17079c);
        r12.f17082f = 1;
        r12.f17079c = C1975n.f17088b;
        return null;
    L6:
        return r22;
    }

    @Override // z3.h
    public final void b(C1972k r42, j r52) {
        j(r42);
        D5.b.B(r52.f17151b.isEmpty(), "Transform results received by DeleteMutation.", new Object[0]);
        r42.b(r52.f17150a);
        r42.f17082f = 2;
    }

    @Override // z3.h
    public final f d() {
        return null;
    }

    public final boolean equals(Object r32) {
        if (this != r32) goto L5;
        return true;
    L5:
        if (r32 != null) goto L7;
        return false;
    L7:
        if (e.class == r32.getClass()) goto L10;
        return false;
    L10:
        return e((e) r32);
    }

    public final int hashCode() {
        return f();
    }

    public final String toString() {
        return "DeleteMutation{" + g() + "}";
    }
}
