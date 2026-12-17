package v;

import C.C0109k;
import D0.AbstractC0124f;
import D0.InterfaceC0133o;
import a.AbstractC0552a;
import e0.AbstractC1005p;
import k0.AbstractC1241a;
import k0.C1244d;
import k0.C1245e;
import k0.C1246f;
import l0.AbstractC1288p;
import l0.C1281i;
import l0.C1292u;
import n0.C1387b;
import n0.C1392g;

/* renamed from: v.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1809o extends AbstractC1005p implements InterfaceC0133o, D0.f0 {

    /* renamed from: s, reason: collision with root package name */
    public long f16048s;

    /* renamed from: t, reason: collision with root package name */
    public AbstractC1288p f16049t;

    /* renamed from: u, reason: collision with root package name */
    public float f16050u;

    /* renamed from: v, reason: collision with root package name */
    public l0.S f16051v;

    /* renamed from: w, reason: collision with root package name */
    public long f16052w;

    /* renamed from: x, reason: collision with root package name */
    public Y0.k f16053x;

    /* renamed from: y, reason: collision with root package name */
    public l0.K f16054y;

    /* renamed from: z, reason: collision with root package name */
    public l0.S f16055z;

    @Override // D0.f0
    public final void A() {
        this.f16052w = 9205357640488583168L;
        this.f16053x = null;
        this.f16054y = null;
        this.f16055z = null;
        AbstractC0124f.n(this);
    }

    @Override // D0.InterfaceC0133o
    public final /* synthetic */ void a0() {
    }

    @Override // D0.InterfaceC0133o
    public final void c(D0.H r13) {
        if (this.f16051v == l0.M.f12997a) goto L5;
        kotlin.jvm.internal.x r02 = new kotlin.jvm.internal.x();
        C1387b r12 = r13.f1091a;
        if (C1246f.a(r12.f13598b.z(), this.f16052w) == true) goto L13;
    L17:
        AbstractC0124f.s(this, new C0109k(r02, this, r13, 7));
    L18:
        this.f16054y = (l0.K) r02.f12981a;
        this.f16052w = r12.f13598b.z();
        this.f16053x = r13.getLayoutDirection();
        this.f16055z = this.f16051v;
        Object r03 = r02.f12981a;
        kotlin.jvm.internal.l.d(r03);
        l0.K r04 = (l0.K) r03;
        if (C1292u.c(this.f16048s, C1292u.g) == true) goto L21;
        l0.M.m(r13, r04, this.f16048s);
    L21:
        AbstractC1288p r22 = this.f16049t;
        if (r22 == null) goto L37;
        float r8 = this.f16050u;
        C1392g r9 = C1392g.f13602a;
        if ((r04 instanceof l0.I) == false) goto L27;
        C1244d r05 = ((l0.I) r04).f12994a;
        float r14 = r05.f12876b;
        r13.d(r22, I2.b.j(r05.f12875a, r14), AbstractC0552a.r(r05.c(), r05.b()), r8, r9);
        goto L37
    L27:
        if ((r04 instanceof l0.J) == false) goto L33;
        l0.J r06 = (l0.J) r04;
        C1281i r15 = r06.f12996b;
        if (r15 == null) goto L31;
    L30:
        r13.L(r15, r22, r8, r9, 3);
        goto L37
    L31:
        C1245e r07 = r06.f12995a;
        float r16 = AbstractC1241a.b(r07.f12885h);
        float r32 = r07.f12880b;
        r13.f(r22, I2.b.j(r07.f12879a, r32), AbstractC0552a.r(r07.b(), r07.a()), v0.c.a(r16, r16), r8, r9);
        goto L37
    L33:
        if ((r04 instanceof l0.H) == false) goto L36;
        r15 = ((l0.H) r04).f12993a;
        goto L30
    L36:
        throw new I0.f();
    L37:
        r13.a();
        return;
    L13:
        if (r13.getLayoutDirection() != this.f16053x) goto L17;
        if (kotlin.jvm.internal.l.c(this.f16055z, this.f16051v) == false) goto L17;
        l0.K r23 = this.f16054y;
        kotlin.jvm.internal.l.d(r23);
        r02.f12981a = r23;
        goto L18
    L5:
        if (C1292u.c(this.f16048s, C1292u.g) == true) goto L7;
        f5.f.k(r13, this.f16048s, 0, 126);
    L7:
        AbstractC1288p r17 = this.f16049t;
        if (r17 == null) goto L37;
        f5.f.j(r13, r17, 0, 0, this.f16050u, null, 118);
        goto L37
    }
}
