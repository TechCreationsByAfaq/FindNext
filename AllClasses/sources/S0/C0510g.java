package S0;

import B3.C0089n;

/* renamed from: S0.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0510g implements InterfaceC0512i {

    /* renamed from: a, reason: collision with root package name */
    public final int f6682a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6683b;

    public C0510g(int r32, int r42) {
        this.f6682a = r32;
        this.f6683b = r42;
        if (r32 < 0) goto L7;
        if (r42 < 0) goto L7;
        return;
    L7:
        throw new IllegalArgumentException(("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + r32 + " and " + r42 + " respectively.").toString());
    }

    @Override // S0.InterfaceC0512i
    public final void a(C0513j r42) {
        int r02 = r42.f6688c;
        int r12 = this.f6683b;
        int r22 = r02 + r12;
        int r03 = (r02 ^ r22) & (r12 ^ r22);
        C0089n r13 = r42.f6686a;
        if (r03 >= 0) goto L5;
        r22 = r13.d();
    L5:
        r42.a(r42.f6688c, Math.min(r22, r13.d()));
        int r04 = r42.f6687b;
        int r14 = this.f6682a;
        int r23 = r04 - r14;
        if (((r04 ^ r23) & (r14 ^ r04)) >= 0) goto L8;
        r23 = 0;
    L8:
        r42.a(Math.max(0, r23), r42.f6687b);
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof C0510g) == true) goto L8;
        return false;
    L8:
        C0510g r53 = (C0510g) r52;
        int r12 = r53.f6682a;
        if (this.f6682a == r12) goto L12;
        return false;
    L12:
        if (this.f6683b == r53.f6683b) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        return (this.f6682a * 31) + this.f6683b;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("DeleteSurroundingTextCommand(lengthBeforeCursor=");
        r02.append(this.f6682a);
        r02.append(", lengthAfterCursor=");
        return r.t(r02, this.f6683b, ')');
    }
}
