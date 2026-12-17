package y3;

import S0.r;

/* renamed from: y3.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1967f implements Comparable {

    /* renamed from: a, reason: collision with root package name */
    public final String f17067a;

    /* renamed from: b, reason: collision with root package name */
    public final String f17068b;

    public C1967f(String r12, String r22) {
        this.f17067a = r12;
        this.f17068b = r22;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object r32) {
        C1967f r33 = (C1967f) r32;
        String r02 = r33.f17067a;
        int r03 = this.f17067a.compareTo(r02);
        if (r03 == 0) goto L6;
        return r03;
    L6:
        return this.f17068b.compareTo(r33.f17068b);
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L17:
        return false;
    L8:
        if (C1967f.class != r52.getClass()) goto L17;
        C1967f r53 = (C1967f) r52;
        if (this.f17067a.equals(r53.f17067a) == false) goto L16;
        if (this.f17068b.equals(r53.f17068b) == false) goto L16;
        return true;
    L16:
        return false;
    }

    public final int hashCode() {
        int r02 = this.f17067a.hashCode() * 31;
        return this.f17068b.hashCode() + r02;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("DatabaseId(");
        r02.append(this.f17067a);
        r02.append(", ");
        return r.u(r02, this.f17068b, ")");
    }
}
