package S0;

import B3.C0089n;
import d4.AbstractC0984a;

/* loaded from: classes.dex */
public final class y implements InterfaceC0512i {

    /* renamed from: a, reason: collision with root package name */
    public final int f6709a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6710b;

    public y(int r12, int r22) {
        this.f6709a = r12;
        this.f6710b = r22;
    }

    @Override // S0.InterfaceC0512i
    public final void a(C0513j r52) {
        if (r52.f6689d == (-1)) goto L5;
        r52.f6689d = -1;
        r52.f6690e = -1;
    L5:
        C0089n r02 = r52.f6686a;
        int r12 = r02.d();
        int r13 = AbstractC0984a.w(this.f6709a, 0, r12);
        int r03 = r02.d();
        int r04 = AbstractC0984a.w(this.f6710b, 0, r03);
        if (r13 == r04) goto L11;
        if (r13 >= r04) goto L9;
        r52.e(r13, r04);
        return;
    L9:
        r52.e(r04, r13);
        return;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof y) == true) goto L8;
        return false;
    L8:
        y r53 = (y) r52;
        int r12 = r53.f6709a;
        if (this.f6709a == r12) goto L12;
        return false;
    L12:
        if (this.f6710b == r53.f6710b) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        return (this.f6709a * 31) + this.f6710b;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("SetComposingRegionCommand(start=");
        r02.append(this.f6709a);
        r02.append(", end=");
        return r.t(r02, this.f6710b, ')');
    }
}
