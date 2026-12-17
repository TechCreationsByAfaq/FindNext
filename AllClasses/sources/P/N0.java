package P;

import S.C0488p;
import u.AbstractC1756i;

/* loaded from: classes.dex */
public abstract class N0 {

    /* renamed from: a, reason: collision with root package name */
    public static final S.R0 f4929a = null;

    static {
        f4929a = new S.R0(H.f4879o);
    }

    public static final l0.S a(int r32, C0488p r42) {
        M0 r43 = (M0) r42.k(f4929a);
        switch(AbstractC1756i.e(r32)) {
            case 0: goto L17;
            case 1: goto L27;
            case 2: goto L26;
            case 3: goto L25;
            case 4: goto L24;
            case 5: goto L23;
            case 6: goto L10;
            case 7: goto L21;
            case 8: goto L20;
            case 9: goto L19;
            case 10: goto L18;
            default: goto L5;
        };
    L10:
        F.d r33 = r43.f4926d;
        float r44 = (float) 0.0d;
        return F.d.a(r33, new F.b(r44), null, new F.b(r44), 6);
    L5:
        throw new I0.f();
    L18:
        return r43.f4924b;
    L19:
        return l0.M.f12997a;
    L20:
        return r43.f4925c;
    L21:
        return b(r43.f4926d);
    L23:
        return r43.f4926d;
    L24:
        return F.e.f2236a;
    L25:
        return b(r43.f4923a);
    L26:
        return r43.f4923a;
    L27:
        return b(r43.f4927e);
    L17:
        return r43.f4927e;
    }

    public static final F.d b(F.d r42) {
        float r02 = (float) 0.0d;
        F.b r12 = new F.b(r02);
        return F.d.a(r42, null, new F.b(r02), r12, 3);
    }
}
