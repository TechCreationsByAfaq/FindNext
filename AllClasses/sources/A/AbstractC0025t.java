package A;

import S.C0480l;
import S.C0488p;
import a.AbstractC0552a;
import e0.C0991b;
import e0.C0996g;

/* renamed from: A.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0025t {

    /* renamed from: a, reason: collision with root package name */
    public static final C0027v f203a = null;

    static {
        f203a = new C0027v(AbstractC0014h.f133c, C0991b.f11152r);
    }

    public static final C0027v a(InterfaceC0012f r52, C0996g r6, C0488p r7, int r8) {
        if (kotlin.jvm.internal.l.c(r52, AbstractC0014h.f133c) == true) goto L5;
    L7:
        r7.T(346016319);
        boolean r22 = true;
        if (((r8 & 14) ^ 6) <= 4) goto L12;
        if (r7.f(r52) == false) goto L12;
    L13:
        boolean r02 = true;
    L16:
        if (((r8 & 112) ^ 48) <= 32) goto L20;
        if (r7.f(r6) == false) goto L20;
    L23:
        boolean r82 = r02 | r22;
        Object r03 = r7.I();
        if (r82 == false) goto L26;
    L27:
        r03 = new C0027v(r52, r6);
        r7.c0(r03);
    L28:
        C0027v r53 = (C0027v) r03;
        r7.p(false);
        return r53;
    L26:
        if (r03 != C0480l.f6456a) goto L28;
    L20:
        if ((r8 & 48) == 32) goto L23;
        r22 = false;
    L12:
        if ((r8 & 6) == 4) goto L13;
        r02 = false;
        goto L16
    L5:
        if (r6.equals(C0991b.f11152r) == false) goto L7;
        r7.T(345962472);
        r7.p(false);
        return f203a;
    }

    public static final long b(int r22, int r32, int r42, boolean r52) {
        if (r52 == false) goto L18;
        int r23 = Math.min(r22, 262142);
        int r12 = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
        if (r32 != Integer.MAX_VALUE) goto L8;
        int r33 = Integer.MAX_VALUE;
    L9:
        if (r33 != Integer.MAX_VALUE) goto L11;
        int r53 = r23;
    L12:
        int r54 = AbstractC0552a.t(r53);
        if (r42 == Integer.MAX_VALUE) goto L17;
        r12 = Math.min(r54, r42);
    L17:
        return AbstractC0552a.k(Math.min(r54, 0), r12, r23, r33);
    L11:
        r53 = r33;
        goto L12
    L8:
        r33 = Math.min(r32, 262142);
        goto L9
    L18:
        return AbstractC0552a.k(0, r42, r22, r32);
    }
}
