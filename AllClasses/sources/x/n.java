package X;

import B3.C0093s;
import S.C0464d;
import S.Q;
import d4.AbstractC0984a;
import java.util.Arrays;
import p5.AbstractC1544j;

/* loaded from: classes.dex */
public final class n {

    /* renamed from: e, reason: collision with root package name */
    public static final n f7246e = null;

    /* renamed from: a, reason: collision with root package name */
    public int f7247a;

    /* renamed from: b, reason: collision with root package name */
    public int f7248b;

    /* renamed from: c, reason: collision with root package name */
    public final Z.b f7249c;

    /* renamed from: d, reason: collision with root package name */
    public Object[] f7250d;

    static {
        f7246e = new n(0, 0, new Object[0], null);
    }

    public n(int r12, int r22, Object[] r32, Z.b r42) {
        this.f7247a = r12;
        this.f7248b = r22;
        this.f7249c = r42;
        this.f7250d = r32;
    }

    public static n j(int r12, Object r13, Object r14, int r15, Object r16, Object r17, int r18, Z.b r19) {
        if (r18 > 30) goto L5;
        int r11 = v0.c.V(r12, r18);
        int r6 = v0.c.V(r15, r18);
        if (r11 == r6) goto L14;
        if (r11 >= r6) goto L10;
        Object[] r02 = {r13, r14, r16, r17};
    L12:
        return new n((1 << r11) | (1 << r6), 0, r02, r19);
    L10:
        r02 = new Object[]{r16, r17, r13, r14};
        goto L12
    L14:
        return new n(0, 1 << r11, new Object[]{j(r12, r13, r14, r15, r16, r17, r18 + 5, r19)}, r19);
    L5:
        return new n(0, 0, new Object[]{r13, r14, r16, r17}, r19);
    }

    public final Object[] a(int r12, int r13, int r14, Object r15, Object r16, int r17, Z.b r18) {
        Object r42 = this.f7250d[r12];
        if (r42 == null) goto L5;
        int r32 = r42.hashCode();
    L6:
        n r33 = j(r32, r42, x(r12), r14, r15, r16, r17 + 5, r18);
        int r43 = t(r13);
        int r52 = r43 + 1;
        Object[] r6 = this.f7250d;
        Object[] r8 = new Object[r6.length - 1];
        AbstractC1544j.a0(r6, 0, r8, r12, 6);
        AbstractC1544j.Y(r6, r12, r8, r12 + 2, r52);
        r8[r43 - 1] = r33;
        AbstractC1544j.Y(r6, r43, r8, r52, r6.length);
        return r8;
    L5:
        r32 = 0;
        goto L6
    }

    public final int b() {
        if (this.f7248b == 0) goto L5;
        int r02 = Integer.bitCount(this.f7247a);
        int r12 = r02 * 2;
        int r22 = this.f7250d.length;
    L7:
        if (r12 >= r22) goto L9;
        r02 = r02 + s(r12).b();
        r12 = r12 + 1;
        goto L7
    L9:
        return r02;
    L5:
        return this.f7250d.length / 2;
    }

    public final boolean c(Object r6) {
        H5.e r02 = AbstractC0984a.V(AbstractC0984a.X(0, this.f7250d.length), 2);
        int r22 = r02.f2831a;
        int r32 = r02.f2832b;
        int r03 = r02.f2833c;
        if (r03 <= 0) goto L5;
        if (r22 > r32) goto L5;
    L8:
        if (kotlin.jvm.internal.l.c(r6, this.f7250d[r22]) == true) goto L9;
        if (r22 == r32) goto L13;
        r22 = r22 + r03;
    L13:
        return false;
    L9:
        return true;
    L5:
        if (r03 >= 0) goto L13;
        if (r32 > r22) goto L13;
        goto L13
    }

    public final boolean d(Object r32, int r42, int r52) {
        int r02 = 1 << v0.c.V(r42, r52);
        if (h(r02) == false) goto L7;
        int r43 = f(r02);
        return kotlin.jvm.internal.l.c(r32, this.f7250d[r43]);
    L7:
        if (i(r02) == false) goto L14;
        n r03 = s(t(r02));
        if (r52 != 30) goto L13;
        return r03.c(r32);
    L13:
        return r03.d(r32, r42, r52 + 5);
    L14:
        return false;
    }

