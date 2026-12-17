package A;

import D0.C0126h;
import D0.C0127i;
import D0.C0128j;
import D0.InterfaceC0129k;
import S.C0464d;
import S.C0481l0;
import S.C0488p;
import S.InterfaceC0473h0;
import e0.AbstractC0990a;
import e0.C0991b;
import e0.C0998i;
import e0.InterfaceC0993d;
import e0.InterfaceC1006q;
import java.util.HashMap;

/* renamed from: A.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0019m {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f158a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f159b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final C0018l f160c = null;

    static {
        f158a = c(true);
        f159b = c(false);
        f160c = C0018l.f154b;
    }

    public static final void a(InterfaceC1006q r52, C0488p r6, int r7) {
        r6.U(-211209833);
        if (r6.f(r52) == false) goto L5;
        int r02 = 4;
    L7:
        if (((r02 | r7) & 3) == 2) goto L9;
    L12:
        int r03 = r6.f6496P;
        InterfaceC1006q r12 = AbstractC0990a.d(r6, r52);
        InterfaceC0473h0 r22 = r6.m();
        InterfaceC0129k.g.getClass();
        C0127i r32 = C0128j.f1283b;
        r6.W();
        if (r6.f6495O == false) goto L15;
        r6.l(r32);
    L16:
        C0464d.T(C0128j.f1287f, r6, f160c);
        C0464d.T(C0128j.f1286e, r6, r22);
        C0464d.T(C0128j.f1285d, r6, r12);
        C0126h r13 = C0128j.g;
        if (r6.f6495O == false) goto L19;
    L20:
        f5.f.w(r03, r6, r03, r13);
    L21:
        r6.p(true);
    L22:
        C0481l0 r62 = r6.s();
        if (r62 == null) goto L26;
        r62.f6460d = new C0016j(r52, r7, 0);
        return;
    L26:
        return;
    L19:
        if (kotlin.jvm.internal.l.c(r6.I(), Integer.valueOf(r03)) == true) goto L21;
    L15:
        r6.f0();
        goto L16
    L9:
        if (r6.z() == false) goto L12;
        r6.N();
        goto L22
    L5:
        r02 = 2;
        goto L7
    }

    public static final void b(B0.N r6, B0.O r7, B0.E r8, Y0.k r9, int r10, int r11, InterfaceC0993d r12) {
        Object r82 = r8.j();
        if ((r82 instanceof C0015i) == false) goto L5;
        C0015i r83 = (C0015i) r82;
    L6:
        if (r83 == null) goto L11;
        C0998i r84 = r83.f140s;
        if (r84 == null) goto L11;
        InterfaceC0993d r02 = r84;
    L12:
        B0.N.e(r6, r7, r02.a(I2.b.g(r7.f423a, r7.f424b), I2.b.g(r10, r11), r9));
        return;
    L11:
        r02 = r12;
        goto L12
    L5:
        r83 = null;
        goto L6
    }

    public static final HashMap c(boolean r22) {
        HashMap r02 = new HashMap(9);
        d(r02, r22, C0991b.f11140a);
        d(r02, r22, C0991b.f11141b);
        d(r02, r22, C0991b.f11142c);
        d(r02, r22, C0991b.f11143d);
        d(r02, r22, C0991b.f11144e);
        d(r02, r22, C0991b.f11145f);
        d(r02, r22, C0991b.f11146l);
        d(r02, r22, C0991b.f11147m);
        d(r02, r22, C0991b.f11148n);
        return r02;
    }

    public static final void d(HashMap r12, boolean r22, C0998i r32) {
        r12.put(r32, new C0022p(r32, r22));
    }

    public static final B0.F e(InterfaceC0993d r12, boolean r22) {
        if (r22 == false) goto L4;
        HashMap r02 = f158a;
    L5:
        B0.F r03 = (B0.F) r02.get(r12);
        if (r03 == null) goto L8;
        return r03;
    L8:
        return new C0022p(r12, r22);
    L4:
        r02 = f159b;
        goto L5
    }
}
