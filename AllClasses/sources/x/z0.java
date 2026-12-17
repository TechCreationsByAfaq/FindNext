package x;

import k0.C1243c;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1788h;
import u5.AbstractC1789i;
import x0.C1927p;
import x0.EnumC1919h;

/* loaded from: classes.dex */
public final class z0 extends AbstractC1788h implements B5.e {

    /* renamed from: b, reason: collision with root package name */
    public int f16699b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f16700c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ L5.D f16701d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AbstractC1789i f16702e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.m f16703f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ T f16704l;

    /* JADX WARN: Multi-variable type inference failed */
    public z0(L5.D r12, B5.f r22, B5.c r32, T r42, InterfaceC1690d r52) {
        this.f16701d = r12;
        this.f16702e = (AbstractC1789i) r22;
        this.f16703f = (kotlin.jvm.internal.m) r32;
        this.f16704l = r42;
        super(r52);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [B5.f, u5.i] */
    /* JADX WARN: Type inference failed for: r3v0, types: [B5.c, kotlin.jvm.internal.m] */
    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r8, InterfaceC1690d r9) {
        ?? r32 = this.f16703f;
        T r42 = this.f16704l;
        ?? r22 = this.f16702e;
        z0 r6 = new z0(this.f16701d, r22, r32, r42, r9);
        r6.f16700c = r8;
        return r6;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((z0) create((x0.y) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [B5.c, kotlin.jvm.internal.m] */
    /* JADX WARN: Type inference failed for: r8v0, types: [B5.f, u5.i] */
    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r10) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f16699b;
        T r22 = this.f16704l;
        L5.D r32 = this.f16701d;
        if (r12 == 0) goto L10;
        if (r12 == 1) goto L9;
        if (r12 != 2) goto L8;
        K2.h.R(r10);
    L19:
        C1927p r102 = (C1927p) r10;
        if (r102 != null) goto L22;
        L5.F.x(r32, null, new x0(r22, null), 3);
    L24:
        return C1514n.f14137a;
    L22:
        r102.a();
        L5.F.x(r32, null, new y0(r22, null), 3);
        this.f16703f.invoke(new C1243c(r102.f16750c));
        goto L24
    L8:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L9:
        x0.y r13 = (x0.y) this.f16700c;
        K2.h.R(r10);
    L13:
        C1927p r103 = (C1927p) r10;
        r103.a();
        C1860K r7 = Q0.f16482a;
        ?? r8 = this.f16702e;
        if (r8 == r7) goto L16;
        L5.F.x(r32, null, new w0(r8, r22, r103, null), 3);
    L16:
        this.f16700c = null;
        this.f16699b = 2;
        r10 = Q0.d(r13, EnumC1919h.f16739b, this);
        if (r10 != r02) goto L19;
        return r02;
    L10:
        K2.h.R(r10);
        r13 = (x0.y) this.f16700c;
        L5.F.x(r32, null, new v0(r22, null), 3);
        this.f16700c = r13;
        this.f16699b = 1;
        r10 = Q0.c(r13, this, 3);
        if (r10 != r02) goto L13;
        return r02;
    }
}
