package u;

import S.AbstractC0460b;
import S.C0463c0;
import S.C0464d;
import S.C0467e0;
import S.C0480l;
import S.C0481l0;
import S.C0488p;
import S.C0500w;
import l0.C1286n;

/* loaded from: classes.dex */
public final class f0 {

    /* renamed from: a, reason: collision with root package name */
    public final N f15740a;

    /* renamed from: b, reason: collision with root package name */
    public final C0467e0 f15741b;

    /* renamed from: c, reason: collision with root package name */
    public final C0467e0 f15742c;

    /* renamed from: d, reason: collision with root package name */
    public final C0463c0 f15743d;

    /* renamed from: e, reason: collision with root package name */
    public final C0463c0 f15744e;

    /* renamed from: f, reason: collision with root package name */
    public final C0467e0 f15745f;
    public final c0.q g;

    /* renamed from: h, reason: collision with root package name */
    public final c0.q f15746h;

    /* renamed from: i, reason: collision with root package name */
    public final C0467e0 f15747i;

    public f0(N r42) {
        this.f15740a = r42;
        Object r43 = c();
        S.Q r02 = S.Q.f6396f;
        this.f15741b = C0464d.M(r43, r02);
        this.f15742c = C0464d.M(new b0(c(), c()), r02);
        int r44 = AbstractC0460b.f6409b;
        this.f15743d = new C0463c0(0);
        this.f15744e = new C0463c0(Long.MIN_VALUE);
        Boolean r45 = Boolean.FALSE;
        this.f15745f = C0464d.M(r45, r02);
        this.g = new c0.q();
        this.f15746h = new c0.q();
        this.f15747i = C0464d.M(r45, r02);
        C0464d.E(new S0.E(this, 7));
    }

    public final void a(Object r12, C0488p r13, int r14) {
        r13.U(-1493585151);
        if (r13.f(r12) == false) goto L5;
        int r02 = 4;
    L6:
        int r03 = r02 | r14;
        if ((r14 & 48) != 0) goto L14;
        if (r13.f(this) == false) goto L11;
        int r15 = 32;
    L12:
        r03 = r03 | r15;
        goto L14
    L11:
        r15 = 16;
    L14:
        if ((r03 & 19) != 18) goto L20;
        if (r13.z() == false) goto L20;
        r13.N();
    L54:
        C0481l0 r132 = r13.s();
        if (r132 == null) goto L58;
        r132.f6460d = new B0.V(this, r14, 8, r12);
        return;
    L58:
        return;
    L20:
        if (((Boolean) this.f15747i.getValue()).booleanValue() == true) goto L53;
        r13.T(1822507602);
        C0467e0 r16 = this.f15741b;
        boolean r42 = kotlin.jvm.internal.l.c(r16.getValue(), r12);
        C0467e0 r52 = this.f15745f;
        C0463c0 r8 = this.f15744e;
        if (r42 == true) goto L32;
        this.f15742c.setValue(new b0(r16.getValue(), r12));
        if (kotlin.jvm.internal.l.c(c(), r16.getValue()) == true) goto L26;
        this.f15740a.f15634b.setValue(r16.getValue());
    L26:
        r16.setValue(r12);
        if (r8.f() != Long.MIN_VALUE) goto L30;
        r52.setValue(Boolean.TRUE);
    L30:
        g();
    L32:
        if (kotlin.jvm.internal.l.c(r12, c()) == true) goto L34;
    L40:
        r13.T(1822738893);
        Object r17 = r13.I();
        S.Q r43 = C0480l.f6456a;
        if (r17 != r43) goto L43;
        C0500w r53 = new C0500w(C0464d.A(r13));
        r13.c0(r53);
        r17 = r53;
    L43:
        Q5.c r18 = ((C0500w) r17).f6594a;
        boolean r54 = r13.h(r18);
        if ((r03 & 112) != 32) goto L46;
        boolean r04 = true;
    L47:
        boolean r05 = r04 | r54;
        Object r22 = r13.I();
        if (r05 == true) goto L50;
        if (r22 == r43) goto L50;
    L51:
        C0464d.d(r18, this, (B5.c) r22, r13);
        r13.p(false);
    L52:
        r13.p(false);
    L50:
        r22 = new C1286n(3, r18, this);
        r13.c0(r22);
        goto L51
    L46:
        r04 = false;
        goto L47
    L34:
        if (r8.f() != Long.MIN_VALUE) goto L40;
        if (((Boolean) r52.getValue()).booleanValue() == true) goto L40;
        r13.T(1823982427);
        r13.p(false);
        goto L52
    L53:
        r13.T(1823992347);
        r13.p(false);
        goto L54
    L5:
        r02 = 2;
        goto L6
    }

