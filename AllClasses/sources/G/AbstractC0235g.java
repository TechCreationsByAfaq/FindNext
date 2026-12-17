package G;

import A.AbstractC0005b;
import B.C0045n;
import K.InterfaceC0271l;
import S.C0480l;
import S.C0481l0;
import S.C0488p;
import e0.AbstractC0990a;
import e0.C0991b;
import e0.C1003n;
import e0.InterfaceC1006q;

/* renamed from: G.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0235g {

    /* renamed from: a, reason: collision with root package name */
    public static final float f2469a = 0.0f;

    /* renamed from: b, reason: collision with root package name */
    public static final float f2470b = 0.0f;

    static {
        float r02 = 25;
        f2469a = r02;
        f2470b = (r02 * 2.0f) / 2.4142137f;
    }

    public static final void a(InterfaceC0271l r9, InterfaceC1006q r10, long r11, C0488p r13, int r14) {
        r13.U(1776202187);
        if (r13.f(r9) == false) goto L5;
        int r02 = 4;
    L6:
        int r03 = r02 | r14;
        if (r13.f(r10) == false) goto L9;
        int r22 = 32;
    L10:
        int r04 = (r03 | r22) | 128;
        if ((r04 & 147) == 146) goto L13;
    L17:
        r13.P();
        if ((r14 & 1) != 0) goto L20;
    L23:
        int r05 = r04 & (-897);
        r11 = 9205357640488583168L;
    L24:
        r13.q();
        int r06 = r05 & 14;
        if (r06 == 4) goto L27;
        boolean r12 = false;
    L28:
        Object r32 = r13.I();
        if (r12 == false) goto L31;
    L32:
        r32 = new C0045n(r9, 12);
        r13.c0(r32);
    L33:
        T3.A.b(r9, C0991b.f11141b, a0.f.b(-1653527038, new C0227a(K0.k.a(r10, false, (B5.c) r32), 0, r11), r13), r13, r06 | 432);
    L16:
        long r6 = r11;
        C0481l0 r112 = r13.s();
        if (r112 == null) goto L38;
        r112.f6460d = new C0229b(r9, r10, r6, r14);
        return;
    L38:
        return;
    L31:
        if (r32 != C0480l.f6456a) goto L33;
    L27:
        r12 = true;
        goto L28
    L20:
        if (r13.x() == true) goto L23;
        r13.N();
        r05 = r04 & (-897);
        goto L24
    L13:
        if (r13.z() == false) goto L17;
        r13.N();
        goto L16
    L9:
        r22 = 16;
        goto L10
    L5:
        r02 = 2;
        goto L6
    }

    public static final void b(InterfaceC1006q r32, C0488p r42, int r52, int r6) {
        r42.U(694251107);
        int r02 = r6 & 1;
        if (r02 == 0) goto L6;
        int r22 = r52 | 6;
    L14:
        if ((r22 & 3) == 2) goto L16;
    L19:
        if (r02 == 0) goto L21;
        r32 = C1003n.f11167a;
    L21:
        AbstractC0005b.b(r42, AbstractC0990a.b(androidx.compose.foundation.layout.c.j(r32, f2470b, f2469a), C0234f.f2468a));
    L22:
        C0481l0 r43 = r42.s();
        if (r43 == null) goto L26;
        r43.f6460d = new C0231c(r32, r52, r6);
        return;
    L26:
        return;
    L16:
        if (r42.z() == false) goto L19;
        r42.N();
        goto L22
    L6:
        if ((r52 & 6) == 0) goto L8;
        r22 = r52;
        goto L14
    L8:
        if (r42.f(r32) == false) goto L10;
        int r23 = 4;
    L11:
        r22 = r23 | r52;
        goto L14
    L10:
        r23 = 2;
        goto L11
    }
}
