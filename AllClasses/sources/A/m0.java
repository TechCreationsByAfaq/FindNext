package A;

import B0.InterfaceC0054d;
import P.AbstractC0409h;
import j0.AbstractC1215d;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import k0.C1244d;
import o5.C1514n;
import p5.AbstractC1546l;
import x.EnumC1865P;

/* loaded from: classes.dex */
public final class m0 extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f161a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f162b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f163c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f164d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f165e;

    public /* synthetic */ m0(Object r12, Object r22, int r32, Serializable r42, int r52) {
        this.f161a = r52;
        this.f163c = r12;
        this.f164d = r22;
        this.f162b = r32;
        this.f165e = r42;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r14) {
        switch(this.f161a) {
            case 0: goto L68;
            case 1: goto L57;
            case 2: goto L50;
            case 3: goto L31;
            case 4: goto L19;
            case 5: goto L11;
            default: goto L4;
        };
    L4:
        InterfaceC0054d r142 = (InterfaceC0054d) r14;
        boolean r02 = AbstractC1215d.H(this.f162b, (e0) this.f165e, (j0.r) this.f163c, (C1244d) this.f164d);
        Boolean r12 = Boolean.valueOf(r02);
        if (r02 == false) goto L7;
        return r12;
    L7:
        if (r142.a() == false) goto L94;
        return null;
    L94:
        return r12;
    L11:
        InterfaceC0054d r143 = (InterfaceC0054d) r14;
        boolean r03 = AbstractC1215d.I((j0.r) this.f163c, (j0.r) this.f164d, this.f162b, (e0) this.f165e);
        Boolean r13 = Boolean.valueOf(r03);
        if (r03 == false) goto L14;
        return r13;
    L14:
        if (r143.a() == false) goto L96;
        return null;
    L96:
        return r13;
    L31:
        B0.N r144 = (B0.N) r14;
        ArrayList r04 = (ArrayList) this.f163c;
        int r15 = r04.size();
        int r32 = 0;
    L32:
        if (r32 >= r15) goto L49;
        List r42 = (List) r04.get(r32);
        int r52 = r42.size();
        int[] r9 = new int[r52];
        int r6 = 0;
    L34:
        B0.H r7 = (B0.H) this.f164d;
        if (r6 >= r52) goto L41;
        int r8 = ((B0.O) r42.get(r6)).f423a;
        if (r6 >= AbstractC1546l.d0(r42)) goto L39;
        int r72 = r7.G(AbstractC0409h.f5134c);
    L40:
        r9[r6] = r8 + r72;
        r6 = r6 + 1;
        goto L34
    L39:
        r72 = 0;
        goto L40
    L41:
        T r62 = AbstractC0014h.f132b;
        int[] r122 = new int[r52];
        int r82 = 0;
    L42:
        if (r82 >= r52) goto L44;
        r122[r82] = 0;
        r82 = r82 + 1;
        goto L42
    L44:
        r62.b(r7, this.f162b, r9, r7.getLayoutDirection(), r122);
        int r53 = r42.size();
        int r63 = 0;
    L45:
        if (r63 >= r53) goto L47;
        B0.N.d(r144, (B0.O) r42.get(r63), r122[r63], ((Number) ((ArrayList) this.f165e).get(r32)).intValue());
        r63 = r63 + 1;
        goto L45
    L47:
        r32 = r32 + 1;
        goto L32
    L49:
        return C1514n.f14137a;
    L50:
        B0.N r145 = (B0.N) r14;
        G.B0 r05 = (G.B0) this.f164d;
        int r22 = r05.f2328b;
        G.y0 r16 = (G.y0) r05.f2330d.invoke();
        if (r16 == null) goto L54;
        M0.G r17 = r16.f2685a;
    L53:
        M0.G r43 = r17;
        B0.O r73 = (B0.O) this.f165e;
        C1244d r18 = G.T.h((B0.H) this.f163c, r22, r05.f2329c, r43, false, r73.f423a);
        EnumC1865P r23 = EnumC1865P.f16471a;
        int r33 = r73.f424b;
        G.w0 r06 = r05.f2327a;
        r06.a(r23, r18, this.f162b, r33);
        B0.N.f(r145, r73, 0, Math.round(-r06.f2662a.f()));
        return C1514n.f14137a;
    L54:
        r17 = null;
        goto L53
    L57:
        B0.N r146 = (B0.N) r14;
        G.O r07 = (G.O) this.f164d;
        int r24 = r07.f2368b;
        G.y0 r19 = (G.y0) r07.f2370d.invoke();
        if (r19 == null) goto L61;
        M0.G r110 = r19.f2685a;
    L60:
        M0.G r44 = r110;
        B0.H r111 = (B0.H) this.f163c;
        if (r111.getLayoutDirection() != Y0.k.f7361b) goto L65;
        boolean r54 = true;
    L66:
        B0.O r83 = (B0.O) this.f165e;
        C1244d r112 = G.T.h(r111, r24, r07.f2369c, r44, r54, r83.f423a);
        EnumC1865P r25 = EnumC1865P.f16472b;
        int r34 = r83.f423a;
        G.w0 r08 = r07.f2367a;
        r08.a(r25, r112, this.f162b, r34);
        B0.N.f(r146, r83, Math.round(-r08.f2662a.f()), 0);
        return C1514n.f14137a;
    L65:
        r54 = false;
        goto L66
    L61:
        r110 = null;
        goto L60
    L68:
        B0.N r147 = (B0.N) r14;
        B0.O[] r09 = (B0.O[]) this.f163c;
        int r113 = r09.length;
        int r35 = 0;
        int r45 = 0;
    L69:
        if (r35 >= r113) goto L83;
        B0.O r55 = r09[r35];
        int r64 = r45 + 1;
        kotlin.jvm.internal.l.d(r55);
        Object r74 = r55.j();
        AbstractC0005b r92 = null;
        if ((r74 instanceof k0) == false) goto L73;
        k0 r75 = (k0) r74;
    L74:
        n0 r84 = (n0) this.f164d;
        r84.getClass();
        if (r75 == null) goto L77;
        r92 = r75.f153c;
    L77:
        int r76 = this.f162b;
        if (r92 == null) goto L80;
        int r77 = r92.c(r76 - r55.f424b, Y0.k.f7360a);
    L81:
        B0.N.d(r147, r55, ((int[]) this.f165e)[r45], r77);
        r35 = r35 + 1;
        r45 = r64;
        goto L69
    L80:
        r77 = r84.f173b.a(0, r76 - r55.f424b);
        goto L81
    L73:
        r75 = null;
        goto L74
    L83:
        return C1514n.f14137a;
    L19:
        if (r14 == ((S.C) this.f163c)) goto L30;
        if ((r14 instanceof c0.y) == false) goto L28;
        int r010 = ((a0.b) this.f164d).f7648a - this.f162b;
        r.w r114 = (r.w) this.f165e;
        int r26 = r114.c(r14);
        if (r26 < 0) goto L25;
        int r27 = r114.f15079c[r26];
    L26:
        r114.f(Math.min(r010, r27), r14);
        goto L28
    L25:
        r27 = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
    L28:
        return C1514n.f14137a;
    L30:
        throw new IllegalStateException("A derived state calculation cannot read itself");
    }

    public /* synthetic */ m0(Object r12, Object r22, Object r32, int r42, int r52) {
        this.f161a = r52;
        this.f163c = r12;
        this.f164d = r22;
        this.f165e = r32;
        this.f162b = r42;
        super(1);
    }

    public m0(ArrayList r22, B0.H r32, int r42, ArrayList r52) {
        this.f161a = 3;
        float r02 = AbstractC0409h.f5132a;
        this.f163c = r22;
        this.f164d = r32;
        this.f162b = r42;
        this.f165e = r52;
        super(1);
    }
}
