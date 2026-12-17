package S0;

import d4.AbstractC0984a;

/* loaded from: classes.dex */
public final class A implements InterfaceC0512i {

    /* renamed from: a, reason: collision with root package name */
    public final int f6623a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6624b;

    public A(int r12, int r22) {
        this.f6623a = r12;
        this.f6624b = r22;
    }

    @Override // S0.InterfaceC0512i
    public final void a(C0513j r52) {
        int r02 = r52.f6686a.d();
        int r03 = AbstractC0984a.w(this.f6623a, 0, r02);
        int r12 = r52.f6686a.d();
        int r13 = AbstractC0984a.w(this.f6624b, 0, r12);
        if (r03 >= r13) goto L5;
        r52.f(r03, r13);
        return;
    L5:
        r52.f(r13, r03);
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof A) == true) goto L8;
        return false;
    L8:
        A r53 = (A) r52;
        int r12 = r53.f6623a;
        if (this.f6623a == r12) goto L12;
        return false;
    L12:
        if (this.f6624b == r53.f6624b) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        return (this.f6623a * 31) + this.f6624b;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("SetSelectionCommand(start=");
        r02.append(this.f6623a);
        r02.append(", end=");
        return r.t(r02, this.f6624b, ')');
    }
}
