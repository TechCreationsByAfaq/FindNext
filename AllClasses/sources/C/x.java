package C;

import B.C0039h;

/* loaded from: classes.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public final B.K f875a;

    public x(B5.g r42, B5.c r52, int r6) {
        B.K r02 = new B.K(0, (byte) 0);
        I.v r12 = new I.v(3, r52, r42);
        if (r6 < 0) goto L10;
        if (r6 == 0) goto L7;
        C0039h r43 = new C0039h(r02.f294b, r6, r12);
        r02.f294b += r6;
        ((U.d) r02.f295c).b(r43);
    L7:
        this.f875a = r02;
        return;
    L10:
        throw new IllegalArgumentException(f5.f.q(r6, "size should be >=0, but was ").toString());
    }
}
