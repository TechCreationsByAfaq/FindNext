package M0;

import l0.AbstractC1288p;
import l0.C1292u;
import l0.Q;
import n0.AbstractC1390e;

/* loaded from: classes.dex */
public final class B {

    /* renamed from: a, reason: collision with root package name */
    public final X0.n f3673a;

    /* renamed from: b, reason: collision with root package name */
    public final long f3674b;

    /* renamed from: c, reason: collision with root package name */
    public final R0.k f3675c;

    /* renamed from: d, reason: collision with root package name */
    public final R0.i f3676d;

    /* renamed from: e, reason: collision with root package name */
    public final R0.j f3677e;

    /* renamed from: f, reason: collision with root package name */
    public final R0.o f3678f;
    public final String g;

    /* renamed from: h, reason: collision with root package name */
    public final long f3679h;

    /* renamed from: i, reason: collision with root package name */
    public final X0.a f3680i;
    public final X0.o j;

    /* renamed from: k, reason: collision with root package name */
    public final T0.b f3681k;

    /* renamed from: l, reason: collision with root package name */
    public final long f3682l;

    /* renamed from: m, reason: collision with root package name */
    public final X0.j f3683m;

    /* renamed from: n, reason: collision with root package name */
    public final Q f3684n;

    /* renamed from: o, reason: collision with root package name */
    public final v f3685o;

    /* renamed from: p, reason: collision with root package name */
    public final AbstractC1390e f3686p;

    public B(long r24, long r26, R0.k r28, R0.i r29, R0.j r30, R0.o r31, String r32, long r33, X0.a r35, X0.o r36, T0.b r37, long r38, X0.j r40, Q r41, v r42) {
        if (r24 == 16) goto L6;
        X0.n r22 = new X0.c(r24);
    L7:
        this(r22, r26, r28, r29, r30, r31, r32, r33, r35, r36, r37, r38, r40, r41, r42, null);
        return;
    L6:
        r22 = X0.l.f7278a;
        goto L7
    }

    public final boolean a(B r8) {
        if (this != r8) goto L5;
        return true;
    L5:
        long r12 = r8.f3674b;
        if (Y0.m.a(this.f3674b, r12) == true) goto L9;
        return false;
    L9:
        if (kotlin.jvm.internal.l.c(this.f3675c, r8.f3675c) == true) goto L12;
        return false;
    L12:
        if (kotlin.jvm.internal.l.c(this.f3676d, r8.f3676d) == true) goto L15;
        return false;
    L15:
        if (kotlin.jvm.internal.l.c(this.f3677e, r8.f3677e) == true) goto L18;
        return false;
    L18:
        if (kotlin.jvm.internal.l.c(this.f3678f, r8.f3678f) == true) goto L21;
        return false;
    L21:
        if (kotlin.jvm.internal.l.c(this.g, r8.g) == true) goto L24;
        return false;
    L24:
        if (Y0.m.a(this.f3679h, r8.f3679h) == true) goto L27;
        return false;
    L27:
        if (kotlin.jvm.internal.l.c(this.f3680i, r8.f3680i) == true) goto L30;
        return false;
    L30:
        if (kotlin.jvm.internal.l.c(this.j, r8.j) == true) goto L33;
        return false;
    L33:
        if (kotlin.jvm.internal.l.c(this.f3681k, r8.f3681k) == true) goto L36;
        return false;
    L36:
        if (C1292u.c(this.f3682l, r8.f3682l) == true) goto L39;
        return false;
    L39:
        if (kotlin.jvm.internal.l.c(this.f3685o, r8.f3685o) == true) goto L41;
        return false;
    L41:
        return true;
    }

