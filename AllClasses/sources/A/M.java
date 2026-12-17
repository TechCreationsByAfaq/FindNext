package A;

import D0.C0126h;
import D0.C0128j;
import D0.InterfaceC0129k;
import S.C0464d;
import S.C0480l;
import S.C0481l0;
import S.C0488p;
import S.InterfaceC0473h0;
import a.AbstractC0552a;
import e0.AbstractC0990a;
import e0.C0991b;
import e0.C1003n;
import e0.InterfaceC1006q;
import java.util.ArrayList;
import java.util.List;
import p5.AbstractC1545k;
import r.C1599h;
import u.AbstractC1756i;

/* loaded from: classes.dex */
public abstract class M {

    /* renamed from: a, reason: collision with root package name */
    public static final C0031z f43a = null;

    static {
        f43a = new C0031z(C0991b.f11149o);
    }

    public static final void a(InterfaceC1006q r27, InterfaceC0009d r28, T r29, int r30, int r31, T r32, a0.a r33, C0488p r34, int r35, int r36) {
        r34.U(437853230);
        int r12 = r36 & 1;
        if (r12 == 0) goto L6;
        int r52 = r35 | 6;
        InterfaceC1006q r42 = r27;
    L13:
        int r6 = r36 & 2;
        if (r6 == 0) goto L18;
        r52 = r52 | 48;
    L16:
        InterfaceC0009d r7 = r28;
    L24:
        int r53 = r52 | 224640;
        if ((599187 & r53) == 599186) goto L27;
    L30:
        if (r12 == 0) goto L32;
        InterfaceC1006q r13 = C1003n.f11167a;
    L33:
        if (r6 == 0) goto L35;
        InterfaceC0009d r43 = AbstractC0014h.f131a;
    L36:
        T r132 = AbstractC0014h.f133c;
        T r14 = T.f74b;
        Object r62 = r34.I();
        Object r15 = C0480l.f6456a;
        if (r62 != r15) goto L39;
        r62 = new O();
        r34.c0(r62);
    L39:
        O r122 = (O) r62;
        int r54 = r53 >> 3;
        if (((r54 & 14) ^ 6) <= 4) goto L44;
        if (r34.f(r43) == false) goto L44;
    L45:
        boolean r37 = true;
    L47:
        boolean r38 = r37 | r34.f(r122);
        Object r55 = r34.I();
        if (r38 == true) goto L52;
        if (r55 == r15) goto L52;
        boolean r22 = true;
        int r16 = 0;
    L53:
        S r56 = (S) r55;
        Object r39 = r34.I();
        if (r39 != r15) goto L56;
        ArrayList r310 = new ArrayList();
        r310.add(new a0.a(-139531073, new I(r33, 0, 0), r22));
        AbstractC1756i.e(2);
        r34.c0(r310);
        Object r311 = r310;
    L57:
        a0.a r312 = new a0.a(-1953651383, new C0016j((List) r311, 3), r22);
        boolean r63 = r34.f(r56);
        Object r72 = r34.I();
        if (r63 == true) goto L60;
        if (r72 == r15) goto L60;
    L61:
        B0.F r73 = (B0.F) r72;
        int r57 = r34.f6496P;
        InterfaceC0473h0 r64 = r34.m();
        InterfaceC1006q r8 = AbstractC0990a.d(r34, r13);
        InterfaceC0129k.g.getClass();
        B5.a r10 = C0128j.f1283b;
        r34.W();
        if (r34.f6495O == false) goto L64;
        r34.l(r10);
    L65:
        C0464d.T(C0128j.f1287f, r34, r73);
        C0464d.T(C0128j.f1286e, r34, r64);
        C0126h r65 = C0128j.g;
        if (r34.f6495O == false) goto L68;
    L69:
        f5.f.w(r57, r34, r57, r65);
    L70:
        C0464d.T(C0128j.f1285d, r34, r8);
        r312.invoke(r34, Integer.valueOf(r16));
        r34.p(r22);
        InterfaceC1006q r18 = r13;
        int r21 = Integer.MAX_VALUE;
        int r222 = Integer.MAX_VALUE;
        InterfaceC0009d r19 = r43;
        T r20 = r132;
        T r23 = r14;
    L71:
        C0481l0 r02 = r34.s();
        if (r02 == null) goto L75;
        r02.f6460d = new H(r18, r19, r20, r21, r222, r23, r33, r35, r36);
        return;
    L75:
        return;
    L68:
        if (kotlin.jvm.internal.l.c(r34.I(), Integer.valueOf(r57)) == true) goto L70;
    L64:
        r34.f0();
    L60:
        r72 = new B0.I(r56);
        r34.c0(r72);
        goto L61
    L56:
        r311 = r39;
    L52:
        InterfaceC0009d r74 = r43;
        r22 = true;
        r16 = 0;
        r55 = new S(r74, r132, r43.a(), f43a, 0, r122);
        r34.c0(r55);
    L44:
        if ((r54 & 6) == 4) goto L45;
        r37 = false;
        goto L47
    L35:
        r43 = r7;
        goto L36
    L32:
        r13 = r42;
        goto L33
    L27:
        if (r34.z() == false) goto L30;
        r34.N();
        r20 = r29;
        r21 = r30;
        r222 = r31;
        r23 = r32;
        r18 = r42;
        r19 = r7;
        goto L71
    L18:
        if ((r35 & 48) != 0) goto L16;
        r7 = r28;
        if (r34.f(r7) == false) goto L22;
        int r82 = 32;
    L23:
        r52 = r52 | r82;
        goto L24
    L22:
        r82 = 16;
        goto L23
    L6:
        if ((r35 & 6) != 0) goto L12;
        r42 = r27;
        if (r34.f(r42) == false) goto L10;
        int r58 = 4;
    L11:
        r52 = r35 | r58;
        goto L13
    L10:
        r58 = 2;
        goto L11
    L12:
        r42 = r27;
        r52 = r35;
        goto L13
    }

