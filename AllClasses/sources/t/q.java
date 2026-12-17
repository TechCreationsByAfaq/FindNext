package T;

import B.O;
import D0.F;
import D0.Y;
import K.C0272m;
import S.A0;

/* loaded from: classes.dex */
public final class q extends C {

    /* renamed from: c, reason: collision with root package name */
    public static final q f6850c = null;

    static {
        f6850c = new q(3, 0, 2);
    }

    @Override // T.C
    public final void a(C0272m r22, O r32, A0 r42, Y r52) {
        int r43 = r22.d(0);
        int r53 = r22.d(1);
        int r23 = r22.d(2);
        ((F) r32.f320d).I(r43, r53, r23);
    }

    @Override // T.C
    public final String b(int r22) {
        if (I2.b.A(r22, 0) == false) goto L6;
        return "from";
    L6:
        if (I2.b.A(r22, 1) == false) goto L9;
        return "to";
    L9:
        if (I2.b.A(r22, 2) == false) goto L12;
        return "count";
    L12:
        return super.b(r22);
    }
}