    public final boolean b(B r42) {
        X0.n r02 = r42.f3673a;
        if (kotlin.jvm.internal.l.c(this.f3673a, r02) == true) goto L6;
        return false;
    L6:
        if (kotlin.jvm.internal.l.c(this.f3683m, r42.f3683m) == true) goto L9;
        return false;
    L9:
        if (kotlin.jvm.internal.l.c(this.f3684n, r42.f3684n) == true) goto L12;
        return false;
    L12:
        if (kotlin.jvm.internal.l.c(this.f3686p, r42.f3686p) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final B c(B r26) {
        if (r26 != null) goto L5;
        return this;
    L5:
        X0.n r12 = r26.f3673a;
        long r32 = r12.b();
        AbstractC1288p r52 = r12.d();
        float r6 = r12.a();
        X0.j r13 = r26.f3683m;
        Q r14 = r26.f3684n;
        return D.a(this, r32, r52, r6, r26.f3674b, r26.f3675c, r26.f3676d, r26.f3677e, r26.f3678f, r26.g, r26.f3679h, r26.f3680i, r26.j, r26.f3681k, r26.f3682l, r13, r14, r26.f3685o, r26.f3686p);
    }

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if ((r42 instanceof B) == true) goto L8;
        return false;
    L8:
        B r43 = (B) r42;
        if (a(r43) == false) goto L14;
        if (b(r43) == false) goto L14;
        return true;
    L14:
        return false;
    }

    public final int hashCode() {
        X0.n r02 = this.f3673a;
        int r12 = C1292u.i(r02.b()) * 31;
        AbstractC1288p r32 = r02.d();
        int r42 = 0;
        if (r32 == null) goto L5;
        int r33 = r32.hashCode();
    L6:
        int r13 = (Y0.m.d(this.f3674b) + ((Float.floatToIntBits(r02.a()) + ((r12 + r33) * 31)) * 31)) * 31;
        R0.k r03 = this.f3675c;
        if (r03 == null) goto L9;
        int r04 = r03.f6251a;
    L10:
        int r14 = (r13 + r04) * 31;
        R0.i r05 = this.f3676d;
        if (r05 == null) goto L13;
        int r06 = r05.f6242a;
    L14:
        int r15 = (r14 + r06) * 31;
        R0.j r07 = this.f3677e;
        if (r07 == null) goto L17;
        int r08 = r07.f6243a;
    L18:
        int r16 = (r15 + r08) * 31;
        R0.o r09 = this.f3678f;
        if (r09 == null) goto L21;
        int r010 = r09.hashCode();
    L22:
        int r17 = (r16 + r010) * 31;
        String r011 = this.g;
        if (r011 == null) goto L25;
        int r012 = r011.hashCode();
    L26:
        int r013 = (Y0.m.d(this.f3679h) + ((r17 + r012) * 31)) * 31;
        X0.a r18 = this.f3680i;
        if (r18 == null) goto L29;
        int r19 = Float.floatToIntBits(r18.f7256a);
    L30:
        int r014 = (r013 + r19) * 31;
        X0.o r110 = this.j;
        if (r110 == null) goto L33;
        int r111 = r110.hashCode();
    L34:
        int r015 = (r014 + r111) * 31;
        T0.b r112 = this.f3681k;
        if (r112 == null) goto L37;
        int r113 = r112.f6862a.hashCode();
    L38:
        int r016 = f5.f.p((r015 + r113) * 31, this.f3682l, 31);
        X0.j r114 = this.f3683m;
        if (r114 == null) goto L41;
        int r115 = r114.f7276a;
    L42:
        int r017 = (r016 + r115) * 31;
        Q r116 = this.f3684n;
        if (r116 == null) goto L45;
        int r117 = r116.hashCode();
    L46:
        int r018 = (r017 + r117) * 31;
        v r118 = this.f3685o;
        if (r118 == null) goto L49;
        int r119 = r118.hashCode();
    L50:
        int r019 = (r018 + r119) * 31;
        AbstractC1390e r120 = this.f3686p;
        if (r120 == null) goto L54;
        r42 = r120.hashCode();
    L54:
        return r019 + r42;
    L49:
        r119 = 0;
        goto L50
    L45:
        r117 = 0;
        goto L46
    L41:
        r115 = 0;
        goto L42
    L37:
        r113 = 0;
        goto L38
    L33:
        r111 = 0;
        goto L34
    L29:
        r19 = 0;
        goto L30
    L25:
        r012 = 0;
        goto L26
    L21:
        r010 = 0;
        goto L22
    L17:
        r08 = 0;
        goto L18
    L13:
        r06 = 0;
        goto L14
    L9:
        r04 = 0;
        goto L10
    L5:
        r33 = 0;
        goto L6
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("SpanStyle(color=");
        X0.n r12 = this.f3673a;
        r02.append(C1292u.j(r12.b()));
        r02.append(", brush=");
        r02.append(r12.d());
        r02.append(", alpha=");
        r02.append(r12.a());
        r02.append(", fontSize=");
        r02.append(Y0.m.e(this.f3674b));
        r02.append(", fontWeight=");
        r02.append(this.f3675c);
        r02.append(", fontStyle=");
        r02.append(this.f3676d);
        r02.append(", fontSynthesis=");
        r02.append(this.f3677e);
        r02.append(", fontFamily=");
        r02.append(this.f3678f);
        r02.append(", fontFeatureSettings=");
        r02.append(this.g);
        r02.append(", letterSpacing=");
        r02.append(Y0.m.e(this.f3679h));
        r02.append(", baselineShift=");
        r02.append(this.f3680i);
        r02.append(", textGeometricTransform=");
        r02.append(this.j);
        r02.append(", localeList=");
        r02.append(this.f3681k);
        r02.append(", background=");
        f5.f.y(this.f3682l, r02, ", textDecoration=");
        r02.append(this.f3683m);
        r02.append(", shadow=");
        r02.append(this.f3684n);
        r02.append(", platformStyle=");
        r02.append(this.f3685o);
        r02.append(", drawStyle=");
        r02.append(this.f3686p);
        r02.append(')');
        return r02.toString();
    }

    public B(X0.n r42, long r52, R0.k r7, R0.i r8, R0.j r9, R0.o r10, String r11, long r12, X0.a r14, X0.o r15, T0.b r16, long r17, X0.j r19, Q r20, v r21, AbstractC1390e r22) {
        this.f3673a = r42;
        this.f3674b = r52;
        this.f3675c = r7;
        this.f3676d = r8;
        this.f3677e = r9;
        this.f3678f = r10;
        this.g = r11;
        this.f3679h = r12;
        this.f3680i = r14;
        this.j = r15;
        this.f3681k = r16;
        this.f3682l = r17;
        this.f3683m = r19;
        this.f3684n = r20;
        this.f3685o = r21;
        this.f3686p = r22;
    }

    public B(long r24, long r26, R0.k r28, R0.i r29, R0.j r30, R0.o r31, String r32, long r33, X0.a r35, X0.o r36, T0.b r37, long r38, X0.j r40, Q r41, int r42) {
        if ((r42 & 1) == 0) goto L5;
        long r43 = C1292u.g;
    L7:
        if ((r42 & 2) == 0) goto L9;
        long r6 = Y0.m.f7365c;
    L11:
        if ((r42 & 4) == 0) goto L13;
        R0.k r8 = null;
    L15:
        if ((r42 & 8) == 0) goto L17;
        R0.i r9 = null;
    L19:
        if ((r42 & 16) == 0) goto L21;
        R0.j r10 = null;
    L23:
        if ((r42 & 32) == 0) goto L25;
        R0.o r11 = null;
    L27:
        if ((r42 & 64) == 0) goto L29;
        String r12 = null;
    L31:
        if ((r42 & 128) == 0) goto L33;
        long r13 = Y0.m.f7365c;
    L35:
        if ((r42 & 256) == 0) goto L37;
        X0.a r15 = null;
    L39:
        if ((r42 & 512) == 0) goto L41;
        X0.o r16 = null;
    L43:
        if ((r42 & 1024) == 0) goto L45;
        T0.b r17 = null;
    L47:
        if ((r42 & 2048) == 0) goto L49;
        long r18 = C1292u.g;
    L51:
        if ((r42 & 4096) == 0) goto L53;
        X0.j r20 = null;
    L55:
        if ((r42 & 8192) == 0) goto L57;
        Q r21 = null;
    L58:
        this(r43, r6, r8, r9, r10, r11, r12, r13, r15, r16, r17, r18, r20, r21, null);
        return;
    L57:
        r21 = r41;
        goto L58
    L53:
        r20 = r40;
        goto L55
    L49:
        r18 = r38;
        goto L51
    L45:
        r17 = r37;
        goto L47
    L41:
        r16 = r36;
        goto L43
    L37:
        r15 = r35;
        goto L39
    L33:
        r13 = r33;
        goto L35
    L29:
        r12 = r32;
        goto L31
    L25:
        r11 = r31;
        goto L27
    L21:
        r10 = r30;
        goto L23
    L17:
        r9 = r29;
        goto L19
    L13:
        r8 = r28;
        goto L15
    L9:
        r6 = r26;
        goto L11
    L5:
        r43 = r24;
        goto L7
    }
}
