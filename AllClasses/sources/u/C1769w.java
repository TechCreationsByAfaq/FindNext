package u;

import B3.C0092q;
import d4.AbstractC0984a;
import t.AbstractC1700b;
import t.AbstractC1704f;
import t.C1702d;
import t.C1703e;

/* renamed from: u.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1769w implements InterfaceC1755h {

    /* renamed from: a, reason: collision with root package name */
    public final C0092q f15856a;

    /* renamed from: b, reason: collision with root package name */
    public final m0 f15857b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f15858c;

    /* renamed from: d, reason: collision with root package name */
    public final r f15859d;

    /* renamed from: e, reason: collision with root package name */
    public final r f15860e;

    /* renamed from: f, reason: collision with root package name */
    public final r f15861f;
    public final Object g;

    /* renamed from: h, reason: collision with root package name */
    public final long f15862h;

    public C1769w(C1770x r11, m0 r12, Object r13, r r14) {
        C0092q r02 = new C0092q(r11.f15863a, 16);
        this.f15856a = r02;
        this.f15857b = r12;
        this.f15858c = r13;
        r r112 = (r) r12.f15795a.invoke(r13);
        this.f15859d = r112;
        this.f15860e = AbstractC1751d.h(r14);
        this.g = r12.f15796b.invoke(r02.D(r112, r14));
        if (((r) r02.f650d) != null) goto L5;
        r02.f650d = r112.c();
    L5:
        r r122 = (r) r02.f650d;
        if (r122 == null) goto L14;
        int r123 = r122.b();
        int r132 = 0;
        long r15 = 0;
        int r32 = 0;
    L8:
        if (r32 >= r123) goto L10;
        r112.getClass();
        r15 = Math.max(r15, ((long) (Math.exp(((C1703e) ((C2.f) r02.f649c).f898b).b(r14.a(r32)) / (AbstractC1704f.f15481a - 1.0d)) * 1000.0d)) * 1000000);
        r32 = r32 + 1;
        goto L8
    L10:
        this.f15862h = r15;
        r r113 = AbstractC1751d.h(this.f15856a.E(r15, this.f15859d, r14));
        this.f15861f = r113;
        int r114 = r113.b();
    L11:
        if (r132 >= r114) goto L13;
        r r124 = this.f15861f;
        float r142 = r124.a(r132);
        this.f15856a.getClass();
        this.f15856a.getClass();
        r124.e(r132, AbstractC0984a.v(r142, -0.0f, 0.0f));
        r132 = r132 + 1;
        goto L11
    L13:
        return;
    L14:
        kotlin.jvm.internal.l.l("velocityVector");
        throw null;
    }

    @Override // u.InterfaceC1755h
    public final boolean b() {
        return false;
    }

    @Override // u.InterfaceC1755h
    public final Object c(long r18) {
        if (AbstractC1756i.a(this, r18) == true) goto L29;
        B5.c r12 = this.f15857b.f15796b;
        C0092q r22 = this.f15856a;
        r r32 = (r) r22.f648b;
        r r42 = this.f15859d;
        if (r32 != null) goto L7;
        r22.f648b = r42.c();
    L7:
        r r33 = (r) r22.f648b;
        String r6 = "valueVector";
        if (r33 == null) goto L26;
        int r34 = r33.b();
        int r7 = 0;
    L10:
        if (r7 >= r34) goto L20;
        r r8 = (r) r22.f648b;
        if (r8 == null) goto L18;
        float r9 = r42.a(r7);
        long r122 = r18 / 1000000;
        C1702d r10 = ((C1703e) ((C2.f) r22.f649c).f898b).a(this.f15860e.a(r7));
        String r16 = r6;
        long r52 = r10.f15478c;
        if (r52 <= 0) goto L16;
        float r123 = r122 / r52;
    L17:
        r8.e(r7, ((Math.signum(r10.f15476a) * r10.f15477b) * AbstractC1700b.a(r123).f15472a) + r9);
        r7 = r7 + 1;
        r6 = r16;
        goto L10
    L16:
        r123 = 1.0f;
        goto L17
    L18:
        kotlin.jvm.internal.l.l(r6);
        throw null;
    L20:
        String r162 = r6;
        r r23 = (r) r22.f648b;
        if (r23 != null) goto L23;
        kotlin.jvm.internal.l.l(r162);
        throw null;
    L23:
        return r12.invoke(r23);
    L26:
        kotlin.jvm.internal.l.l("valueVector");
        throw null;
    L29:
        return this.g;
    }

    @Override // u.InterfaceC1755h
    public final long d() {
        return this.f15862h;
    }

    @Override // u.InterfaceC1755h
    public final m0 e() {
        return this.f15857b;
    }

    @Override // u.InterfaceC1755h
    public final Object f() {
        return this.g;
    }

    @Override // u.InterfaceC1755h
    public final r g(long r42) {
        if (AbstractC1756i.a(this, r42) == true) goto L7;
        r r02 = this.f15859d;
        r r12 = this.f15860e;
        return this.f15856a.E(r42, r02, r12);
    L7:
        return this.f15861f;
    }

    @Override // u.InterfaceC1755h
    public final /* synthetic */ boolean h(long r12) {
        return AbstractC1756i.a(this, r12);
    }
}
