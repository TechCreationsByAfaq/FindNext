package x;

import o5.C1514n;
import t5.EnumC1740a;
import u5.AbstractC1783c;

/* loaded from: classes.dex */
public final class T implements Y0.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Y0.b f16500a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f16501b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f16502c;

    /* renamed from: d, reason: collision with root package name */
    public final U5.d f16503d;

    public T(Y0.b r12) {
        this.f16500a = r12;
        this.f16503d = new U5.d();
    }

    @Override // Y0.b
    public final int G(float r22) {
        return this.f16500a.G(r22);
    }

    @Override // Y0.b
    public final long O(long r22) {
        return this.f16500a.O(r22);
    }

    @Override // Y0.b
    public final float Q(long r22) {
        return this.f16500a.Q(r22);
    }

    @Override // Y0.b
    public final long W(float r32) {
        return this.f16500a.W(r32);
    }

    public final Object a(AbstractC1783c r52) {
        if ((r52 instanceof C1866Q) == false) goto L7;
        C1866Q r02 = (C1866Q) r52;
        int r12 = r02.f16481d;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f16481d = r12 - Integer.MIN_VALUE;
    L8:
        Object r53 = r02.f16479b;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r22 = r02.f16481d;
        if (r22 == 0) goto L14;
        if (r22 != 1) goto L13;
        T r03 = r02.f16478a;
        K2.h.R(r53);
    L18:
        r03.f16501b = false;
        r03.f16502c = false;
        return C1514n.f14137a;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        K2.h.R(r53);
        r02.f16478a = this;
        r02.f16481d = 1;
        if (this.f16503d.c(r02) != r13) goto L17;
        return r13;
    L17:
        r03 = this;
    L7:
        r02 = new C1866Q(this, r52);
        goto L8
    }

    @Override // Y0.b
    public final float b() {
        return this.f16500a.b();
    }

    public final Object c(AbstractC1783c r52) {
        if ((r52 instanceof S) == false) goto L7;
        S r02 = (S) r52;
        int r12 = r02.f16493d;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f16493d = r12 - Integer.MIN_VALUE;
    L8:
        Object r53 = r02.f16491b;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r22 = r02.f16493d;
        if (r22 == 0) goto L14;
        if (r22 != 1) goto L13;
        T r03 = r02.f16490a;
        K2.h.R(r53);
    L22:
        r03.f16503d.e(null);
    L25:
        return Boolean.valueOf(r03.f16501b);
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        K2.h.R(r53);
        if (this.f16501b == false) goto L17;
    L23:
        r03 = this;
        goto L25
    L17:
        if (this.f16502c == true) goto L23;
        r02.f16490a = this;
        r02.f16493d = 1;
        if (this.f16503d.c(r02) != r13) goto L21;
        return r13;
    L21:
        r03 = this;
    L7:
        r02 = new S(this, r52);
        goto L8
    }

    @Override // Y0.b
    public final float c0(int r22) {
        return this.f16500a.c0(r22);
    }

    @Override // Y0.b
    public final float f0(float r22) {
        return this.f16500a.f0(r22);
    }

    @Override // Y0.b
    public final float n() {
        return this.f16500a.n();
    }

    @Override // Y0.b
    public final long s(long r22) {
        return this.f16500a.s(r22);
    }

    @Override // Y0.b
    public final float t(float r22) {
        return this.f16500a.t(r22);
    }

    @Override // Y0.b
    public final float z(long r22) {
        return this.f16500a.z(r22);
    }
}
