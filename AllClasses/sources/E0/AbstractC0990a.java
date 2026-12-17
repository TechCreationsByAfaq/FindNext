package e0;

import A.C0016j;
import S.C0488p;

/* renamed from: e0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0990a {

    /* renamed from: a, reason: collision with root package name */
    public static final C0995f f11135a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final C0995f f11136b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final C0994e f11137c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final C0994e f11138d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final StackTraceElement[] f11139e = null;

    static {
        f11135a = new C0995f(-1.0f);
        f11136b = new C0995f(1.0f);
        f11137c = new C0994e(-1.0f);
        f11138d = new C0994e(1.0f);
        f11139e = new StackTraceElement[0];
    }

    public static final boolean a(Object r02, Object r12) {
        if (r02.getClass() != r12.getClass()) goto L5;
        return true;
    L5:
        return false;
    }

    public static final InterfaceC1006q b(InterfaceC1006q r12, B5.f r22) {
        return r12.e(new C1001l(r22));
    }

    public static final InterfaceC1006q c(C0488p r42, InterfaceC1006q r52) {
        if (r52.b(C1002m.f11166a) == false) goto L5;
        return r52;
    L5:
        r42.O(null, 1219399079, 0, null);
        InterfaceC1006q r53 = (InterfaceC1006q) r52.i(C1003n.f11167a, new C0016j(r42, 17));
        r42.p(false);
        return r53;
    }

    public static final InterfaceC1006q d(C0488p r12, InterfaceC1006q r22) {
        r12.T(439770924);
        InterfaceC1006q r23 = c(r12, r22);
        r12.p(false);
        return r23;
    }
}
