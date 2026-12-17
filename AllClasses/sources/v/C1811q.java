package v;

import o5.C1514n;

/* renamed from: v.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1811q extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: b, reason: collision with root package name */
    public static final C1811q f16061b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final C1811q f16062c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final C1811q f16063d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final C1811q f16064e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final C1811q f16065f = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16066a;

    static {
        f16061b = new C1811q(1, 0);
        f16062c = new C1811q(1, 1);
        f16063d = new C1811q(1, 2);
        f16064e = new C1811q(1, 3);
        f16065f = new C1811q(1, 4);
    }

    public /* synthetic */ C1811q(int r12, int r22) {
        this.f16066a = r22;
        super(r12);
    }

    @Override // B5.c
    public final Object invoke(Object r6) {
        C1514n r02 = C1514n.f14137a;
        switch(this.f16066a) {
            case 0: goto L12;
            case 1: goto L10;
            case 2: goto L8;
            case 3: goto L6;
            default: goto L5;
        };
    L6:
        K0.f r12 = K0.f.f3336b;
        I5.j[] r22 = K0.t.f3427a;
        K0.u r23 = K0.r.f3404c;
        I5.j r32 = K0.t.f3427a[1];
        r23.a((K0.j) r6, r12);
        return r02;
    L8:
        ((Number) r6).longValue();
        return r02;
    L10:
        B0.N r62 = (B0.N) r6;
        return r02;
    L12:
        ((D0.H) r6).a();
        return r02;
    L5:
        return new w0(((Number) r6).intValue());
    }
}
