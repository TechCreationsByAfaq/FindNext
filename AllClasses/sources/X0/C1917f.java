package x0;

import B0.InterfaceC0066p;
import B3.C0093s;
import D0.AbstractC0124f;
import D0.AbstractC0132n;
import D0.d0;
import D0.o0;
import K.K;
import e0.AbstractC1005p;
import java.util.ArrayList;
import java.util.List;
import k0.C1243c;
import p5.C1553s;
import r.AbstractC1605n;
import r.C1604m;
import s.AbstractC1670a;

/* renamed from: x0.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1917f extends C2.f {

    /* renamed from: c, reason: collision with root package name */
    public final AbstractC1005p f16726c;

    /* renamed from: d, reason: collision with root package name */
    public final C0093s f16727d;

    /* renamed from: e, reason: collision with root package name */
    public final C1604m f16728e;

    /* renamed from: f, reason: collision with root package name */
    public d0 f16729f;

    /* renamed from: l, reason: collision with root package name */
    public C1918g f16730l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f16731m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f16732n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f16733o;

    public C1917f(AbstractC1005p r32) {
        super(27);
        this.f16726c = r32;
        C0093s r33 = new C0093s();
        r33.f658c = new long[2];
        this.f16727d = r33;
        this.f16728e = new C1604m(2);
        this.f16732n = true;
        this.f16733o = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v4, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r0v5, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5, types: [U.d] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8, types: [U.d] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r7v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10, types: [U.d] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [U.d] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final boolean A(K r14, boolean r15) {
        if (this.f16728e.i() != 0) goto L5;
        boolean r02 = true;
    L6:
        if (r02 == true) goto L99;
        AbstractC0132n r03 = this.f16726c;
        if (r03.f11180r == false) goto L100;
        C1918g r32 = this.f16730l;
        kotlin.jvm.internal.l.d(r32);
        d0 r42 = this.f16729f;
        kotlin.jvm.internal.l.d(r42);
        long r43 = r42.f425c;
        AbstractC0132n r7 = r03;
        ?? r8 = 0;
    L13:
        if (r7 == 0) goto L38;
        if ((r7 instanceof o0) == true) goto L16;
        if ((r7.f11170c & 16) == 0) goto L36;
        if ((r7 instanceof AbstractC0132n) == false) goto L36;
        AbstractC1005p r10 = r7.f1296t;
        int r11 = 0;
        r7 = r7;
        r8 = r8;
    L22:
        if (r10 == null) goto L34;
        if ((r10.f11170c & 16) == 0) goto L33;
        r11 = r11 + 1;
        r8 = r8;
        if (r11 != 1) goto L28;
        r7 = r10;
        goto L33
    L28:
        if (r8 != 0) goto L30;
        r8 = new U.d(new AbstractC1005p[16]);
    L30:
        if (r7 == 0) goto L32;
        r8.b(r7);
        r7 = 0;
    L32:
        r8.b(r10);
    L33:
        r10 = r10.f11173f;
        r7 = r7;
        r8 = r8;
        goto L22
    L34:
        if (r11 == 1) goto L13;
    L36:
        r7 = AbstractC0124f.f(r8);
        goto L13
    L16:
        ((o0) r7).m(r32, EnumC1919h.f16738a, r43);
        goto L36
    L38:
        if (r03.f11180r == false) goto L45;
        U.d r72 = (U.d) this.f898b;
        int r82 = r72.f6956c;
        if (r82 <= 0) goto L45;
        Object[] r73 = r72.f6954a;
        int r102 = 0;
    L42:
        C1917f r112 = (C1917f) r73[r102];
        kotlin.jvm.internal.l.d(this.f16729f);
        r112.A(r14, r15);
        r102 = r102 + 1;
        if (r102 < r82) goto L42;
    L45:
        if (r03.f11180r == false) goto L72;
        ?? r142 = 0;
    L47:
        if (r03 == 0) goto L72;
        if ((r03 instanceof o0) == true) goto L50;
        if ((r03.f11170c & 16) == 0) goto L70;
        if ((r03 instanceof AbstractC0132n) == false) goto L70;
        AbstractC1005p r152 = r03.f1296t;
        int r74 = 0;
        r03 = r03;
        r142 = r142;
    L56:
        if (r152 == null) goto L68;
        if ((r152.f11170c & 16) == 0) goto L67;
        r74 = r74 + 1;
        r142 = r142;
        if (r74 != 1) goto L62;
        r03 = r152;
        goto L67
    L62:
        if (r142 != 0) goto L64;
        r142 = new U.d(new AbstractC1005p[16]);
    L64:
        if (r03 == 0) goto L66;
        r142.b(r03);
        r03 = 0;
    L66:
        r142.b(r152);
    L67:
        r152 = r152.f11173f;
        r03 = r03;
        r142 = r142;
        goto L56
    L68:
        if (r74 == 1) goto L47;
    L70:
        r03 = AbstractC0124f.f(r142);
        goto L47
    L50:
        ((o0) r03).m(r32, EnumC1919h.f16739b, r43);
    L72:
        return true;
    L100:
        return false;
    L99:
        return false;
    L5:
        r02 = false;
        goto L6
    }

    public final void B(long r9, r.x r11) {
        C0093s r02 = this.f16727d;
        int r22 = 0;
        if (r02.b(r9) == false) goto L22;
        Object[] r12 = r11.f15083a;
        int r42 = r11.f15084b;
        int r52 = 0;
    L5:
        if (r52 >= r42) goto L10;
        if (equals(r12[r52]) == true) goto L11;
        r52 = r52 + 1;
    L11:
        if (r52 < 0) goto L13;
        boolean r13 = true;
    L14:
        if (r13 == true) goto L22;
        int r14 = r02.f657b;
        int r43 = 0;
    L16:
        if (r43 >= r14) goto L21;
        if (r9 == ((long[]) r02.f658c)[r43]) goto L19;
        r43 = r43 + 1;
        goto L16
    L19:
        r02.d(r43);
    L21:
        this.f16728e.h(r9);
        goto L22
    L13:
        r13 = false;
        goto L14
    L10:
        r52 = -1;
    L22:
        U.d r03 = (U.d) this.f898b;
        int r15 = r03.f6956c;
        if (r15 <= 0) goto L27;
        Object[] r04 = r03.f6954a;
    L25:
        ((C1917f) r04[r22]).B(r9, r11);
        r22 = r22 + 1;
        if (r22 < r15) goto L25;
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v0, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r5v1, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r5v48 */
    /* JADX WARN: Type inference failed for: r5v49, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r5v50, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v51 */
    /* JADX WARN: Type inference failed for: r5v52 */
    /* JADX WARN: Type inference failed for: r5v53 */
    /* JADX WARN: Type inference failed for: r5v54 */
    /* JADX WARN: Type inference failed for: r5v55 */
    /* JADX WARN: Type inference failed for: r5v56 */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [int] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17, types: [U.d] */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20, types: [U.d] */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
    @Override // C2.f
    public final boolean g(C1604m r42, InterfaceC0066p r43, K r44, boolean r45) {
        boolean r46 = super.g(r42, r43, r44, r45);
        AbstractC0132n r52 = this.f16726c;
        if (r52.f11180r == true) goto L5;
        return true;
    L5:
        ?? r8 = 0;
    L6:
        if (r52 == 0) goto L30;
        if ((r52 instanceof o0) == true) goto L9;
        if ((r52.f11170c & 16) == 0) goto L29;
        if ((r52 instanceof AbstractC0132n) == false) goto L29;
        AbstractC1005p r10 = r52.f1296t;
        int r9 = 0;
        r52 = r52;
        r8 = r8;
    L15:
        if (r10 == null) goto L27;
        if ((r10.f11170c & 16) == 0) goto L26;
        r9 = r9 + 1;
        r8 = r8;
        if (r9 != 1) goto L21;
        r52 = r10;
        goto L26
    L21:
        if (r8 != 0) goto L23;
        r8 = new U.d(new AbstractC1005p[16]);
    L23:
        if (r52 == 0) goto L25;
        r8.b(r52);
        r52 = 0;
    L25:
        r8.b(r10);
    L26:
        r10 = r10.f11173f;
        r52 = r52;
        r8 = r8;
        goto L15
    L27:
        if (r9 == 1) goto L6;
    L29:
        r52 = AbstractC0124f.f(r8);
        goto L6
    L9:
        this.f16729f = AbstractC0124f.t((o0) r52, 16);
        goto L29
    L30:
        int r53 = r42.i();
        int r82 = 0;
    L31:
        C1604m r102 = this.f16728e;
        C0093s r11 = this.f16727d;
        if (r82 >= r53) goto L55;
        long r12 = r42.f(r82);
        C1927p r14 = (C1927p) r42.j(r82);
        if (r11.b(r12) == false) goto L53;
        long r6 = r14.g;
        if (C1243c.g(r6) == false) goto L53;
        long r92 = r14.f16750c;
        if (C1243c.g(r92) == false) goto L53;
        List r15 = r14.f16756k;
        List r17 = C1553s.f14914a;
        if (r15 != null) goto L42;
        r15 = r17;
    L42:
        ArrayList r112 = new ArrayList(r15.size());
        List r152 = r14.f16756k;
        int r37 = r53;
        if (r152 != null) goto L45;
        r152 = r17;
    L45:
        int r54 = r152.size();
        boolean r38 = r46;
        int r47 = 0;
    L46:
        if (r47 >= r54) goto L52;
        int r18 = r54;
        C1914c r55 = (C1914c) r152.get(r47);
        long r39 = r12;
        long r122 = r55.f16717b;
        if (C1243c.g(r122) == false) goto L50;
        List r172 = r152;
        d0 r32 = this.f16729f;
        kotlin.jvm.internal.l.d(r32);
        long r22 = r32.L0(r43, r122);
        int r33 = r82;
        long r26 = r92;
        r112.add(new C1914c(r55.f16716a, r22, r55.f16718c));
    L51:
        r47 = r47 + 1;
        r82 = r33;
        r152 = r172;
        r54 = r18;
        r92 = r26;
        r12 = r39;
        goto L46
    L50:
        r33 = r82;
        r26 = r92;
        r172 = r152;
        goto L51
    L52:
        int r34 = r82;
        d0 r48 = this.f16729f;
        kotlin.jvm.internal.l.d(r48);
        long r28 = r48.L0(r43, r6);
        d0 r49 = this.f16729f;
        kotlin.jvm.internal.l.d(r49);
        C1927p r410 = new C1927p(r14.f16748a, r14.f16749b, r49.L0(r43, r92), r14.f16751d, r14.f16752e, r14.f16753f, r28, r14.f16754h, r14.f16755i, r112, r14.j, r14.f16757l);
        r410.f16758m = r14.f16758m;
        r102.g(r12, r410);
    L54:
        r82 = r34 + 1;
        r53 = r37;
        r46 = r38;
    L53:
        r38 = r46;
        r37 = r53;
        r34 = r82;
        goto L54
    L55:
        boolean r382 = r46;
        if (r102.i() != 0) goto L59;
        r11.f657b = 0;
        ((U.d) this.f898b).h();
        return true;
    L59:
        int r35 = r11.f657b - 1;
    L61:
        if ((-1) >= r35) goto L81;
        long r62 = ((long[]) r11.f658c)[r35];
        if (r42.f15034a == false) goto L77;
        int r23 = r42.f15037d;
        long[] r411 = r42.f15035b;
        Object[] r83 = r42.f15036c;
        int r93 = 0;
        int r103 = 0;
    L65:
        if (r103 >= r23) goto L74;
        Object r123 = r83[r103];
        if (r123 == AbstractC1605n.f15038a) goto L73;
        if (r103 == r93) goto L71;
        r411[r93] = r411[r103];
        r83[r93] = r123;
        r83[r103] = null;
    L71:
        r93 = r93 + 1;
    L73:
        r103 = r103 + 1;
        goto L65
    L74:
        r42.f15034a = false;
        r42.f15037d = r93;
    L77:
        if (AbstractC1670a.b(r42.f15035b, r42.f15037d, r62) >= 0) goto L80;
        r11.d(r35);
    L80:
        r35 = r35 - 1;
        goto L61
    L81:
        ArrayList r13 = new ArrayList(r102.i());
        int r24 = r102.i();
        int r36 = 0;
    L82:
        if (r36 >= r24) goto L84;
        r13.add(r102.j(r36));
        r36 = r36 + 1;
        goto L82
    L84:
        C1918g r25 = new C1918g(r13, r44);
        int r412 = r13.size();
        int r56 = 0;
    L85:
        if (r56 >= r412) goto L90;
        Object r63 = r13.get(r56);
        if (r44.c(((C1927p) r63).f16748a) == true) goto L91;
        r56 = r56 + 1;
    L91:
        C1927p r64 = (C1927p) r63;
        if (r64 == null) goto L128;
        boolean r310 = r64.f16751d;
        if (r45 == true) goto L97;
        boolean r413 = false;
        this.f16732n = false;
    L96:
        boolean r65 = true;
    L103:
        int r84 = 5;
        if (this.f16732n == this.f16731m) goto L116;
        if (AbstractC1925n.d(r25.f16737d, 3) == true) goto L112;
        if (AbstractC1925n.d(r25.f16737d, 4) == true) goto L112;
        if (AbstractC1925n.d(r25.f16737d, 5) == false) goto L116;
    L112:
        if (this.f16732n == false) goto L114;
        r84 = 4;
    L114:
        r25.f16737d = r84;
    L129:
        if (r382 == false) goto L131;
    L144:
        boolean r7 = r65;
    L145:
        this.f16730l = r25;
        return r7;
    L131:
        if (AbstractC1925n.d(r25.f16737d, 3) == false) goto L144;
        C1918g r16 = this.f16730l;
        if (r16 == null) goto L144;
        ?? r19 = r16.f16734a;
        int r311 = r19.size();
        ?? r57 = r25.f16734a;
        if (r311 != r57.size()) goto L144;
        int r312 = r57.size();
        ?? r72 = r413;
    L138:
        if (r72 >= r312) goto L143;
        if (C1243c.b(((C1927p) r19.get(r72)).f16750c, ((C1927p) r57.get(r72)).f16750c) == false) goto L144;
        r72 = r72 + 1;
        goto L138
    L143:
        r7 = r413;
    L116:
        if (AbstractC1925n.d(r25.f16737d, 4) == false) goto L123;
        if (this.f16731m == false) goto L123;
        if (this.f16733o == true) goto L123;
        r25.f16737d = 3;
    L123:
        if (AbstractC1925n.d(r25.f16737d, 5) == false) goto L129;
        if (this.f16732n == false) goto L129;
        if (r310 == false) goto L129;
        r25.f16737d = 3;
        goto L129
    L97:
        r413 = false;
        if (this.f16732n == true) goto L96;
        if (r310 == false) goto L101;
    L102:
        d0 r58 = this.f16729f;
        kotlin.jvm.internal.l.d(r58);
        boolean r59 = AbstractC1925n.f(r64, r58.f425c);
        r65 = true;
        this.f16732n = !r59;
        goto L103
    L101:
        if (r64.f16754h == false) goto L96;
    L128:
        r413 = false;
        r65 = true;
        goto L129
    L90:
        r63 = null;
        goto L91
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    @Override // C2.f
    public final void h(K r14) {
        super.h(r14);
        C1918g r02 = this.f16730l;
        if (r02 != null) goto L5;
        return;
    L5:
        this.f16731m = this.f16732n;
        ?? r12 = r02.f16734a;
        int r22 = r12.size();
        int r42 = 0;
    L6:
        if (r42 >= r22) goto L19;
        C1927p r52 = (C1927p) r12.get(r42);
        boolean r6 = r52.f16751d;
        long r7 = r52.f16748a;
        boolean r53 = r14.c(r7);
        boolean r9 = this.f16732n;
        if (r6 == true) goto L10;
        if (r53 == true) goto L10;
    L12:
        C0093s r54 = this.f16727d;
        int r62 = r54.f657b;
        int r92 = 0;
    L13:
        if (r92 >= r62) goto L18;
        if (r7 == ((long[]) r54.f658c)[r92]) goto L16;
        r92 = r92 + 1;
        goto L13
    L16:
        r54.d(r92);
    L18:
        r42 = r42 + 1;
    L10:
        if (r6 == true) goto L18;
        if (r9 == true) goto L18;
    L19:
        this.f16732n = false;
        this.f16733o = AbstractC1925n.d(r02.f16737d, 5);
    }

    @Override // C2.f
    public final String toString() {
        return "Node(pointerInputFilter=" + this.f16726c + ", children=" + ((U.d) this.f898b) + ", pointerIds=" + this.f16727d + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [U.d] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [U.d] */
    public final void y() {
        U.d r02 = (U.d) this.f898b;
        int r12 = r02.f6956c;
        if (r12 <= 0) goto L7;
        Object[] r03 = r02.f6954a;
        int r42 = 0;
    L5:
        ((C1917f) r03[r42]).y();
        r42 = r42 + 1;
        if (r42 < r12) goto L5;
    L7:
        AbstractC0132n r13 = this.f16726c;
        ?? r43 = 0;
    L8:
        if (r13 == 0) goto L32;
        if ((r13 instanceof o0) == true) goto L11;
        if ((r13.f11170c & 16) == 0) goto L31;
        if ((r13 instanceof AbstractC0132n) == false) goto L31;
        AbstractC1005p r52 = r13.f1296t;
        int r7 = 0;
        r13 = r13;
        r43 = r43;
    L17:
        if (r52 == null) goto L29;
        if ((r52.f11170c & 16) == 0) goto L28;
        r7 = r7 + 1;
        r43 = r43;
        if (r7 != 1) goto L23;
        r13 = r52;
        goto L28
    L23:
        if (r43 != 0) goto L25;
        r43 = new U.d(new AbstractC1005p[16]);
    L25:
        if (r13 == 0) goto L27;
        r43.b(r13);
        r13 = 0;
    L27:
        r43.b(r52);
    L28:
        r52 = r52.f11173f;
        r13 = r13;
        r43 = r43;
        goto L17
    L29:
        if (r7 == 1) goto L8;
    L31:
        r13 = AbstractC0124f.f(r43);
        goto L8
    L11:
        ((o0) r13).S();
        goto L31
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [U.d] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [U.d] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public final boolean z(K r15) {
        C1604m r02 = this.f16728e;
        boolean r32 = true;
        if (r02.i() != 0) goto L5;
        boolean r12 = true;
    L7:
        if (r12 == false) goto L9;
    L8:
        r32 = false;
    L44:
        h(r15);
        int r152 = r02.f15037d;
        Object[] r13 = r02.f15036c;
        int r52 = 0;
    L45:
        if (r52 >= r152) goto L47;
        r13[r52] = null;
        r52 = r52 + 1;
        goto L45
    L47:
        r02.f15037d = 0;
        r02.f15034a = false;
        this.f16729f = null;
        return r32;
    L9:
        AbstractC1005p r14 = this.f16726c;
        if (r14.f11180r == false) goto L8;
        C1918g r53 = this.f16730l;
        kotlin.jvm.internal.l.d(r53);
        d0 r6 = this.f16729f;
        kotlin.jvm.internal.l.d(r6);
        long r62 = r6.f425c;
        AbstractC0132n r8 = r14;
        ?? r9 = 0;
    L13:
        if (r8 == 0) goto L38;
        if ((r8 instanceof o0) == true) goto L16;
        if ((r8.f11170c & 16) == 0) goto L36;
        if ((r8 instanceof AbstractC0132n) == false) goto L36;
        AbstractC1005p r10 = r8.f1296t;
        int r122 = 0;
        r8 = r8;
        r9 = r9;
    L22:
        if (r10 == null) goto L34;
        if ((r10.f11170c & 16) == 0) goto L33;
        r122 = r122 + 1;
        r9 = r9;
        if (r122 != 1) goto L28;
        r8 = r10;
        goto L33
    L28:
        if (r9 != 0) goto L30;
        r9 = new U.d(new AbstractC1005p[16]);
    L30:
        if (r8 == 0) goto L32;
        r9.b(r8);
        r8 = 0;
    L32:
        r9.b(r10);
    L33:
        r10 = r10.f11173f;
        r8 = r8;
        r9 = r9;
        goto L22
    L34:
        if (r122 == 1) goto L13;
    L36:
        r8 = AbstractC0124f.f(r9);
        goto L13
    L16:
        ((o0) r8).m(r53, EnumC1919h.f16740c, r62);
        goto L36
    L38:
        if (r14.f11180r == false) goto L44;
        U.d r16 = (U.d) this.f898b;
        int r54 = r16.f6956c;
        if (r54 <= 0) goto L44;
        Object[] r17 = r16.f6954a;
        int r63 = 0;
    L42:
        ((C1917f) r17[r63]).z(r15);
        r63 = r63 + 1;
        if (r63 < r54) goto L42;
    L5:
        r12 = false;
        goto L7
    }
}
