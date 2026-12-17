package x;

import B0.InterfaceC0066p;
import D0.AbstractC0124f;
import D0.InterfaceC0130l;
import D0.InterfaceC0141x;
import a.AbstractC0552a;
import e0.AbstractC1005p;
import k0.C1243c;
import k0.C1244d;
import k0.C1246f;

/* renamed from: x.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1887k extends AbstractC1005p implements InterfaceC0141x, InterfaceC0130l {

    /* renamed from: A, reason: collision with root package name */
    public long f16568A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f16569B;

    /* renamed from: s, reason: collision with root package name */
    public EnumC1865P f16570s;

    /* renamed from: t, reason: collision with root package name */
    public final C1903s0 f16571t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f16572u;

    /* renamed from: v, reason: collision with root package name */
    public InterfaceC1873d f16573v;

    /* renamed from: w, reason: collision with root package name */
    public final C.y f16574w;

    /* renamed from: x, reason: collision with root package name */
    public InterfaceC0066p f16575x;

    /* renamed from: y, reason: collision with root package name */
    public C1244d f16576y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f16577z;

    public C1887k(EnumC1865P r12, C1903s0 r22, boolean r32, InterfaceC1873d r42) {
        this.f16570s = r12;
        this.f16571t = r22;
        this.f16572u = r32;
        this.f16573v = r42;
        this.f16574w = new C.y(24);
        this.f16568A = 0;
    }

    public static final float u0(C1887k r12, InterfaceC1873d r13) {
        if (Y0.j.a(r12.f16568A, 0) == true) goto L45;
        U.d r02 = (U.d) r12.f16574w.f877b;
        int r22 = r02.f6956c;
        C1244d r42 = null;
        if (r22 <= 0) goto L24;
        int r23 = r22 - 1;
        Object[] r03 = r02.f6954a;
        C1244d r52 = null;
    L8:
        C1244d r6 = (C1244d) ((C1881h) r03[r23]).f16545a.invoke();
        if (r6 == null) goto L21;
        long r7 = AbstractC0552a.r(r6.c(), r6.b());
        long r9 = I2.b.V(r12.f16568A);
        int r11 = r12.f16570s.ordinal();
        if (r11 == 0) goto L16;
        if (r11 != 1) goto L15;
        int r72 = Float.compare(C1246f.d(r7), C1246f.d(r9));
    L17:
        if (r72 > 0) goto L19;
        r52 = r6;
        goto L21
    L19:
        if (r52 != null) goto L25;
        r52 = r6;
    L25:
        if (r52 == null) goto L27;
    L32:
        long r04 = I2.b.V(r12.f16568A);
        int r122 = r12.f16570s.ordinal();
        if (r122 == 0) goto L39;
        if (r122 != 1) goto L38;
        float r123 = r52.f12877c;
        float r24 = r52.f12875a;
        float r124 = r13.a(r24, r123 - r24, C1246f.d(r04));
    L40:
        return r124;
    L38:
        throw new I0.f();
    L39:
        float r125 = r52.f12878d;
        float r25 = r52.f12876b;
        r124 = r13.a(r25, r125 - r25, C1246f.b(r04));
        goto L40
    L27:
        if (r12.f16577z == false) goto L29;
        r42 = r12.v0();
    L29:
        if (r42 == null) goto L46;
        r52 = r42;
        goto L32
    L46:
        return 0.0f;
    L15:
        throw new I0.f();
    L16:
        r72 = Float.compare(C1246f.b(r7), C1246f.b(r9));
    L21:
        r23 = r23 - 1;
        if (r23 >= 0) goto L8;
    L24:
        r52 = null;
        goto L25
    L45:
        return 0.0f;
    }

    @Override // D0.InterfaceC0141x
    public final /* synthetic */ void d0(InterfaceC0066p r12) {
    }

    @Override // e0.AbstractC1005p
    public final boolean j0() {
        return false;
    }

    @Override // D0.InterfaceC0141x
    public final void p(long r9) {
        long r02 = this.f16568A;
        this.f16568A = r9;
        int r22 = this.f16570s.ordinal();
        if (r22 == 0) goto L8;
        if (r22 != 1) goto L7;
        int r23 = kotlin.jvm.internal.l.h((int) (r9 >> 32), (int) (r02 >> 32));
    L9:
        if (r23 < 0) goto L11;
        return;
    L11:
        C1244d r24 = v0();
        if (r24 == null) goto L27;
        C1244d r42 = this.f16576y;
        if (r42 != null) goto L17;
        r42 = r24;
    L17:
        if (this.f16569B == false) goto L19;
    L25:
        this.f16576y = r24;
        return;
    L19:
        if (this.f16577z == true) goto L25;
        if (w0(r42, r02) == false) goto L25;
        if (w0(r24, r9) == true) goto L25;
        this.f16577z = true;
        x0();
        goto L25
    L27:
        return;
    L7:
        throw new I0.f();
    L8:
        r23 = kotlin.jvm.internal.l.h((int) (r9 & 4294967295L), (int) (4294967295L & r02));
        goto L9
    }

    public final C1244d v0() {
        if (this.f11180r == true) goto L5;
        return null;
    L5:
        D0.d0 r02 = AbstractC0124f.u(this);
        InterfaceC0066p r22 = this.f16575x;
        if (r22 != null) goto L8;
    L15:
        return null;
    L8:
        if (r22.E() == true) goto L11;
        r22 = null;
    L11:
        if (r22 == null) goto L15;
        return r02.m(r22, false);
    }

    public final boolean w0(C1244d r22, long r32) {
        long r23 = y0(r22, r32);
        if (Math.abs(C1243c.d(r23)) <= 0.5f) goto L5;
    L7:
        return false;
    L5:
        if (Math.abs(C1243c.e(r23)) > 0.5f) goto L7;
        return true;
    }

    public final void x0() {
        InterfaceC1873d r02 = this.f16573v;
        if (r02 != null) goto L6;
        r02 = (InterfaceC1873d) AbstractC0124f.i(this, AbstractC1879g.f16541a);
    L6:
        if (this.f16569B == true) goto L10;
        S0 r12 = new S0(r02.b());
        L5.D r22 = i0();
        L5.E r32 = L5.E.f3536a;
        L5.F.x(r22, null, new C1885j(this, r12, r02, null), 1);
        return;
    L10:
        throw new IllegalStateException("launchAnimation called when previous animation was running");
    }

    public final long y0(C1244d r42, long r52) {
        long r53 = I2.b.V(r52);
        int r02 = this.f16570s.ordinal();
        if (r02 != 0) goto L5;
        InterfaceC1873d r03 = this.f16573v;
        if (r03 != null) goto L15;
        r03 = (InterfaceC1873d) AbstractC0124f.i(this, AbstractC1879g.f16541a);
    L15:
        float r22 = r42.f12878d;
        float r43 = r42.f12876b;
        return I2.b.j(0.0f, r03.a(r43, r22 - r43, C1246f.b(r53)));
    L5:
        if (r02 != 1) goto L11;
        InterfaceC1873d r04 = this.f16573v;
        if (r04 != null) goto L9;
        r04 = (InterfaceC1873d) AbstractC0124f.i(this, AbstractC1879g.f16541a);
    L9:
        float r23 = r42.f12877c;
        float r44 = r42.f12875a;
        return I2.b.j(r04.a(r44, r23 - r44, C1246f.d(r53)), 0.0f);
    L11:
        throw new I0.f();
    }
}
