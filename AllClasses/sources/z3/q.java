package z3;

import c3.C0803o;
import y3.C1972k;

/* loaded from: classes.dex */
public final class q extends h {
    @Override // z3.h
    public final f a(C1972k r12, f r22, C0803o r32) {
        D5.b.r("VerifyMutation should only be used in Transactions.", new Object[0]);
        throw null;
    }

    @Override // z3.h
    public final void b(C1972k r12, j r22) {
        D5.b.r("VerifyMutation should only be used in Transactions.", new Object[0]);
        throw null;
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
        if (q.class == r32.getClass()) goto L10;
        return false;
    L10:
        return e((q) r32);
    }

    public final int hashCode() {
        return f();
    }

    public final String toString() {
        return "VerifyMutation{" + g() + "}";
    }
}
