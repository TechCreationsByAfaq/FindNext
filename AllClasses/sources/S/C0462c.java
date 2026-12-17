package S;

import A.AbstractC0028w;

/* renamed from: S.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0462c {

    /* renamed from: a, reason: collision with root package name */
    public int f6411a;

    public C0462c(int r12) {
        this.f6411a = r12;
    }

    public final boolean a() {
        if (this.f6411a == Integer.MIN_VALUE) goto L5;
        return true;
    L5:
        return false;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder();
        r02.append(super.toString());
        r02.append("{ location = ");
        return AbstractC0028w.p(r02, this.f6411a, " }");
    }
}
