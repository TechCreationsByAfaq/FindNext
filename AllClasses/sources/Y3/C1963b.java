package y3;

import A.AbstractC0028w;
import C3.t;

/* renamed from: y3.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1963b implements Comparable {

    /* renamed from: d, reason: collision with root package name */
    public static final C1963b f17057d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final t f17058e = null;

    /* renamed from: a, reason: collision with root package name */
    public final C1975n f17059a;

    /* renamed from: b, reason: collision with root package name */
    public final C1969h f17060b;

    /* renamed from: c, reason: collision with root package name */
    public final int f17061c;

    static {
        f17057d = new C1963b(C1975n.f17088b, C1969h.b(), -1);
        f17058e = new t(12);
    }

    public C1963b(C1975n r12, C1969h r22, int r32) {
        if (r12 == null) goto L11;
        this.f17059a = r12;
        if (r22 == null) goto L9;
        this.f17060b = r22;
        this.f17061c = r32;
        return;
    L9:
        throw new NullPointerException("Null documentKey");
    L11:
        throw new NullPointerException("Null readTime");
    }

    public static C1963b b(C1972k r32) {
        return new C1963b(r32.f17080d, r32.f17077a, -1);
    }

    public final int a(C1963b r32) {
        C1975n r02 = r32.f17059a;
        int r03 = this.f17059a.a(r02);
        if (r03 == 0) goto L5;
        return r03;
    L5:
        int r04 = this.f17060b.a(r32.f17060b);
        if (r04 == 0) goto L9;
        return r04;
    L9:
        return Integer.compare(this.f17061c, r32.f17061c);
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object r12) {
        return a((C1963b) r12);
    }

    public final boolean equals(Object r52) {
        if (r52 != this) goto L6;
        return true;
    L6:
        if ((r52 instanceof C1963b) == false) goto L16;
        C1963b r53 = (C1963b) r52;
        C1975n r12 = r53.f17059a;
        if (this.f17059a.equals(r12) == false) goto L15;
        if (this.f17060b.equals(r53.f17060b) == false) goto L15;
        if (this.f17061c != r53.f17061c) goto L15;
        return true;
    L15:
        return false;
    L16:
        return false;
    }

    public final int hashCode() {
        return ((((this.f17059a.f17089a.hashCode() ^ 1000003) * 1000003) ^ this.f17060b.f17072a.hashCode()) * 1000003) ^ this.f17061c;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("IndexOffset{readTime=");
        r02.append(this.f17059a);
        r02.append(", documentKey=");
        r02.append(this.f17060b);
        r02.append(", largestBatchId=");
        return AbstractC0028w.p(r02, this.f17061c, "}");
    }
}
