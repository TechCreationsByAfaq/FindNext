package androidx.compose.foundation.gestures;

import C.U;
import K2.h;
import e0.InterfaceC1006q;
import k0.C1243c;
import kotlin.jvm.internal.u;
import t5.EnumC1740a;
import u5.AbstractC1783c;
import v.f0;
import v.m0;
import x.C1868a0;
import x.C1903s0;
import x.EnumC1865P;
import x.InterfaceC1873d;
import x.InterfaceC1890l0;
import x.W;
import x.X;
import x.Y;
import x.Z;
import z.j;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final X f8962a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final W f8963b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final Y f8964c = null;

    static {
        f8962a = new X();
        f8963b = new W();
        f8964c = new Y();
    }

    public static final Object a(C1903s0 r11, long r12, AbstractC1783c r14) {
        if ((r14 instanceof Z) == false) goto L7;
        Z r02 = (Z) r14;
        int r13 = r02.f16509d;
        if ((r13 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f16509d = r13 - Integer.MIN_VALUE;
    L8:
        Object r142 = r02.f16508c;
        EnumC1740a r15 = EnumC1740a.f15587a;
        int r22 = r02.f16509d;
        if (r22 == 0) goto L14;
        if (r22 != 1) goto L13;
        u r112 = r02.f16507b;
        C1903s0 r122 = r02.f16506a;
        h.R(r142);
        u r143 = r112;
        r11 = r122;
    L18:
        return new C1243c(r11.g(r143.f12978a));
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        h.R(r142);
        r143 = new u();
        f0 r23 = f0.f16000a;
        C1868a0 r10 = new C1868a0(r11, r12, r143, null);
        r02.f16506a = r11;
        r02.f16507b = r143;
        r02.f16509d = 1;
        if (r11.e(r23, r10, r02) != r15) goto L18;
        return r15;
    L7:
        r02 = new Z(r14);
        goto L8
    }

    public static final InterfaceC1006q b(InterfaceC1006q r10, InterfaceC1890l0 r11, EnumC1865P r12, m0 r13, boolean r14, boolean r15, U r16, j r17, InterfaceC1873d r18) {
        return r10.e(new ScrollableElement(r16, r13, r18, r12, r11, r17, r14, r15));
    }
}
