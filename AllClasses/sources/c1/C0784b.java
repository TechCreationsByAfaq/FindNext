package c1;

import B0.N;
import o5.C1514n;

/* renamed from: c1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0784b extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: b, reason: collision with root package name */
    public static final C0784b f9741b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final C0784b f9742c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final C0784b f9743d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final C0784b f9744e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final C0784b f9745f = null;

    /* renamed from: l, reason: collision with root package name */
    public static final C0784b f9746l = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9747a;

    static {
        f9741b = new C0784b(1, 0);
        f9742c = new C0784b(1, 1);
        f9743d = new C0784b(1, 2);
        f9744e = new C0784b(1, 3);
        f9745f = new C0784b(1, 4);
        f9746l = new C0784b(1, 5);
    }

    public /* synthetic */ C0784b(int r12, int r22) {
        this.f9747a = r22;
        super(r12);
    }

    @Override // B5.c
    public final Object invoke(Object r32) {
        C1514n r02 = C1514n.f14137a;
        switch(this.f9747a) {
            case 0: goto L16;
            case 1: goto L14;
            case 2: goto L12;
            case 3: goto L10;
            case 4: goto L8;
            default: goto L4;
        };
    L4:
        s r33 = (s) r32;
        if (r33.isAttachedToWindow() == false) goto L7;
        r33.l();
    L7:
        return r02;
    L8:
        N r34 = (N) r32;
        return r02;
    L10:
        I5.j[] r12 = K0.t.f3427a;
        ((K0.j) r32).k(K0.r.f3416q, r02);
        return r02;
    L12:
        N r35 = (N) r32;
        return r02;
    L14:
        ((Number) r32).longValue();
        return r02;
    L16:
        I5.j[] r13 = K0.t.f3427a;
        ((K0.j) r32).k(K0.r.f3417r, r02);
        return r02;
    }
}
