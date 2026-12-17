package G;

import B0.InterfaceC0066p;
import E0.InterfaceC0183e1;
import M0.C0327f;
import S.C0481l0;
import S.C0495t;
import S0.C0504a;
import S0.C0509f;
import S0.InterfaceC0512i;
import j0.InterfaceC1218g;
import java.util.List;
import o5.C1514n;
import p5.AbstractC1546l;

/* renamed from: G.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0248u extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2639a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ W f2640b;

    public /* synthetic */ C0248u(W r12, int r22) {
        this.f2639a = r22;
        this.f2640b = r12;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r12) {
        boolean r22 = false;
        C1514n r32 = null;
        C1514n r52 = C1514n.f14137a;
        W r6 = this.f2640b;
        switch(this.f2639a) {
            case 0: goto L74;
            case 1: goto L72;
            case 2: goto L67;
            case 3: goto L60;
            case 4: goto L15;
            default: goto L4;
        };
    L4:
        S0.B r122 = (S0.B) r12;
        String r02 = r122.f6625a.f3739a;
        C0327f r13 = r6.j;
        if (r13 == null) goto L7;
        String r14 = r13.f3739a;
    L9:
        if (kotlin.jvm.internal.l.c(r02, r14) == true) goto L11;
        r6.f2389k.setValue(M.f2360a);
    L11:
        long r03 = M0.I.f3712b;
        r6.f(r03);
        r6.e(r03);
        r6.f2397s.invoke(r122);
        C0481l0 r123 = r6.f2382b;
        C0495t r04 = r123.f6458b;
        if (r04 == null) goto L14;
        r04.p(r123, null);
    L14:
        return r52;
    L7:
        r14 = null;
        goto L9
    L15:
        int r124 = ((S0.l) r12).f6691a;
        B.O r62 = r6.f2396r;
        r62.getClass();
        if (S0.l.a(r124, 7) == false) goto L19;
        r62.u();
    L39:
        if (S0.l.a(r124, 6) == false) goto L46;
        InterfaceC1218g r125 = (InterfaceC1218g) r62.f320d;
        if (r125 == null) goto L43;
        ((androidx.compose.ui.focus.b) r125).d(1);
    L57:
        return r52;
    L43:
        kotlin.jvm.internal.l.l("focusManager");
        throw null;
    L46:
        if (S0.l.a(r124, 5) == false) goto L53;
        InterfaceC1218g r126 = (InterfaceC1218g) r62.f320d;
        if (r126 == null) goto L50;
        ((androidx.compose.ui.focus.b) r126).d(2);
        goto L57
    L50:
        kotlin.jvm.internal.l.l("focusManager");
        throw null;
    L53:
        if (S0.l.a(r124, 7) == false) goto L57;
        InterfaceC0183e1 r127 = (InterfaceC0183e1) r62.f318b;
        if (r127 == null) goto L57;
        ((E0.B0) r127).a();
        goto L57
    L19:
        if (S0.l.a(r124, 2) == false) goto L22;
        r62.u();
        goto L39
    L22:
        if (S0.l.a(r124, 6) == false) goto L25;
        r62.u();
        goto L39
    L25:
        if (S0.l.a(r124, 5) == false) goto L28;
        r62.u();
        goto L39
    L28:
        if (S0.l.a(r124, 3) == false) goto L31;
        r62.u();
        goto L39
    L31:
        if (S0.l.a(r124, 4) == false) goto L34;
        r62.u();
        goto L39
    L34:
        if (S0.l.a(r124, 1) == false) goto L36;
        boolean r05 = true;
    L37:
        if (r05 == true) goto L39;
        throw new IllegalStateException("invalid ImeAction");
    L36:
        r05 = S0.l.a(r124, 0);
        goto L37
    L60:
        C0327f r128 = (C0327f) r12;
        S0.I r7 = r6.f2385e;
        C0248u r8 = r6.f2398t;
        if (r7 == null) goto L63;
        S0.B r15 = r6.f2384d.q(AbstractC1546l.e0(new InterfaceC0512i[]{new C0509f(), new C0504a(r128, 1)}));
        r7.a(null, r15);
        r8.invoke(r15);
        r32 = r52;
    L63:
        if (r32 != null) goto L66;
        String r129 = r128.f3739a;
        int r23 = r129.length();
        r8.invoke(new S0.B(r129, I2.b.p(r23, r23), 4));
    L66:
        return Boolean.TRUE;
    L67:
        List r1210 = (List) r12;
        if (r6.d() == null) goto L71;
        y0 r06 = r6.d();
        kotlin.jvm.internal.l.d(r06);
        r1210.add(r06.f2685a);
        r22 = true;
    L71:
        return Boolean.valueOf(r22);
    L72:
        Boolean r1211 = (Boolean) r12;
        r1211.booleanValue();
        r6.f2395q.setValue(r1211);
        return r52;
    L74:
        InterfaceC0066p r1212 = (InterfaceC0066p) r12;
        y0 r07 = r6.d();
        if (r07 == null) goto L78;
        r07.f2687c = r1212;
    L78:
        return r52;
    }

    public C0248u(W r12, K0.j r22) {
        this.f2639a = 3;
        this.f2640b = r12;
        super(1);
    }
}
