package G;

import B3.C0098x;
import S.C0464d;
import S.C0488p;
import e0.InterfaceC1006q;
import o5.C1514n;

/* renamed from: G.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0237i extends kotlin.jvm.internal.m implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2492a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B5.c f2493b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1006q f2494c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ M0.J f2495d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0098x f2496e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z.j f2497f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ l0.U f2498l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f2499m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f2500n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f2501o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ U f2502p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ boolean f2503q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ a0.a f2504r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f2505s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ int f2506t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ Object f2507u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ Object f2508v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ Object f2509w;

    /* JADX WARN: Multi-variable type inference failed */
    public C0237i(S0.B r32, B5.c r42, InterfaceC1006q r52, M0.J r6, C0098x r7, B5.c r8, z.j r9, l0.U r10, boolean r11, int r12, int r13, S0.m r14, U r15, boolean r16, a0.a r17, int r18, int r19) {
        this.f2492a = 1;
        this.f2507u = r32;
        this.f2493b = r42;
        this.f2494c = r52;
        this.f2495d = r6;
        this.f2496e = r7;
        this.f2508v = (kotlin.jvm.internal.m) r8;
        this.f2497f = r9;
        this.f2498l = r10;
        this.f2499m = r11;
        this.f2500n = r12;
        this.f2501o = r13;
        this.f2509w = r14;
        this.f2502p = r15;
        this.f2503q = r16;
        this.f2504r = r17;
        this.f2505s = r18;
        this.f2506t = r19;
        super(2);
    }

    /* JADX WARN: Type inference failed for: r7v3, types: [B5.c, kotlin.jvm.internal.m] */
    @Override // B5.e
    public final Object invoke(Object r21, Object r22) {
        C0488p r17 = (C0488p) r21;
        switch(this.f2492a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        ((Number) r22).intValue();
        int r18 = C0464d.W(this.f2505s | 1);
        int r19 = C0464d.W(this.f2506t);
        a0.a r12 = this.f2504r;
        S0.B r23 = (S0.B) this.f2507u;
        ?? r7 = (kotlin.jvm.internal.m) this.f2508v;
        S0.m r13 = (S0.m) this.f2509w;
        U r14 = this.f2502p;
        boolean r15 = this.f2503q;
        T.c(r23, this.f2493b, this.f2494c, this.f2495d, this.f2496e, r7, this.f2497f, this.f2498l, this.f2499m, this.f2500n, this.f2501o, r13, r14, r15, r12, r17, r18, r19);
        return C1514n.f14137a;
    L6:
        ((Number) r22).intValue();
        int r182 = C0464d.W(this.f2505s | 1);
        a0.a r16 = this.f2504r;
        z.j r142 = this.f2497f;
        int r110 = this.f2506t;
        AbstractC0238j.a((String) this.f2507u, this.f2493b, this.f2494c, this.f2499m, this.f2495d, (V) this.f2508v, this.f2502p, this.f2503q, this.f2500n, this.f2501o, this.f2496e, (C0236h) this.f2509w, r142, this.f2498l, r16, r17, r182, r110);
        return C1514n.f14137a;
    }

    public C0237i(String r32, B5.c r42, InterfaceC1006q r52, boolean r6, M0.J r7, V r8, U r9, boolean r10, int r11, int r12, C0098x r13, C0236h r14, z.j r15, l0.U r16, a0.a r17, int r18, int r19) {
        this.f2492a = 0;
        this.f2507u = r32;
        this.f2493b = r42;
        this.f2494c = r52;
        this.f2499m = r6;
        this.f2495d = r7;
        this.f2508v = r8;
        this.f2502p = r9;
        this.f2503q = r10;
        this.f2500n = r11;
        this.f2501o = r12;
        this.f2496e = r13;
        this.f2509w = r14;
        this.f2497f = r15;
        this.f2498l = r16;
        this.f2504r = r17;
        this.f2505s = r18;
        this.f2506t = r19;
        super(2);
    }
}
