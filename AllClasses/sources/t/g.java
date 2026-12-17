package T;

import B.O;
import D0.Y;
import K.C0272m;
import S.A0;

/* loaded from: classes.dex */
public final class g extends C {

    /* renamed from: c, reason: collision with root package name */
    public static final g f6837c = null;

    static {
        f6837c = new g(0, 1, 1);
    }

    @Override // T.C
    public final void a(C0272m r22, O r32, A0 r42, Y r52) {
        int r43 = 0;
        Object[] r23 = (Object[]) r22.e(0);
        int r53 = r23.length;
    L3:
        if (r43 >= r53) goto L5;
        r32.o(r23[r43]);
        r43 = r43 + 1;
        goto L3
    }

    @Override // T.C
    public final String c(int r22) {
        if (K2.h.w(r22, 0) == false) goto L6;
        return "nodes";
    L6:
        return super.c(r22);
    }
}
