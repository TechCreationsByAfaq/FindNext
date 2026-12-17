package u;

/* loaded from: classes.dex */
public final class U implements InterfaceC1743B {

    /* renamed from: a, reason: collision with root package name */
    public final float f15652a;

    /* renamed from: b, reason: collision with root package name */
    public final float f15653b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f15654c;

    public U(float r12, float r22, Object r32) {
        this.f15652a = r12;
        this.f15653b = r22;
        this.f15654c = r32;
    }

    @Override // u.InterfaceC1759l
    public final o0 a(m0 r42) {
        Object r12 = this.f15654c;
        if (r12 != null) goto L5;
        r r43 = null;
    L7:
        return new C.y(this.f15652a, this.f15653b, r43);
    L5:
        r43 = (r) r42.f15795a.invoke(r12);
        goto L7
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof U) == false) goto L12;
        U r43 = (U) r42;
        if (r43.f15652a == this.f15652a) goto L7;
        return false;
    L7:
        if (r43.f15653b == this.f15653b) goto L9;
        return false;
    L9:
        if (kotlin.jvm.internal.l.c(r43.f15654c, this.f15654c) == false) goto L15;
        return true;
    L15:
        return false;
    L12:
        return false;
    }

    public final int hashCode() {
        Object r02 = this.f15654c;
        if (r02 == null) goto L5;
        int r03 = r02.hashCode();
    L6:
        float r22 = this.f15652a;
        int r04 = f5.f.o(r22, r03 * 31, 31);
        return Float.floatToIntBits(this.f15653b) + r04;
    L5:
        r03 = 0;
        goto L6
    }

    public /* synthetic */ U(Object r32) {
        this(1.0f, 1500.0f, r32);
    }
}
