package O;

import L5.C0316u;
import S.C0464d;
import S.C0467e0;
import S.Q;
import k0.C1243c;
import o5.C1514n;
import t5.EnumC1740a;
import u.AbstractC1751d;
import u.C1750c;
import u5.AbstractC1783c;

/* loaded from: classes.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public C1243c f4416a;

    /* renamed from: b, reason: collision with root package name */
    public final float f4417b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f4418c;

    /* renamed from: d, reason: collision with root package name */
    public Float f4419d;

    /* renamed from: e, reason: collision with root package name */
    public C1243c f4420e;

    /* renamed from: f, reason: collision with root package name */
    public final C1750c f4421f;
    public final C1750c g;

    /* renamed from: h, reason: collision with root package name */
    public final C1750c f4422h;

    /* renamed from: i, reason: collision with root package name */
    public final C0316u f4423i;
    public final C0467e0 j;

    /* renamed from: k, reason: collision with root package name */
    public final C0467e0 f4424k;

    public p(C1243c r12, float r22, boolean r32) {
        this.f4416a = r12;
        this.f4417b = r22;
        this.f4418c = r32;
        this.f4421f = AbstractC1751d.a(0.0f);
        this.g = AbstractC1751d.a(0.0f);
        this.f4422h = AbstractC1751d.a(0.0f);
        C0316u r13 = new C0316u(true);
        r13.F(null);
        this.f4423i = r13;
        Boolean r14 = Boolean.FALSE;
        Q r23 = Q.f6396f;
        this.j = C0464d.M(r14, r23);
        this.f4424k = C0464d.M(r14, r23);
    }

    public final Object a(AbstractC1783c r9) {
        if ((r9 instanceof i) == false) goto L7;
        i r02 = (i) r9;
        int r12 = r02.f4403d;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f4403d = r12 - Integer.MIN_VALUE;
    L8:
        Object r92 = r02.f4401b;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r22 = r02.f4403d;
        C1514n r32 = C1514n.f14137a;
        if (r22 == 0) goto L18;
        if (r22 == 1) goto L17;
        if (r22 == 2) goto L16;
        if (r22 != 3) goto L15;
        K2.h.R(r92);
    L34:
        return r32;
    L15:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L16:
        p r23 = r02.f4400a;
        K2.h.R(r92);
    L28:
        r02.f4400a = null;
        r02.f4403d = 3;
        r23.getClass();
        Object r93 = L5.F.h(new o(r23, null), r02);
        if (r93 == r13) goto L32;
        r93 = r32;
    L32:
        if (r93 != r13) goto L34;
        return r13;
    L17:
        r23 = r02.f4400a;
        K2.h.R(r92);
    L25:
        r23.j.setValue(Boolean.TRUE);
        r02.f4400a = r23;
        r02.f4403d = 2;
        if (r23.f4423i.p(r02) != r13) goto L28;
        return r13;
    L18:
        K2.h.R(r92);
        r02.f4400a = this;
        r02.f4403d = 1;
        Object r94 = L5.F.h(new m(this, null), r02);
        if (r94 == r13) goto L22;
        r94 = r32;
    L22:
        if (r94 != r13) goto L24;
        return r13;
    L24:
        r23 = this;
    L7:
        r02 = new i(this, r9);
        goto L8
    }
}
