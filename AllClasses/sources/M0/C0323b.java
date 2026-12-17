package M0;

import A.AbstractC0028w;

/* renamed from: M0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0323b {

    /* renamed from: a, reason: collision with root package name */
    public final Object f3727a;

    /* renamed from: b, reason: collision with root package name */
    public final int f3728b;

    /* renamed from: c, reason: collision with root package name */
    public final int f3729c;

    /* renamed from: d, reason: collision with root package name */
    public final String f3730d;

    public /* synthetic */ C0323b(Object r22, int r32, int r42) {
        this(r22, r32, r42, "");
    }

    public final C0325d a(int r52) {
        int r02 = this.f3729c;
        if (r02 == Integer.MIN_VALUE) goto L6;
        r52 = r02;
    L6:
        if (r52 == Integer.MIN_VALUE) goto L10;
        int r12 = this.f3728b;
        String r22 = this.f3730d;
        return new C0325d(this.f3727a, r12, r52, r22);
    L10:
        throw new IllegalStateException("Item.end should be set first");
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof C0323b) == true) goto L8;
        return false;
    L8:
        C0323b r53 = (C0323b) r52;
        Object r12 = r53.f3727a;
        if (kotlin.jvm.internal.l.c(this.f3727a, r12) == true) goto L12;
        return false;
    L12:
        if (this.f3728b == r53.f3728b) goto L15;
        return false;
    L15:
        if (this.f3729c == r53.f3729c) goto L18;
        return false;
    L18:
        if (kotlin.jvm.internal.l.c(this.f3730d, r53.f3730d) == true) goto L20;
        return false;
    L20:
        return true;
    }

    public final int hashCode() {
        Object r02 = this.f3727a;
        if (r02 != null) goto L5;
        int r03 = 0;
    L6:
        int r04 = ((((r03 * 31) + this.f3728b) * 31) + this.f3729c) * 31;
        return this.f3730d.hashCode() + r04;
    L5:
        r03 = r02.hashCode();
        goto L6
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("MutableRange(item=");
        r02.append(this.f3727a);
        r02.append(", start=");
        r02.append(this.f3728b);
        r02.append(", end=");
        r02.append(this.f3729c);
        r02.append(", tag=");
        return AbstractC0028w.q(r02, this.f3730d, ')');
    }

    public C0323b(Object r12, int r22, int r32, String r42) {
        this.f3727a = r12;
        this.f3728b = r22;
        this.f3729c = r32;
        this.f3730d = r42;
    }
}
