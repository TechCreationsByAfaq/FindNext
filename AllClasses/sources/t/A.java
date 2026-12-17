package T;

import B.O;
import D0.Y;
import K.C0272m;
import S.A0;

/* loaded from: classes.dex */
public final class A extends C {

    /* renamed from: c, reason: collision with root package name */
    public static final A f6812c = null;

    static {
        f6812c = new A(1, 0, 2);
    }

    @Override // T.C
    public final void a(C0272m r12, O r22, A0 r32, Y r42) {
        int r33 = 0;
        int r13 = r12.d(0);
    L3:
        if (r33 >= r13) goto L5;
        r22.L();
        r33 = r33 + 1;
        goto L3
    }

    @Override // T.C
    public final String b(int r22) {
        if (I2.b.A(r22, 0) == false) goto L6;
        return "count";
    L6:
        return super.b(r22);
    }
}
