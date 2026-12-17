package G;

import D0.AbstractC0124f;
import L5.InterfaceC0302j0;
import O5.InterfaceC0383i;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import v.C1794E;

/* renamed from: G.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0241m implements InterfaceC0383i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2531a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2532b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2533c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2534d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f2535e;

    public /* synthetic */ C0241m(Object r12, Object r22, Object r32, Object r42, int r52) {
        this.f2531a = r52;
        this.f2532b = r12;
        this.f2533c = r22;
        this.f2534d = r32;
        this.f2535e = r42;
    }

    @Override // O5.InterfaceC0383i
    public final Object b(Object r9, InterfaceC1690d r10) {
        Object r02 = this.f2535e;
        boolean r12 = false;
        boolean r22 = true;
        Object r32 = this.f2533c;
        Object r42 = this.f2534d;
        C1514n r52 = C1514n.f14137a;
        Object r6 = this.f2532b;
        switch(this.f2531a) {
            case 0: goto L70;
            case 1: goto L51;
            default: goto L4;
        };
    L4:
        z.i r92 = (z.i) r9;
        kotlin.jvm.internal.v r43 = (kotlin.jvm.internal.v) r42;
        kotlin.jvm.internal.v r33 = (kotlin.jvm.internal.v) r32;
        kotlin.jvm.internal.v r62 = (kotlin.jvm.internal.v) r6;
        if ((r92 instanceof z.l) == false) goto L8;
        r62.f12979a++;
    L26:
        if (r62.f12979a <= 0) goto L28;
        boolean r93 = true;
    L30:
        if (r33.f12979a <= 0) goto L32;
        boolean r102 = true;
    L34:
        if (r43.f12979a <= 0) goto L36;
        boolean r34 = true;
    L37:
        C1794E r03 = (C1794E) r02;
        if (r03.f15908t == r93) goto L41;
        r03.f15908t = r93;
        r12 = true;
    L41:
        if (r03.f15909u == r102) goto L44;
        r03.f15909u = r102;
        r12 = true;
    L44:
        if (r03.f15910v == r34) goto L46;
        r03.f15910v = r34;
    L47:
        if (r22 == false) goto L49;
        AbstractC0124f.n(r03);
    L49:
        return r52;
    L46:
        r22 = r12;
        goto L47
    L36:
        r34 = false;
        goto L37
    L32:
        r102 = false;
        goto L34
    L28:
        r93 = false;
        goto L30
    L8:
        if ((r92 instanceof z.m) == false) goto L11;
        r62.f12979a--;
        goto L26
    L11:
        if ((r92 instanceof z.k) == false) goto L14;
        r62.f12979a--;
        goto L26
    L14:
        if ((r92 instanceof z.g) == false) goto L17;
        r33.f12979a++;
        goto L26
    L17:
        if ((r92 instanceof z.h) == false) goto L20;
        r33.f12979a--;
        goto L26
    L20:
        if ((r92 instanceof z.d) == false) goto L23;
        r43.f12979a++;
        goto L26
    L23:
        if ((r92 instanceof z.e) == false) goto L26;
        r43.f12979a--;
        goto L26
    L70:
        W r63 = (W) r6;
        if (((Boolean) r9).booleanValue() == true) goto L73;
    L75:
        T.g(r63);
    L76:
        return r52;
    L73:
        if (r63.b() == false) goto L75;
        K.O r44 = (K.O) r42;
        T.j((S0.C) r32, r63, r44.j(), (S0.m) r02, r44.f3202b);
        goto L76
    L51:
        if ((r10 instanceof P5.l) == false) goto L55;
        P5.l r04 = (P5.l) r10;
        int r35 = r04.f5631e;
        if ((r35 & Integer.MIN_VALUE) == 0) goto L55;
        r04.f5631e = r35 - Integer.MIN_VALUE;
    L56:
        Object r103 = r04.f5629c;
        EnumC1740a r36 = EnumC1740a.f15587a;
        int r45 = r04.f5631e;
        if (r45 == 0) goto L62;
        if (r45 != 1) goto L61;
        r9 = r04.f5628b;
        C0241m r05 = r04.f5627a;
        K2.h.R(r103);
    L68:
        kotlin.jvm.internal.x r104 = (kotlin.jvm.internal.x) r05.f2532b;
        L5.E r13 = L5.E.f3536a;
        r104.f12981a = L5.F.x((L5.D) r05.f2533c, null, new P5.k((P5.n) r05.f2534d, (InterfaceC0383i) r05.f2535e, r9, null), 1);
        return r52;
    L61:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L62:
        K2.h.R(r103);
        InterfaceC0302j0 r105 = (InterfaceC0302j0) ((kotlin.jvm.internal.x) r6).f12981a;
        if (r105 == null) goto L67;
        r105.cancel(new P5.o("Child of the scoped flow was cancelled", 0));
        r04.f5627a = this;
        r04.f5628b = r9;
        r04.f5631e = 1;
        if (r105.join(r04) != r36) goto L67;
        return r36;
    L67:
        r05 = this;
    L55:
        r04 = new P5.l(this, r10);
        goto L56
    }
}
