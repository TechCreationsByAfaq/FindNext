package T;

import B.O;
import D0.F;
import D0.Y;
import K.C0272m;
import S.A0;

/* loaded from: classes.dex */
public final class t extends C {

    /* renamed from: c, reason: collision with root package name */
    public static final t f6853c = null;

    static {
        f6853c = new t(2, 0, 2);
    }

    @Override // T.C
    public final void a(C0272m r12, O r22, A0 r32, Y r42) {
        int r33 = r12.d(0);
        int r13 = r12.d(1);
        ((F) r22.f320d).O(r33, r13);
    }

    @Override // T.C
    public final String b(int r22) {
        if (I2.b.A(r22, 0) == false) goto L6;
        return "removeIndex";
    L6:
        if (I2.b.A(r22, 1) == false) goto L9;
        return "count";
    L9:
        return super.b(r22);
    }
}
