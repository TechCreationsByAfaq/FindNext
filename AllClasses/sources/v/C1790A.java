package v;

import D0.AbstractC0124f;
import D0.AbstractC0132n;
import D0.InterfaceC0131m;
import android.view.KeyEvent;
import j0.InterfaceC1214c;
import java.util.Iterator;
import java.util.LinkedHashMap;
import o5.C1514n;
import v0.C1820a;
import x0.AbstractC1925n;
import x0.C1911A;
import x0.C1918g;
import x0.EnumC1919h;

/* renamed from: v.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1790A extends AbstractC0132n implements D0.o0, v0.d, InterfaceC1214c, D0.q0, D0.t0 {
    public static final j0 L = null;

    /* renamed from: A, reason: collision with root package name */
    public final I f15883A;

    /* renamed from: B, reason: collision with root package name */
    public final M f15884B;

    /* renamed from: C, reason: collision with root package name */
    public C1911A f15885C;

    /* renamed from: D, reason: collision with root package name */
    public InterfaceC0131m f15886D;

    /* renamed from: E, reason: collision with root package name */
    public z.l f15887E;

    /* renamed from: F, reason: collision with root package name */
    public z.g f15888F;

    /* renamed from: G, reason: collision with root package name */
    public final LinkedHashMap f15889G;

    /* renamed from: H, reason: collision with root package name */
    public long f15890H;

    /* renamed from: I, reason: collision with root package name */
    public z.j f15891I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f15892J;

    /* renamed from: K, reason: collision with root package name */
    public final j0 f15893K;

    /* renamed from: u, reason: collision with root package name */
    public z.j f15894u;

    /* renamed from: v, reason: collision with root package name */
    public a0 f15895v;

    /* renamed from: w, reason: collision with root package name */
    public String f15896w;

    /* renamed from: x, reason: collision with root package name */
    public K0.g f15897x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f15898y;

    /* renamed from: z, reason: collision with root package name */
    public B5.a f15899z;

    static {
        L = new j0(2);
    }

    public C1790A(z.j r12, a0 r22, boolean r32, String r42, K0.g r52, B5.a r6) {
        this.f15894u = r12;
        this.f15895v = r22;
        this.f15896w = r42;
        this.f15897x = r52;
        this.f15898y = r32;
        this.f15899z = r6;
        this.f15883A = new I();
        this.f15884B = new M(r12);
        this.f15889G = new LinkedHashMap();
        this.f15890H = 0;
        z.j r13 = this.f15894u;
        this.f15891I = r13;
        if (r13 == null) goto L5;
    L7:
        boolean r14 = false;
    L8:
        this.f15892J = r14;
        this.f15893K = L;
        return;
    L5:
        if (this.f15895v == null) goto L7;
        r14 = true;
        goto L8
    }

    public final void A0(z.j r42, a0 r52, boolean r6, String r7, K0.g r8, B5.a r9) {
        boolean r12 = false;
        boolean r22 = true;
        if (kotlin.jvm.internal.l.c(this.f15891I, r42) == true) goto L5;
        y0();
        this.f15891I = r42;
        this.f15894u = r42;
        boolean r43 = true;
    L7:
        if (kotlin.jvm.internal.l.c(this.f15895v, r52) == true) goto L9;
        this.f15895v = r52;
        r43 = true;
    L9:
        boolean r53 = this.f15898y;
        M r02 = this.f15884B;
        if (r53 == r6) goto L17;
        InterfaceC0131m r54 = this.f15883A;
        if (r6 == false) goto L14;
        u0(r54);
        u0(r02);
    L15:
        AbstractC0124f.p(this);
        this.f15898y = r6;
        goto L17
    L14:
        v0(r54);
        v0(r02);
        y0();
    L17:
        if (kotlin.jvm.internal.l.c(this.f15896w, r7) == true) goto L20;
        this.f15896w = r7;
        AbstractC0124f.p(this);
    L20:
        if (kotlin.jvm.internal.l.c(this.f15897x, r8) == true) goto L22;
        this.f15897x = r8;
        AbstractC0124f.p(this);
    L22:
        this.f15899z = r9;
        boolean r55 = this.f15892J;
        z.j r62 = this.f15891I;
        if (r62 == null) goto L25;
    L27:
        boolean r72 = false;
    L28:
        if (r55 == r72) goto L38;
        if (r62 == null) goto L31;
    L33:
        this.f15892J = r12;
        if (r12 == true) goto L38;
        if (this.f15886D != null) goto L38;
    L39:
        if (r22 == false) goto L47;
        InterfaceC0131m r44 = this.f15886D;
        if (r44 == null) goto L43;
    L44:
        if (r44 == null) goto L46;
        v0(r44);
    L46:
        this.f15886D = null;
        z0();
        goto L47
    L43:
        if (this.f15892J == false) goto L44;
    L47:
        r02.x0(this.f15894u);
        return;
    L31:
        if (this.f15895v == null) goto L33;
        r12 = true;
    L38:
        r22 = r43;
        goto L39
    L25:
        if (this.f15895v == null) goto L27;
        r72 = true;
        goto L28
    L5:
        r43 = false;
        goto L7
    }

    @Override // j0.InterfaceC1214c
    public final void E(j0.q r22) {
        if (r22.a() == false) goto L6;
        z0();
    L6:
        if (this.f15898y == false) goto L9;
        this.f15884B.E(r22);
        return;
    }

    @Override // v0.d
    public final boolean J(KeyEvent r13) {
        z0();
        boolean r02 = this.f15898y;
        LinkedHashMap r12 = this.f15889G;
        if (r02 == false) goto L18;
        int r03 = AbstractC1791B.f15901b;
        if (u4.c.o(v0.c.U(r13), 2) == false) goto L18;
        int r04 = (int) (v0.c.O(r13) >> 32);
        if (r04 == 23) goto L12;
        if (r04 == 66) goto L12;
        if (r04 != 160) goto L18;
    L12:
        if (r12.containsKey(new C1820a(AbstractC1812s.a(r13.getKeyCode()))) == true) goto L32;
        z.l r05 = new z.l(this.f15890H);
        r12.put(new C1820a(AbstractC1812s.a(r13.getKeyCode())), r05);
        if (this.f15894u == null) goto L33;
        L5.F.x(i0(), null, new C1799e(this, r05, null), 3);
    L33:
        return true;
    L32:
        return false;
    L18:
        if (this.f15898y == false) goto L34;
        int r06 = AbstractC1791B.f15901b;
        if (u4.c.o(v0.c.U(r13), 1) == false) goto L35;
        int r07 = (int) (v0.c.O(r13) >> 32);
        if (r07 == 23) goto L26;
        if (r07 == 66) goto L26;
        if (r07 == 160) goto L26;
        return false;
    L26:
        z.l r132 = (z.l) r12.remove(new C1820a(AbstractC1812s.a(r13.getKeyCode())));
        if (r132 != null) goto L29;
    L31:
        this.f15899z.invoke();
        goto L33
    L29:
        if (this.f15894u == null) goto L31;
        L5.F.x(i0(), null, new C1800f(this, r132, null), 3);
        goto L31
    L35:
        return false;
    L34:
        return false;
    }

    @Override // D0.o0
    public final /* synthetic */ boolean N() {
        return false;
    }

    @Override // D0.o0
    public final void P() {
        S();
    }

    @Override // D0.o0
    public final void S() {
        z.j r02 = this.f15894u;
        if (r02 == null) goto L7;
        z.g r12 = this.f15888F;
        if (r12 == null) goto L7;
        r02.b(new z.h(r12));
    L7:
        this.f15888F = null;
        C1911A r03 = this.f15885C;
        if (r03 == null) goto L11;
        r03.S();
        return;
    }

    @Override // D0.q0
    public final /* synthetic */ boolean T() {
        return false;
    }

    @Override // D0.q0
    public final boolean V() {
        return true;
    }

    @Override // D0.q0
    public final void X(K0.j r52) {
        K0.g r02 = this.f15897x;
        if (r02 == null) goto L5;
        K0.t.e(r52, r02.f3338a);
    L5:
        String r03 = this.f15896w;
        S0.E r12 = new S0.E(this, 9);
        I5.j[] r22 = K0.t.f3427a;
        r52.k(K0.i.f3343b, new K0.a(r03, r12));
        if (this.f15898y == false) goto L8;
        this.f15884B.X(r52);
    L9:
        x0(r52);
        return;
    L8:
        r52.k(K0.r.f3409i, C1514n.f14137a);
        goto L9
    }

    @Override // D0.o0
    public final /* synthetic */ void b0() {
    }

    @Override // e0.AbstractC1005p
    public final boolean j0() {
        return false;
    }

    @Override // D0.o0
    public final void k() {
        S();
    }

    @Override // v0.d
    public final boolean l(KeyEvent r12) {
        return false;
    }

    @Override // D0.o0
    public final void m(C1918g r9, EnumC1919h r10, long r11) {
        long r02 = ((r11 >> 33) << 32) | (((r11 << 32) >> 33) & 4294967295L);
        this.f15890H = I2.b.j((int) (r02 >> 32), (int) (r02 & 4294967295L));
        z0();
        if (this.f15898y == false) goto L13;
        if (r10 != EnumC1919h.f16739b) goto L13;
        int r03 = r9.f16737d;
        if (AbstractC1925n.d(r03, 4) == false) goto L10;
        L5.F.x(i0(), null, new C1801g(this, null), 3);
        goto L13
    L10:
        if (AbstractC1925n.d(r03, 5) == false) goto L13;
        L5.F.x(i0(), null, new C1802h(this, null), 3);
    L13:
        if (this.f15885C != null) goto L15;
        C1803i r04 = new C1803i(this, null);
        C1918g r22 = x0.v.f16778a;
        C1911A r23 = new C1911A(null, null, r04);
        u0(r23);
        this.f15885C = r23;
    L15:
        C1911A r05 = this.f15885C;
        if (r05 == null) goto L19;
        r05.m(r9, r10, r11);
        return;
    }

    @Override // e0.AbstractC1005p
    public final void m0() {
        if (this.f15892J == true) goto L6;
        z0();
    L6:
        if (this.f15898y == false) goto L9;
        u0(this.f15883A);
        u0(this.f15884B);
        return;
    }

    @Override // e0.AbstractC1005p
    public final void n0() {
        y0();
        if (this.f15891I != null) goto L5;
        this.f15894u = null;
    L5:
        InterfaceC0131m r02 = this.f15886D;
        if (r02 == null) goto L8;
        v0(r02);
    L8:
        this.f15886D = null;
    }

    @Override // D0.t0
    public final Object o() {
        return this.f15893K;
    }

    public final void y0() {
        z.j r02 = this.f15894u;
        LinkedHashMap r12 = this.f15889G;
        if (r02 == null) goto L14;
        z.l r22 = this.f15887E;
        if (r22 == null) goto L7;
        r02.b(new z.k(r22));
    L7:
        z.g r23 = this.f15888F;
        if (r23 == null) goto L10;
        r02.b(new z.h(r23));
    L10:
        Iterator r24 = r12.values().iterator();
    L12:
        if (r24.hasNext() == false) goto L14;
        r02.b(new z.k((z.l) r24.next()));
    L14:
        this.f15887E = null;
        this.f15888F = null;
        r12.clear();
    }

    public final void z0() {
        if (this.f15886D == null) goto L5;
        return;
    L5:
        a0 r02 = this.f15895v;
        if (r02 != null) goto L8;
        return;
    L8:
        if (this.f15894u != null) goto L10;
        this.f15894u = new z.j();
    L10:
        this.f15884B.x0(this.f15894u);
        z.j r12 = this.f15894u;
        kotlin.jvm.internal.l.d(r12);
        InterfaceC0131m r03 = r02.a(r12);
        u0(r03);
        this.f15886D = r03;
    }

    public void x0(K0.j r12) {
    }
}
