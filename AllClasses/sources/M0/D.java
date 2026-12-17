package M0;

import l0.AbstractC1288p;
import l0.C1292u;
import l0.P;
import l0.Q;
import l0.U;
import n0.AbstractC1390e;

/* loaded from: classes.dex */
public abstract class D {

    /* renamed from: a, reason: collision with root package name */
    public static final long f3688a = 0;

    /* renamed from: b, reason: collision with root package name */
    public static final long f3689b = 0;

    /* renamed from: c, reason: collision with root package name */
    public static final long f3690c = 0;

    /* renamed from: d, reason: collision with root package name */
    public static final X0.n f3691d = null;

    static {
        f3688a = K2.h.B(14);
        f3689b = K2.h.B(0);
        f3690c = C1292u.f13070f;
        long r02 = C1292u.f13066b;
        if (r02 == 16) goto L5;
        X0.n r22 = new X0.c(r02);
    L6:
        f3691d = r22;
        return;
    L5:
        r22 = X0.l.f7278a;
        goto L6
    }

    public static final B a(B r19, long r20, AbstractC1288p r22, float r23, long r24, R0.k r26, R0.i r27, R0.j r28, R0.o r29, String r30, long r31, X0.a r33, X0.o r34, T0.b r35, long r36, X0.j r38, Q r39, v r40, AbstractC1390e r41) {
        R0.k r52 = r26;
        R0.i r6 = r27;
        R0.j r7 = r28;
        String r9 = r30;
        X0.a r10 = r33;
        if (K2.h.G(r24) == true) goto L11;
        if (Y0.m.a(r24, r19.f3674b) == true) goto L11;
    L7:
        X0.o r13 = r34;
    L8:
        long r11 = r36;
    L9:
        AbstractC1390e r14 = r41;
    L74:
        X0.n r15 = X0.l.f7278a;
        if (r22 == null) goto L87;
        if ((r22 instanceof U) == false) goto L82;
        long r12 = K2.h.J(r23, ((U) r22).f13033a);
        if (r12 == 16) goto L89;
        r15 = new X0.c(r12);
    L89:
        X0.n r16 = r19.f3673a.c(r15);
        if (r29 != null) goto L92;
        R0.o r25 = r19.f3678f;
    L94:
        if (K2.h.G(r24) == true) goto L96;
        long r32 = r24;
    L97:
        if (r52 != null) goto L99;
        r52 = r19.f3675c;
    L99:
        if (r6 != null) goto L101;
        r6 = r19.f3676d;
    L101:
        if (r7 != null) goto L103;
        r7 = r19.f3677e;
    L103:
        if (r9 != null) goto L106;
        r9 = r19.g;
    L106:
        if (K2.h.G(r31) == true) goto L108;
        String r272 = r9;
        long r8 = r31;
    L109:
        if (r10 != null) goto L111;
        r10 = r19.f3680i;
    L111:
        if (r13 != null) goto L113;
        r13 = r19.j;
    L113:
        if (r35 != null) goto L115;
        T0.b r152 = r19.f3681k;
    L117:
        if (r11 != 16) goto L120;
        r11 = r19.f3682l;
    L120:
        long r332 = r11;
        if (r38 != null) goto L123;
        X0.j r112 = r19.f3683m;
    L124:
        if (r39 != null) goto L126;
        Q r362 = r19.f3684n;
    L127:
        v r122 = r19.f3685o;
        if (r122 != null) goto L130;
        r122 = r40;
    L130:
        if (r14 != null) goto L133;
        r14 = r19.f3686p;
    L133:
        return new B(r16, r32, r52, r6, r7, r25, r272, r8, r10, r13, r152, r332, r112, r362, r122, r14);
    L126:
        r362 = r39;
        goto L127
    L123:
        r112 = r38;
        goto L124
    L115:
        r152 = r35;
        goto L117
    L108:
        r272 = r9;
        r8 = r19.f3679h;
        goto L109
    L96:
        r32 = r19.f3674b;
        goto L97
    L92:
        r25 = r29;
        goto L94
    L82:
        if ((r22 instanceof P) == false) goto L85;
        r15 = new X0.b((P) r22, r23);
        goto L89
    L85:
        throw new I0.f();
    L87:
        if (r20 == 16) goto L89;
        r15 = new X0.c(r20);
    L11:
        if (r22 == null) goto L13;
    L16:
        if (r6 != null) goto L18;
    L19:
        if (r52 != null) goto L21;
    L22:
        if (r29 == null) goto L26;
        if (r29 != r19.f3678f) goto L7;
    L26:
        if (K2.h.G(r31) == true) goto L31;
        if (Y0.m.a(r31, r19.f3679h) == false) goto L7;
    L31:
        if (r38 == null) goto L35;
        if (r38.equals(r19.f3683m) == false) goto L7;
    L35:
        if (kotlin.jvm.internal.l.c(r22, r19.f3673a.d()) == false) goto L7;
        if (r22 != null) goto L38;
    L39:
        if (r7 != null) goto L41;
    L42:
        if (r9 != null) goto L44;
    L45:
        if (r10 != null) goto L47;
    L48:
        r13 = r34;
        if (r13 == null) goto L53;
        if (r13.equals(r19.j) == false) goto L8;
    L53:
        if (r35 != null) goto L55;
    L56:
        r11 = r36;
        if (r11 == 16) goto L61;
        if (C1292u.c(r11, r19.f3682l) == false) goto L9;
    L61:
        if (r39 == null) goto L65;
        if (r39.equals(r19.f3684n) == false) goto L9;
    L65:
        if (r40 != null) goto L67;
    L68:
        r14 = r41;
        if (r14 != null) goto L71;
    L73:
        return r19;
    L71:
        if (r14.equals(r19.f3686p) == true) goto L73;
    L67:
        if (r40.equals(r19.f3685o) == false) goto L9;
    L55:
        if (r35.equals(r19.f3681k) == false) goto L8;
    L47:
        if (r10.equals(r19.f3680i) == false) goto L7;
    L44:
        if (r9.equals(r19.g) == false) goto L7;
    L41:
        if (r7.equals(r19.f3677e) == false) goto L7;
    L38:
        if (r23 != r19.f3673a.a()) goto L7;
    L21:
        if (r52.equals(r19.f3675c) == false) goto L7;
    L18:
        if (r6.equals(r19.f3676d) == false) goto L7;
    L13:
        if (r20 == 16) goto L16;
        if (C1292u.c(r20, r19.f3673a.b()) == false) goto L7;
        goto L7
    }

    public static final Object b(float r42, Object r52, Object r6) {
        if (r42 >= 0.5d) goto L6;
        return r52;
    L6:
        return r6;
    }

    public static final long c(long r42, long r6, float r8) {
        if (K2.h.G(r42) == true) goto L20;
        if (K2.h.G(r6) == true) goto L20;
        if (K2.h.G(r42) == true) goto L18;
        if (K2.h.G(r6) == true) goto L18;
        if (Y0.n.a(Y0.m.b(r42), Y0.m.b(r6)) == false) goto L16;
        return K2.h.K(D5.b.G(Y0.m.c(r42), Y0.m.c(r6), r8), 1095216660480L & r42);
    L16:
        throw new IllegalArgumentException(("Cannot perform operation for " + Y0.n.b(Y0.m.b(r42)) + " and " + Y0.n.b(Y0.m.b(r6))).toString());
    L18:
        throw new IllegalArgumentException("Cannot perform operation for Unspecified type.");
    L20:
        return ((Y0.m) b(r8, new Y0.m(r42), new Y0.m(r6))).f7366a;
    }
}
