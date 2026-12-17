package u;

import d4.AbstractC0984a;
import r.C1608q;
import r.C1609r;

/* loaded from: classes.dex */
public final class s0 implements p0 {

    /* renamed from: a, reason: collision with root package name */
    public final C1608q f15818a;

    /* renamed from: b, reason: collision with root package name */
    public final C1609r f15819b;

    /* renamed from: c, reason: collision with root package name */
    public final int f15820c;

    /* renamed from: d, reason: collision with root package name */
    public final k3.o f15821d;

    /* renamed from: e, reason: collision with root package name */
    public int[] f15822e;

    /* renamed from: f, reason: collision with root package name */
    public float[] f15823f;

    /* renamed from: l, reason: collision with root package name */
    public r f15824l;

    /* renamed from: m, reason: collision with root package name */
    public r f15825m;

    /* renamed from: n, reason: collision with root package name */
    public r f15826n;

    /* renamed from: o, reason: collision with root package name */
    public r f15827o;

    /* renamed from: p, reason: collision with root package name */
    public float[] f15828p;

    /* renamed from: q, reason: collision with root package name */
    public float[] f15829q;

    /* renamed from: r, reason: collision with root package name */
    public C.y f15830r;

    public s0(C1608q r12, C1609r r22, int r32, k3.o r42) {
        this.f15818a = r12;
        this.f15819b = r22;
        this.f15820c = r32;
        this.f15821d = r42;
    }

    public final int a(int r6) {
        C1608q r02 = this.f15818a;
        int r12 = r02.f15048b;
        if (r12 < 0) goto L17;
        int r13 = r12 - 1;
        int r22 = 0;
    L5:
        if (r22 > r13) goto L11;
        int r32 = (r22 + r13) >>> 1;
        int r42 = r02.c(r32);
        if (r42 < r6) goto L8;
        if (r42 <= r6) goto L13;
        r13 = r32 - 1;
    L13:
        if (r32 < (-1)) goto L15;
        return r32;
    L15:
        return -(r32 + 2);
    L8:
        r22 = r32 + 1;
        goto L5
    L11:
        r32 = -(r22 + 1);
        goto L13
    L17:
        throw new IllegalArgumentException("fromIndex(0) > toIndex(" + r12 + ')');
    }

    @Override // u.o0
    public final /* synthetic */ boolean b() {
        return false;
    }

    public final float c(int r52, int r6, boolean r7) {
        C1608q r02 = this.f15818a;
        if (r52 < (r02.f15048b - 1)) goto L7;
        float r53 = r6;
    L6:
        return r53 / 1000;
    L7:
        int r12 = r02.c(r52);
        int r54 = r02.c(r52 + 1);
        if (r6 != r12) goto L10;
        r53 = r12;
        goto L6
    L10:
        int r55 = r54 - r12;
        r0 r03 = (r0) this.f15819b.f(r12);
        if (r03 == null) goto L14;
        InterfaceC1772z r04 = r03.f15817b;
        if (r04 == null) goto L14;
    L15:
        float r56 = r55;
        float r62 = r04.b((r6 - r12) / r56);
        if (r7 == false) goto L18;
        return r62;
    L18:
        r53 = (r56 * r62) + r12;
    L14:
        r04 = this.f15821d;
        goto L15
    }

