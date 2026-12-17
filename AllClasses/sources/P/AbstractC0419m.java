package P;

import S.C0464d;
import S.C0480l;
import S.C0481l0;
import S.C0488p;
import e0.C1003n;
import l0.C1292u;

/* renamed from: P.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0419m {

    /* renamed from: a, reason: collision with root package name */
    public static final c1.w f5253a = null;

    static {
        f5253a = new c1.w(14);
    }

    public static final void a(boolean r26, B5.a r27, C1003n r28, long r29, v.w0 r31, c1.w r32, l0.S r33, long r34, float r36, float r37, a0.a r38, C0488p r39, int r40) {
        r39.U(1431928300);
        if (r39.g(r26) == false) goto L5;
        int r35 = 4;
    L6:
        int r310 = r40 | r35;
        if (r39.h(r27) == false) goto L9;
        int r42 = 32;
    L10:
        int r311 = (r310 | r42) | 910896512;
        if ((306783379 & r311) == 306783378) goto L13;
    L16:
        r39.P();
        if ((r40 & 1) != 0) goto L19;
    L22:
        C1003n r43 = C1003n.f11167a;
        float r8 = 0;
        long r82 = (Float.floatToRawIntBits(r8) << 32) | (Float.floatToRawIntBits(r8) & 4294967295L);
        v.w0 r6 = w3.b.d(r39);
        c1.w r10 = f5253a;
        float r11 = AbstractC0400c0.f5055a;
        l0.S r112 = N0.a(R.j.f6095b, r39);
        long r12 = I.d(37, r39);
        int r312 = r311 & (-33087489);
        float r7 = AbstractC0400c0.f5055a;
        float r14 = AbstractC0400c0.f5056b;
    L23:
        r39.q();
        Object r15 = r39.I();
        Object r13 = C0480l.f6456a;
        if (r15 != r13) goto L26;
        r15 = new u.N(Boolean.FALSE);
        r39.c0(r15);
    L26:
        u.N r22 = (u.N) r15;
        r22.f15635c.setValue(Boolean.valueOf(r26));
        if (((Boolean) r22.f15634b.getValue()).booleanValue() == false) goto L29;
    L32:
        Object r52 = r39.I();
        if (r52 != r13) goto L35;
        float r352 = r14;
        r52 = C0464d.M(new l0.W(l0.W.f13035b), S.Q.f6396f);
        r39.c0(r52);
    L36:
        S.X r53 = (S.X) r52;
        Y0.b r142 = (Y0.b) r39.k(E0.A0.f1706f);
        boolean r152 = r39.f(r142);
        c1.w r362 = r10;
        Object r102 = r39.I();
        if (r152 == true) goto L39;
        if (r102 == r13) goto L39;
    L40:
        c1.j.a((Q.d) r102, r27, r362, a0.f.b(2126968933, new C0411i(r43, r22, r53, r6, r112, r12, r7, r352, r38), r39), r39, (r312 & 112) | 3456, 0);
    L41:
        float r153 = r352;
        c1.w r103 = r362;
        float r143 = r7;
        long r72 = r82;
        v.w0 r9 = r6;
        C1003n r62 = r43;
    L42:
        C0481l0 r02 = r39.s();
        if (r02 == null) goto L46;
        r02.f6460d = new C0413j(r26, r27, r62, r72, r9, r103, r112, r12, r143, r153, r38, r40);
        return;
    L46:
        return;
    L39:
        r102 = new Q.d(r82, r142, new C0415k(r53, 0));
        r39.c0(r102);
        goto L40
    L35:
        r352 = r14;
        goto L36
    L29:
        if (((Boolean) r22.f15635c.getValue()).booleanValue() == true) goto L32;
        r362 = r10;
        r352 = r14;
        goto L41
    L19:
        if (r39.x() == true) goto L22;
        r39.N();
        r312 = r311 & (-33087489);
        r43 = r28;
        r82 = r29;
        r6 = r31;
        r10 = r32;
        r112 = r33;
        r12 = r34;
        r7 = r36;
        r14 = r37;
        goto L23
    L13:
        if (r39.z() == false) goto L16;
        r39.N();
        r62 = r28;
        r72 = r29;
        r9 = r31;
        r103 = r32;
        r112 = r33;
        r12 = r34;
        r143 = r36;
        r153 = r37;
        goto L42
    L9:
        r42 = 16;
        goto L10
    L5:
        r35 = 2;
        goto L6
    }

    public static final void b(a0.a r23, B5.a r24, C1003n r25, boolean r26, C0402d0 r27, A.h0 r28, C0488p r29, int r30) {
        r29.U(1826340448);
        if (r29.h(r24) == false) goto L5;
        int r12 = 32;
    L6:
        int r13 = (r30 | r12) | 113995136;
        if ((38347923 & r13) == 38347922) goto L9;
    L12:
        r29.P();
        if ((r30 & 1) != 0) goto L15;
    L18:
        C1003n r22 = C1003n.f11167a;
        float r42 = AbstractC0400c0.f5055a;
        G r43 = (G) r29.k(I.f4895a);
        C0402d0 r52 = r43.f4840R;
        if (r52 != null) goto L21;
        r52 = new C0402d0(I.c(r43, R.i.g), I.c(r43, R.i.f6092h), I.c(r43, R.i.f6093i), C1292u.b(R.i.f6086a, I.c(r43, R.i.f6089d)), C1292u.b(R.i.f6087b, I.c(r43, R.i.f6090e)), C1292u.b(R.i.f6088c, I.c(r43, R.i.f6091f)));
        r43.f4840R = r52;
    L21:
        boolean r11 = true;
        int r02 = r13 & (-3670017);
        C1003n r10 = r22;
        A.h0 r132 = AbstractC0400c0.f5057c;
        C0402d0 r122 = r52;
    L22:
        r29.q();
        AbstractC0406f0.b(r23, r24, r10, r11, r122, r132, r29, r02 & 268435454);
        C1003n r53 = r10;
        boolean r6 = r11;
        C0402d0 r7 = r122;
    L23:
        C0481l0 r03 = r29.s();
        if (r03 == null) goto L27;
        r03.f6460d = new C0417l(r23, r24, r53, r6, r7, r132, r30);
        return;
    L27:
        return;
    L15:
        if (r29.x() == true) goto L18;
        r29.N();
        r02 = r13 & (-3670017);
        r10 = r25;
        r11 = r26;
        r122 = r27;
        r132 = r28;
        goto L22
    L9:
        if (r29.z() == false) goto L12;
        r29.N();
        r53 = r25;
        r6 = r26;
        r7 = r27;
        r132 = r28;
        goto L23
    L5:
        r12 = 16;
        goto L6
    }
}
