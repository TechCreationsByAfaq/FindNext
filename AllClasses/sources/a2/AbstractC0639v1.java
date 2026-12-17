package a2;

import S.C0480l;
import S.C0481l0;
import S.C0488p;
import java.util.List;
import p5.AbstractC1546l;

/* renamed from: a2.v1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0639v1 {

    /* renamed from: a, reason: collision with root package name */
    public static final List f8639a = null;

    static {
        f8639a = AbstractC1546l.e0(new O1[]{new O1("PK", "Pakistan", "92"), new O1("US", "United States", "1"), new O1("GB", "United Kingdom", "44"), new O1("IN", "India", "91"), new O1("AE", "United Arab Emirates", "971"), new O1("SA", "Saudi Arabia", "966"), new O1("BD", "Bangladesh", "880"), new O1("DE", "Germany", "49"), new O1("FR", "France", "33")});
    }

    public static final void a(String r16, B5.a r17, B5.c r18, C0488p r19, int r20) {
        kotlin.jvm.internal.l.g(r16, "current");
        kotlin.jvm.internal.l.g(r17, "back");
        kotlin.jvm.internal.l.g(r18, "select");
        r19.U(526249141);
        if (r19.f(r16) == false) goto L5;
        int r12 = 4;
    L6:
        int r13 = r12 | r20;
        if (r19.h(r17) == false) goto L9;
        int r22 = 32;
    L10:
        int r14 = r13 | r22;
        if (r19.h(r18) == false) goto L13;
        int r23 = 256;
    L14:
        int r122 = r14 | r23;
        if ((r122 & 147) == 146) goto L17;
    L20:
        Object[] r15 = new Object[0];
        r19.T(-154750344);
        Object r24 = r19.I();
        S.Q r142 = C0480l.f6456a;
        if (r24 != r142) goto L23;
        r24 = new G0(6);
        r19.c0(r24);
    L23:
        r19.p(false);
        S.X r152 = (S.X) T3.A.H(r15, null, (B5.a) r24, r19, 3072, 6);
        Object[] r110 = new Object[0];
        r19.T(-154748483);
        if ((r122 & 14) != 4) goto L26;
        boolean r25 = true;
    L27:
        Object r32 = r19.I();
        if (r25 == true) goto L30;
        if (r32 == r142) goto L30;
    L31:
        r19.p(false);
        G2.g("Select Country", null, r17, a0.f.b(-1487177547, new C0631t1(r152, r18, (S.X) T3.A.H(r110, null, (B5.a) r32, r19, 0, 6), 0), r19), r19, ((r122 << 3) & 896) | 3078, 2);
    L32:
        C0481l0 r111 = r19.s();
        if (r111 == null) goto L36;
        r111.f6460d = new B(r16, r17, r18, r20);
        return;
    L36:
        return;
    L30:
        r32 = new I0(r16, 1);
        r19.c0(r32);
        goto L31
    L26:
        r25 = false;
        goto L27
    L17:
        if (r19.z() == false) goto L20;
        r19.N();
        goto L32
    L13:
        r23 = 128;
        goto L14
    L9:
        r22 = 16;
        goto L10
    L5:
        r12 = 2;
        goto L6
    }

    public static final void b(final O1 r15, final String r16, final B5.c r17, final B5.a r18, final B5.a r19, final B5.a r20, C0488p r21, final int r22) {
        kotlin.jvm.internal.l.g(r16, "number");
        kotlin.jvm.internal.l.g(r17, "change");
        kotlin.jvm.internal.l.g(r18, "choose");
        kotlin.jvm.internal.l.g(r19, "share");
        kotlin.jvm.internal.l.g(r20, "check");
        r21.U(405387622);
        if (r21.f(r15) == false) goto L5;
        int r02 = 4;
    L6:
        int r03 = r22 | r02;
        if (r21.f(r16) == false) goto L9;
        int r12 = 32;
    L10:
        int r04 = r03 | r12;
        if (r21.h(r17) == false) goto L13;
        int r13 = 256;
    L14:
        int r05 = r04 | r13;
        if (r21.h(r18) == false) goto L17;
        int r14 = 2048;
    L18:
        int r06 = r05 | r14;
        if (r21.h(r19) == false) goto L21;
        int r110 = 16384;
    L22:
        int r07 = r06 | r110;
        if (r21.h(r20) == false) goto L25;
        int r111 = 131072;
    L27:
        if (((r07 | r111) & 74899) == 74898) goto L29;
    L32:
        G2.g("Phone Tracker", null, null, a0.f.b(1883352422, new C0599l0(r18, r16, r17, r15, r20, r19), r21), r21, 3078, 6);
    L33:
        C0481l0 r122 = r21.s();
        if (r122 == null) goto L37;
        r122.f6460d = new C0627s1(r15, r16, r17, r18, r19, r20, r22);
        return;
    L37:
        return;
    L29:
        if (r21.z() == false) goto L32;
        r21.N();
        goto L33
    L25:
        r111 = 65536;
        goto L27
    L21:
        r110 = 8192;
        goto L22
    L17:
        r14 = 1024;
        goto L18
    L13:
        r13 = 128;
        goto L14
    L9:
        r12 = 16;
        goto L10
    L5:
        r02 = 2;
        goto L6
    }
}
