package T;

import B.O;
import D0.Y;
import K.C0272m;
import S.A0;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class v extends C {

    /* renamed from: c, reason: collision with root package name */
    public static final v f6855c = null;

    static {
        int r22 = 1;
        f6855c = new v(0, r22, r22);
    }

    @Override // T.C
    public final void a(C0272m r12, O r22, A0 r32, Y r42) {
        B5.a r13 = (B5.a) r12.e(0);
        ((ArrayList) r42.f1204e).add(r13);
    }

    @Override // T.C
    public final String c(int r22) {
        if (K2.h.w(r22, 0) == false) goto L6;
        return "effect";
    L6:
        return super.c(r22);
    }
}
