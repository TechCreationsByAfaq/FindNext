package x;

import D0.AbstractC0124f;
import i0.C1180c;
import k0.C1243c;
import o5.C1514n;
import t5.EnumC1740a;
import u5.AbstractC1783c;

/* renamed from: x.s0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1903s0 {

    /* renamed from: a, reason: collision with root package name */
    public InterfaceC1890l0 f16642a;

    /* renamed from: b, reason: collision with root package name */
    public v.m0 f16643b;

    /* renamed from: c, reason: collision with root package name */
    public InterfaceC1862M f16644c;

    /* renamed from: d, reason: collision with root package name */
    public EnumC1865P f16645d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f16646e;

    /* renamed from: f, reason: collision with root package name */
    public w0.d f16647f;
    public int g;

    /* renamed from: h, reason: collision with root package name */
    public U f16648h;

    /* renamed from: i, reason: collision with root package name */
    public final C1898p0 f16649i;
    public final C1180c j;

    public C1903s0(InterfaceC1890l0 r12, v.m0 r22, InterfaceC1862M r32, EnumC1865P r42, boolean r52, w0.d r6) {
        this.f16642a = r12;
        this.f16643b = r22;
        this.f16644c = r32;
        this.f16645d = r42;
        this.f16646e = r52;
        this.f16647f = r6;
        this.g = 1;
        this.f16648h = androidx.compose.foundation.gestures.a.f8962a;
        this.f16649i = new C1898p0(this);
        this.j = new C1180c(this, 13);
    }

    public static final long a(C1903s0 r15, U r16, long r17, int r19) {
        w0.g r32 = r15.f16647f.f16321a;
        w0.g r42 = null;
        if (r32 != null) goto L5;
    L7:
        w0.g r33 = null;
    L8:
        long r52 = 0;
        if (r33 == null) goto L11;
        long r13 = r33.Y(r19, r17);
    L12:
        long r12 = C1243c.h(r17, r13);
        if (r15.f16645d != EnumC1865P.f16472b) goto L16;
        int r34 = 1;
    L17:
        long r11 = r15.d(r15.g(r16.a(r15.f(r15.d(C1243c.a(r12, 0.0f, r34))))));
        long r14 = C1243c.h(r12, r11);
        w0.g r02 = r15.f16647f.f16321a;
        if (r02 != null) goto L20;
    L22:
        w0.g r7 = r42;
        if (r7 == null) goto L25;
        long r35 = r11;
        r52 = r7.C(r19, r11, r14);
    L27:
        return C1243c.i(C1243c.i(r13, r35), r52);
    L25:
        r35 = r11;
        goto L27
    L20:
        if (r02.f11180r == false) goto L22;
        r42 = (w0.g) AbstractC0124f.k(r02);
        goto L22
    L16:
        r34 = 2;
        goto L17
    L11:
        r13 = 0;
        goto L12
    L5:
        if (r32.f11180r == false) goto L7;
        r33 = (w0.g) AbstractC0124f.k(r32);
        goto L8
    }

    public final Object b(long r12, AbstractC1783c r14) {
        if ((r14 instanceof C1892m0) == false) goto L7;
        C1892m0 r02 = (C1892m0) r14;
        int r13 = r02.f16608d;
        if ((r13 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f16608d = r13 - Integer.MIN_VALUE;
    L8:
        Object r142 = r02.f16606b;
        Object r15 = EnumC1740a.f15587a;
        int r22 = r02.f16608d;
        if (r22 == 0) goto L14;
        if (r22 != 1) goto L13;
        kotlin.jvm.internal.w r122 = r02.f16605a;
        K2.h.R(r142);
    L19:
        return new Y0.o(r122.f12980a);
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        K2.h.R(r142);
        kotlin.jvm.internal.w r143 = new kotlin.jvm.internal.w();
        r143.f12980a = r12;
        v.f0 r23 = v.f0.f16000a;
        B5.e r10 = new C1896o0(this, r143, r12, null);
        r02.f16605a = r143;
        r02.f16608d = 1;
        if (e(r23, r10, r02) != r15) goto L17;
        return r15;
    L17:
        r122 = r143;
    L7:
        r02 = new C1892m0(this, r14);
        goto L8
    }

    public final float c(float r22) {
        if (this.f16646e == true) goto L5;
        return r22;
    L5:
        return r22 * (-1);
    }

    public final long d(long r22) {
        if (this.f16646e == true) goto L5;
        return r22;
    L5:
        return C1243c.j(-1.0f, r22);
    }

    public final Object e(v.f0 r42, B5.e r52, AbstractC1783c r6) {
        Object r43 = this.f16642a.e(r42, new C1901r0(this, r52, null), r6);
        if (r43 != EnumC1740a.f15587a) goto L6;
        return r43;
    L6:
        return C1514n.f14137a;
    }

    public final float f(long r32) {
        if (this.f16645d != EnumC1865P.f16472b) goto L6;
        return C1243c.d(r32);
    L6:
        return C1243c.e(r32);
    }

    public final long g(float r42) {
        if (r42 != 0.0f) goto L6;
        return 0;
    L6:
        if (this.f16645d != EnumC1865P.f16472b) goto L9;
        return I2.b.j(r42, 0.0f);
    L9:
        return I2.b.j(0.0f, r42);
    }
}
