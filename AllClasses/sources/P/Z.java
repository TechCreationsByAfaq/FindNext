package P;

import A.AbstractC0019m;
import B0.C0059i;
import S.C0480l;
import S.C0481l0;
import S.C0488p;
import android.graphics.ColorFilter;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import e0.C1003n;
import e0.InterfaceC1006q;
import k0.C1246f;
import l0.C1284l;
import l0.C1285m;
import l0.C1292u;
import r0.AbstractC1624b;
import r0.C1621I;
import r0.C1628f;

/* loaded from: classes.dex */
public abstract class Z {

    /* renamed from: a, reason: collision with root package name */
    public static final InterfaceC1006q f5014a = null;

    static {
        f5014a = androidx.compose.foundation.layout.c.i(C1003n.f11167a, R.h.f6084a);
    }

    public static final void a(C1628f r14, String r15, InterfaceC1006q r16, long r17, C0488p r19, int r20, int r21) {
        r19.U(-126890956);
        if ((r20 & 6) == 0) goto L5;
        int r22 = r20;
    L11:
        if ((r20 & 48) == 0) goto L13;
    L17:
        int r32 = r21 & 4;
        if (r32 == 0) goto L22;
        r22 = r22 | 384;
    L20:
        InterfaceC1006q r42 = r16;
    L29:
        if ((r20 & 3072) == 0) goto L31;
        long r52 = r17;
    L40:
        if ((r22 & 1171) == 1170) goto L42;
    L45:
        r19.P();
        if ((r20 & 1) != 0) goto L48;
    L55:
        if (r32 == 0) goto L57;
        InterfaceC1006q r33 = C1003n.f11167a;
    L59:
        if ((r21 & 8) == 0) goto L61;
        r22 = r22 & (-7169);
        InterfaceC1006q r11 = r33;
        long r12 = ((C1292u) r19.k(M.f4922a)).f13072a;
    L62:
        r19.q();
        int r8 = (((r22 & 112) | 8) | (r22 & 896)) | (r22 & 7168);
        b(AbstractC1624b.c(r14, r19), r15, r11, r12, r19, r8);
        InterfaceC1006q r34 = r11;
        long r43 = r12;
    L63:
        C0481l0 r82 = r19.s();
        if (r82 == null) goto L67;
        r82.f6460d = new X(r14, r15, r34, r43, r20, r21);
        return;
    L67:
        return;
    L61:
        r11 = r33;
    L54:
        r12 = r52;
        goto L62
    L57:
        r33 = r42;
        goto L59
    L48:
        if (r19.x() == true) goto L55;
        r19.N();
        if ((r21 & 8) == 0) goto L53;
        r22 = r22 & (-7169);
    L53:
        r11 = r42;
        goto L54
    L42:
        if (r19.z() == false) goto L45;
        r19.N();
        r34 = r42;
        r43 = r52;
        goto L63
    L31:
        if ((r21 & 8) != 0) goto L35;
        r52 = r17;
        if (r19.e(r52) == false) goto L36;
        int r7 = 2048;
    L37:
        r22 = r22 | r7;
    L36:
        r7 = 1024;
        goto L37
    L35:
        r52 = r17;
        goto L36
    L22:
        if ((r20 & 384) != 0) goto L20;
        r42 = r16;
        if (r19.f(r42) == false) goto L26;
        int r53 = 256;
    L27:
        r22 = r22 | r53;
        goto L29
    L26:
        r53 = 128;
        goto L27
    L13:
        if (r19.f(r15) == false) goto L15;
        int r35 = 32;
    L16:
        r22 = r22 | r35;
        goto L17
    L15:
        r35 = 16;
        goto L16
    L5:
        if (r19.f(r14) == false) goto L7;
        int r23 = 4;
    L8:
        r22 = r23 | r20;
        goto L11
    L7:
        r23 = 2;
        goto L8
    }

