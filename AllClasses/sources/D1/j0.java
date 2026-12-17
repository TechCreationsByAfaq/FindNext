package D1;

import java.util.concurrent.atomic.AtomicInteger;
import t5.EnumC1740a;
import u5.AbstractC1783c;

/* loaded from: classes.dex */
public final class j0 {

    /* renamed from: a, reason: collision with root package name */
    public final U5.d f1487a;

    /* renamed from: b, reason: collision with root package name */
    public final L3.c f1488b;

    /* renamed from: c, reason: collision with root package name */
    public final x2.i f1489c;

    public j0(String r32) {
        this.f1487a = new U5.d();
        this.f1488b = new L3.c(2);
        this.f1489c = new x2.i(new i0(2, null));
    }

    public final Integer a() {
        return new Integer(((AtomicInteger) this.f1488b.f3528b).get());
    }

    public final Object b(B5.c r8, AbstractC1783c r9) {
        if ((r9 instanceof g0) == false) goto L7;
        g0 r02 = (g0) r9;
        int r12 = r02.f1470e;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f1470e = r12 - Integer.MIN_VALUE;
    L8:
        Object r92 = r02.f1468c;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r22 = r02.f1470e;
        if (r22 == 0) goto L20;
        if (r22 == 1) goto L19;
        if (r22 != 2) goto L18;
        U5.a r82 = (U5.a) r02.f1466a;
        K2.h.R(r92);     // Catch: Throwable -> L15
    L27:
        ((U5.d) r82).e(null);
        return r92;
    L15:
        Throwable th = th;
    L31:
        ((U5.d) r82).e(null);
        throw th;
    L18:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L19:
        U5.d r83 = r02.f1467b;
        B5.c r23 = (B5.c) r02.f1466a;
        K2.h.R(r92);
        U5.d r93 = r83;
        r8 = r23;
    L33:
        r02.f1466a = r93;     // Catch: Throwable -> L29
        r02.f1467b = null;     // Catch: Throwable -> L29
        r02.f1470e = 2;     // Catch: Throwable -> L29
        Object r84 = r8.invoke(r02);     // Catch: Throwable -> L29
        if (r84 != r13) goto L26;
        return r13;
    L26:
        U5.d r6 = r93;
        r92 = r84;
        r82 = r6;
    L29:
        th = move-exception;
        U5.d r62 = r93;
        th = th;
        r82 = r62;
        goto L31
    L20:
        K2.h.R(r92);
        r02.f1466a = r8;
        r93 = this.f1487a;
        r02.f1467b = r93;
        r02.f1470e = 1;
        if (r93.c(r02) != r13) goto L33;
        return r13;
    L7:
        r02 = new g0(this, r9);
        goto L8
    }

    public final Object c(B5.e r7, AbstractC1783c r8) {
        if ((r8 instanceof h0) == false) goto L7;
        h0 r02 = (h0) r8;
        int r12 = r02.f1482e;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f1482e = r12 - Integer.MIN_VALUE;
    L8:
        Object r82 = r02.f1480c;
        Object r13 = EnumC1740a.f15587a;
        int r22 = r02.f1482e;
        if (r22 == 0) goto L18;
        if (r22 != 1) goto L17;
        boolean r72 = r02.f1479b;
        U5.d r03 = r02.f1478a;
        K2.h.R(r82);     // Catch: Throwable -> L14
    L23:
        if (r72 == false) goto L25;
        r03.e(null);
    L25:
        return r82;
    L14:
        Throwable th = th;
    L28:
        if (r72 == false) goto L30;
        r03.e(null);
    L30:
        throw th;
    L17:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L18:
        K2.h.R(r82);
        U5.d r83 = this.f1487a;
        boolean r23 = r83.d();
        Object r52 = Boolean.valueOf(r23);     // Catch: Throwable -> L26
        r02.f1478a = r83;     // Catch: Throwable -> L26
        r02.f1479b = r23;     // Catch: Throwable -> L26
        r02.f1482e = 1;     // Catch: Throwable -> L26
        Object r73 = r7.invoke(r52, r02);     // Catch: Throwable -> L26
        if (r73 != r13) goto L22;
        return r13;
    L22:
        r03 = r83;
        r82 = r73;
        r72 = r23;
    L26:
        th = move-exception;
        r03 = r83;
        th = th;
        r72 = r23;
    L7:
        r02 = new h0(this, r8);
        goto L8
    }
}
