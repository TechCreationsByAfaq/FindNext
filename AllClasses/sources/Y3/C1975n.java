package y3;

import A.AbstractC0028w;
import c3.C0801m;
import c3.C0802n;
import c3.C0803o;

/* renamed from: y3.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1975n implements Comparable {

    /* renamed from: b, reason: collision with root package name */
    public static final C1975n f17088b = null;

    /* renamed from: a, reason: collision with root package name */
    public final C0803o f17089a;

    static {
        f17088b = new C1975n(new C0803o(0, 0));
    }

    public C1975n(C0803o r12) {
        this.f17089a = r12;
    }

    public final int a(C1975n r9) {
        C0803o r32 = this.f17089a;
        C0803o r92 = r9.f17089a;
        B5.c[] r42 = {C0801m.f9856b, C0802n.f9857b};
        int r52 = 0;
    L3:
        if (r52 >= 2) goto L11;
        B5.c r6 = r42[r52];
        int r62 = K2.h.o((Comparable) r6.invoke(r32), (Comparable) r6.invoke(r92));
        if (r62 != 0) goto L8;
        r52 = r52 + 1;
        goto L3
    L8:
        return r62;
    L11:
        return 0;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object r12) {
        return a((C1975n) r12);
    }

    public final boolean equals(Object r42) {
        if (r42 != this) goto L6;
        return true;
    L6:
        if ((r42 instanceof C1975n) == true) goto L9;
        return false;
    L9:
        if (a((C1975n) r42) != 0) goto L12;
        return true;
    L12:
        return false;
    }

    public final int hashCode() {
        return this.f17089a.hashCode();
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("SnapshotVersion(seconds=");
        C0803o r12 = this.f17089a;
        r02.append(r12.f9858a);
        r02.append(", nanos=");
        return AbstractC0028w.p(r02, r12.f9859b, ")");
    }
}
