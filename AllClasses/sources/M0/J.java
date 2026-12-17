package M0;

import l0.C1292u;
import l0.Q;
import n0.AbstractC1390e;

/* loaded from: classes.dex */
public final class J {

    /* renamed from: d, reason: collision with root package name */
    public static final J f3715d = null;

    /* renamed from: a, reason: collision with root package name */
    public final B f3716a;

    /* renamed from: b, reason: collision with root package name */
    public final s f3717b;

    /* renamed from: c, reason: collision with root package name */
    public final w f3718c;

    static {
        f3715d = new J(0, 0, null, 0, 0, 0, 16777215);
    }

    public J(B r12, s r22, w r32) {
        this.f3716a = r12;
        this.f3717b = r22;
        this.f3718c = r32;
    }

    public static J a(J r33, long r34, long r36, R0.k r38, R0.o r39, long r40, long r42, X0.g r44, int r45) {
        w r22 = Q.c.f5661a;
        if ((r45 & 1) == 0) goto L5;
        long r32 = r33.f3716a.f3673a.b();
    L7:
        if ((r45 & 2) == 0) goto L9;
        long r9 = r33.f3716a.f3674b;
    L11:
        if ((r45 & 4) == 0) goto L13;
        R0.k r11 = r33.f3716a.f3675c;
    L14:
        B r52 = r33.f3716a;
        R0.i r12 = r52.f3676d;
        R0.j r13 = r52.f3677e;
        if ((r45 & 32) == 0) goto L17;
        R0.o r14 = r52.f3678f;
    L18:
        String r15 = r52.g;
        if ((r45 & 128) == 0) goto L21;
        long r16 = r52.f3679h;
    L22:
        X0.a r6 = r52.f3680i;
        X0.o r8 = r52.j;
        T0.b r7 = r52.f3681k;
        R0.o r342 = r14;
        long r142 = r52.f3682l;
        X0.j r23 = r52.f3683m;
        Q r24 = r52.f3684n;
        AbstractC1390e r25 = r52.f3686p;
        s r72 = r33.f3717b;
        int r26 = r72.f3779a;
        int r27 = r72.f3780b;
        if ((r45 & 131072) == 0) goto L25;
        long r21 = r142;
        long r272 = r72.f3781c;
    L26:
        X0.p r152 = r72.f3782d;
        if ((524288 & r45) == 0) goto L29;
        w r02 = r33.f3718c;
    L31:
        if ((r45 & 1048576) == 0) goto L33;
        X0.g r17 = r72.f3784f;
    L34:
        int r143 = r72.g;
        X0.g r332 = r17;
        int r18 = r72.f3785h;
        X0.q r73 = r72.f3786i;
        if (C1292u.c(r32, r52.f3673a.b()) == false) goto L38;
        X0.n r82 = r52.f3673a;
    L42:
        u r35 = null;
        if (r02 == null) goto L46;
        v r43 = r02.f3792a;
    L47:
        B r19 = new B(r82, r9, r11, r12, r13, r342, r15, r16, r6, r8, r7, r21, r23, r24, r43, r25);
        if (r02 == null) goto L51;
        r35 = r02.f3793b;
    L51:
        return new J(r19, new s(r26, r27, r272, r152, r35, r332, r143, r18, r73), r02);
    L46:
        r43 = null;
        goto L47
    L38:
        if (r32 == 16) goto L40;
        X0.n r53 = new X0.c(r32);
    L41:
        r82 = r53;
        goto L42
    L40:
        r53 = X0.l.f7278a;
        goto L41
    L33:
        r17 = r44;
        goto L34
    L29:
        r02 = r22;
        goto L31
    L25:
        r21 = r142;
        r272 = r42;
        goto L26
    L21:
        r16 = r40;
        goto L22
    L17:
        r14 = r39;
        goto L18
    L13:
        r11 = r38;
        goto L14
    L9:
        r9 = r36;
        goto L11
    L5:
        r32 = r34;
        goto L7
    }

    public static J e(J r29, long r30, long r32, R0.k r34, long r35, int r37, long r38, int r40) {
        if ((r40 & 2) == 0) goto L5;
        long r9 = Y0.m.f7365c;
    L7:
        if ((r40 & 4) == 0) goto L9;
        R0.k r11 = null;
    L11:
        if ((r40 & 128) == 0) goto L13;
        long r16 = Y0.m.f7365c;
    L14:
        long r21 = C1292u.g;
        if ((32768 & r40) == 0) goto L17;
        int r22 = Integer.MIN_VALUE;
    L19:
        if ((r40 & 131072) == 0) goto L21;
        long r27 = Y0.m.f7365c;
    L22:
        B r12 = D.a(r29.f3716a, r30, null, Float.NaN, r9, r11, null, null, null, null, r16, null, null, null, r21, null, null, null, null);
        s r23 = t.a(r29.f3717b, r22, Integer.MIN_VALUE, r27, null, null, null, 0, Integer.MIN_VALUE, null);
        if (r29.f3716a != r12) goto L28;
        if (r29.f3717b != r23) goto L28;
        return r29;
    L28:
        return new J(r12, r23);
    L21:
        r27 = r38;
        goto L22
    L17:
        r22 = r37;
        goto L19
    L13:
        r16 = r35;
        goto L14
    L9:
        r11 = r34;
        goto L11
    L5:
        r9 = r32;
        goto L7
    }

