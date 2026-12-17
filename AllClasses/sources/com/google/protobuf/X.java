package com.google.protobuf;

import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class X {

    /* renamed from: b, reason: collision with root package name */
    public static final A f10780b = null;

    /* renamed from: a, reason: collision with root package name */
    public final Object f10781a;

    static {
        f10780b = new A(1);
    }

    public X(r r22) {
        K.a(r22, "output");
        this.f10781a = r22;
        r22.f10871c = this;
    }

    public void a(AbstractC0911k r6) {
        if (r6.o() == false) goto L30;
        int r02 = Arrays.binarySearch(C0925r0.f10872n, r6.size());
        if (r02 >= 0) goto L7;
        r02 = (-(r02 + 1)) - 1;
    L7:
        int r12 = C0925r0.x(r02 + 1);
        ArrayDeque r22 = (ArrayDeque) this.f10781a;
        if (r22.isEmpty() == false) goto L10;
    L28:
        r22.push(r6);
        return;
    L10:
        if (((AbstractC0911k) r22.peek()).size() >= r12) goto L28;
        int r03 = C0925r0.x(r02);
        AbstractC0911k r13 = (AbstractC0911k) r22.pop();
    L14:
        if (r22.isEmpty() == true) goto L18;
        if (((AbstractC0911k) r22.peek()).size() >= r03) goto L18;
        r13 = new C0925r0((AbstractC0911k) r22.pop(), r13);
    L18:
        C0925r0 r04 = new C0925r0(r13, r6);
    L20:
        if (r22.isEmpty() == true) goto L27;
        int r62 = Arrays.binarySearch(C0925r0.f10872n, r04.f10873d);
        if (r62 >= 0) goto L25;
        r62 = (-(r62 + 1)) - 1;
    L25:
        if (((AbstractC0911k) r22.peek()).size() >= C0925r0.x(r62 + 1)) goto L27;
        r04 = new C0925r0((AbstractC0911k) r22.pop(), r04);
    L27:
        r22.push(r04);
        return;
    L30:
        if ((r6 instanceof C0925r0) == false) goto L34;
        C0925r0 r63 = (C0925r0) r6;
        a(r63.f10874e);
        a(r63.f10875f);
        return;
    L34:
        throw new IllegalArgumentException("Has a new type of ByteString been created? Found " + r6.getClass());
    }

    public void b(int r22, boolean r32) {
        ((r) this.f10781a).w0(r22, r32);
    }

    public void c(int r22, AbstractC0911k r32) {
        ((r) this.f10781a).y0(r22, r32);
    }

    public void d(double r22, int r42) {
        r r02 = (r) this.f10781a;
        r02.getClass();
        r02.C0(r42, Double.doubleToRawLongBits(r22));
    }

    public void e(int r22, int r32) {
        ((r) this.f10781a).E0(r22, r32);
    }

    public void f(int r22, int r32) {
        ((r) this.f10781a).A0(r22, r32);
    }

    public void g(int r22, long r32) {
        ((r) this.f10781a).C0(r22, r32);
    }

    public void h(int r22, float r32) {
        r r02 = (r) this.f10781a;
        r02.getClass();
        r02.A0(r22, Float.floatToRawIntBits(r32));
    }

    public void i(int r32, Object r42, InterfaceC0927s0 r52) {
        r r02 = (r) this.f10781a;
        r02.K0(r32, 3);
        r52.g((AbstractC0891a) r42, r02.f10871c);
        r02.K0(r32, 4);
    }

    public void j(int r22, int r32) {
        ((r) this.f10781a).E0(r22, r32);
    }

    public void k(int r22, long r32) {
        ((r) this.f10781a).N0(r22, r32);
    }

    public void l(int r22, Object r32, InterfaceC0927s0 r42) {
        ((r) this.f10781a).G0(r22, (AbstractC0891a) r32, r42);
    }

    public void m(int r22, int r32) {
        ((r) this.f10781a).A0(r22, r32);
    }

    public void n(int r22, long r32) {
        ((r) this.f10781a).C0(r22, r32);
    }

    public void o(int r22, int r32) {
        int r02 = r32 << 1;
        int r33 = (r32 >> 31) ^ r02;
        ((r) this.f10781a).L0(r22, r33);
    }

    public void p(int r42, long r52) {
        long r02 = r52 << 1;
        long r53 = (r52 >> 63) ^ r02;
        ((r) this.f10781a).N0(r42, r53);
    }

    public void q(int r22, int r32) {
        ((r) this.f10781a).L0(r22, r32);
    }

    public void r(int r22, long r32) {
        ((r) this.f10781a).N0(r22, r32);
    }

    public X(int r52) {
        switch(r52) {
            case 2: goto L10;
            default: goto L12;
        };
    L10:
        this.f10781a = new ArrayDeque();
        return;
    L12:
        InterfaceC0898d0 r12 = (InterfaceC0898d0) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);     // Catch: Exception -> L7
    L8:
        InterfaceC0898d0[] r22 = {A.f10705b, r12};
        W r53 = new W();
        r53.f10779a = r22;
        Charset r02 = K.f10723a;
        this.f10781a = r53;
        return;
    L7:
        r12 = f10780b;
        goto L8
    }
}
