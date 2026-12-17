package T;

import B.O;
import D0.Y;
import K.C0272m;
import S.A0;
import S.C0464d;

/* loaded from: classes.dex */
public final class u extends C {

    /* renamed from: c, reason: collision with root package name */
    public static final u f6854c = null;

    static {
        int r12 = 0;
        f6854c = new u(r12, r12, 3);
    }

    @Override // T.C
    public final void a(C0272m r12, O r22, A0 r32, Y r42) {
        if (r32.f6305n != 0) goto L6;
        r32.z();
        r32.f6311t = 0;
        r32.f6312u = r32.m() - r32.f6300h;
        r32.f6301i = 0;
        r32.j = 0;
        r32.f6306o = 0;
        return;
    L6:
        C0464d.x("Cannot reset when inserting");
        throw null;
    }
}
