package y3;

import u.AbstractC1756i;

/* renamed from: y3.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1965d implements Comparable {

    /* renamed from: a, reason: collision with root package name */
    public final C1971j f17064a;

    /* renamed from: b, reason: collision with root package name */
    public final int f17065b;

    public C1965d(int r12, C1971j r22) {
        if (r22 == null) goto L11;
        this.f17064a = r22;
        if (r12 == 0) goto L9;
        this.f17065b = r12;
        return;
    L9:
        throw new NullPointerException("Null kind");
    L11:
        throw new NullPointerException("Null fieldPath");
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object r32) {
        C1965d r33 = (C1965d) r32;
        C1971j r02 = r33.f17064a;
        int r03 = this.f17064a.d(r02);
        if (r03 == 0) goto L6;
        return r03;
    L6:
        return AbstractC1756i.b(this.f17065b, r33.f17065b);
    }

    public final boolean equals(Object r52) {
        if (r52 != this) goto L6;
        return true;
    L6:
        if ((r52 instanceof C1965d) == false) goto L14;
        C1965d r53 = (C1965d) r52;
        C1971j r12 = r53.f17064a;
        if (this.f17064a.equals(r12) == false) goto L13;
        if (AbstractC1756i.c(this.f17065b, r53.f17065b) == false) goto L13;
        return true;
    L13:
        return false;
    L14:
        return false;
    }

    public final int hashCode() {
        return ((this.f17064a.hashCode() ^ 1000003) * 1000003) ^ AbstractC1756i.e(this.f17065b);
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("Segment{fieldPath=");
        r02.append(this.f17064a);
        r02.append(", kind=");
        int r12 = this.f17065b;
        if (r12 != 1) goto L5;
        String r13 = "ASCENDING";
    L12:
        r02.append(r13);
        r02.append("}");
        return r02.toString();
    L5:
        if (r12 != 2) goto L7;
        r13 = "DESCENDING";
        goto L12
    L7:
        if (r12 == 3) goto L9;
        r13 = "null";
        goto L12
    L9:
        r13 = "CONTAINS";
        goto L12
    }
}
