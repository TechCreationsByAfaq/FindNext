package a0;

import S.C0480l;
import S.C0481l0;
import S.C0488p;
import S.C0495t;
import java.util.ArrayList;
import kotlin.jvm.internal.l;
import o5.InterfaceC1503c;

/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public static final e f7654a = null;

    static {
        f7654a = new e(0, new long[0], new Object[0]);
    }

    public static final int a(int r02, int r12) {
        return r02 << (((r12 % 10) * 3) + 1);
    }

    public static final a b(int r42, InterfaceC1503c r52, C0488p r6) {
        Object r02 = r6.I();
        boolean r22 = true;
        if (r02 != C0480l.f6456a) goto L5;
        r02 = new a(r42, r52, true);
        r6.c0(r02);
    L5:
        a r03 = (a) r02;
        if (l.c(r03.f7645c, r52) == true) goto L30;
        int r62 = 0;
        if (r03.f7645c == null) goto L11;
        r22 = false;
    L11:
        r03.f7645c = r52;
        if (r22 == true) goto L30;
        if (r03.f7644b == false) goto L30;
        C0481l0 r43 = r03.f7646d;
        if (r43 == null) goto L21;
        C0495t r12 = r43.f6458b;
        if (r12 == null) goto L20;
        r12.p(r43, null);
    L20:
        r03.f7646d = null;
    L21:
        ArrayList r44 = r03.f7647e;
        if (r44 == null) goto L30;
        int r13 = r44.size();
    L24:
        if (r62 >= r13) goto L29;
        C0481l0 r23 = (C0481l0) r44.get(r62);
        C0495t r32 = r23.f6458b;
        if (r32 == null) goto L28;
        r32.p(r23, null);
    L28:
        r62 = r62 + 1;
        goto L24
    L29:
        r44.clear();
    L30:
        return r03;
    }

    public static final boolean c(C0481l0 r12, C0481l0 r22) {
        if (r12 != null) goto L4;
    L13:
        return true;
    L4:
        if ((r12 instanceof C0481l0) == true) goto L6;
    L12:
        return false;
    L6:
        if (r12.b() == false) goto L13;
        if (r12.equals(r22) == true) goto L13;
        if (l.c(r12.f6459c, r22.f6459c) == false) goto L12;
        goto L12
    }
}
