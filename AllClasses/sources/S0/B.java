package S0;

import M0.C0327f;
import b0.AbstractC0726n;

/* loaded from: classes.dex */
public final class B {

    /* renamed from: a, reason: collision with root package name */
    public final C0327f f6625a;

    /* renamed from: b, reason: collision with root package name */
    public final long f6626b;

    /* renamed from: c, reason: collision with root package name */
    public final M0.I f6627c;

    static {
        I.v r02 = AbstractC0726n.f9462a;
    }

    public B(C0327f r22, long r32, M0.I r52) {
        this.f6625a = r22;
        this.f6626b = I2.b.s(r22.f3739a.length(), r32);
        if (r52 == null) goto L5;
        M0.I r42 = new M0.I(I2.b.s(r22.f3739a.length(), r52.f3714a));
    L6:
        this.f6627c = r42;
        return;
    L5:
        r42 = null;
        goto L6
    }

    public static B a(B r12, C0327f r22, long r32, int r52) {
        if ((r52 & 1) == 0) goto L6;
        r22 = r12.f6625a;
    L6:
        if ((r52 & 2) == 0) goto L9;
        r32 = r12.f6626b;
    L9:
        if ((r52 & 4) == 0) goto L11;
        M0.I r53 = r12.f6627c;
    L12:
        r12.getClass();
        return new B(r22, r32, r53);
    L11:
        r53 = null;
        goto L12
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof B) == true) goto L8;
        return false;
    L8:
        B r82 = (B) r8;
        long r32 = r82.f6626b;
        if (M0.I.a(this.f6626b, r32) == false) goto L16;
        if (kotlin.jvm.internal.l.c(this.f6627c, r82.f6627c) == false) goto L16;
        if (kotlin.jvm.internal.l.c(this.f6625a, r82.f6625a) == false) goto L16;
        return true;
    L16:
        return false;
    }

    public final int hashCode() {
        int r02 = this.f6625a.hashCode() * 31;
        int r12 = M0.I.f3713c;
        long r13 = this.f6626b;
        int r14 = (((int) (r13 ^ (r13 >>> 32))) + r02) * 31;
        M0.I r03 = this.f6627c;
        if (r03 == null) goto L5;
        long r42 = r03.f3714a;
        int r04 = (int) ((r42 >>> 32) ^ r42);
    L7:
        return r14 + r04;
    L5:
        r04 = 0;
        goto L7
    }

    public final String toString() {
        return "TextFieldValue(text='" + this.f6625a + "', selection=" + M0.I.g(this.f6626b) + ", composition=" + this.f6627c + ')';
    }

    public B(String r32, long r42, int r6) {
        if ((r6 & 1) == 0) goto L6;
        r32 = "";
    L6:
        if ((r6 & 2) == 0) goto L8;
        r42 = M0.I.f3712b;
    L8:
        this(new C0327f(6, r32, null), r42, null);
    }
}