    public final void d(r r12, r r13, r r14) {
        if (this.f15830r == null) goto L5;
        boolean r02 = true;
    L6:
        r r22 = this.f15824l;
        C1609r r32 = this.f15819b;
        C1608q r42 = this.f15818a;
        if (r22 != null) goto L15;
        this.f15824l = r12.c();
        this.f15825m = r14.c();
        int r142 = r42.f15048b;
        float[] r23 = new float[r142];
        int r52 = 0;
    L9:
        if (r52 >= r142) goto L11;
        r23[r52] = r42.c(r52) / 1000;
        r52 = r52 + 1;
        goto L9
    L11:
        this.f15823f = r23;
        int r143 = r42.f15048b;
        int[] r24 = new int[r143];
        int r53 = 0;
    L12:
        if (r53 >= r143) goto L14;
        r0 r6 = (r0) r32.f(r42.c(r53));
        r24[r53] = 0;
        r53 = r53 + 1;
        goto L12
    L14:
        this.f15822e = r24;
    L15:
        if (r02 == true) goto L18;
        return;
    L18:
        if (this.f15830r == null) goto L32;
        r r144 = this.f15826n;
        if (r144 != null) goto L22;
        kotlin.jvm.internal.l.l("lastInitialValue");
        throw null;
    L22:
        if (r144.equals(r12) == false) goto L32;
        r r145 = this.f15827o;
        if (r145 != null) goto L26;
        kotlin.jvm.internal.l.l("lastTargetValue");
        throw null;
    L26:
        if (r145.equals(r13) == false) goto L32;
        return;
    L32:
        this.f15826n = r12;
        this.f15827o = r13;
        int r25 = r12.b() + (r12.b() % 2);
        this.f15828p = new float[r25];
        this.f15829q = new float[r25];
        int r146 = r42.f15048b;
        float[][] r54 = new float[r146][];
        int r62 = 0;
    L33:
        if (r62 >= r146) goto L59;
        int r7 = r42.c(r62);
        if (r7 != 0) goto L46;
        if (r32.b(r7) == true) goto L41;
        float[] r72 = new float[r25];
        int r8 = 0;
    L39:
        if (r8 >= r25) goto L58;
        r72[r8] = r12.a(r8);
        r8 = r8 + 1;
    L58:
        r54[r62] = r72;
        r62 = r62 + 1;
        goto L33
    L41:
        float[] r82 = new float[r25];
        Object r73 = r32.f(r7);
        kotlin.jvm.internal.l.d(r73);
        r0 r74 = (r0) r73;
        int r9 = 0;
    L42:
        if (r9 >= r25) goto L44;
        r82[r9] = r74.f15816a.a(r9);
        r9 = r9 + 1;
    L44:
        r72 = r82;
        goto L58
    L46:
        if (r7 == this.f15820c) goto L48;
        r82 = new float[r25];
        Object r75 = r32.f(r7);
        kotlin.jvm.internal.l.d(r75);
        r0 r76 = (r0) r75;
        int r92 = 0;
    L56:
        if (r92 >= r25) goto L44;
        r82[r92] = r76.f15816a.a(r92);
        r92 = r92 + 1;
        goto L56
    L48:
        if (r32.b(r7) == true) goto L52;
        r72 = new float[r25];
        int r83 = 0;
    L50:
        if (r83 >= r25) goto L58;
        r72[r83] = r13.a(r83);
        r83 = r83 + 1;
        goto L50
    L52:
        r82 = new float[r25];
        Object r77 = r32.f(r7);
        kotlin.jvm.internal.l.d(r77);
        r0 r78 = (r0) r77;
        int r93 = 0;
    L53:
        if (r93 >= r25) goto L44;
        r82[r93] = r78.f15816a.a(r93);
        r93 = r93 + 1;
        goto L53
    L59:
        int[] r132 = this.f15822e;
        if (r132 == null) goto L67;
        float[] r147 = this.f15823f;
        if (r147 == null) goto L65;
        this.f15830r = new C.y(r132, r147, r54);
        return;
    L65:
        kotlin.jvm.internal.l.l("times");
        throw null;
    L67:
        kotlin.jvm.internal.l.l("modes");
        throw null;
    L5:
        r02 = false;
        goto L6
    }

