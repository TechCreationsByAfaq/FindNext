package M0;

import A.AbstractC0028w;

/* loaded from: classes.dex */
public final class K {

    /* renamed from: a, reason: collision with root package name */
    public final String f3719a;

    public K(String r12) {
        this.f3719a = r12;
    }

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if ((r42 instanceof K) == true) goto L8;
        return false;
    L8:
        String r43 = ((K) r42).f3719a;
        if (kotlin.jvm.internal.l.c(this.f3719a, r43) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return this.f3719a.hashCode();
    }

    public final String toString() {
        return AbstractC0028w.q(new StringBuilder("UrlAnnotation(url="), this.f3719a, ')');
    }
}
