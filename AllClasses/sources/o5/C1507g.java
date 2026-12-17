package o5;

import java.io.Serializable;

/* renamed from: o5.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1507g implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final Object f14126a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f14127b;

    public C1507g(Object r12, Object r22) {
        this.f14126a = r12;
        this.f14127b = r22;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof C1507g) == true) goto L8;
        return false;
    L8:
        C1507g r53 = (C1507g) r52;
        Object r12 = r53.f14126a;
        if (kotlin.jvm.internal.l.c(this.f14126a, r12) == true) goto L12;
        return false;
    L12:
        if (kotlin.jvm.internal.l.c(this.f14127b, r53.f14127b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r02 = 0;
        Object r12 = this.f14126a;
        if (r12 != null) goto L5;
        int r13 = 0;
    L6:
        int r14 = r13 * 31;
        Object r22 = this.f14127b;
        if (r22 == null) goto L11;
        r02 = r22.hashCode();
    L11:
        return r14 + r02;
    L5:
        r13 = r12.hashCode();
        goto L6
    }

    public final String toString() {
        return "(" + this.f14126a + ", " + this.f14127b + ')';
    }
}
