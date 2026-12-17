package P;

import A.C0023q;
import S.C0464d;
import S.C0479k0;
import S.C0480l;
import S.C0481l0;
import S.C0488p;
import l0.C1292u;

/* renamed from: P.b0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0398b0 {
    static {
        new S.P(H.f4876l);
    }

    public static final void a(G r16, M0 r17, w1 r18, a0.a r19, C0488p r20, int r21) {
        r20.U(-2127166334);
        if ((r21 & 6) == 0) goto L5;
        int r9 = r21;
    L11:
        if ((r21 & 48) != 0) goto L14;
        r9 = r9 | 16;
    L14:
        if ((r21 & 384) != 0) goto L17;
        r9 = r9 | 128;
    L17:
        if ((r21 & 3072) != 0) goto L24;
        if (r20.h(r19) == false) goto L21;
        int r10 = 2048;
    L22:
        r9 = r9 | r10;
        goto L24
    L21:
        r10 = 1024;
    L24:
        if ((r9 & 1171) == 1170) goto L26;
    L29:
        r20.P();
        if ((r21 & 1) != 0) goto L32;
    L35:
        M0 r92 = (M0) r20.k(N0.f4929a);
        w1 r102 = (w1) r20.k(x1.f5513a);
    L36:
        r20.q();
        v.V r11 = F0.a(false, 0.0f, r20, 0, 7);
        long r12 = r16.f4844a;
        boolean r14 = r20.e(r12);
        Object r15 = r20.I();
        if (r14 == false) goto L39;
    L40:
        r15 = new K.W(r12, C1292u.b(0.4f, r12));
        r20.c0(r15);
    L41:
        C0464d.b(new C0479k0[]{I.f4895a.a(r16), androidx.compose.foundation.e.f8953a.a(r11), O.z.f4453a.a(J.f4900a), N0.f4929a.a(r92), K.X.f3235a.a((K.W) r15), x1.f5513a.a(r102)}, a0.f.b(-1066563262, new C0023q(r102, r19, 11), r20), r20, 56);
        M0 r22 = r92;
        w1 r32 = r102;
    L42:
        C0481l0 r7 = r20.s();
        if (r7 == null) goto L46;
        r7.f6460d = new C0407g(r16, r22, r32, r19, r21, 1);
        return;
    L46:
        return;
    L39:
        if (r15 != C0480l.f6456a) goto L41;
    L32:
        if (r20.x() == true) goto L35;
        r20.N();
        r92 = r17;
        r102 = r18;
        goto L36
    L26:
        if (r20.z() == false) goto L29;
        r20.N();
        r22 = r17;
        r32 = r18;
        goto L42
    L5:
        if (r20.f(r16) == false) goto L7;
        int r93 = 4;
    L8:
        r9 = r93 | r21;
        goto L11
    L7:
        r93 = 2;
        goto L8
    }
}
