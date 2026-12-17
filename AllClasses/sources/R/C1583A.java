package r;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1788h;

/* renamed from: r.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1583A extends AbstractC1788h implements B5.e {

    /* renamed from: b, reason: collision with root package name */
    public J5.h f14982b;

    /* renamed from: c, reason: collision with root package name */
    public C1585C f14983c;

    /* renamed from: d, reason: collision with root package name */
    public long[] f14984d;

    /* renamed from: e, reason: collision with root package name */
    public int f14985e;

    /* renamed from: f, reason: collision with root package name */
    public int f14986f;

    /* renamed from: l, reason: collision with root package name */
    public int f14987l;

    /* renamed from: m, reason: collision with root package name */
    public int f14988m;

    /* renamed from: n, reason: collision with root package name */
    public long f14989n;

    /* renamed from: o, reason: collision with root package name */
    public int f14990o;

    /* renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f14991p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C1585C f14992q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ J5.h f14993r;

    public C1583A(C1585C r12, J5.h r22, InterfaceC1690d r32) {
        this.f14992q = r12;
        this.f14993r = r22;
        super(r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        C1583A r02 = new C1583A(this.f14992q, this.f14993r, r52);
        r02.f14991p = r42;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C1583A) create((J5.j) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0050 -> B:22:0x009e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0052 -> B:14:0x0065). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x006e -> B:19:0x0093). Please report as a decompilation issue!!! */
    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r22) {
        EnumC1740a r23 = EnumC1740a.f15587a;
        int r32 = this.f14990o;
        if (r32 == 0) goto L8;
        if (r32 != 1) goto L7;
        int r33 = this.f14988m;
        int r6 = this.f14987l;
        long r7 = this.f14989n;
        int r9 = this.f14986f;
        int r10 = this.f14985e;
        long[] r11 = this.f14984d;
        C1585C r12 = this.f14983c;
        J5.h r13 = this.f14982b;
        J5.j r14 = (J5.j) this.f14991p;
        K2.h.R(r22);
    L19:
        r7 = r7 >> 8;
        r33 = r33 + 1;
    L14:
        if (r33 < r6) goto L16;
        if (r6 != 8) goto L25;
        int r8 = r10;
        long[] r72 = r11;
        C1585C r62 = r12;
        J5.j r34 = r14;
        int r102 = r9;
        J5.h r92 = r13;
    L22:
        if (r102 == r8) goto L25;
        r102 = r102 + 1;
    L11:
        long r112 = r72[r102];
        if (((((~r112) << 7) & r112) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L22;
        r14 = r34;
        r33 = 0;
        r12 = r62;
        r11 = r72;
        r6 = 8 - ((~(r102 - r8)) >>> 31);
        r13 = r92;
        r9 = r102;
        r10 = r8;
        r7 = r112;
    L25:
        return C1514n.f14137a;
    L16:
        if ((255 & r7) >= 128) goto L19;
        int r42 = (r9 << 3) + r33;
        r13.f3144c = r42;
        Object r43 = r12.f14997b[r42];
        this.f14991p = r14;
        this.f14982b = r13;
        this.f14983c = r12;
        this.f14984d = r11;
        this.f14985e = r10;
        this.f14986f = r9;
        this.f14989n = r7;
        this.f14987l = r6;
        this.f14988m = r33;
        this.f14990o = 1;
        r14.c(r43, this);
        EnumC1740a r15 = EnumC1740a.f15587a;
        return r23;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r22);
        r34 = (J5.j) this.f14991p;
        r62 = this.f14992q;
        r72 = r62.f14996a;
        r8 = r72.length - 2;
        if (r8 < 0) goto L25;
        r92 = this.f14993r;
        r102 = 0;
        goto L11
    }
}
