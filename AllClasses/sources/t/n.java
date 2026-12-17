package T;

import B.O;
import D0.Y;
import K.C0272m;
import S.A0;
import S.C0462c;
import S.y0;

/* loaded from: classes.dex */
public final class n extends C {

    /* renamed from: c, reason: collision with root package name */
    public static final n f6847c = null;

    static {
        int r32 = 0;
        f6847c = new n(r32, 2, 1);
    }

    @Override // T.C
    public final void a(C0272m r12, O r22, A0 r32, Y r42) {
        y0 r23 = (y0) r12.e(1);
        C0462c r13 = (C0462c) r12.e(0);
        r32.d();
        r13.getClass();
        r32.t(r23, r23.c(r13));
        r32.j();
    }

    @Override // T.C
    public final String c(int r22) {
        if (K2.h.w(r22, 0) == false) goto L6;
        return "anchor";
    L6:
        if (K2.h.w(r22, 1) == false) goto L9;
        return "from";
    L9:
        return super.c(r22);
    }
}
