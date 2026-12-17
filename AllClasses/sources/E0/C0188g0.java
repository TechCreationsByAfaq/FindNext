package E0;

import android.view.View;
import e0.C1009t;
import java.util.concurrent.atomic.AtomicReference;
import s5.InterfaceC1696j;
import t5.EnumC1740a;
import u5.AbstractC1783c;

/* renamed from: E0.g0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0188g0 implements L5.D {

    /* renamed from: a, reason: collision with root package name */
    public final View f2042a;

    /* renamed from: b, reason: collision with root package name */
    public final S0.C f2043b;

    /* renamed from: c, reason: collision with root package name */
    public final L5.D f2044c;

    /* renamed from: d, reason: collision with root package name */
    public final AtomicReference f2045d;

    public C0188g0(View r12, S0.C r22, L5.D r32) {
        this.f2042a = r12;
        this.f2043b = r22;
        this.f2044c = r32;
        this.f2045d = new AtomicReference(null);
    }

    public final void a(I.B r6, AbstractC1783c r7) {
        if ((r7 instanceof C0182e0) == false) goto L7;
        C0182e0 r02 = (C0182e0) r7;
        int r12 = r02.f2037c;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f2037c = r12 - Integer.MIN_VALUE;
    L8:
        Object r72 = r02.f2035a;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r22 = r02.f2037c;
        if (r22 == 0) goto L14;
        if (r22 != 1) goto L12;
        K2.h.R(r72);
    L18:
        throw new I0.f();
    L12:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        K2.h.R(r72);
        AtomicReference r73 = this.f2045d;
        A.x0 r23 = new A.x0(6, r6, this);
        C0185f0 r62 = new C0185f0(this, null);
        r02.f2037c = 1;
        if (L5.F.h(new C1009t(r23, r73, r62, null), r02) != r13) goto L18;
        return;
    L7:
        r02 = new C0182e0(this, r7);
        goto L8
    }

    @Override // L5.D
    public final InterfaceC1696j d() {
        return this.f2044c.d();
    }
}
