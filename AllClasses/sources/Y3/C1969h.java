package y3;

import C3.t;
import java.util.Collections;
import java.util.List;
import m3.C1370e;

/* renamed from: y3.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1969h implements Comparable {

    /* renamed from: b, reason: collision with root package name */
    public static final t f17070b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final C1370e f17071c = null;

    /* renamed from: a, reason: collision with root package name */
    public final C1974m f17072a;

    static {
        t r02 = new t(11);
        f17070b = r02;
        f17071c = new C1370e(Collections.emptyList(), r02);
    }

    public C1969h(C1974m r52) {
        D5.b.B(e(r52), "Not a document key path: %s", new Object[]{r52});
        this.f17072a = r52;
    }

    public static C1969h b() {
        List r02 = Collections.emptyList();
        C1974m r22 = C1974m.f17087b;
        if (r02.isEmpty() == false) goto L5;
        C1974m r03 = C1974m.f17087b;
    L7:
        return new C1969h(r03);
    L5:
        r03 = new C1974m(r02);
        goto L7
    }

    public static C1969h c(String r52) {
        C1974m r53 = C1974m.k(r52);
        if (r53.f17066a.size() > 4) goto L5;
    L11:
        boolean r22 = false;
    L12:
        D5.b.B(r22, "Tried to parse an invalid key: %s", new Object[]{r53});
        return new C1969h((C1974m) r53.i());
    L5:
        if (r53.g(0).equals("projects") == false) goto L11;
        if (r53.g(2).equals("databases") == false) goto L11;
        if (r53.g(4).equals("documents") == false) goto L11;
        r22 = true;
        goto L12
    }

    public static boolean e(C1974m r02) {
        if ((r02.f17066a.size() % 2) != 0) goto L5;
        return true;
    L5:
        return false;
    }

    public final int a(C1969h r22) {
        return this.f17072a.d(r22.f17072a);
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object r12) {
        return a((C1969h) r12);
    }

    public final C1974m d() {
        return (C1974m) this.f17072a.j();
    }

    public final boolean equals(Object r32) {
        if (this != r32) goto L5;
        return true;
    L5:
        if (r32 != null) goto L7;
        return false;
    L7:
        if (C1969h.class == r32.getClass()) goto L10;
        return false;
    L10:
        return this.f17072a.equals(((C1969h) r32).f17072a);
    }

    public final int hashCode() {
        return this.f17072a.hashCode();
    }

    public final String toString() {
        return this.f17072a.c();
    }
}
