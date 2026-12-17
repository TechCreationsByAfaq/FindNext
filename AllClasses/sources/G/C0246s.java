package G;

import B3.C0098x;
import M0.C0327f;
import S.C0480l;
import S.C0488p;
import d4.AbstractC0984a;
import e0.AbstractC0990a;
import e0.C1003n;
import e0.InterfaceC1006q;
import o5.C1514n;
import x.EnumC1865P;

/* renamed from: G.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0246s extends kotlin.jvm.internal.m implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ W f2599a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ M0.J f2600b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f2601c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2602d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w0 f2603e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ S0.B f2604f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C0098x f2605l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1006q f2606m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1006q f2607n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1006q f2608o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1006q f2609p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ D.c f2610q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ K.O f2611r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ boolean f2612s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.m f2613t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ S0.v f2614u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ Y0.b f2615v;

    /* JADX WARN: Multi-variable type inference failed */
    public C0246s(W r32, M0.J r42, int r52, int r6, w0 r7, S0.B r8, C0098x r9, InterfaceC1006q r10, InterfaceC1006q r11, InterfaceC1006q r12, InterfaceC1006q r13, D.c r14, K.O r15, boolean r16, B5.c r17, S0.v r18, Y0.b r19) {
        this.f2599a = r32;
        this.f2600b = r42;
        this.f2601c = r52;
        this.f2602d = r6;
        this.f2603e = r7;
        this.f2604f = r8;
        this.f2605l = r9;
        this.f2606m = r10;
        this.f2607n = r11;
        this.f2608o = r12;
        this.f2609p = r13;
        this.f2610q = r14;
        this.f2611r = r15;
        this.f2612s = r16;
        this.f2613t = (kotlin.jvm.internal.m) r17;
        this.f2614u = r18;
        this.f2615v = r19;
        super(2);
    }

    /* JADX WARN: Type inference failed for: r8v1, types: [B5.c, kotlin.jvm.internal.m] */
    @Override // B5.e
    public final Object invoke(Object r17, Object r18) {
        C0488p r22 = (C0488p) r17;
        if ((((Number) r18).intValue() & 3) == 2) goto L5;
    L8:
        C1003n r32 = C1003n.f11167a;
        W r6 = this.f2599a;
        InterfaceC1006q r33 = androidx.compose.foundation.layout.c.e(r32, ((Y0.e) r6.g.getValue()).f7350a, Float.NaN);
        int r52 = this.f2601c;
        int r7 = this.f2602d;
        M0.J r8 = this.f2600b;
        InterfaceC1006q r34 = AbstractC0990a.b(r33, new N(r52, r7, r8));
        boolean r42 = r22.h(r6);
        Object r53 = r22.I();
        if (r42 == false) goto L11;
    L12:
        r53 = new B.J(r6, 17);
        r22.c0(r53);
    L13:
        B5.a r54 = (B5.a) r53;
        w0 r43 = this.f2603e;
        EnumC1865P r72 = (EnumC1865P) r43.f2666e.getValue();
        S0.B r9 = this.f2604f;
        int r10 = M0.I.f3713c;
        long r102 = r9.f6626b;
        int r13 = (int) (r102 >> 32);
        long r14 = r43.f2665d;
        if (r13 != ((int) (r14 >> 32))) goto L20;
        r13 = (int) (r102 & 4294967295L);
        if (r13 != ((int) (4294967295L & r14))) goto L20;
        r13 = M0.I.e(r102);
    L20:
        r43.f2665d = r102;
        C0327f r12 = r9.f6625a;
        S0.J r15 = T.l(this.f2605l, r12);
        int r23 = r72.ordinal();
        if (r23 != 0) goto L23;
        InterfaceC1006q r24 = new B0(r43, r13, r15, r54);
    L28:
        InterfaceC1006q r16 = androidx.compose.foundation.relocation.a.a(AbstractC0990a.b(AbstractC0984a.o(r34).e(r24).e(this.f2606m).e(this.f2607n), new A.A0(r8, 2)).e(this.f2608o).e(this.f2609p), this.f2610q);
        S0.v r103 = this.f2614u;
        K.O r55 = this.f2611r;
        ?? r82 = this.f2613t;
        Y0.b r11 = this.f2615v;
        int r122 = this.f2602d;
        I2.b.o(r16, a0.f.b(-363167407, new r(r55, r6, this.f2612s, r82, r9, r103, r11, r122), r22), r22, 48);
    L30:
        return C1514n.f14137a;
    L23:
        if (r23 != 1) goto L26;
        r24 = new O(r43, r13, r15, r54);
        goto L28
    L26:
        throw new I0.f();
    L11:
        if (r53 != C0480l.f6456a) goto L13;
    L5:
        if (r22.z() == false) goto L8;
        r22.N();
        goto L30
    }
}
