package P;

import o5.C1514n;

/* renamed from: P.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0432t extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: b, reason: collision with root package name */
    public static final C0432t f5420b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final C0432t f5421c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final C0432t f5422d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final C0432t f5423e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final C0432t f5424f = null;

    /* renamed from: l, reason: collision with root package name */
    public static final C0432t f5425l = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5426a;

    static {
        f5420b = new C0432t(1, 0);
        f5421c = new C0432t(1, 1);
        f5422d = new C0432t(1, 2);
        f5423e = new C0432t(1, 3);
        f5424f = new C0432t(1, 4);
        f5425l = new C0432t(1, 5);
    }

    public /* synthetic */ C0432t(int r12, int r22) {
        this.f5426a = r22;
        super(r12);
    }

    @Override // B5.c
    public final Object invoke(Object r52) {
        C1514n r12 = C1514n.f14137a;
        switch(this.f5426a) {
            case 0: goto L14;
            case 1: goto L12;
            case 2: goto L10;
            case 3: goto L8;
            case 4: goto L6;
            default: goto L4;
        };
    L4:
        I5.j[] r02 = K0.t.f3427a;
        K0.u r03 = K0.r.f3411l;
        I5.j r22 = K0.t.f3427a[5];
        r03.a((K0.j) r52, Boolean.TRUE);
        return r12;
    L6:
        K0.j r53 = (K0.j) r52;
        return r12;
    L8:
        K0.j r54 = (K0.j) r52;
        return r12;
    L10:
        K0.t.e((K0.j) r52, 0);
        return r12;
    L12:
        K0.t.e((K0.j) r52, 1);
        return r12;
    L14:
        K0.t.e((K0.j) r52, 0);
        return r12;
    }
}
