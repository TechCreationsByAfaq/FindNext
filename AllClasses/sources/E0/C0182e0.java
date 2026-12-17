package E0;

import t5.EnumC1740a;
import u5.AbstractC1783c;

/* renamed from: E0.e0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0182e0 extends AbstractC1783c {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f2035a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0188g0 f2036b;

    /* renamed from: c, reason: collision with root package name */
    public int f2037c;

    public C0182e0(C0188g0 r12, AbstractC1783c r22) {
        this.f2036b = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r22) {
        this.f2035a = r22;
        this.f2037c |= Integer.MIN_VALUE;
        this.f2036b.a(null, this);
        return EnumC1740a.f15587a;
    }
}
