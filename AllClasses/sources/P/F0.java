package P;

import O.C0349f;
import S.C0464d;
import S.C0480l;
import S.C0488p;
import S.C0501x;
import l0.C1292u;

/* loaded from: classes.dex */
public abstract class F0 {

    /* renamed from: a, reason: collision with root package name */
    public static final S.R0 f4822a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final C0501x f4823b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final G0 f4824c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final G0 f4825d = null;

    static {
        f4822a = new S.R0(H.f4878n);
        f4823b = new C0501x(H.f4877m);
        long r12 = C1292u.g;
        f4824c = new G0(true, Float.NaN, r12);
        f4825d = new G0(false, Float.NaN, r12);
    }

    public static final v.V a(boolean r52, float r6, C0488p r7, int r8, int r9) {
        boolean r02 = true;
        if ((r9 & 1) == 0) goto L6;
        r52 = true;
    L6:
        if ((r9 & 2) == 0) goto L8;
        r6 = Float.NaN;
    L8:
        long r22 = C1292u.g;
        r7.T(-1280632857);
        if (((Boolean) r7.k(f4822a)).booleanValue() == false) goto L33;
        u.l0 r92 = O.u.f4438a;
        S.X r93 = C0464d.P(new C1292u(r22), r7);
        if (((r8 & 14) ^ 6) <= 4) goto L15;
        if (r7.g(r52) == false) goto L15;
    L16:
        boolean r12 = true;
    L19:
        if (((r8 & 112) ^ 48) <= 32) goto L23;
        if (r7.c(r6) == false) goto L23;
    L26:
        boolean r82 = r12 | r02;
        Object r03 = r7.I();
        if (r82 == false) goto L29;
    L30:
        r03 = new C0349f(r52, r6, r93);
        r7.c0(r03);
    L31:
        v.V r04 = (C0349f) r03;
    L41:
        r7.p(false);
        return r04;
    L29:
        if (r03 != C0480l.f6456a) goto L31;
    L23:
        if ((r8 & 48) == 32) goto L26;
        r02 = false;
    L15:
        if ((r8 & 6) == 4) goto L16;
        r12 = false;
        goto L19
    L33:
        if (Y0.e.a(r6, Float.NaN) == true) goto L35;
    L40:
        G0 r53 = new G0(r52, r6, r22);
    L38:
        r04 = r53;
        goto L41
    L35:
        if (C1292u.c(r22, r22) == false) goto L40;
        if (r52 == false) goto L39;
        r53 = f4824c;
        goto L38
    L39:
        r53 = f4825d;
        goto L38
    }
}
