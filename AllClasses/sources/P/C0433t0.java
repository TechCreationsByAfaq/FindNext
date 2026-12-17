package P;

import B0.InterfaceC0063m;
import a.AbstractC0552a;
import java.util.List;
import java.util.NoSuchElementException;
import k0.C1246f;
import p5.C1554t;

/* renamed from: P.t0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0433t0 implements B0.F {

    /* renamed from: a, reason: collision with root package name */
    public final B5.c f5427a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f5428b;

    /* renamed from: c, reason: collision with root package name */
    public final float f5429c;

    /* renamed from: d, reason: collision with root package name */
    public final A.h0 f5430d;

    public C0433t0(B5.c r12, boolean r22, float r32, A.h0 r42) {
        this.f5427a = r12;
        this.f5428b = r22;
        this.f5429c = r32;
        this.f5430d = r42;
    }

    public final int a(InterfaceC0063m r22, List r23, int r24, B5.e r25) {
        int r42 = r23.size();
        int r6 = 0;
    L3:
        if (r6 >= r42) goto L8;
        Object r8 = r23.get(r6);
        if (kotlin.jvm.internal.l.c(Q.t.d((B0.E) r8), "Leading") == true) goto L9;
        r6 = r6 + 1;
    L9:
        B0.E r82 = (B0.E) r8;
        if (r82 == null) goto L16;
        int r62 = r82.T(com.google.android.gms.common.api.f.API_PRIORITY_OTHER);
        if (r24 != Integer.MAX_VALUE) goto L14;
        int r63 = r24;
    L15:
        int r83 = ((Number) r25.invoke(r82, Integer.valueOf(r24))).intValue();
    L17:
        int r9 = r23.size();
        int r10 = 0;
    L18:
        if (r10 >= r9) goto L23;
        Object r11 = r23.get(r10);
        if (kotlin.jvm.internal.l.c(Q.t.d((B0.E) r11), "Trailing") == true) goto L24;
        r10 = r10 + 1;
    L24:
        B0.E r112 = (B0.E) r11;
        if (r112 == null) goto L31;
        int r92 = r112.T(com.google.android.gms.common.api.f.API_PRIORITY_OTHER);
        if (r63 == Integer.MAX_VALUE) goto L30;
        r63 = r63 - r92;
    L30:
        int r93 = ((Number) r25.invoke(r112, Integer.valueOf(r24))).intValue();
    L32:
        int r102 = r23.size();
        int r113 = 0;
    L33:
        if (r113 >= r102) goto L38;
        Object r12 = r23.get(r113);
        if (kotlin.jvm.internal.l.c(Q.t.d((B0.E) r12), "Label") == true) goto L39;
        r113 = r113 + 1;
    L39:
        Object r122 = (B0.E) r12;
        if (r122 == null) goto L42;
        int r13 = ((Number) r25.invoke(r122, Integer.valueOf(D5.b.H(this.f5429c, r63, r24)))).intValue();
    L43:
        int r103 = r23.size();
        int r114 = 0;
    L44:
        if (r114 >= r103) goto L49;
        Object r123 = r23.get(r114);
        if (kotlin.jvm.internal.l.c(Q.t.d((B0.E) r123), "Prefix") == true) goto L50;
        r114 = r114 + 1;
    L50:
        B0.E r124 = (B0.E) r123;
        if (r124 == null) goto L56;
        int r104 = ((Number) r25.invoke(r124, Integer.valueOf(r63))).intValue();
        int r115 = r124.T(com.google.android.gms.common.api.f.API_PRIORITY_OTHER);
        if (r63 == Integer.MAX_VALUE) goto L57;
        r63 = r63 - r115;
    L57:
        int r116 = r23.size();
        int r125 = 0;
    L58:
        if (r125 >= r116) goto L63;
        Object r14 = r23.get(r125);
        if (kotlin.jvm.internal.l.c(Q.t.d((B0.E) r14), "Suffix") == true) goto L64;
        r125 = r125 + 1;
    L64:
        B0.E r142 = (B0.E) r14;
        if (r142 == null) goto L71;
        int r52 = ((Number) r25.invoke(r142, Integer.valueOf(r63))).intValue();
        int r117 = r142.T(com.google.android.gms.common.api.f.API_PRIORITY_OTHER);
        if (r63 == Integer.MAX_VALUE) goto L70;
        r63 = r63 - r117;
    L70:
        int r118 = r52;
    L72:
        int r43 = r23.size();
        int r53 = 0;
    L73:
        if (r53 >= r43) goto L102;
        Object r126 = r23.get(r53);
        if (kotlin.jvm.internal.l.c(Q.t.d((B0.E) r126), "TextField") == true) goto L76;
        r53 = r53 + 1;
        goto L73
    L76:
        int r127 = ((Number) r25.invoke(r126, Integer.valueOf(r63))).intValue();
        int r44 = r23.size();
        int r54 = 0;
    L77:
        if (r54 >= r44) goto L82;
        Object r143 = r23.get(r54);
        if (kotlin.jvm.internal.l.c(Q.t.d((B0.E) r143), "Hint") == true) goto L83;
        r54 = r54 + 1;
    L83:
        Object r144 = (B0.E) r143;
        if (r144 == null) goto L86;
        int r145 = ((Number) r25.invoke(r144, Integer.valueOf(r63))).intValue();
    L87:
        int r45 = r23.size();
        int r55 = 0;
    L88:
        if (r55 >= r45) goto L93;
        Object r64 = r23.get(r55);
        if (kotlin.jvm.internal.l.c(Q.t.d((B0.E) r64), "Supporting") == true) goto L91;
        r55 = r55 + 1;
        goto L88
    L91:
        Object r7 = r64;
    L94:
        Object r72 = (B0.E) r7;
        if (r72 == null) goto L97;
        int r15 = ((Number) r25.invoke(r72, Integer.valueOf(r24))).intValue();
    L98:
        long r17 = Q.t.f5727a;
        float r19 = r22.b();
        A.h0 r16 = this.f5430d;
        return AbstractC0428q0.c(r83, r93, r104, r118, r127, r13, r145, r15, this.f5429c, r17, r19, r16);
    L97:
        r15 = 0;
        goto L98
    L93:
        r7 = null;
        goto L94
    L86:
        r145 = 0;
        goto L87
    L82:
        r143 = null;
        goto L83
    L102:
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    L71:
        r118 = 0;
        goto L72
    L63:
        r14 = null;
        goto L64
    L56:
        r104 = 0;
        goto L57
    L49:
        r123 = null;
        goto L50
    L42:
        r13 = 0;
        goto L43
    L38:
        r12 = null;
        goto L39
    L31:
        r93 = 0;
        goto L32
    L23:
        r11 = null;
        goto L24
    L14:
        r63 = r24 - r62;
        goto L15
    L16:
        r63 = r24;
        r83 = 0;
        goto L17
    L8:
        r8 = null;
        goto L9
    }

    public final int b(InterfaceC0063m r18, List r19, int r20, B5.e r21) {
        int r32 = r19.size();
        int r42 = 0;
        int r52 = 0;
    L3:
        if (r52 >= r32) goto L75;
        Object r6 = r19.get(r52);
        if (kotlin.jvm.internal.l.c(Q.t.d((B0.E) r6), "TextField") == true) goto L6;
        r52 = r52 + 1;
        goto L3
    L6:
        int r9 = ((Number) r21.invoke(r6, Integer.valueOf(r20))).intValue();
        int r33 = r19.size();
        int r53 = 0;
    L7:
        Object r62 = null;
        if (r53 >= r33) goto L13;
        Object r7 = r19.get(r53);
        if (kotlin.jvm.internal.l.c(Q.t.d((B0.E) r7), "Label") == true) goto L14;
        r53 = r53 + 1;
    L14:
        B0.E r72 = (B0.E) r7;
        if (r72 == null) goto L17;
        int r10 = ((Number) r21.invoke(r72, Integer.valueOf(r20))).intValue();
    L18:
        int r34 = r19.size();
        int r54 = 0;
    L19:
        if (r54 >= r34) goto L24;
        Object r73 = r19.get(r54);
        if (kotlin.jvm.internal.l.c(Q.t.d((B0.E) r73), "Trailing") == true) goto L25;
        r54 = r54 + 1;
    L25:
        B0.E r74 = (B0.E) r73;
        if (r74 == null) goto L28;
        int r35 = ((Number) r21.invoke(r74, Integer.valueOf(r20))).intValue();
    L29:
        int r55 = r19.size();
        int r75 = 0;
    L30:
        if (r75 >= r55) goto L35;
        Object r8 = r19.get(r75);
        if (kotlin.jvm.internal.l.c(Q.t.d((B0.E) r8), "Leading") == true) goto L36;
        r75 = r75 + 1;
    L36:
        B0.E r82 = (B0.E) r8;
        if (r82 == null) goto L39;
        int r56 = ((Number) r21.invoke(r82, Integer.valueOf(r20))).intValue();
    L40:
        int r76 = r19.size();
        int r83 = 0;
    L41:
        if (r83 >= r76) goto L46;
        Object r11 = r19.get(r83);
        if (kotlin.jvm.internal.l.c(Q.t.d((B0.E) r11), "Prefix") == true) goto L47;
        r83 = r83 + 1;
    L47:
        B0.E r112 = (B0.E) r11;
        if (r112 == null) goto L50;
        int r77 = ((Number) r21.invoke(r112, Integer.valueOf(r20))).intValue();
    L51:
        int r84 = r19.size();
        int r113 = 0;
    L52:
        if (r113 >= r84) goto L57;
        Object r12 = r19.get(r113);
        if (kotlin.jvm.internal.l.c(Q.t.d((B0.E) r12), "Suffix") == true) goto L58;
        r113 = r113 + 1;
    L58:
        B0.E r122 = (B0.E) r12;
        if (r122 == null) goto L61;
        int r85 = ((Number) r21.invoke(r122, Integer.valueOf(r20))).intValue();
    L62:
        int r114 = r19.size();
        int r123 = 0;
    L63:
        if (r123 >= r114) goto L68;
        Object r13 = r19.get(r123);
        if (kotlin.jvm.internal.l.c(Q.t.d((B0.E) r13), "Hint") == true) goto L66;
        r123 = r123 + 1;
        goto L63
    L66:
        r62 = r13;
    L68:
        B0.E r63 = (B0.E) r62;
        if (r63 == null) goto L72;
        r42 = ((Number) r21.invoke(r63, Integer.valueOf(r20))).intValue();
    L72:
        return AbstractC0428q0.d(r56, r35, r77, r85, r9, r10, r42, this.f5429c, Q.t.f5727a, r18.b(), this.f5430d);
    L61:
        r85 = 0;
        goto L62
    L57:
        r12 = null;
        goto L58
    L50:
        r77 = 0;
        goto L51
    L46:
        r11 = null;
        goto L47
    L39:
        r56 = 0;
        goto L40
    L35:
        r8 = null;
        goto L36
    L28:
        r35 = 0;
        goto L29
    L24:
        r73 = null;
        goto L25
    L17:
        r10 = 0;
        goto L18
    L13:
        r7 = null;
        goto L14
    L75:
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @Override // B0.F
    public final int c(InterfaceC0063m r22, List r32, int r42) {
        return b(r22, r32, r42, C0429r0.f5394c);
    }

    @Override // B0.F
    public final int d(InterfaceC0063m r22, List r32, int r42) {
        return a(r22, r32, r42, C0429r0.f5395d);
    }

    @Override // B0.F
    public final int e(InterfaceC0063m r22, List r32, int r42) {
        return b(r22, r32, r42, C0429r0.f5396e);
    }

    @Override // B0.F
    public final B0.G i(B0.H r46, List r47, long r48) {
        A.h0 r12 = this.f5430d;
        int r22 = r46.G(r12.f139d);
        long r32 = Y0.a.a(r48, 0, 0, 0, 0, 10);
        int r52 = r47.size();
        int r7 = 0;
    L3:
        if (r7 >= r52) goto L8;
        Object r9 = r47.get(r7);
        if (kotlin.jvm.internal.l.c(androidx.compose.ui.layout.a.a((B0.E) r9), "Leading") == true) goto L9;
        r7 = r7 + 1;
    L9:
        B0.E r92 = (B0.E) r9;
        if (r92 == null) goto L12;
        B0.O r53 = r92.a(r32);
    L13:
        int r72 = Q.t.f(r53);
        int r93 = Math.max(0, Q.t.e(r53));
        int r10 = r47.size();
        int r11 = 0;
    L14:
        if (r11 >= r10) goto L19;
        Object r122 = r47.get(r11);
        if (kotlin.jvm.internal.l.c(androidx.compose.ui.layout.a.a((B0.E) r122), "Trailing") == true) goto L20;
        r11 = r11 + 1;
    L20:
        B0.E r123 = (B0.E) r122;
        if (r123 == null) goto L23;
        B0.O r102 = r123.a(AbstractC0552a.P(r32, -r72, 0, 2));
    L24:
        int r112 = Q.t.f(r102) + r72;
        int r73 = Math.max(r93, Q.t.e(r102));
        int r94 = r47.size();
        int r124 = 0;
    L25:
        if (r124 >= r94) goto L30;
        Object r13 = r47.get(r124);
        if (kotlin.jvm.internal.l.c(androidx.compose.ui.layout.a.a((B0.E) r13), "Prefix") == true) goto L31;
        r124 = r124 + 1;
    L31:
        B0.E r132 = (B0.E) r13;
        if (r132 == null) goto L34;
        B0.O r125 = r53;
        B0.O r54 = r132.a(AbstractC0552a.P(r32, -r112, 0, 2));
    L35:
        int r6 = Q.t.f(r54) + r112;
        int r74 = Math.max(r73, Q.t.e(r54));
        int r8 = r47.size();
        int r95 = 0;
    L36:
        if (r95 >= r8) goto L41;
        Object r113 = r47.get(r95);
        int r18 = r8;
        if (kotlin.jvm.internal.l.c(androidx.compose.ui.layout.a.a((B0.E) r113), "Suffix") == true) goto L42;
        r95 = r95 + 1;
        r8 = r18;
    L42:
        B0.E r114 = (B0.E) r113;
        if (r114 == null) goto L45;
        B0.O r82 = r114.a(AbstractC0552a.P(r32, -r6, 0, 2));
    L46:
        int r96 = Q.t.f(r82) + r6;
        int r62 = Math.max(r74, Q.t.e(r82));
        B0.H r14 = r46;
        int r115 = r14.G(r12.b(r46.getLayoutDirection())) + r14.G(r12.a(r46.getLayoutDirection()));
        int r75 = -r96;
        C0433t0 r15 = this;
        int r97 = D5.b.H(r15.f5429c, r75 - r115, -r115);
        int r116 = -r22;
        B0.O r133 = r82;
        long r83 = AbstractC0552a.O(r97, r32, r116);
        int r33 = r47.size();
        int r42 = 0;
    L47:
        if (r42 >= r33) goto L52;
        Object r20 = r47.get(r42);
        int r222 = r33;
        B0.O r21 = r133;
        if (kotlin.jvm.internal.l.c(androidx.compose.ui.layout.a.a((B0.E) r20), "Label") == true) goto L53;
        r42 = r42 + 1;
        r133 = r21;
        r33 = r222;
    L53:
        B0.E r34 = (B0.E) r20;
        if (r34 == null) goto L56;
        B0.O r84 = r34.a(r83);
    L57:
        if (r84 == null) goto L59;
        long r35 = AbstractC0552a.r(r84.f423a, r84.f424b);
    L60:
        r15.f5427a.invoke(new C1246f(r35));
        int r36 = r47.size();
        int r43 = 0;
    L61:
        if (r43 >= r36) goto L66;
        Object r98 = r47.get(r43);
        int r202 = r36;
        if (kotlin.jvm.internal.l.c(androidx.compose.ui.layout.a.a((B0.E) r98), "Supporting") == true) goto L67;
        r43 = r43 + 1;
        r36 = r202;
    L67:
        B0.E r99 = (B0.E) r98;
        if (r99 == null) goto L70;
        int r37 = r99.U(Y0.a.j(r48));
    L71:
        int r16 = Math.max(Q.t.e(r84) / 2, r14.G(r12.f137b));
        long r38 = Y0.a.a(AbstractC0552a.O(r75, r48, (r116 - r16) - r37), 0, 0, 0, 0, 11);
        int r76 = r47.size();
        int r117 = 0;
    L73:
        if (r117 >= r76) goto L109;
        int r203 = r76;
        B0.E r77 = (B0.E) r47.get(r117);
        int r17 = r117;
        if (kotlin.jvm.internal.l.c(androidx.compose.ui.layout.a.a(r77), "TextField") == true) goto L76;
        r117 = r17 + 1;
        r76 = r203;
        r15 = this;
        r14 = r14;
        goto L73
    L76:
        B0.O r78 = r77.a(r38);
        long r39 = Y0.a.a(r38, 0, 0, 0, 0, 14);
        int r118 = r47.size();
        int r134 = 0;
    L77:
        if (r134 >= r118) goto L82;
        Object r172 = r47.get(r134);
        int r223 = r118;
        if (kotlin.jvm.internal.l.c(androidx.compose.ui.layout.a.a((B0.E) r172), "Hint") == true) goto L83;
        r134 = r134 + 1;
        r118 = r223;
    L83:
        B0.E r119 = (B0.E) r172;
        if (r119 == null) goto L86;
        B0.O r1110 = r119.a(r39);
    L87:
        int r19 = Math.max(r62, (Math.max(Q.t.e(r78), Q.t.e(r1110)) + r16) + r22);
        int r142 = AbstractC0428q0.d(Q.t.f(r125), Q.t.f(r102), Q.t.f(r54), Q.t.f(r21), r78.f423a, Q.t.f(r84), Q.t.f(r1110), r15.f5429c, r48, r46.b(), r15.f5430d);
        long r110 = Y0.a.a(AbstractC0552a.P(r32, 0, -r19, 1), 0, r142, 0, 0, 9);
        if (r99 == null) goto L90;
        B0.O r162 = r99.a(r110);
    L91:
        int r111 = Q.t.e(r162);
        int r910 = AbstractC0428q0.c(Q.t.e(r125), Q.t.e(r102), Q.t.e(r54), Q.t.e(r21), r78.f424b, Q.t.e(r84), Q.t.e(r1110), Q.t.e(r162), r15.f5429c, r48, r46.b(), r15.f5430d);
        int r120 = r910 - r111;
        int r23 = r47.size();
        int r310 = 0;
    L92:
        if (r310 >= r23) goto L106;
        B0.E r44 = (B0.E) r47.get(r310);
        if (kotlin.jvm.internal.l.c(androidx.compose.ui.layout.a.a(r44), "Container") == true) goto L96;
        r310 = r310 + 1;
        goto L92
    L96:
        if (r142 == Integer.MAX_VALUE) goto L98;
        int r24 = r142;
    L99:
        if (r120 == Integer.MAX_VALUE) goto L101;
        int r63 = r120;
    L103:
        return r46.i(r142, r910, C1554t.f14915a, new C0431s0(r910, r142, r125, r102, r54, r21, r78, r84, r1110, r44.a(AbstractC0552a.k(r24, r142, r63, r120)), r162, this, r46));
    L101:
        r63 = 0;
        goto L103
    L98:
        r24 = 0;
        goto L99
    L106:
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    L90:
        r162 = null;
        goto L91
    L86:
        r1110 = null;
        goto L87
    L82:
        r172 = null;
        goto L83
    L109:
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    L70:
        r37 = 0;
        goto L71
    L66:
        r98 = null;
        goto L67
    L59:
        r35 = 0;
        goto L60
    L56:
        r84 = null;
        goto L57
    L52:
        r21 = r133;
        r20 = null;
        goto L53
    L45:
        r82 = null;
        goto L46
    L41:
        r113 = null;
        goto L42
    L34:
        r125 = r53;
        r54 = null;
        goto L35
    L30:
        r13 = null;
        goto L31
    L23:
        r102 = null;
        goto L24
    L19:
        r122 = null;
        goto L20
    L12:
        r53 = null;
        goto L13
    L8:
        r9 = null;
        goto L9
    }

    @Override // B0.F
    public final int j(InterfaceC0063m r22, List r32, int r42) {
        return a(r22, r32, r42, C0429r0.f5393b);
    }
}
