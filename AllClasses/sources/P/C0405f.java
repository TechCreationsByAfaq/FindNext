package P;

import S.C0464d;
import S.C0488p;
import e0.C1003n;
import o5.C1514n;

/* renamed from: P.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0405f extends kotlin.jvm.internal.m implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5097a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B5.a f5098b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a0.a f5099c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1003n f5100d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a0.a f5101e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a0.a f5102f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ a0.a f5103l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ l0.S f5104m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ long f5105n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ long f5106o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ long f5107p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ long f5108q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ float f5109r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ c1.p f5110s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ int f5111t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ int f5112u;

    public /* synthetic */ C0405f(B5.a r42, a0.a r52, C1003n r6, a0.a r7, a0.a r8, a0.a r9, l0.S r10, long r11, long r13, long r15, long r17, float r19, c1.p r20, int r21, int r22, int r23) {
        this.f5097a = r23;
        this.f5098b = r42;
        this.f5099c = r52;
        this.f5100d = r6;
        this.f5101e = r7;
        this.f5102f = r8;
        this.f5103l = r9;
        this.f5104m = r10;
        this.f5105n = r11;
        this.f5106o = r13;
        this.f5107p = r15;
        this.f5108q = r17;
        this.f5109r = r19;
        this.f5110s = r20;
        this.f5111t = r21;
        this.f5112u = r22;
        super(2);
    }

    @Override // B5.e
    public final Object invoke(Object r23, Object r24) {
        C0488p r19 = (C0488p) r23;
        switch(this.f5097a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        ((Number) r24).intValue();
        int r20 = C0464d.W(this.f5111t | 1);
        a0.a r32 = this.f5099c;
        long r12 = this.f5108q;
        int r13 = this.f5112u;
        E0.a(this.f5098b, r32, this.f5100d, this.f5101e, this.f5102f, this.f5103l, this.f5104m, this.f5105n, this.f5106o, this.f5107p, r12, this.f5109r, this.f5110s, r19, r20, r13);
        return C1514n.f14137a;
    L6:
        ((Number) r24).intValue();
        int r202 = C0464d.W(this.f5111t | 1);
        int r21 = C0464d.W(this.f5112u);
        a0.a r33 = this.f5099c;
        long r132 = this.f5107p;
        long r14 = this.f5108q;
        AbstractC0409h.c(this.f5098b, r33, this.f5100d, this.f5101e, this.f5102f, this.f5103l, this.f5104m, this.f5105n, this.f5106o, r132, r14, this.f5109r, this.f5110s, r19, r202, r21);
        return C1514n.f14137a;
    }
}