    @Override // u.o0
    public final r g(long r17, r r19, r r20, r r21) {
        r r12 = r19;
        r r22 = r20;
        int r32 = 1;
        int r6 = 0;
        int r42 = this.f15820c;
        int r52 = (int) AbstractC0984a.x((r17 / 1000000) - 0, 0, r42);
        C1609r r7 = this.f15819b;
        if (r7.b(r52) == false) goto L6;
        Object r13 = r7.f(r52);
        kotlin.jvm.internal.l.d(r13);
        return ((r0) r13).f15816a;
    L6:
        if (r52 < r42) goto L8;
        return r22;
    L8:
        if (r52 > 0) goto L10;
        return r12;
    L10:
        d(r12, r22, r21);
        if (this.f15830r == null) goto L73;
        float r14 = c(a(r52), r52, false);
        C.y r23 = this.f15830r;
        if (r23 == null) goto L71;
        float[] r43 = this.f15828p;
        if (r43 == null) goto L69;
        C1766t[][] r24 = (C1766t[][]) r23.f877b;
        float r72 = r24[0][0].f15832a;
        if (r14 < r72) goto L38;
        if (r14 > r24[r24.length - 1][0].f15833b) goto L38;
        int r73 = r24.length;
        int r10 = 0;
        boolean r11 = false;
    L22:
        if (r10 >= r73) goto L49;
        int r122 = r6;
        int r132 = r122;
    L25:
        if (r122 >= r43.length) goto L34;
        C1766t r142 = r24[r10][r132];
        if (r14 > r142.f15833b) goto L33;
        if (r142.f15847r == false) goto L32;
        float r112 = r142.f15832a;
        float r8 = r142.f15840k;
        float r62 = r142.f15836e;
        float r33 = r142.f15834c;
        r43[r122] = ((r62 - r33) * ((r14 - r112) * r8)) + r33;
        float r34 = (r14 - r112) * r8;
        float r82 = r142.f15837f;
        float r113 = r142.f15835d;
        r43[r122 + 1] = ((r82 - r113) * r34) + r113;
    L31:
        r11 = true;
        goto L33
    L32:
        r142.c(r14);
        C1766t r35 = r24[r10][r132];
        r43[r122] = (r35.f15841l * r35.f15838h) + r35.f15843n;
        r43[r122 + 1] = (r35.f15842m * r35.f15839i) + r35.f15844o;
    L33:
        r122 = r122 + 2;
        r32 = 1;
        r132 = r132 + 1;
        goto L25
    L34:
        if (r11 == true) goto L49;
        r10 = r10 + r32;
        r6 = 0;
    L49:
        float[] r15 = this.f15828p;
        if (r15 == null) goto L67;
        int r16 = r15.length;
        int r63 = 0;
    L52:
        if (r63 >= r16) goto L62;
        r r25 = this.f15824l;
        if (r25 == null) goto L60;
        float[] r36 = this.f15828p;
        if (r36 == null) goto L58;
        r25.e(r63, r36[r63]);
        r63 = r63 + 1;
        goto L52
    L58:
        kotlin.jvm.internal.l.l("posArray");
        throw null;
    L60:
        kotlin.jvm.internal.l.l("valueVector");
        throw null;
    L62:
        r r26 = this.f15824l;
        if (r26 == null) goto L65;
        return r26;
    L65:
        kotlin.jvm.internal.l.l("valueVector");
        throw null;
    L67:
        kotlin.jvm.internal.l.l("posArray");
        throw null;
    L38:
        if (r14 <= r24[r24.length - 1][0].f15833b) goto L40;
        int r64 = r24.length - 1;
        r72 = r24[r24.length - 1][0].f15833b;
    L41:
        float r18 = r14 - r72;
        int r37 = 0;
        int r102 = 0;
    L43:
        if (r37 >= r43.length) goto L49;
        C1766t r114 = r24[r64][r102];
        if (r114.f15847r == false) goto L47;
        float r123 = r114.f15832a;
        float r143 = r114.f15840k;
        float r152 = r114.f15836e;
        float r83 = r114.f15834c;
        r43[r37] = (r114.f15843n * r18) + (((r152 - r83) * ((r72 - r123) * r143)) + r83);
        float r84 = (r72 - r123) * r143;
        float r124 = r114.f15837f;
        float r144 = r114.f15835d;
        r43[r37 + 1] = (r114.f15844o * r18) + (((r124 - r144) * r84) + r144);
    L48:
        r37 = r37 + 2;
        r102 = r102 + 1;
        goto L43
    L47:
        r114.c(r72);
        C1766t r85 = r24[r64][r102];
        r43[r37] = (r85.a() * r18) + ((r85.f15841l * r85.f15838h) + r85.f15843n);
        C1766t r86 = r24[r64][r102];
        r43[r37 + 1] = (r86.b() * r18) + ((r86.f15842m * r86.f15839i) + r86.f15844o);
        goto L48
    L40:
        r64 = 0;
        goto L41
    L69:
        kotlin.jvm.internal.l.l("posArray");
        throw null;
    L71:
        kotlin.jvm.internal.l.l("arcSpline");
        throw null;
    L73:
        int r38 = a(r52);
        float r53 = c(r38, r52, true);
        C1608q r44 = this.f15818a;
        int r65 = r44.c(r38);
        if (r7.b(r65) == false) goto L76;
        Object r110 = r7.f(r65);
        kotlin.jvm.internal.l.d(r110);
        r12 = ((r0) r110).f15816a;
    L76:
        int r39 = r44.c(r38 + 1);
        if (r7.b(r39) == false) goto L79;
        Object r27 = r7.f(r39);
        kotlin.jvm.internal.l.d(r27);
        r22 = ((r0) r27).f15816a;
    L79:
        r r310 = this.f15824l;
        if (r310 == null) goto L93;
        int r311 = r310.b();
        int r66 = 0;
    L82:
        if (r66 >= r311) goto L88;
        r r45 = this.f15824l;
        if (r45 == null) goto L86;
        float r74 = r12.a(r66);
        float r87 = r22.a(r66);
        m0 r103 = n0.f15798a;
        r45.e(r66, (r87 * r53) + ((1 - r53) * r74));
        r66 = r66 + 1;
        goto L82
    L86:
        kotlin.jvm.internal.l.l("valueVector");
        throw null;
    L88:
        r r28 = this.f15824l;
        if (r28 == null) goto L91;
        return r28;
    L91:
        kotlin.jvm.internal.l.l("valueVector");
        throw null;
    L93:
        kotlin.jvm.internal.l.l("valueVector");
        throw null;
    }

