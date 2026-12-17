package M0;

import A.AbstractC0028w;

/* renamed from: M0.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0325d {

    /* renamed from: a, reason: collision with root package name */
    public final Object f3735a;

    /* renamed from: b, reason: collision with root package name */
    public final int f3736b;

    /* renamed from: c, reason: collision with root package name */
    public final int f3737c;

    /* renamed from: d, reason: collision with root package name */
    public final String f3738d;

    public C0325d(Object r12, int r22, int r32, String r42) {
        this.f3735a = r12;
        this.f3736b = r22;
        this.f3737c = r32;
        this.f3738d = r42;
        if (r22 > r32) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("Reversed range is not supported");
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof C0325d) == true) goto L8;
        return false;
    L8:
        C0325d r53 = (C0325d) r52;
        Object r12 = r53.f3735a;
        if (kotlin.jvm.internal.l.c(this.f3735a, r12) == true) goto L12;
        return false;
    L12:
        if (this.f3736b == r53.f3736b) goto L15;
        return false;
    L15:
        if (this.f3737c == r53.f3737c) goto L18;
        return false;
    L18:
        if (kotlin.jvm.internal.l.c(this.f3738d, r53.f3738d) == true) goto L20;
        return false;
    L20:
        return true;
    }

    public final int hashCode() {
        Object r02 = this.f3735a;
        if (r02 != null) goto L5;
        int r03 = 0;
    L6:
        int r04 = ((((r03 * 31) + this.f3736b) * 31) + this.f3737c) * 31;
        return this.f3738d.hashCode() + r04;
    L5:
        r03 = r02.hashCode();
        goto L6
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("Range(item=");
        r02.append(this.f3735a);
        r02.append(", start=");
        r02.append(this.f3736b);
        r02.append(", end=");
        r02.append(this.f3737c);
        r02.append(", tag=");
        return AbstractC0028w.q(r02, this.f3738d, ')');
    }

    public C0325d(Object r22, int r32, int r42) {
        this(r22, r32, r42, "");
    }
}
