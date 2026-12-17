package C;

import B.C0045n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1783c;
import x.C1894n0;
import x.InterfaceC1862M;

/* loaded from: classes.dex */
public final class U implements InterfaceC1862M {

    /* renamed from: a, reason: collision with root package name */
    public final y.h f789a;

    /* renamed from: b, reason: collision with root package name */
    public final C0102d f790b;

    public U(y.h r12, C0102d r22) {
        this.f789a = r12;
        this.f790b = r22;
    }

    @Override // x.InterfaceC1862M
    public final Object a(C1894n0 r52, float r6, InterfaceC1690d r7) {
        if ((r7 instanceof T) == false) goto L7;
        T r02 = (T) r7;
        int r12 = r02.f788c;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f788c = r12 - Integer.MIN_VALUE;
    L8:
        Object r72 = r02.f786a;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r22 = r02.f788c;
        if (r22 == 0) goto L14;
        if (r22 != 1) goto L13;
        K2.h.R(r72);
    L18:
        return new Float(((Number) r72).floatValue());
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        K2.h.R(r72);
        C0045n r73 = new C0045n(this, r52);
        r02.f788c = 1;
        r72 = this.f789a.d(r52, r6, r73, r02);
        if (r72 != r13) goto L18;
        return r13;
    L7:
        r02 = new T(this, (AbstractC1783c) r7);
        goto L8
    }
}
