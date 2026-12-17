package Q;

import S.C0488p;
import u.AbstractC1742A;
import u.AbstractC1751d;
import u.b0;
import u.l0;

/* loaded from: classes.dex */
public final class r extends kotlin.jvm.internal.m implements B5.f {

    /* renamed from: a, reason: collision with root package name */
    public static final r f5725a = null;

    static {
        f5725a = new r(3);
    }

    @Override // B5.f
    public final Object invoke(Object r42, Object r52, Object r6) {
        b0 r43 = (b0) r42;
        C0488p r53 = (C0488p) r52;
        ((Number) r6).intValue();
        r53.T(-1154662212);
        f r62 = f.f5676a;
        f r02 = f.f5677b;
        if (r43.a(r62, r02) == false) goto L6;
        Object r44 = AbstractC1751d.o(67, 2, AbstractC1742A.f15599c);
    L12:
        r53.p(false);
        return r44;
    L6:
        if (r43.a(r02, r62) == false) goto L8;
    L11:
        r44 = new l0(83, 67, AbstractC1742A.f15599c);
        goto L12
    L8:
        if (r43.a(f.f5678c, r02) == true) goto L11;
        r44 = AbstractC1751d.n(7, null);
        goto L12
    }
}
