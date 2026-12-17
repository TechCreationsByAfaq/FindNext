package E0;

import t5.EnumC1740a;
import u5.AbstractC1783c;

/* loaded from: classes.dex */
public final class A extends AbstractC1783c {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f1698a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B f1699b;

    /* renamed from: c, reason: collision with root package name */
    public int f1700c;

    public A(B r12, AbstractC1783c r22) {
        this.f1699b = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r22) {
        this.f1698a = r22;
        this.f1700c |= Integer.MIN_VALUE;
        this.f1699b.L(null, this);
        return EnumC1740a.f15587a;
    }
}