    public final long b() {
        return this.f3716a.f3673a.b();
    }

    public final boolean c(J r32) {
        if (this == r32) goto L9;
        s r02 = r32.f3717b;
        if (kotlin.jvm.internal.l.c(this.f3717b, r02) == true) goto L6;
    L8:
        return false;
    L6:
        if (this.f3716a.a(r32.f3716a) == false) goto L8;
    L9:
        return true;
    }

    public final J d(J r42) {
        if (r42 != null) goto L4;
    L8:
        return this;
    L4:
        if (r42.equals(f3715d) == true) goto L8;
        return new J(this.f3716a.c(r42.f3716a), this.f3717b.a(r42.f3717b));
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof J) == true) goto L8;
        return false;
    L8:
        J r53 = (J) r52;
        B r12 = r53.f3716a;
        if (kotlin.jvm.internal.l.c(this.f3716a, r12) == true) goto L12;
        return false;
    L12:
        if (kotlin.jvm.internal.l.c(this.f3717b, r53.f3717b) == true) goto L15;
        return false;
    L15:
        if (kotlin.jvm.internal.l.c(this.f3718c, r53.f3718c) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public final int hashCode() {
        int r02 = this.f3716a.hashCode() * 31;
        int r12 = (this.f3717b.hashCode() + r02) * 31;
        w r03 = this.f3718c;
        if (r03 == null) goto L5;
        int r04 = r03.hashCode();
    L7:
        return r12 + r04;
    L5:
        r04 = 0;
        goto L7
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("TextStyle(color=");
        r02.append(C1292u.j(b()));
        r02.append(", brush=");
        B r12 = this.f3716a;
        r02.append(r12.f3673a.d());
        r02.append(", alpha=");
        r02.append(r12.f3673a.a());
        r02.append(", fontSize=");
        r02.append(Y0.m.e(r12.f3674b));
        r02.append(", fontWeight=");
        r02.append(r12.f3675c);
        r02.append(", fontStyle=");
        r02.append(r12.f3676d);
        r02.append(", fontSynthesis=");
        r02.append(r12.f3677e);
        r02.append(", fontFamily=");
        r02.append(r12.f3678f);
        r02.append(", fontFeatureSettings=");
        r02.append(r12.g);
        r02.append(", letterSpacing=");
        r02.append(Y0.m.e(r12.f3679h));
        r02.append(", baselineShift=");
        r02.append(r12.f3680i);
        r02.append(", textGeometricTransform=");
        r02.append(r12.j);
        r02.append(", localeList=");
        r02.append(r12.f3681k);
        r02.append(", background=");
        f5.f.y(r12.f3682l, r02, ", textDecoration=");
        r02.append(r12.f3683m);
        r02.append(", shadow=");
        r02.append(r12.f3684n);
        r02.append(", drawStyle=");
        r02.append(r12.f3686p);
        r02.append(", textAlign=");
        s r13 = this.f3717b;
        r02.append(X0.i.b(r13.f3779a));
        r02.append(", textDirection=");
        r02.append(X0.k.b(r13.f3780b));
        r02.append(", lineHeight=");
        r02.append(Y0.m.e(r13.f3781c));
        r02.append(", textIndent=");
        r02.append(r13.f3782d);
        r02.append(", platformStyle=");
        r02.append(this.f3718c);
        r02.append(", lineHeightStyle=");
        r02.append(r13.f3784f);
        r02.append(", lineBreak=");
        r02.append(X0.e.a(r13.g));
        r02.append(", hyphens=");
        r02.append(X0.d.b(r13.f3785h));
        r02.append(", textMotion=");
        r02.append(r13.f3786i);
        r02.append(')');
        return r02.toString();
    }

    public J(B r42, s r52) {
        v r02 = r42.f3685o;
        u r12 = r52.f3783e;
        if (r02 != null) goto L6;
        if (r12 != null) goto L6;
        w r03 = null;
    L7:
        this(r42, r52, r03);
        return;
    L6:
        r03 = new w(r02, r12);
        goto L7
    }

    public J(long r26, long r28, R0.k r30, long r31, int r33, long r34, int r36) {
        if ((r36 & 1) == 0) goto L5;
        long r42 = C1292u.g;
    L7:
        if ((r36 & 2) == 0) goto L9;
        long r6 = Y0.m.f7365c;
    L11:
        if ((r36 & 4) == 0) goto L13;
        R0.k r8 = null;
    L15:
        if ((r36 & 128) == 0) goto L17;
        long r13 = Y0.m.f7365c;
    L18:
        long r18 = C1292u.g;
        if ((32768 & r36) == 0) goto L21;
        int r12 = Integer.MIN_VALUE;
    L23:
        if ((r36 & 131072) == 0) goto L25;
        long r23 = Y0.m.f7365c;
    L26:
        this(new B(r42, r6, r8, null, null, null, null, r13, null, null, null, r18, null, null, null), new s(r12, Integer.MIN_VALUE, r23, null, null, null, 0, Integer.MIN_VALUE, null), null);
        return;
    L25:
        r23 = r34;
        goto L26
    L21:
        r12 = r33;
        goto L23
    L17:
        r13 = r31;
        goto L18
    L13:
        r8 = r30;
        goto L15
    L9:
        r6 = r28;
        goto L11
    L5:
        r42 = r26;
        goto L7
    }
}
