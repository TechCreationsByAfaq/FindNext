package T;

import B.O;
import D0.Y;
import K.C0272m;
import S.A0;
import S.C0462c;

/* loaded from: classes.dex */
public final class k extends C {

    /* renamed from: c, reason: collision with root package name */
    public static final k f6841c = null;

    static {
        int r22 = 1;
        f6841c = new k(0, r22, r22);
    }

    @Override // T.C
    public final void a(C0272m r12, O r22, A0 r32, Y r42) {
        C0462c r13 = (C0462c) r12.e(0);
        r13.getClass();
        r32.k(r32.c(r13));
    }

    @Override // T.C
    public final String c(int r22) {
        if (K2.h.w(r22, 0) == false) goto L6;
        return "anchor";
    L6:
        return super.c(r22);
    }
}
