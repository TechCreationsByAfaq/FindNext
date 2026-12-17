package x;

import java.util.concurrent.CancellationException;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u.AbstractC1751d;
import u.C1760m;
import u.C1770x;
import u5.AbstractC1789i;

/* renamed from: x.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1889l extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public kotlin.jvm.internal.u f16595a;

    /* renamed from: b, reason: collision with root package name */
    public C1760m f16596b;

    /* renamed from: c, reason: collision with root package name */
    public int f16597c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f16598d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c5.p0 f16599e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C1894n0 f16600f;

    public C1889l(float r12, c5.p0 r22, C1894n0 r32, InterfaceC1690d r42) {
        this.f16598d = r12;
        this.f16599e = r22;
        this.f16600f = r32;
        super(2, r42);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        C1894n0 r02 = this.f16600f;
        return new C1889l(this.f16598d, this.f16599e, r02, r52);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C1889l) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r12) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r13 = this.f16597c;
        if (r13 == 0) goto L10;
        if (r13 != 1) goto L9;
        C1760m r03 = this.f16596b;
        kotlin.jvm.internal.u r14 = this.f16595a;
        K2.h.R(r12);     // Catch: CancellationException -> L21
    L18:
        float r122 = r14.f12978a;
    L20:
        return new Float(r122);
    L17:
        r14.f12978a = ((Number) r03.b()).floatValue();
        goto L18
    L9:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L10:
        K2.h.R(r12);
        r122 = this.f16598d;
        if (Math.abs(r122) <= 1.0f) goto L20;
        r14 = new kotlin.jvm.internal.u();
        r14.f12978a = r122;
        kotlin.jvm.internal.u r42 = new kotlin.jvm.internal.u();
        C1760m r123 = AbstractC1751d.b(0.0f, r122);
        c5.p0 r7 = this.f16599e;     // Catch: CancellationException -> L16
        C1770x r9 = (C1770x) r7.f10032b;     // Catch: CancellationException -> L16
        B.r r10 = new B.r(r42, this.f16600f, r14, r7, 3);     // Catch: CancellationException -> L16
        this.f16595a = r14;     // Catch: CancellationException -> L16
        this.f16596b = r123;     // Catch: CancellationException -> L16
        this.f16597c = 1;     // Catch: CancellationException -> L16
        if (AbstractC1751d.e(r123, r9, false, r10, this) != r02) goto L18;
        return r02;
    L16:
        r03 = r123;
        goto L17
    }
}
