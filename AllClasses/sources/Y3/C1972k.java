package y3;

import u.AbstractC1756i;

/* renamed from: y3.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1972k {

    /* renamed from: a, reason: collision with root package name */
    public final C1969h f17077a;

    /* renamed from: b, reason: collision with root package name */
    public int f17078b;

    /* renamed from: c, reason: collision with root package name */
    public C1975n f17079c;

    /* renamed from: d, reason: collision with root package name */
    public C1975n f17080d;

    /* renamed from: e, reason: collision with root package name */
    public C1973l f17081e;

    /* renamed from: f, reason: collision with root package name */
    public int f17082f;

    public C1972k(C1969h r12) {
        this.f17077a = r12;
        this.f17080d = C1975n.f17088b;
    }

    public static C1972k g(C1969h r8) {
        C1975n r42 = C1975n.f17088b;
        return new C1972k(r8, 1, r42, r42, new C1973l(), 3);
    }

    public static C1972k h(C1969h r12, C1975n r22) {
        C1972k r02 = new C1972k(r12);
        r02.b(r22);
        return r02;
    }

    public final void a(C1975n r12, C1973l r22) {
        this.f17079c = r12;
        this.f17078b = 2;
        this.f17081e = r22;
        this.f17082f = 3;
    }

    public final void b(C1975n r22) {
        this.f17079c = r22;
        this.f17078b = 3;
        this.f17081e = new C1973l();
        this.f17082f = 3;
    }

    public final boolean c() {
        return AbstractC1756i.c(this.f17082f, 1);
    }

    public final boolean d() {
        return AbstractC1756i.c(this.f17078b, 2);
    }

    public final boolean e() {
        return AbstractC1756i.c(this.f17078b, 3);
    }

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if (r42 != null) goto L8;
    L24:
        return false;
    L8:
        if (C1972k.class != r42.getClass()) goto L24;
        C1972k r43 = (C1972k) r42;
        if (this.f17077a.equals(r43.f17077a) == true) goto L14;
        return false;
    L14:
        if (this.f17079c.equals(r43.f17079c) == true) goto L17;
        return false;
    L17:
        if (AbstractC1756i.c(this.f17078b, r43.f17078b) == true) goto L20;
        return false;
    L20:
        if (AbstractC1756i.c(this.f17082f, r43.f17082f) == true) goto L23;
        return false;
    L23:
        return this.f17081e.equals(r43.f17081e);
    }

    public final boolean f() {
        return !AbstractC1756i.c(this.f17078b, 1);
    }

    public final int hashCode() {
        return this.f17077a.f17072a.hashCode();
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("Document{key=");
        r02.append(this.f17077a);
        r02.append(", version=");
        r02.append(this.f17079c);
        r02.append(", readTime=");
        r02.append(this.f17080d);
        r02.append(", type=");
        int r12 = this.f17078b;
        if (r12 != 1) goto L5;
        String r13 = "INVALID";
    L15:
        r02.append(r13);
        r02.append(", documentState=");
        int r14 = this.f17082f;
        if (r14 != 1) goto L18;
        String r15 = "HAS_LOCAL_MUTATIONS";
    L25:
        r02.append(r15);
        r02.append(", value=");
        r02.append(this.f17081e);
        r02.append('}');
        return r02.toString();
    L18:
        if (r14 != 2) goto L20;
        r15 = "HAS_COMMITTED_MUTATIONS";
        goto L25
    L20:
        if (r14 == 3) goto L22;
        r15 = "null";
        goto L25
    L22:
        r15 = "SYNCED";
        goto L25
    L5:
        if (r12 != 2) goto L7;
        r13 = "FOUND_DOCUMENT";
        goto L15
    L7:
        if (r12 != 3) goto L9;
        r13 = "NO_DOCUMENT";
        goto L15
    L9:
        if (r12 == 4) goto L11;
        r13 = "null";
        goto L15
    L11:
        r13 = "UNKNOWN_DOCUMENT";
        goto L15
    }

    public C1972k(C1969h r12, int r22, C1975n r32, C1975n r42, C1973l r52, int r6) {
        this.f17077a = r12;
        this.f17079c = r32;
        this.f17080d = r42;
        this.f17078b = r22;
        this.f17082f = r6;
        this.f17081e = r52;
    }
}
