package S;

/* loaded from: classes.dex */
public final class S0 implements T0 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f6398a;

    public S0(Object r12) {
        this.f6398a = r12;
    }

    @Override // S.T0
    public final Object a(InterfaceC0473h0 r12) {
        return this.f6398a;
    }

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if ((r42 instanceof S0) == true) goto L9;
        return false;
    L9:
        if (kotlin.jvm.internal.l.c(this.f6398a, ((S0) r42).f6398a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        Object r02 = this.f6398a;
        if (r02 != null) goto L6;
        return 0;
    L6:
        return r02.hashCode();
    }

    public final String toString() {
        return "StaticValueHolder(value=" + this.f6398a + ')';
    }
}
