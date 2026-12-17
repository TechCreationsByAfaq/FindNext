package Q;

import o5.C1514n;
import t5.EnumC1740a;
import u.AbstractC1742A;
import u.C1750c;
import u.C1768v;
import u.l0;
import u5.AbstractC1789i;
import z.C1982b;

/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public static final l0 f5673a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final l0 f5674b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final l0 f5675c = null;

    static {
        C1768v r02 = new C1768v(0.4f, 0.0f, 0.6f);
        f5673a = new l0(120, AbstractC1742A.f15597a, 2);
        f5674b = new l0(150, r02, 2);
        f5675c = new l0(120, r02, 2);
    }

    public static final Object a(C1750c r22, float r32, z.i r42, z.i r52, AbstractC1789i r6) {
        l0 r02 = null;
        if (r52 == null) goto L16;
        boolean r43 = r52 instanceof z.l;
        l0 r12 = f5673a;
        if (r43 == false) goto L8;
    L6:
        r02 = r12;
    L29:
        C1514n r44 = C1514n.f14137a;
        if (r02 == null) goto L35;
        Object r23 = C1750c.b(r22, new Y0.e(r32), r02, r6);
        if (r23 != EnumC1740a.f15587a) goto L34;
        return r23;
    L34:
        return r44;
    L35:
        Object r24 = r22.d(new Y0.e(r32), r6);
        if (r24 != EnumC1740a.f15587a) goto L38;
        return r24;
    L38:
        return r44;
    L8:
        if ((r52 instanceof C1982b) == true) goto L6;
        if ((r52 instanceof z.g) == true) goto L6;
        if ((r52 instanceof z.d) == false) goto L29;
    L16:
        if (r42 == null) goto L29;
        boolean r53 = r42 instanceof z.l;
        r12 = f5674b;
        if (r53 == true) goto L6;
        if ((r42 instanceof C1982b) == true) goto L6;
        if ((r42 instanceof z.g) == false) goto L27;
        r02 = f5675c;
        goto L29
    L27:
        if ((r42 instanceof z.d) == false) goto L29;
        goto L29
    }
}
