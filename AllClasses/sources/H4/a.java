package H4;

import A.AbstractC0028w;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f2797a;

    /* renamed from: b, reason: collision with root package name */
    public final String f2798b;

    public a(String r22, String r32) {
        l.g(r22, "title");
        this.f2797a = r22;
        this.f2798b = r32;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof a) == true) goto L8;
        return false;
    L8:
        a r53 = (a) r52;
        String r12 = r53.f2797a;
        if (l.c(this.f2797a, r12) == true) goto L12;
        return false;
    L12:
        if (l.c(this.f2798b, r53.f2798b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r02 = this.f2797a.hashCode() * 31;
        return this.f2798b.hashCode() + r02;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("Attribution(title=");
        r02.append(this.f2797a);
        r02.append(", url=");
        return AbstractC0028w.q(r02, this.f2798b, ')');
    }
}
