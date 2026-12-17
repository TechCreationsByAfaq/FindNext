package P;

import A.AbstractC0028w;
import B0.AbstractC0053c;
import B0.C0062l;
import B0.InterfaceC0063m;
import a.AbstractC0552a;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import p5.AbstractC1545k;
import p5.C1554t;

/* renamed from: P.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0444z implements B0.F {

    /* renamed from: b, reason: collision with root package name */
    public static final C0444z f5529b = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5530a;

    static {
        f5529b = new C0444z(0);
    }

    public /* synthetic */ C0444z(int r12) {
        this.f5530a = r12;
    }

    public static final void a(ArrayList r22, kotlin.jvm.internal.v r32, B0.H r42, ArrayList r52, ArrayList r6, kotlin.jvm.internal.v r7, ArrayList r8, kotlin.jvm.internal.v r9, kotlin.jvm.internal.v r10) {
        float r02 = AbstractC0409h.f5135d;
        if (r22.isEmpty() == true) goto L5;
        r32.f12979a = r42.G(r02) + r32.f12979a;
    L5:
        r22.add(0, AbstractC1545k.J0(r52));
        r6.add(Integer.valueOf(r7.f12979a));
        r8.add(Integer.valueOf(r32.f12979a));
        r32.f12979a += r7.f12979a;
        r9.f12979a = Math.max(r9.f12979a, r10.f12979a);
        r52.clear();
        r10.f12979a = 0;
        r7.f12979a = 0;
    }

    @Override // B0.F
    public final /* synthetic */ int c(InterfaceC0063m r22, List r32, int r42) {
        int r02 = this.f5530a;
        return AbstractC0028w.e(this, r22, r32, r42);
    }

    @Override // B0.F
    public final /* synthetic */ int d(InterfaceC0063m r22, List r32, int r42) {
        int r02 = this.f5530a;
        return AbstractC0028w.h(this, r22, r32, r42);
    }

    @Override // B0.F
    public final /* synthetic */ int e(InterfaceC0063m r22, List r32, int r42) {
        int r02 = this.f5530a;
        return AbstractC0028w.k(this, r22, r32, r42);
    }

    @Override // B0.F
    public final B0.G i(B0.H r32, List r33, long r34) {
        long r11 = r34;
        C1554t r14 = C1554t.f14915a;
        boolean r16 = true;
        switch(this.f5530a) {
            case 0: goto L98;
            case 1: goto L80;
            default: goto L4;
        };
    L4:
        int r52 = Math.min(Y0.a.h(r34), r32.G(d1.f5076a));
        int r02 = r33.size();
        int r12 = 0;
    L5:
        if (r12 >= r02) goto L10;
        Object r22 = r33.get(r12);
        if (kotlin.jvm.internal.l.c(androidx.compose.ui.layout.a.a((B0.E) r22), "action") == true) goto L11;
        r12 = r12 + 1;
    L11:
        B0.E r23 = (B0.E) r22;
        if (r23 == null) goto L14;
        B0.O r42 = r23.a(r11);
    L15:
        int r03 = r33.size();
        int r13 = 0;
    L16:
        if (r13 >= r03) goto L21;
        Object r24 = r33.get(r13);
        if (kotlin.jvm.internal.l.c(androidx.compose.ui.layout.a.a((B0.E) r24), "dismissAction") == true) goto L22;
        r13 = r13 + 1;
    L22:
        B0.E r25 = (B0.E) r24;
        if (r25 == null) goto L25;
        B0.O r132 = r25.a(r11);
    L26:
        if (r42 == null) goto L28;
        int r17 = r42.f423a;
    L29:
        if (r42 == null) goto L31;
        int r35 = r42.f424b;
    L32:
        if (r132 == null) goto L34;
        int r18 = r132.f423a;
    L35:
        if (r132 == null) goto L37;
        int r26 = r132.f424b;
    L38:
        if (r18 != 0) goto L40;
        int r04 = r32.G(d1.f5081f);
    L41:
        int r15 = ((r52 - r17) - r18) - r04;
        int r05 = Y0.a.j(r34);
        if (r15 >= r05) goto L44;
        int r19 = r05;
    L45:
        int r06 = r33.size();
        int r110 = 0;
    L46:
        if (r110 >= r06) goto L79;
        B0.E r152 = (B0.E) r33.get(r110);
        int r222 = r06;
        if (kotlin.jvm.internal.l.c(androidx.compose.ui.layout.a.a(r152), "text") == true) goto L49;
        r110 = r110 + 1;
        r26 = r26;
        r35 = r35;
        r06 = r222;
        goto L46
    L49:
        int r112 = r26;
        int r10 = r35;
        B0.O r122 = r42;
        B0.O r07 = r152.a(Y0.a.a(r34, 0, r19, 0, 0, 9));
        C0062l r111 = AbstractC0053c.f453a;
        int r27 = r07.V(r111);
        int r36 = r07.V(AbstractC0053c.f454b);
        if (r27 == Integer.MIN_VALUE) goto L53;
        if (r36 == Integer.MIN_VALUE) goto L53;
        boolean r53 = true;
    L54:
        if (r27 == r36) goto L58;
        if (r53 == false) goto L58;
        r16 = false;
    L58:
        int r37 = r52 - r18;
        int r242 = r37 - r17;
        if (r16 == false) goto L67;
        int r54 = Math.max(r32.G(R.p.f6141f), Math.max(r10, r112));
        int r6 = (r54 - r07.f424b) / 2;
        if (r122 == null) goto L65;
        int r113 = r122.V(r111);
        if (r113 == Integer.MIN_VALUE) goto L65;
        int r28 = (r27 + r6) - r113;
    L66:
        int r252 = r28;
        int r192 = r6;
    L72:
        if (r132 == null) goto L74;
        int r223 = (r54 - r132.f424b) / 2;
    L76:
        return r32.i(r52, r54, r14, new X0(r07, r192, r132, r37, r223, r122, r242, r252));
    L74:
        r223 = 0;
    L65:
        r28 = 0;
        goto L66
    L67:
        int r114 = r32.G(d1.f5077b) - r27;
        r54 = Math.max(r32.G(R.p.g), r07.f424b + r114);
        if (r122 == null) goto L70;
        int r29 = (r54 - r122.f424b) / 2;
    L71:
        r192 = r114;
        r252 = r29;
        goto L72
    L70:
        r29 = 0;
    L53:
        r53 = false;
        goto L54
    L79:
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    L44:
        r19 = r15;
        goto L45
    L40:
        r04 = 0;
        goto L41
    L37:
        r26 = 0;
        goto L38
    L34:
        r18 = 0;
        goto L35
    L31:
        r35 = 0;
        goto L32
    L28:
        r17 = 0;
        goto L29
    L25:
        r132 = null;
        goto L26
    L21:
        r24 = null;
        goto L22
    L14:
        r42 = null;
        goto L15
    L10:
        r22 = null;
        goto L11
    L80:
        ArrayList r133 = new ArrayList();
        ArrayList r153 = new ArrayList();
        ArrayList r8 = new ArrayList();
        kotlin.jvm.internal.v r7 = new kotlin.jvm.internal.v();
        kotlin.jvm.internal.v r62 = new kotlin.jvm.internal.v();
        ArrayList r55 = new ArrayList();
        kotlin.jvm.internal.v r43 = new kotlin.jvm.internal.v();
        kotlin.jvm.internal.v r38 = new kotlin.jvm.internal.v();
        int r210 = r33.size();
        int r115 = 0;
    L81:
        if (r115 >= r210) goto L93;
        B0.O r08 = ((B0.E) r33.get(r115)).a(r11);
        boolean r172 = r55.isEmpty();
        float r116 = AbstractC0409h.f5134c;
        if (r172 == false) goto L85;
        B0.O r123 = r08;
        int r21 = r115;
        int r173 = r210;
        kotlin.jvm.internal.v r182 = r38;
        kotlin.jvm.internal.v r193 = r43;
        ArrayList r20 = r55;
        kotlin.jvm.internal.v r224 = r62;
        kotlin.jvm.internal.v r232 = r7;
        ArrayList r243 = r8;
    L89:
        kotlin.jvm.internal.v r82 = r193;
        if (r20.isEmpty() == true) goto L92;
        r82.f12979a = r32.G(r116) + r82.f12979a;
    L92:
        ArrayList r39 = r20;
        r39.add(r123);
        r82.f12979a += r123.f423a;
        kotlin.jvm.internal.v r56 = r182;
        r56.f12979a = Math.max(r56.f12979a, r123.f424b);
        r115 = r21 + 1;
        r11 = r34;
        r43 = r82;
        r210 = r173;
        r62 = r224;
        r7 = r232;
        r8 = r243;
        r55 = r39;
        r38 = r56;
        goto L81
    L85:
        if (((r32.G(r116) + r43.f12979a) + r08.f423a) > Y0.a.h(r34)) goto L87;
        r21 = r115;
        r182 = r38;
        r193 = r43;
        r20 = r55;
        r224 = r62;
        r232 = r7;
        r243 = r8;
        r123 = r08;
        r173 = r210;
        goto L89
    L87:
        float r09 = AbstractC0409h.f5132a;
        r123 = r08;
        r21 = r115;
        r173 = r210;
        r182 = r38;
        r193 = r43;
        r20 = r55;
        r224 = r62;
        r232 = r7;
        r243 = r8;
        a(r133, r62, r32, r55, r153, r182, r8, r7, r193);
        goto L89
    L93:
        kotlin.jvm.internal.v r225 = r62;
        kotlin.jvm.internal.v r233 = r7;
        ArrayList r244 = r8;
        kotlin.jvm.internal.v r83 = r43;
        ArrayList r30 = r55;
        kotlin.jvm.internal.v r57 = r38;
        if (r30.isEmpty() == true) goto L96;
        float r010 = AbstractC0409h.f5132a;
        a(r133, r225, r32, r30, r153, r57, r244, r233, r83);
    L96:
        int r011 = Math.max(r233.f12979a, Y0.a.j(r34));
        int r117 = Math.max(r225.f12979a, Y0.a.i(r34));
        float r310 = AbstractC0409h.f5132a;
        return r32.i(r011, r117, r14, new A.m0(r133, r32, r011, r244));
    L98:
        int r012 = r33.size();
        int r118 = 0;
    L99:
        if (r118 >= r012) goto L104;
        Object r211 = r33.get(r118);
        if (kotlin.jvm.internal.l.c(androidx.compose.ui.layout.a.a((B0.E) r211), "leadingIcon") == true) goto L105;
        r118 = r118 + 1;
    L105:
        B0.E r84 = (B0.E) r211;
        if (r84 == null) goto L108;
        B0.O r234 = r84.a(Y0.a.a(r34, 0, 0, 0, 0, 10));
    L109:
        int r272 = Q.t.f(r234);
        int r85 = Q.t.e(r234);
        int r013 = r33.size();
        int r119 = 0;
    L110:
        if (r119 >= r013) goto L115;
        Object r212 = r33.get(r119);
        if (kotlin.jvm.internal.l.c(androidx.compose.ui.layout.a.a((B0.E) r212), "trailingIcon") == true) goto L116;
        r119 = r119 + 1;
    L116:
        B0.E r1110 = (B0.E) r212;
        if (r1110 == null) goto L119;
        B0.O r282 = r1110.a(Y0.a.a(r34, 0, 0, 0, 0, 10));
    L120:
        int r014 = Q.t.f(r282);
        int r120 = Q.t.e(r282);
        int r213 = r33.size();
        int r311 = 0;
    L121:
        if (r311 >= r213) goto L128;
        B0.E r44 = (B0.E) r33.get(r311);
        if (kotlin.jvm.internal.l.c(androidx.compose.ui.layout.a.a(r44), "label") == true) goto L124;
        r311 = r311 + 1;
        goto L121
    L124:
        B0.O r214 = r44.a(AbstractC0552a.P(r34, -(r272 + r014), 0, 2));
        int r312 = (r272 + r214.f423a) + r014;
        int r015 = Math.max(r85, Math.max(r214.f424b, r120));
        return r32.i(r312, r015, r14, new C0442y(r234, r85, r015, r214, r272, r282, r120));
    L128:
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    L119:
        r282 = null;
        goto L120
    L115:
        r212 = null;
        goto L116
    L108:
        r234 = null;
        goto L109
    L104:
        r211 = null;
        goto L105
    }

    @Override // B0.F
    public final /* synthetic */ int j(InterfaceC0063m r22, List r32, int r42) {
        int r02 = this.f5530a;
        return AbstractC0028w.b(this, r22, r32, r42);
    }
}
