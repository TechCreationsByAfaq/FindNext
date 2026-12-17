package u;

/* loaded from: classes.dex */
public final class V implements InterfaceC1759l {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1743B f15655a;

    /* renamed from: b, reason: collision with root package name */
    public final long f15656b;

    public V(InterfaceC1743B r12, long r22) {
        this.f15655a = r12;
        this.f15656b = r22;
    }

    @Override // u.InterfaceC1759l
    public final o0 a(m0 r42) {
        return new W(this.f15655a.a(r42), this.f15656b);
    }

    public final boolean equals(Object r7) {
        if ((r7 instanceof V) == true) goto L5;
        return false;
    L5:
        V r72 = (V) r7;
        if (r72.f15656b == this.f15656b) goto L8;
        return false;
    L8:
        if (kotlin.jvm.internal.l.c(r72.f15655a, this.f15655a) == false) goto L12;
        return true;
    L12:
        return false;
    }

    public final int hashCode() {
        int r02 = this.f15655a.hashCode() * 31;
        long r12 = this.f15656b;
        return r02 + ((int) (r12 ^ (r12 >>> 32)));
    }
}