    public final boolean e(n r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (this.f7248b == r7.f7248b) goto L9;
        return false;
    L9:
        if (this.f7247a == r7.f7247a) goto L11;
        return false;
    L11:
        int r12 = this.f7250d.length;
        int r22 = 0;
    L12:
        if (r22 >= r12) goto L17;
        if (this.f7250d[r22] != r7.f7250d[r22]) goto L15;
        r22 = r22 + 1;
        goto L12
    L15:
        return false;
    L17:
        return true;
    }

    public final int f(int r22) {
        return Integer.bitCount((r22 - 1) & this.f7247a) * 2;
    }

    public final Object g(Object r52, int r6, int r7) {
        int r02 = 1 << v0.c.V(r6, r7);
        if (h(r02) == false) goto L10;
        int r62 = f(r02);
        if (kotlin.jvm.internal.l.c(r52, this.f7250d[r62]) == true) goto L7;
        return null;
    L7:
        return x(r62);
    L10:
        if (i(r02) == false) goto L26;
        n r03 = s(t(r02));
        if (r7 != 30) goto L25;
        H5.e r63 = AbstractC0984a.V(AbstractC0984a.X(0, r03.f7250d.length), 2);
        int r72 = r63.f2831a;
        int r12 = r63.f2832b;
        int r64 = r63.f2833c;
        if (r64 <= 0) goto L16;
        if (r72 > r12) goto L16;
    L19:
        if (kotlin.jvm.internal.l.c(r52, r03.f7250d[r72]) == true) goto L31;
        if (r72 == r12) goto L32;
        r72 = r72 + r64;
        goto L19
    L32:
        return null;
    L31:
        return r03.x(r72);
    L16:
        if (r64 >= 0) goto L23;
        if (r12 <= r72) goto L19;
        return null;
    L23:
        return null;
    L25:
        return r03.g(r52, r6, r7 + 5);
    L26:
        return null;
    }

