package T;

import B.O;
import D0.Y;
import K.C0272m;
import S.A0;
import S.C0462c;
import S.C0464d;
import S.y0;

/* loaded from: classes.dex */
public final class o extends C {

    /* renamed from: c, reason: collision with root package name */
    public static final o f6848c = null;

    static {
        int r32 = 0;
        f6848c = new o(r32, 3, 1);
    }

    @Override // T.C
    public final void a(C0272m r7, O r8, A0 r9, Y r10) {
        y0 r12 = (y0) r7.e(1);
        C0462c r32 = (C0462c) r7.e(0);
        C0517c r72 = (C0517c) r7.e(2);
        A0 r42 = r12.l();
    L10:
        th = move-exception;
        r42.e(false);
        throw th;
    L4:
        if (r72.f6833k.d0() == false) goto L8;
        r72.j.c0(r8, r42, r10);     // Catch: Throwable -> L10
        r42.e(true);
        r9.d();
        r32.getClass();
        r9.t(r12, r12.c(r32));
        r9.j();
        return;
    L8:
        C0464d.x("FixupList has pending fixup operations that were not realized. Were there mismatched insertNode() and endNodeInsert() calls?");     // Catch: Throwable -> L10
        throw null;     // Catch: Throwable -> L10
    }

    @Override // T.C
    public final String c(int r22) {
        if (K2.h.w(r22, 0) == false) goto L6;
        return "anchor";
    L6:
        if (K2.h.w(r22, 1) == false) goto L9;
        return "from";
    L9:
        if (K2.h.w(r22, 2) == false) goto L12;
        return "fixups";
    L12:
        return super.c(r22);
    }
}
