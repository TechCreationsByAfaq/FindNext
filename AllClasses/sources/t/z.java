package T;

import B.O;
import D0.Y;
import K.C0272m;
import S.A0;

/* loaded from: classes.dex */
public final class z extends C {

    /* renamed from: c, reason: collision with root package name */
    public static final z f6859c = null;

    static {
        int r32 = 0;
        f6859c = new z(r32, 2, 1);
    }

    @Override // T.C
    public final void a(C0272m r12, O r22, A0 r32, Y r42) {
        Object r33 = r12.e(0);
        ((B5.e) r12.e(1)).invoke(r22.s(), r33);
    }

    @Override // T.C
    public final String c(int r22) {
        if (K2.h.w(r22, 0) == false) goto L6;
        return "value";
    L6:
        if (K2.h.w(r22, 1) == false) goto L9;
        return "block";
    L9:
        return super.c(r22);
    }
}