    public final boolean h(int r22) {
        if ((r22 & this.f7247a) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean i(int r22) {
        if ((r22 & this.f7248b) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public final n k(int r42, e r52) {
        r52.c(r52.f7233f - 1);
        r52.f7231d = x(r42);
        Object[] r02 = this.f7250d;
        if (r02.length != 2) goto L7;
        return null;
    L7:
        if (this.f7249c != r52.f7229b) goto L11;
        this.f7250d = v0.c.h(r42, r02);
        return this;
    L11:
        return new n(0, 0, v0.c.h(r42, r02), r52.f7229b);
    }

    public final n l(int r11, Object r12, Object r13, int r14, e r15) {
        int r02 = 1 << v0.c.V(r11, r14);
        boolean r22 = h(r02);
        Z.b r42 = this.f7249c;
        if (r22 == false) goto L20;
        int r52 = f(r02);
        if (kotlin.jvm.internal.l.c(r12, this.f7250d[r52]) == false) goto L14;
        r15.f7231d = x(r52);
        if (x(r52) != r13) goto L10;
        return this;
    L10:
        if (r42 != r15.f7229b) goto L12;
        this.f7250d[r52 + 1] = r13;
        return this;
    L12:
        r15.f7232e++;
        Object[] r112 = this.f7250d;
        Object[] r113 = Arrays.copyOf(r112, r112.length);
        kotlin.jvm.internal.l.f(r113, "copyOf(this, size)");
        r113[r52 + 1] = r13;
        return new n(this.f7247a, this.f7248b, r113, r15.f7229b);
    L14:
        r15.c(r15.f7233f + 1);
        Z.b r152 = r15.f7229b;
        if (r42 != r152) goto L18;
        this.f7250d = a(r52, r02, r11, r12, r13, r14, r152);
        this.f7247a ^= r02;
        this.f7248b |= r02;
        return this;
    L18:
        return new n(this.f7247a ^ r02, this.f7248b | r02, a(r52, r02, r11, r12, r13, r14, r152), r152);
    L20:
        if (i(r02) == false) goto L42;
        int r03 = t(r02);
        n r23 = s(r03);
        if (r14 != 30) goto L37;
        H5.e r114 = AbstractC0984a.V(AbstractC0984a.X(0, r23.f7250d.length), 2);
        int r43 = r114.f2831a;
        int r53 = r114.f2832b;
        int r115 = r114.f2833c;
        if (r115 <= 0) goto L26;
        if (r43 > r53) goto L26;
    L29:
        if (kotlin.jvm.internal.l.c(r12, r23.f7250d[r43]) == true) goto L30;
        if (r43 == r53) goto L36;
        r43 = r43 + r115;
    L36:
        r15.c(r15.f7233f + 1);
        n r122 = new n(0, 0, v0.c.g(r23.f7250d, 0, r12, r13), r15.f7229b);
    L38:
        if (r23 != r122) goto L41;
        return this;
    L41:
        return r(r03, r122, r15.f7229b);
    L30:
        r15.f7231d = r23.x(r43);
        if (r23.f7249c != r15.f7229b) goto L33;
        r23.f7250d[r43 + 1] = r13;
        r122 = r23;
        goto L38
    L33:
        r15.f7232e++;
        Object[] r116 = r23.f7250d;
        Object[] r117 = Arrays.copyOf(r116, r116.length);
        kotlin.jvm.internal.l.f(r117, "copyOf(this, size)");
        r117[r43 + 1] = r13;
        r122 = new n(0, 0, r117, r15.f7229b);
    L26:
        if (r115 >= 0) goto L36;
        if (r53 > r43) goto L36;
    L37:
        r122 = r23.l(r11, r12, r13, r14 + 5, r15);
        goto L38
    L42:
        r15.c(r15.f7233f + 1);
        Z.b r118 = r15.f7229b;
        int r142 = f(r02);
        if (r42 != r118) goto L46;
        this.f7250d = v0.c.g(this.f7250d, r142, r12, r13);
        this.f7247a |= r02;
        return this;
    L46:
        return new n(this.f7247a | r02, this.f7248b, v0.c.g(this.f7250d, r142, r12, r13), r118);
    }

    public final n m(n r29, int r30, Z.a r31, e r32) {
        if (this != r29) goto L6;
        r31.f7595a += b();
        return this;
    L6:
        int r12 = 0;
        if (r30 <= 30) goto L30;
        Z.b r22 = r32.f7229b;
        int r52 = r29.f7248b;
        Object[] r53 = this.f7250d;
        Object[] r54 = Arrays.copyOf(r53, r53.length + r29.f7250d.length);
        kotlin.jvm.internal.l.f(r54, "copyOf(this, newSize)");
        int r7 = this.f7250d.length;
        H5.e r42 = AbstractC0984a.V(AbstractC0984a.X(0, r29.f7250d.length), 2);
        int r8 = r42.f2831a;
        int r9 = r42.f2832b;
        int r43 = r42.f2833c;
        if (r43 <= 0) goto L11;
        if (r8 > r9) goto L11;
    L14:
        if (c(r29.f7250d[r8]) == true) goto L16;
        Object[] r10 = r29.f7250d;
        r54[r7] = r10[r8];
        r54[r7 + 1] = r10[r8 + 1];
        r7 = r7 + 2;
    L17:
        if (r8 == r9) goto L20;
        r8 = r8 + r43;
    L20:
        if (r7 != this.f7250d.length) goto L23;
        return this;
    L23:
        if (r7 != r29.f7250d.length) goto L26;
        return r29;
    L26:
        if (r7 == r54.length) goto L129;
        Object[] r33 = Arrays.copyOf(r54, r7);
        kotlin.jvm.internal.l.f(r33, "copyOf(this, newSize)");
        return new n(0, 0, r33, r22);
    L129:
        return new n(0, 0, r54, r22);
    L16:
        r31.f7595a++;
    L11:
        if (r43 >= 0) goto L20;
        if (r9 > r8) goto L20;
    L30:
        int r55 = this.f7248b | r29.f7248b;
        int r6 = this.f7247a;
        int r72 = r29.f7247a;
        int r82 = (r6 ^ r72) & (~r55);
        int r62 = r6 & r72;
        int r13 = r82;
    L31:
        if (r62 == 0) goto L38;
        int r73 = Integer.lowestOneBit(r62);
        if (kotlin.jvm.internal.l.c(this.f7250d[f(r73)], r29.f7250d[r29.f(r73)]) == false) goto L35;
        r13 = r13 | r73;
    L36:
        r62 = r62 ^ r73;
        goto L31
    L35:
        r55 = r55 | r73;
        goto L36
    L38:
        if ((r55 & r13) != 0) goto L40;
        boolean r63 = true;
    L42:
        if (r63 == true) goto L44;
        C0464d.V("Check failed.");
        throw null;
    L44:
        if (kotlin.jvm.internal.l.c(this.f7249c, r32.f7229b) == true) goto L46;
    L50:
        n r14 = new n(r13, r55, new Object[Integer.bitCount(r55) + (Integer.bitCount(r13) * 2)], null);
    L51:
        int r15 = r55;
        int r16 = 0;
    L52:
        if (r15 == 0) goto L94;
        int r92 = Integer.lowestOneBit(r15);
        Object[] r83 = r14.f7250d;
        int r17 = (r83.length - 1) - r16;
        if (i(r92) == false) goto L69;
        n r44 = s(t(r92));
        if (r29.i(r92) == false) goto L60;
        r44 = r44.m(r29.s(r29.t(r92)), r30 + 5, r31, r32);
    L58:
        Object[] r18 = r83;
        int r122 = r92;
    L93:
        r18[r17] = r44;
        r16 = r16 + 1;
        r15 = r15 ^ r122;
        r12 = 0;
        goto L52
    L60:
        if (r29.h(r92) == false) goto L58;
        int r56 = r29.f(r92);
        Object r64 = r29.f7250d[r56];
        Object r74 = r29.x(r56);
        int r57 = r32.f7233f;
        if (r64 == null) goto L64;
        int r182 = r64.hashCode();
    L65:
        int r58 = r182;
        r18 = r83;
        r44 = r44.l(r58, r64, r74, r30 + 5, r32);
        if (r32.f7233f != r57) goto L68;
        r31.f7595a++;
    L68:
        r122 = r92;
        goto L93
    L64:
        r182 = r12;
        goto L65
    L69:
        r18 = r83;
        r122 = r92;
        if (r29.i(r122) == false) goto L85;
        r44 = r29.s(r29.t(r122));
        if (h(r122) == false) goto L93;
        int r59 = f(r122);
        Object r65 = this.f7250d[r59];
        if (r65 == null) goto L76;
        int r75 = r65.hashCode();
    L77:
        int r84 = r30 + 5;
        if (r44.d(r65, r75, r84) == false) goto L80;
        r31.f7595a++;
        goto L93
    L80:
        Object r76 = x(r59);
        if (r65 == null) goto L83;
        int r510 = r65.hashCode();
    L84:
        r44 = r44.l(r510, r65, r76, r84, r32);
        goto L93
    L83:
        r510 = 0;
        goto L84
    L76:
        r75 = 0;
        goto L77
    L85:
        int r45 = f(r122);
        Object r21 = this.f7250d[r45];
        Object r222 = x(r45);
        int r46 = r29.f(r122);
        Object r24 = r29.f7250d[r46];
        Object r25 = r29.x(r46);
        if (r21 == null) goto L88;
        int r20 = r21.hashCode();
    L89:
        if (r24 == null) goto L91;
        int r23 = r24.hashCode();
    L92:
        r44 = j(r20, r21, r222, r23, r24, r25, r30 + 5, r32.f7229b);
        goto L93
    L91:
        r23 = 0;
        goto L92
    L88:
        r20 = 0;
        goto L89
    L94:
        int r123 = 0;
    L95:
        if (r13 == 0) goto L104;
        int r26 = Integer.lowestOneBit(r13);
        int r47 = r123 * 2;
        if (r29.h(r26) == true) goto L99;
        int r511 = f(r26);
        Object[] r66 = r14.f7250d;
        r66[r47] = this.f7250d[r511];
        r66[r47 + 1] = x(r511);
    L102:
        r123 = r123 + 1;
        r13 = r13 ^ r26;
        goto L95
    L99:
        int r512 = r29.f(r26);
        Object[] r67 = r14.f7250d;
        r67[r47] = r29.f7250d[r512];
        r67[r47 + 1] = r29.x(r512);
        if (h(r26) == false) goto L102;
        r31.f7595a++;
        goto L102
    L104:
        if (e(r14) == false) goto L107;
        return this;
    L107:
        if (r29.e(r14) == true) goto L109;
        return r14;
    L109:
        return r29;
    L46:
        if (this.f7247a != r13) goto L50;
        if (this.f7248b != r55) goto L50;
        r14 = this;
        goto L51
    L40:
        r63 = false;
        goto L42
    }

    public final n n(int r9, Object r10, int r11, e r12) {
        int r6 = 1 << v0.c.V(r9, r11);
        if (h(r6) == false) goto L10;
        int r92 = f(r6);
        if (kotlin.jvm.internal.l.c(r10, this.f7250d[r92]) == true) goto L7;
        return this;
    L7:
        return p(r92, r6, r12);
    L10:
        if (i(r6) == false) goto L28;
        int r52 = t(r6);
        n r32 = s(r52);
        if (r11 != 30) goto L25;
        H5.e r93 = AbstractC0984a.V(AbstractC0984a.X(0, r32.f7250d.length), 2);
        int r112 = r93.f2831a;
        int r02 = r93.f2832b;
        int r94 = r93.f2833c;
        if (r94 <= 0) goto L16;
        if (r112 > r02) goto L16;
    L19:
        if (kotlin.jvm.internal.l.c(r10, r32.f7250d[r112]) == true) goto L20;
        if (r112 == r02) goto L23;
        r112 = r112 + r94;
    L23:
        n r95 = r32;
    L24:
        n r42 = r95;
        return q(r32, r42, r52, r6, r12.f7229b);
    L20:
        r95 = r32.k(r112, r12);
    L16:
        if (r94 >= 0) goto L23;
        if (r02 > r112) goto L23;
    L25:
        r95 = r32.n(r9, r10, r11 + 5, r12);
        goto L24
    L28:
        return this;
    }

    public final n o(int r12, Object r13, Object r14, int r15, e r16) {
        int r8 = 1 << v0.c.V(r12, r15);
        if (h(r8) == false) goto L12;
        int r02 = f(r8);
        if (kotlin.jvm.internal.l.c(r13, this.f7250d[r02]) == true) goto L7;
    L10:
        return this;
    L7:
        if (kotlin.jvm.internal.l.c(r14, x(r02)) == false) goto L10;
        return p(r02, r8, r16);
    L12:
        if (i(r8) == false) goto L32;
        int r9 = t(r8);
        n r10 = s(r9);
        if (r15 != 30) goto L29;
        H5.e r03 = AbstractC0984a.V(AbstractC0984a.X(0, r10.f7250d.length), 2);
        int r17 = r03.f2831a;
        int r42 = r03.f2832b;
        int r04 = r03.f2833c;
        if (r04 <= 0) goto L18;
        if (r17 > r42) goto L18;
    L21:
        if (kotlin.jvm.internal.l.c(r13, r10.f7250d[r17]) == true) goto L23;
    L25:
        if (r17 == r42) goto L27;
        r17 = r17 + r04;
    L27:
        n r05 = r10;
    L28:
        n r22 = r05;
        return q(r10, r22, r9, r8, r16.f7229b);
    L23:
        if (kotlin.jvm.internal.l.c(r14, r10.x(r17)) == false) goto L25;
        r05 = r10.k(r17, r16);
    L18:
        if (r04 >= 0) goto L27;
        if (r42 > r17) goto L27;
    L29:
        r05 = r10.o(r12, r13, r14, r15 + 5, r16);
        goto L28
    L32:
        return this;
    }

    public final n p(int r42, int r52, e r6) {
        r6.c(r6.f7233f - 1);
        r6.f7231d = x(r42);
        Object[] r02 = this.f7250d;
        if (r02.length != 2) goto L7;
        return null;
    L7:
        if (this.f7249c != r6.f7229b) goto L11;
        this.f7250d = v0.c.h(r42, r02);
        this.f7247a ^= r52;
        return this;
    L11:
        return new n(r52 ^ this.f7247a, this.f7248b, v0.c.h(r42, r02), r6.f7229b);
    }

    public final n q(n r32, n r42, int r52, int r6, Z.b r7) {
        Z.b r02 = this.f7249c;
        if (r42 != null) goto L10;
        Object[] r33 = this.f7250d;
        if (r33.length != 1) goto L7;
        return null;
    L7:
        if (r02 != r7) goto L17;
        this.f7250d = v0.c.i(r52, r33);
        this.f7248b ^= r6;
    L18:
        return this;
    L17:
        return new n(this.f7247a, r6 ^ this.f7248b, v0.c.i(r52, r33), r7);
    L10:
        if (r02 == r7) goto L15;
        if (r32 == r42) goto L18;
    L15:
        return r(r52, r42, r7);
    }

    public final n r(int r42, n r52, Z.b r6) {
        Object[] r02 = this.f7250d;
        if (r02.length != 1) goto L11;
        if (r52.f7250d.length != 2) goto L11;
        if (r52.f7248b != 0) goto L11;
        r52.f7247a = this.f7248b;
        return r52;
    L11:
        if (this.f7249c != r6) goto L14;
        r02[r42] = r52;
        return this;
    L14:
        Object[] r03 = Arrays.copyOf(r02, r02.length);
        kotlin.jvm.internal.l.f(r03, "copyOf(this, size)");
        r03[r42] = r52;
        return new n(this.f7247a, this.f7248b, r03, r6);
    }

    public final n s(int r22) {
        Object r23 = this.f7250d[r22];
        kotlin.jvm.internal.l.e(r23, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode>");
        return (n) r23;
    }

    public final int t(int r32) {
        return (this.f7250d.length - 1) - Integer.bitCount((r32 - 1) & this.f7248b);
    }

    public final C0093s u(Object r12, int r13, int r14, Object r15) {
        int r02 = 1 << v0.c.V(r13, r14);
        if (h(r02) == false) goto L14;
        int r52 = f(r02);
        if (kotlin.jvm.internal.l.c(r12, this.f7250d[r52]) == false) goto L12;
        if (x(r52) != r15) goto L9;
        return null;
    L9:
        Object[] r122 = this.f7250d;
        Object[] r123 = Arrays.copyOf(r122, r122.length);
        kotlin.jvm.internal.l.f(r123, "copyOf(this, size)");
        r123[r52 + 1] = r15;
        return new C0093s(new n(this.f7247a, this.f7248b, r123, null), 0);
    L12:
        return new C0093s(new n(this.f7247a ^ r02, this.f7248b | r02, a(r52, r02, r13, r12, r15, r14, null), null), 1);
    L14:
        if (i(r02) == false) goto L39;
        int r22 = t(r02);
        n r53 = s(r22);
        if (r14 != 30) goto L33;
        H5.e r132 = AbstractC0984a.V(AbstractC0984a.X(0, r53.f7250d.length), 2);
        int r142 = r132.f2831a;
        int r6 = r132.f2832b;
        int r133 = r132.f2833c;
        if (r133 <= 0) goto L20;
        if (r142 > r6) goto L20;
    L23:
        if (kotlin.jvm.internal.l.c(r12, r53.f7250d[r142]) == true) goto L25;
        if (r142 == r6) goto L30;
        r142 = r142 + r133;
    L30:
        C0093s r124 = new C0093s(new n(0, 0, v0.c.g(r53.f7250d, 0, r12, r15), null), 1);
    L31:
        if (r124 != null) goto L36;
        return null;
    L36:
        r124.f658c = w(r22, r02, (n) r124.f658c);
        return r124;
    L25:
        if (r15 != r53.x(r142)) goto L27;
        r124 = null;
        goto L31
    L27:
        Object[] r125 = r53.f7250d;
        Object[] r126 = Arrays.copyOf(r125, r125.length);
        kotlin.jvm.internal.l.f(r126, "copyOf(this, size)");
        r126[r142 + 1] = r15;
        r124 = new C0093s(new n(0, 0, r126, null), 0);
    L20:
        if (r133 >= 0) goto L30;
        if (r6 > r142) goto L30;
    L33:
        r124 = r53.u(r12, r13, r14 + 5, r15);
        if (r124 != null) goto L36;
        return null;
    L39:
        return new C0093s(new n(this.f7247a | r02, this.f7248b, v0.c.g(this.f7250d, f(r02), r12, r15), null), 1);
    }

    public final n v(int r10, Q r11, int r12) {
        int r02 = 1 << v0.c.V(r10, r12);
        if (h(r02) == false) goto L13;
        int r102 = f(r02);
        if (kotlin.jvm.internal.l.c(r11, this.f7250d[r102]) == false) goto L11;
        Object[] r112 = this.f7250d;
        if (r112.length != 2) goto L10;
        return null;
    L10:
        return new n(this.f7247a ^ r02, this.f7248b, v0.c.h(r102, r112), null);
    L11:
        return this;
    L13:
        if (i(r02) == false) goto L40;
        int r22 = t(r02);
        n r52 = s(r22);
        if (r12 != 30) goto L30;
        H5.e r103 = AbstractC0984a.V(AbstractC0984a.X(0, r52.f7250d.length), 2);
        int r6 = r103.f2831a;
        int r7 = r103.f2832b;
        int r104 = r103.f2833c;
        if (r104 <= 0) goto L19;
        if (r6 > r7) goto L19;
    L22:
        if (kotlin.jvm.internal.l.c(r11, r52.f7250d[r6]) == true) goto L23;
        if (r6 == r7) goto L29;
        r6 = r6 + r104;
    L29:
        n r113 = r52;
    L31:
        if (r113 != null) goto L36;
        Object[] r105 = this.f7250d;
        if (r105.length != 1) goto L45;
        return null;
    L45:
        return new n(this.f7247a, r02 ^ this.f7248b, v0.c.i(r22, r105), null);
    L36:
        if (r52 == r113) goto L39;
        return w(r22, r02, r113);
    L39:
        return this;
    L23:
        Object[] r106 = r52.f7250d;
        if (r106.length != 2) goto L26;
        r113 = null;
        goto L31
    L26:
        r113 = new n(0, 0, v0.c.h(r6, r106), null);
    L19:
        if (r104 >= 0) goto L29;
        if (r7 > r6) goto L29;
    L30:
        r113 = r52.v(r10, r11, r12 + 5);
        goto L31
    L40:
        return this;
    }

    public final n w(int r9, int r10, n r11) {
        Object[] r02 = r11.f7250d;
        if (r02.length == 2) goto L5;
    L12:
        Object[] r102 = this.f7250d;
        Object[] r103 = Arrays.copyOf(r102, r102.length);
        kotlin.jvm.internal.l.f(r103, "copyOf(this, newSize)");
        r103[r9] = r11;
        return new n(this.f7247a, this.f7248b, r103, null);
    L5:
        if (r11.f7248b != 0) goto L12;
        if (this.f7250d.length != 1) goto L10;
        r11.f7247a = this.f7248b;
        return r11;
    L10:
        int r112 = f(r10);
        Object[] r12 = this.f7250d;
        Object r52 = r02[0];
        Object r03 = r02[1];
        Object[] r6 = Arrays.copyOf(r12, r12.length + 1);
        kotlin.jvm.internal.l.f(r6, "copyOf(this, newSize)");
        AbstractC1544j.Y(r6, r9 + 2, r6, r9 + 1, r12.length);
        AbstractC1544j.Y(r6, r112 + 2, r6, r112, r9);
        r6[r112] = r52;
        r6[r112 + 1] = r03;
        return new n(this.f7247a ^ r10, r10 ^ this.f7248b, r6, null);
    }

    public final Object x(int r22) {
        return this.f7250d[r22 + 1];
    }
}
