package P;

import S.C0488p;
import a.AbstractC0552a;
import o5.C1514n;
import p5.C1554t;

/* loaded from: classes.dex */
public final class K extends kotlin.jvm.internal.m implements B5.f {

    /* renamed from: b, reason: collision with root package name */
    public static final K f4907b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final K f4908c = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4909a;

    static {
        f4907b = new K(3, 0);
        f4908c = new K(3, 1);
    }

    public /* synthetic */ K(int r12, int r22) {
        this.f4909a = r22;
        super(r12);
    }

    @Override // B5.f
    public final Object invoke(Object r18, Object r19, Object r20) {
        switch(this.f4909a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        B0.H r12 = (B0.H) r18;
        long r32 = ((Y0.a) r20).f7344a;
        int r52 = r12.G(AbstractC0445z0.f5531a);
        int r6 = r52 * 2;
        B0.O r22 = ((B0.E) r19).a(AbstractC0552a.O(0, r32, r6));
        int r33 = r22.f424b - r6;
        int r42 = r22.f423a;
        C0441x0 r62 = new C0441x0(r22, r52, 0);
        return r12.i(r42, r33, C1554t.f14915a, r62);
    L6:
        T0 r23 = (T0) r18;
        C0488p r15 = (C0488p) r19;
        int r13 = ((Number) r20).intValue();
        if ((r13 & 6) != 0) goto L14;
        if (r15.f(r23) == false) goto L11;
        int r34 = 4;
    L12:
        r13 = r13 | r34;
        goto L14
    L11:
        r34 = 2;
    L14:
        if ((r13 & 19) == 18) goto L16;
    L19:
        d1.b(r23, null, null, 0, 0, 0, 0, 0, r15, r13 & 14);
    L21:
        return C1514n.f14137a;
    L16:
        if (r15.z() == false) goto L19;
        r15.N();
        goto L21
    }
}
