package E0;

import L5.InterfaceC0302j0;
import S.C0464d;
import S.C0489p0;
import S.C0492r0;
import S.C0494s0;
import android.view.View;
import androidx.lifecycle.InterfaceC0703t;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class x1 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f2140a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f2141b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.x f2142c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0494s0 f2143d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0703t f2144e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y1 f2145f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ View f2146l;

    public x1(kotlin.jvm.internal.x r12, C0494s0 r22, InterfaceC0703t r32, y1 r42, View r52, InterfaceC1690d r6) {
        this.f2142c = r12;
        this.f2143d = r22;
        this.f2144e = r32;
        this.f2145f = r42;
        this.f2146l = r52;
        super(2, r6);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r9, InterfaceC1690d r10) {
        y1 r42 = this.f2145f;
        View r52 = this.f2146l;
        x1 r7 = new x1(this.f2142c, this.f2143d, this.f2144e, r42, r52, r10);
        r7.f2141b = r9;
        return r7;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((x1) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r12) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r13 = this.f2140a;
        InterfaceC0703t r22 = this.f2144e;
        C1514n r32 = C1514n.f14137a;
        y1 r52 = this.f2145f;
        if (r13 == 0) goto L12;
        if (r13 != 1) goto L11;
        InterfaceC0302j0 r03 = (InterfaceC0302j0) this.f2141b;
        K2.h.R(r12);     // Catch: Throwable -> L8
    L31:
        if (r03 == null) goto L33;
        r03.cancel(null);
    L33:
        r22.h().f(r52);
        return r32;
    L8:
        th = th;
    L38:
        if (r03 == null) goto L40;
        r03.cancel(null);
    L40:
        r22.h().f(r52);
        throw th;
    L11:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L12:
        K2.h.R(r12);
        L5.D r122 = (L5.D) this.f2141b;
        O0 r14 = (O0) this.f2142c.f12981a;     // Catch: Throwable -> L18
        if (r14 == null) goto L20;
        O5.P r7 = A1.a(this.f2146l.getContext().getApplicationContext());     // Catch: Throwable -> L18
        r14.f1917a.g(((Number) r7.getValue()).floatValue());     // Catch: Throwable -> L18
        L5.D0 r123 = L5.F.x(r122, null, new w1(r7, r14, null), 3);     // Catch: Throwable -> L18
    L44:
        C0494s0 r15 = this.f2143d;     // Catch: Throwable -> L36
        this.f2141b = r123;     // Catch: Throwable -> L36
        this.f2140a = 1;     // Catch: Throwable -> L36
        Object r16 = L5.F.G(r15.f6550a, new C0489p0(r15, new C0492r0(r15, null), C0464d.H(getContext()), null), this);     // Catch: Throwable -> L36
        if (r16 == r02) goto L25;
        r16 = r32;
    L25:
        if (r16 == r02) goto L28;
        r16 = r32;
    L28:
        if (r16 != r02) goto L30;
        return r02;
    L30:
        r03 = r123;
    L36:
        th = move-exception;
        r03 = r123;
        th = th;
        goto L38
    L20:
        r123 = null;
    L18:
        th = th;
        r03 = null;
        goto L38
    }
}
