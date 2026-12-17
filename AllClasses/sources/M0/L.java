package M0;

import A.AbstractC0028w;

/* loaded from: classes.dex */
public final class L {

    /* renamed from: a, reason: collision with root package name */
    public final String f3720a;

    public L(String r12) {
        this.f3720a = r12;
    }

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if ((r42 instanceof L) == true) goto L8;
        return false;
    L8:
        String r43 = ((L) r42).f3720a;
        if (kotlin.jvm.internal.l.c(this.f3720a, r43) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return this.f3720a.hashCode();
    }

    public final String toString() {
        return AbstractC0028w.q(new StringBuilder("VerbatimTtsAnnotation(verbatim="), this.f3720a, ')');
    }
}