    public final long b() {
        c0.q r02 = this.g;
        int r12 = r02.size();
        long r22 = 0;
        int r42 = 0;
        int r52 = 0;
    L3:
        if (r52 >= r12) goto L5;
        r22 = Math.max(r22, ((c0) r02.get(r52)).f15713o.f());
        r52 = r52 + 1;
        goto L3
    L5:
        c0.q r03 = this.f15746h;
        int r13 = r03.size();
    L6:
        if (r42 >= r13) goto L8;
        r22 = Math.max(r22, ((f0) r03.get(r42)).b());
        r42 = r42 + 1;
        goto L6
    L8:
        return r22;
    }

    public final Object c() {
        return this.f15740a.f15634b.getValue();
    }

    public final b0 d() {
        return (b0) this.f15742c.getValue();
    }

    public final void e(long r12, boolean r14) {
        C0463c0 r02 = this.f15744e;
        long r13 = r02.f();
        N r22 = this.f15740a;
        if (r13 != Long.MIN_VALUE) goto L5;
        r02.g(r12);
        r22.f15633a.setValue(Boolean.TRUE);
    L8:
        this.f15745f.setValue(Boolean.FALSE);
        c0.q r03 = this.g;
        int r15 = r03.size();
        boolean r23 = true;
        int r42 = 0;
    L9:
        if (r42 >= r15) goto L22;
        c0 r52 = (c0) r03.get(r42);
        boolean r6 = ((Boolean) r52.f15708e.getValue()).booleanValue();
        C0467e0 r7 = r52.f15708e;
        if (r6 == true) goto L19;
        if (r14 == false) goto L14;
        long r8 = r52.b().d();
    L15:
        r52.f15711m.setValue(r52.b().c(r8));
        r52.f15712n = r52.b().g(r8);
        a0 r53 = r52.b();
        r53.getClass();
        if (AbstractC1756i.a(r53, r8) == false) goto L19;
        r7.setValue(Boolean.TRUE);
        goto L19
    L14:
        r8 = r12;
    L19:
        if (((Boolean) r7.getValue()).booleanValue() == true) goto L21;
        r23 = false;
    L21:
        r42 = r42 + 1;
        goto L9
    L22:
        c0.q r04 = this.f15746h;
        int r16 = r04.size();
        int r43 = 0;
    L23:
        if (r43 >= r16) goto L31;
        f0 r54 = (f0) r04.get(r43);
        if (kotlin.jvm.internal.l.c(r54.f15741b.getValue(), r54.c()) == true) goto L28;
        r54.e(r12, r14);
    L28:
        if (kotlin.jvm.internal.l.c(r54.f15741b.getValue(), r54.c()) == true) goto L30;
        r23 = false;
    L30:
        r43 = r43 + 1;
        goto L23
    L31:
        if (r23 == false) goto L40;
        f();
        return;
    L40:
        return;
    L5:
        C0467e0 r05 = r22.f15633a;
        if (((Boolean) r05.getValue()).booleanValue() == true) goto L8;
        r05.setValue(Boolean.TRUE);
        goto L8
    }

    public final void f() {
        this.f15744e.g(Long.MIN_VALUE);
        N r02 = this.f15740a;
        Object r12 = this.f15741b.getValue();
        r02.f15634b.setValue(r12);
        this.f15743d.g(0);
        Boolean r13 = Boolean.FALSE;
        r02.f15633a.setValue(r13);
        c0.q r03 = this.f15746h;
        int r14 = r03.size();
        int r22 = 0;
    L3:
        if (r22 >= r14) goto L5;
        ((f0) r03.get(r22)).f();
        r22 = r22 + 1;
        goto L3
    }

    public final void g() {
        c0.q r02 = this.g;
        int r12 = r02.size();
        int r22 = 0;
        int r32 = 0;
    L3:
        if (r32 >= r12) goto L5;
        ((c0) r02.get(r32)).f15709f.g(-2.0f);
        r32 = r32 + 1;
        goto L3
    L5:
        c0.q r03 = this.f15746h;
        int r13 = r03.size();
    L6:
        if (r22 >= r13) goto L8;
        ((f0) r03.get(r22)).g();
        r22 = r22 + 1;
        goto L6
    }

    public final String toString() {
        c0.q r02 = this.g;
        int r12 = r02.size();
        String r22 = "Transition animation values: ";
        int r32 = 0;
    L3:
        if (r32 >= r12) goto L5;
        r22 = r22 + ((c0) r02.get(r32)) + ", ";
        r32 = r32 + 1;
        goto L3
    L5:
        return r22;
    }
}
