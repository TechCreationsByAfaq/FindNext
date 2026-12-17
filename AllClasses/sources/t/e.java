package T;

import B.O;
import D0.Y;
import K.C0272m;
import S.A0;
import S.C0462c;
import S.C0464d;
import S.C0498u0;
import S.InterfaceC0496t0;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class e extends C {

    /* renamed from: c, reason: collision with root package name */
    public static final e f6835c = null;

    static {
        int r32 = 0;
        f6835c = new e(r32, 2, 1);
    }

    @Override // T.C
    public final void a(C0272m r52, O r6, A0 r7, Y r8) {
        C0462c r62 = (C0462c) r52.e(0);
        Object r53 = r52.e(1);
        if ((r53 instanceof C0498u0) == false) goto L6;
        InterfaceC0496t0 r12 = ((C0498u0) r53).f6589a;
        ((ArrayList) r8.f1202c).add(r12);
    L6:
        if (r7.f6305n != 0) goto L12;
        int r82 = r7.f6301i;
        int r13 = r7.j;
        int r63 = r7.c(r62);
        int r22 = r7.f(r7.f6295b, r7.p(r63 + 1));
        r7.f6301i = r22;
        r7.j = r22;
        r7.s(1, r63);
        if (r82 < r22) goto L10;
        r82 = r82 + 1;
        r13 = r13 + 1;
    L10:
        r7.f6296c[r22] = r53;
        r7.f6301i = r82;
        r7.j = r13;
        return;
    L12:
        C0464d.x("Can only append a slot if not current inserting");
        throw null;
    }

    @Override // T.C
    public final String c(int r22) {
        if (K2.h.w(r22, 0) == false) goto L6;
        return "anchor";
    L6:
        if (K2.h.w(r22, 1) == false) goto L9;
        return "value";
    L9:
        return super.c(r22);
    }
}
