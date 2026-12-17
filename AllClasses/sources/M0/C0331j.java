package M0;

import A.AbstractC0028w;

/* renamed from: M0.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0331j extends AbstractC0333l {

    /* renamed from: a, reason: collision with root package name */
    public final String f3752a;

    /* renamed from: b, reason: collision with root package name */
    public final H f3753b;

    public C0331j(String r12, H r22) {
        this.f3752a = r12;
        this.f3753b = r22;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof C0331j) == true) goto L8;
        return false;
    L8:
        C0331j r53 = (C0331j) r52;
        String r12 = r53.f3752a;
        if (kotlin.jvm.internal.l.c(this.f3752a, r12) == true) goto L11;
        return false;
    L11:
        H r13 = r53.f3753b;
        if (kotlin.jvm.internal.l.c(this.f3753b, r13) == true) goto L14;
        return false;
    L14:
        r53.getClass();
        if (kotlin.jvm.internal.l.c(null, null) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public final int hashCode() {
        int r02 = this.f3752a.hashCode() * 31;
        H r12 = this.f3753b;
        if (r12 == null) goto L5;
        int r13 = r12.hashCode();
    L7:
        return (r02 + r13) * 31;
    L5:
        r13 = 0;
        goto L7
    }

    public final String toString() {
        return AbstractC0028w.q(new StringBuilder("LinkAnnotation.Clickable(tag="), this.f3752a, ')');
    }
}
