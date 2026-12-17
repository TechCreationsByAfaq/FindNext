package x0;

import D0.AbstractC0124f;
import E0.i1;
import L5.C0309n;
import L5.D0;
import L5.F;
import a.AbstractC0552a;
import k0.C1246f;
import s5.AbstractC1693g;
import s5.C1697k;
import s5.InterfaceC1690d;
import s5.InterfaceC1696j;
import t5.EnumC1740a;
import u5.AbstractC1781a;

/* loaded from: classes.dex */
public final class y implements Y0.b, InterfaceC1690d {

    /* renamed from: a, reason: collision with root package name */
    public final C0309n f16786a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1911A f16787b;

    /* renamed from: c, reason: collision with root package name */
    public C0309n f16788c;

    /* renamed from: d, reason: collision with root package name */
    public EnumC1919h f16789d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C1911A f16790e;

    public y(C1911A r12, C0309n r22) {
        this.f16790e = r12;
        this.f16786a = r22;
        this.f16787b = r12;
        this.f16789d = EnumC1919h.f16739b;
    }

    @Override // Y0.b
    public final int G(float r22) {
        C1911A r02 = this.f16787b;
        r02.getClass();
        return S0.r.c(r22, r02);
    }

    @Override // Y0.b
    public final long O(long r22) {
        C1911A r02 = this.f16787b;
        r02.getClass();
        return S0.r.h(r22, r02);
    }

    @Override // Y0.b
    public final float Q(long r22) {
        C1911A r02 = this.f16787b;
        r02.getClass();
        return S0.r.g(r22, r02);
    }

    @Override // Y0.b
    public final long W(float r32) {
        return this.f16787b.W(r32);
    }

    public final Object a(EnumC1919h r32, AbstractC1781a r42) {
        C0309n r02 = new C0309n(1, AbstractC1693g.H(r42));
        r02.s();
        this.f16789d = r32;
        this.f16788c = r02;
        Object r33 = r02.r();
        EnumC1740a r43 = EnumC1740a.f15587a;
        return r33;
    }

    @Override // Y0.b
    public final float b() {
        return this.f16787b.b();
    }

    public final long c() {
        C1911A r02 = this.f16790e;
        r02.getClass();
        long r12 = S0.r.h(AbstractC0124f.v(r02).f1081y.g(), r02);
        long r32 = r02.f16705A;
        return AbstractC0552a.r(Math.max(0.0f, C1246f.d(r12) - ((int) (r32 >> 32))) / 2.0f, Math.max(0.0f, C1246f.b(r12) - ((int) (r32 & 4294967295L))) / 2.0f);
    }

    @Override // Y0.b
    public final float c0(int r22) {
        return this.f16787b.c0(r22);
    }

    public final i1 d() {
        C1911A r02 = this.f16790e;
        r02.getClass();
        return AbstractC0124f.v(r02).f1081y;
    }

    @Override // Y0.b
    public final float f0(float r22) {
        return r22 / this.f16787b.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [long] */
    /* JADX WARN: Type inference failed for: r7v1, types: [L5.j0] */
    /* JADX WARN: Type inference failed for: r7v4, types: [L5.j0] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r9v0, types: [B5.e] */
    public final Object g(long r7, B5.e r9, AbstractC1781a r10) {
        if ((r10 instanceof w) == false) goto L7;
        w r02 = (w) r10;
        int r12 = r02.f16782d;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f16782d = r12 - Integer.MIN_VALUE;
    L8:
        Object r102 = r02.f16780b;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r22 = r02.f16782d;
        if (r22 == 0) goto L18;
        if (r22 != 1) goto L17;
        D0 r72 = r02.f16779a;
        K2.h.R(r102);     // Catch: Throwable -> L14
        r7 = r72;
    L27:
        r7.cancel(C1913b.f16715a);
        return r102;
    L17:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L18:
        K2.h.R(r102);
        if (r7 > 0) goto L23;
        C0309n r103 = this.f16788c;
        if (r103 == null) goto L23;
        r103.resumeWith(K2.h.s(new C1920i(r7)));
    L23:
        D0 r73 = F.x(this.f16790e.i0(), null, new x(r7, this, null), 3);
        r02.f16779a = r73;     // Catch: Throwable -> L14
        r02.f16782d = 1;     // Catch: Throwable -> L14
        r102 = r9.invoke(this, r02);     // Catch: Throwable -> L14
        r7 = r73;
        if (r102 != r13) goto L27;
        return r13;
    L14:
        th = move-exception;
        r7.cancel(C1913b.f16715a);
        throw th;
    L7:
        r02 = new w(this, r10);
        goto L8
    }

    @Override // s5.InterfaceC1690d
    public final InterfaceC1696j getContext() {
        return C1697k.f15469a;
    }

    @Override // Y0.b
    public final float n() {
        return this.f16787b.n();
    }

    @Override // s5.InterfaceC1690d
    public final void resumeWith(Object r32) {
        C1911A r02 = this.f16790e;
        U.d r12 = r02.f16711x;
        monitor-enter(r12);
        r02.f16711x.n(this);     // Catch: Throwable -> L8
        monitor-exit(r12);
        this.f16786a.resumeWith(r32);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // Y0.b
    public final long s(long r22) {
        C1911A r02 = this.f16787b;
        r02.getClass();
        return S0.r.f(r22, r02);
    }

    @Override // Y0.b
    public final float t(float r22) {
        return this.f16787b.b() * r22;
    }

    @Override // Y0.b
    public final float z(long r22) {
        C1911A r02 = this.f16787b;
        r02.getClass();
        return S0.r.e(r22, r02);
    }
}
