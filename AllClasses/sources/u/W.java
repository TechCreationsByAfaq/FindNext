package u;

/* loaded from: classes.dex */
public final class W implements o0 {

    /* renamed from: a, reason: collision with root package name */
    public final o0 f15657a;

    /* renamed from: b, reason: collision with root package name */
    public final long f15658b;

    public W(o0 r12, long r22) {
        this.f15657a = r12;
        this.f15658b = r22;
    }

    @Override // u.o0
    public final boolean b() {
        return this.f15657a.b();
    }

    public final boolean equals(Object r7) {
        if ((r7 instanceof W) == true) goto L5;
        return false;
    L5:
        W r72 = (W) r7;
        if (r72.f15658b == this.f15658b) goto L8;
        return false;
    L8:
        if (kotlin.jvm.internal.l.c(r72.f15657a, this.f15657a) == false) goto L12;
        return true;
    L12:
        return false;
    }

    @Override // u.o0
    public final r g(long r10, r r12, r r13, r r14) {
        long r02 = this.f15658b;
        if (r10 >= r02) goto L6;
        return r12;
    L6:
        return this.f15657a.g(r10 - r02, r12, r13, r14);
    }

    public final int hashCode() {
        int r02 = this.f15657a.hashCode() * 31;
        long r22 = this.f15658b;
        return r02 + ((int) (r22 ^ (r22 >>> 32)));
    }

    @Override // u.o0
    public final long m(r r32, r r42, r r52) {
        return this.f15657a.m(r32, r42, r52) + this.f15658b;
    }

    @Override // u.o0
    public final r p(long r10, r r12, r r13, r r14) {
        long r02 = this.f15658b;
        if (r10 >= r02) goto L6;
        return r14;
    L6:
        return this.f15657a.p(r10 - r02, r12, r13, r14);
    }

    @Override // u.o0
    public final r r(r r7, r r8, r r9) {
        return p(m(r7, r8, r9), r7, r8, r9);
    }
}