    public static final void b(C1621I r17, String r18, InterfaceC1006q r19, long r20, C0488p r22, int r23) {
        r22.U(-2142239481);
        if ((r23 & 6) == 0) goto L5;
        int r7 = r23;
    L11:
        if ((r23 & 48) != 0) goto L18;
        if (r22.f(r18) == false) goto L15;
        int r8 = 32;
    L16:
        r7 = r7 | r8;
        goto L18
    L15:
        r8 = 16;
    L18:
        if ((r23 & 384) != 0) goto L25;
        if (r22.f(r19) == false) goto L22;
        int r82 = 256;
    L23:
        r7 = r7 | r82;
        goto L25
    L22:
        r82 = 128;
    L25:
        if ((r23 & 3072) != 0) goto L32;
        if (r22.e(r20) == false) goto L29;
        int r83 = 2048;
    L30:
        r7 = r7 | r83;
        goto L32
    L29:
        r83 = 1024;
    L32:
        if ((r7 & 1171) == 1170) goto L34;
    L37:
        r22.P();
        int r84 = r23 & 1;
        InterfaceC1006q r11 = C1003n.f11167a;
        if (r84 != 0) goto L40;
    L43:
        r22.q();
        if (((r7 & 7168) ^ 3072) <= 2048) goto L48;
        if (r22.e(r20) == false) goto L48;
    L49:
        boolean r85 = true;
    L51:
        Object r10 = r22.I();
        S.Q r13 = C0480l.f6456a;
        if (r85 == true) goto L55;
        if (r10 == r13) goto L55;
    L64:
        C1284l r12 = (C1284l) r10;
        r22.T(-2144891392);
        if (r18 != null) goto L67;
        boolean r86 = false;
        InterfaceC1006q r14 = r11;
    L76:
        r22.p(r86);
        if (C1246f.a(r17.d(), 9205357640488583168L) == true) goto L82;
        long r72 = r17.d();
        if (Float.isInfinite(C1246f.d(r72)) == true) goto L81;
    L83:
        AbstractC0019m.a(androidx.compose.ui.draw.a.d(r19.e(r11), r17, null, C0059i.f462b, 0.0f, r12, 22).e(r14), r22, 0);
    L84:
        C0481l0 r73 = r22.s();
        if (r73 == null) goto L88;
        r73.f6460d = new Y(r17, r18, r19, r20, r23);
        return;
    L88:
        return;
    L81:
        if (Float.isInfinite(C1246f.b(r72)) == false) goto L83;
    L82:
        r11 = f5014a;
        goto L83
    L67:
        if ((r7 & 112) != 32) goto L69;
        boolean r16 = true;
    L70:
        Object r74 = r22.I();
        if (r16 == true) goto L73;
        if (r74 == r13) goto L73;
    L74:
        r86 = false;
        r14 = K0.k.a(r11, false, (B5.c) r74);
    L73:
        r74 = new K0.l(r18, 2);
        r22.c0(r74);
        goto L74
    L69:
        r16 = false;
    L55:
        if (C1292u.c(r20, C1292u.g) == false) goto L59;
        C1284l r87 = null;
    L57:
        r10 = r87;
        r22.c0(r10);
        goto L64
    L59:
        if (Build.VERSION.SDK_INT < 29) goto L61;
        ColorFilter r102 = C1285m.f13058a.a(r20, 5);
    L62:
        r87 = new C1284l(r20, 5, r102);
        goto L57
    L61:
        r102 = new PorterDuffColorFilter(l0.M.D(r20), l0.M.G(5));
    L48:
        if ((r7 & 3072) == 2048) goto L49;
        r85 = false;
        goto L51
    L40:
        if (r22.x() == true) goto L43;
        r22.N();
        goto L43
    L34:
        if (r22.z() == false) goto L37;
        r22.N();
        goto L84
    L5:
        if (r22.h(r17) == false) goto L7;
        int r75 = 4;
    L8:
        r7 = r75 | r23;
        goto L11
    L7:
        r75 = 2;
        goto L8
    }
}
