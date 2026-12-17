package w;

import i0.C1180c;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1788h;
import v.AbstractC1818y;
import x.Q0;
import x0.C1927p;
import x0.EnumC1919h;
import x0.y;

/* renamed from: w.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1836d extends AbstractC1788h implements B5.e {

    /* renamed from: b, reason: collision with root package name */
    public int f16288b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f16289c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1180c f16290d;

    public C1836d(C1180c r12, InterfaceC1690d r22) {
        this.f16290d = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        C1836d r02 = new C1836d(this.f16290d, r42);
        r02.f16289c = r32;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C1836d) create((y) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r8) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f16288b;
        if (r12 == 0) goto L10;
        if (r12 == 1) goto L9;
        if (r12 != 2) goto L8;
        K2.h.R(r8);
    L16:
        C1927p r82 = (C1927p) r8;
        if (r82 == null) goto L20;
        r82.a();
    L20:
        return C1514n.f14137a;
    L8:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L9:
        y r13 = (y) this.f16289c;
        K2.h.R(r8);
    L13:
        C1927p r83 = (C1927p) r8;
        r83.a();
        C1180c r32 = this.f16290d;
        C1842j r42 = new C1842j(r83.f16750c);
        ((l) r32.f12478b).f16307a.setValue(r42);
        this.f16289c = null;
        this.f16288b = 2;
        r8 = Q0.d(r13, EnumC1919h.f16739b, this);
        if (r8 != r02) goto L16;
        return r02;
    L10:
        K2.h.R(r8);
        r13 = (y) this.f16289c;
        this.f16289c = r13;
        this.f16288b = 1;
        r8 = AbstractC1818y.a(r13, this);
        if (r8 != r02) goto L13;
        return r02;
    }
}