    @Override // u.p0
    public final int h() {
        return 0;
    }

    @Override // u.o0
    public final long m(r r32, r r42, r r52) {
        return o() * 1000000;
    }

    @Override // u.p0
    public final int o() {
        return this.f15820c;
    }

    @Override // u.o0
    public final r p(long r18, r r20, r r21, r r22) {
        int r10 = 0;
        long r11 = AbstractC0984a.x((r18 / 1000000) - 0, 0, this.f15820c);
        if (r11 >= 0) goto L5;
        return r22;
    L5:
        d(r20, r21, r22);
        if (this.f15830r == null) goto L57;
        int r02 = (int) r11;
        float r03 = c(a(r02), r02, false);
        C.y r12 = this.f15830r;
        if (r12 == null) goto L55;
        float[] r23 = this.f15829q;
        if (r23 == null) goto L53;
        C1766t[][] r13 = (C1766t[][]) r12.f877b;
        float r42 = r13[0][0].f15832a;
        if (r03 >= r42) goto L15;
        r03 = r42;
    L17:
        int r43 = r13.length;
        int r52 = 0;
        boolean r8 = false;
    L18:
        if (r52 >= r43) goto L33;
        int r9 = 0;
        int r112 = 0;
    L21:
        if (r9 >= r23.length) goto L30;
        C1766t r122 = r13[r52][r112];
        if (r03 > r122.f15833b) goto L29;
        if (r122.f15847r == false) goto L28;
        r23[r9] = r122.f15843n;
        r23[r9 + 1] = r122.f15844o;
    L27:
        r8 = true;
        goto L29
    L28:
        r122.c(r03);
        r23[r9] = r13[r52][r112].a();
        r23[r9 + 1] = r13[r52][r112].b();
    L29:
        r9 = r9 + 2;
        r112 = r112 + 1;
        goto L21
    L30:
        if (r8 == true) goto L33;
        r52 = r52 + 1;
    L33:
        float[] r04 = this.f15829q;
        if (r04 == null) goto L51;
        int r05 = r04.length;
    L36:
        if (r10 >= r05) goto L46;
        r r14 = this.f15825m;
        if (r14 == null) goto L44;
        float[] r24 = this.f15829q;
        if (r24 == null) goto L42;
        r14.e(r10, r24[r10]);
        r10 = r10 + 1;
        goto L36
    L42:
        kotlin.jvm.internal.l.l("slopeArray");
        throw null;
    L44:
        kotlin.jvm.internal.l.l("velocityVector");
        throw null;
    L46:
        r r06 = this.f15825m;
        if (r06 == null) goto L49;
        return r06;
    L49:
        kotlin.jvm.internal.l.l("velocityVector");
        throw null;
    L51:
        kotlin.jvm.internal.l.l("slopeArray");
        throw null;
    L15:
        if (r03 <= r13[r13.length - 1][0].f15833b) goto L17;
        r03 = r13[r13.length - 1][0].f15833b;
        goto L17
    L53:
        kotlin.jvm.internal.l.l("slopeArray");
        throw null;
    L55:
        kotlin.jvm.internal.l.l("arcSpline");
        throw null;
    L57:
        r r53 = g((r11 - 1) * 1000000, r20, r21, r22);
        r r07 = g(r11 * 1000000, r20, r21, r22);
        int r15 = r53.b();
    L58:
        if (r10 >= r15) goto L64;
        r r25 = this.f15825m;
        if (r25 == null) goto L62;
        r25.e(r10, (r53.a(r10) - r07.a(r10)) * 1000.0f);
        r10 = r10 + 1;
        goto L58
    L62:
        kotlin.jvm.internal.l.l("velocityVector");
        throw null;
    L64:
        r r08 = this.f15825m;
        if (r08 == null) goto L67;
        return r08;
    L67:
        kotlin.jvm.internal.l.l("velocityVector");
        throw null;
    }

    @Override // u.o0
    public final r r(r r7, r r8, r r9) {
        return p(m(r7, r8, r9), r7, r8, r9);
    }
}