    public static final long b(List r29, B5.f r30, B5.f r31, int r32, int r33, int r34, O r35) {
        List r02 = r29;
        B5.f r12 = r30;
        int r52 = 0;
        if (r29.isEmpty() == true) goto L5;
        G r22 = new G(r35, AbstractC0552a.k(0, r32, 0, com.google.android.gms.common.api.f.API_PRIORITY_OTHER), r33, r34);
        B0.E r7 = (B0.E) AbstractC1545k.w0(0, r02);
        if (r7 == null) goto L9;
        int r8 = ((Number) r31.invoke(r7, 0, Integer.valueOf(r32))).intValue();
    L10:
        if (r7 == null) goto L12;
        int r6 = ((Number) r12.invoke(r7, 0, Integer.valueOf(r8))).intValue();
    L14:
        if (r29.size() <= 1) goto L16;
        boolean r122 = true;
    L17:
        long r14 = C1599h.a(r32, com.google.android.gms.common.api.f.API_PRIORITY_OTHER);
        if (r7 != null) goto L20;
        C1599h r16 = null;
    L21:
        int r9 = 0;
        int r10 = 0;
        if (r22.b(r122, 0, r14, r16, 0, 0, 0, false, false).f21b == true) goto L24;
        int r72 = r29.size();
        int r13 = r32;
        int r123 = 0;
        int r142 = 0;
        int r11 = 0;
        int r23 = 0;
    L34:
        if (r123 >= r72) goto L67;
        int r62 = r13 - r6;
        int r143 = r123 + 1;
        int r82 = Math.max(r11, r8);
        B0.E r15 = (B0.E) AbstractC1545k.w0(r143, r02);
        if (r15 == null) goto L38;
        int r132 = ((Number) r31.invoke(r15, Integer.valueOf(r143), Integer.valueOf(r32))).intValue();
    L39:
        if (r15 == null) goto L41;
        int r53 = ((Number) r12.invoke(r15, Integer.valueOf(r143), Integer.valueOf(r132))).intValue() + r33;
    L43:
        if ((r123 + 2) >= r29.size()) goto L45;
        boolean r124 = true;
    L46:
        int r26 = r143 - r23;
        long r162 = C1599h.a(r62, com.google.android.gms.common.api.f.API_PRIORITY_OTHER);
        if (r15 != null) goto L49;
        C1599h r03 = null;
    L50:
        int r17 = r132;
        F r04 = r22.b(r124, r26, r162, r03, r9, r10, r82, false, false);
        if (r04.f20a == false) goto L64;
        int r83 = (r82 + r34) + r10;
        if (r15 == null) goto L55;
        boolean r133 = true;
    L56:
        E r63 = r22.a(r04, r133, r9, r83, r62, r26);
        int r54 = r53 - r33;
        r9 = r9 + 1;
        if (r04.f21b == true) goto L58;
        r13 = r32;
        r6 = r54;
        r10 = r83;
        r23 = r143;
        r11 = 0;
    L65:
        r02 = r29;
        r8 = r17;
        r123 = r143;
        r142 = r123;
        r52 = 0;
        r12 = r30;
        goto L34
    L58:
        if (r63 != null) goto L60;
    L62:
        r10 = r83;
        r142 = r143;
        goto L67
    L60:
        if (r63.f19d == true) goto L62;
        r83 = r83 + (((int) (r63.f18c & 4294967295L)) + r34);
        goto L62
    L55:
        r133 = false;
        goto L56
    L64:
        r13 = r62;
        r11 = r82;
        r6 = r53;
        goto L65
    L49:
        r03 = new C1599h(C1599h.a(r53, r132));
        goto L50
    L45:
        r124 = false;
        goto L46
    L41:
        r53 = 0;
        goto L43
    L38:
        r132 = r52;
    L67:
        return C1599h.a(r10 - r34, r142);
    L24:
        if (r7 == null) goto L26;
        boolean r102 = true;
    L27:
        C1599h r05 = r35.a(0, 0, r102);
        if (r05 == null) goto L30;
        int r06 = (int) (r05.f15029a & 4294967295L);
    L32:
        return C1599h.a(r06, 0);
    L30:
        r06 = 0;
        goto L32
    L26:
        r102 = false;
        goto L27
    L20:
        r16 = new C1599h(C1599h.a(r6, r8));
        goto L21
    L16:
        r122 = false;
        goto L17
    L12:
        r6 = 0;
        goto L14
    L9:
        r8 = 0;
        goto L10
    L5:
        return C1599h.a(0, 0);
    }

    public static final long c(B0.E r22, S r32, long r42, B5.c r6) {
        if (AbstractC0005b.g(AbstractC0005b.f(r22)) != 0.0f) goto L5;
        AbstractC0005b.f(r22);
        B0.O r23 = r22.a(r42);
        r6.invoke(r23);
        r32.getClass();
        return C1599h.a(r23.Y(), r23.X());
    L5:
        r32.getClass();
        int r33 = r22.R(com.google.android.gms.common.api.f.API_PRIORITY_OTHER);
        return C1599h.a(r33, r22.U(r33));
    }
}
