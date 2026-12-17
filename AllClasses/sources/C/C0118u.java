package C;

import G.C0248u;
import G.W;
import M0.C0327f;
import S0.C0504a;
import S0.C0514k;
import S0.InterfaceC0512i;
import o5.C1514n;
import p5.AbstractC1546l;

/* renamed from: C.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0118u extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f867a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f868b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f869c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f870d;

    public C0118u(boolean r22, C0102d r32, Q5.c r42) {
        this.f867a = 0;
        this.f868b = r22;
        this.f869c = r32;
        this.f870d = r42;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r12) {
        Object r02 = this.f870d;
        C1514n r13 = C1514n.f14137a;
        int r22 = 2;
        Object r42 = this.f869c;
        boolean r52 = this.f868b;
        int r6 = 0;
        int r7 = 1;
        switch(this.f867a) {
            case 0: goto L19;
            default: goto L4;
        };
    L4:
        C0327f r122 = (C0327f) r12;
        if (r52 == false) goto L24;
        W r43 = (W) r42;
        S0.I r53 = r43.f2385e;
        C0248u r8 = r43.f2398t;
        if (r53 == null) goto L10;
        S0.B r23 = r43.f2384d.q(AbstractC1546l.e0(new InterfaceC0512i[]{new C0514k(), new C0504a(r122, 1)}));
        r53.a(null, r23);
        r8.invoke(r23);
    L11:
        if (r13 != null) goto L18;
        S0.B r03 = (S0.B) r02;
        String r14 = r03.f6625a.f3739a;
        int r24 = M0.I.f3713c;
        long r25 = r03.f6626b;
        int r04 = (int) (r25 >> 32);
        int r26 = (int) (r25 & 4294967295L);
        kotlin.jvm.internal.l.g(r14, "<this>");
        kotlin.jvm.internal.l.g(r122, "replacement");
        if (r26 < r04) goto L16;
        StringBuilder r32 = new StringBuilder();
        r32.append(r14, 0, r04);
        r32.append(r122);
        r32.append(r14, r26, r14.length());
        String r15 = r32.toString();
        int r123 = r122.f3739a.length() + r04;
        r8.invoke(new S0.B(r15, I2.b.p(r123, r123), 4));
        goto L18
    L16:
        throw new IndexOutOfBoundsException("End index (" + r26 + ") is less than start index (" + r04 + ").");
    L18:
        return Boolean.TRUE;
    L10:
        r13 = null;
        goto L11
    L24:
        return Boolean.FALSE;
    L19:
        K0.j r124 = (K0.j) r12;
        Q5.c r05 = (Q5.c) r02;
        C0102d r44 = (C0102d) r42;
        if (r52 == false) goto L22;
        C0117t r27 = new C0117t(r44, r05, r6);
        I5.j[] r54 = K0.t.f3427a;
        r124.k(K0.i.f3362w, new K0.a(null, r27));
        r124.k(K0.i.f3364y, new K0.a(null, new C0117t(r44, r05, r7)));
    L23:
        return r13;
    L22:
        C0117t r55 = new C0117t(r44, r05, r22);
        I5.j[] r28 = K0.t.f3427a;
        r124.k(K0.i.f3363x, new K0.a(null, r55));
        r124.k(K0.i.f3365z, new K0.a(null, new C0117t(r44, r05, 3)));
        goto L23
    }

    public C0118u(boolean r12, W r22, K0.j r32, S0.B r42) {
        this.f867a = 1;
        this.f868b = r12;
        this.f869c = r22;
        this.f870d = r42;
        super(1);
    }
}
