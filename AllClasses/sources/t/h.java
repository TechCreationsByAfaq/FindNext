package T;

import B.O;
import D0.Y;
import K.C0272m;
import S.A0;
import S.InterfaceC0490q;

/* loaded from: classes.dex */
public final class h extends C {

    /* renamed from: c, reason: collision with root package name */
    public static final h f6838c = null;

    static {
        int r32 = 0;
        f6838c = new h(r32, 2, 1);
    }

    @Override // T.C
    public final void a(C0272m r12, O r22, A0 r32, Y r42) {
        ((B5.c) r12.e(0)).invoke((InterfaceC0490q) r12.e(1));
    }

    @Override // T.C
    public final String c(int r22) {
        if (K2.h.w(r22, 0) == false) goto L6;
        return "anchor";
    L6:
        if (K2.h.w(r22, 1) == false) goto L9;
        return "composition";
    L9:
        return super.c(r22);
    }
}
