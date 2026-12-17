package D1;

import java.io.FileOutputStream;
import o5.C1514n;
import t5.EnumC1740a;
import u5.AbstractC1783c;

/* loaded from: classes.dex */
public final class a0 extends T {
    public final Object b(Object r7, AbstractC1783c r8) {
        if ((r8 instanceof Z) == false) goto L7;
        Z r02 = (Z) r8;
        int r12 = r02.f1440e;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f1440e = r12 - Integer.MIN_VALUE;
    L8:
        Object r82 = r02.f1438c;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r22 = r02.f1440e;
        C1514n r32 = C1514n.f14137a;
        if (r22 == 0) goto L18;
        if (r22 != 1) goto L17;
        FileOutputStream r72 = r02.f1437b;
        FileOutputStream r03 = r02.f1436a;
        K2.h.R(r82);     // Catch: Throwable -> L14
    L25:
        r72.getFD().sync();     // Catch: Throwable -> L14
        u4.c.b(r03, null);
        return r32;
    L14:
        th = th;
    L41:
        throw th;     // Catch: Throwable -> L32
    L32:
        th = move-exception;
        u4.c.b(r03, th);
        throw th;
    L17:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L18:
        K2.h.R(r82);
        if (this.f1412b.get() == true) goto L36;
        FileOutputStream r83 = new FileOutputStream(this.f1411a);
        H1.h r23 = H1.h.f2773a;     // Catch: Throwable -> L29
        m0 r52 = new m0(r83);     // Catch: Throwable -> L29
        r02.f1436a = r83;     // Catch: Throwable -> L29
        r02.f1437b = r83;     // Catch: Throwable -> L29
        r02.f1440e = 1;     // Catch: Throwable -> L29
        r23.b(r7, r52);     // Catch: Throwable -> L29
        if (r32 != r13) goto L24;
        return r13;
    L24:
        r72 = r83;
        r03 = r72;
    L29:
        th = th;
        r03 = r83;
        goto L41
    L36:
        throw new IllegalStateException("This scope has already been closed.");
    L7:
        r02 = new Z(this, r8);
        goto L8
    }
}
