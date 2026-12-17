package S0;

import M0.C0327f;

/* loaded from: classes.dex */
public final class J {

    /* renamed from: a, reason: collision with root package name */
    public final C0327f f6654a;

    /* renamed from: b, reason: collision with root package name */
    public final v f6655b;

    public J(C0327f r12, v r22) {
        this.f6654a = r12;
        this.f6655b = r22;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof J) == true) goto L8;
        return false;
    L8:
        J r53 = (J) r52;
        C0327f r12 = r53.f6654a;
        if (kotlin.jvm.internal.l.c(this.f6654a, r12) == true) goto L12;
        return false;
    L12:
        if (kotlin.jvm.internal.l.c(this.f6655b, r53.f6655b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r02 = this.f6654a.hashCode() * 31;
        return this.f6655b.hashCode() + r02;
    }

    public final String toString() {
        return "TransformedText(text=" + this.f6654a + ", offsetMapping=" + this.f6655b + ')';
    }
}
