package J0;

import K0.r;
import k0.C1243c;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class e extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f3086a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ float f3087b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f3088c;

    public e(f r12, InterfaceC1690d r22) {
        this.f3088c = r12;
        super(2, r22);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        e r02 = new e(this.f3088c, r42);
        r02.f3087b = ((Number) r32).floatValue();
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        Float r13 = Float.valueOf(((Number) r12).floatValue());
        return ((e) create(r13, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r7) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f3086a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r7);
    L17:
        return new Float(C1243c.e(((C1243c) r7).f12873a));
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r7);
        float r72 = this.f3087b;
        f r13 = this.f3088c;
        K0.j r32 = r13.f3089a.f3377d;
        Object r33 = r32.f3366a.get(K0.i.f3346e);
        if (r33 != null) goto L11;
        r33 = null;
    L11:
        B5.e r34 = (B5.e) r33;
        if (r34 == null) goto L18;
        K0.h r14 = (K0.h) r13.f3089a.f3377d.e(r.f3415p);
        C1243c r73 = new C1243c(I2.b.j(0.0f, r72));
        this.f3086a = 1;
        r7 = r34.invoke(r73, this);
        if (r7 != r02) goto L17;
        return r02;
    L18:
        D5.b.Q("Required value was null.");
        throw null;
    }
}
