package S;

/* loaded from: classes.dex */
public final class G implements T0 {

    /* renamed from: a, reason: collision with root package name */
    public final C0467e0 f6330a;

    public G(C0467e0 r12) {
        this.f6330a = r12;
    }

    @Override // S.T0
    public final Object a(InterfaceC0473h0 r12) {
        return this.f6330a.getValue();
    }

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if ((r42 instanceof G) == true) goto L9;
        return false;
    L9:
        if (this.f6330a.equals(((G) r42).f6330a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return this.f6330a.hashCode();
    }

    public final String toString() {
        return "DynamicValueHolder(state=" + this.f6330a + ')';
    }
}
