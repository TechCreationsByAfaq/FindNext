package T;

import B.O;
import D0.Y;
import K.C0272m;
import S.A0;
import S.C0464d;

/* loaded from: classes.dex */
public final class j extends C {

    /* renamed from: c, reason: collision with root package name */
    public static final j f6840c = null;

    static {
        int r12 = 0;
        f6840c = new j(r12, r12, 3);
    }

    @Override // T.C
    public final void a(C0272m r12, O r22, A0 r32, Y r42) {
    L2:
        int r13 = r32.f6313v;
        if (r13 < 0) goto L5;
    L6:
        if (r13 == 0) goto L7;
        r32.D();
        int r14 = r32.f6313v;
        if (C0464d.o(r32.f6295b, r32.p(r14)) == false) goto L12;
        r22.L();
    L12:
        r32.i();
    L7:
        r32.i();
        return;
    L5:
        if (r32.f6312u > 0) goto L7;
        goto L6
    }
}
