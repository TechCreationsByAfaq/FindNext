package x;

import u5.AbstractC1783c;

/* renamed from: x.Q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1866Q extends AbstractC1783c {

    /* renamed from: a, reason: collision with root package name */
    public T f16478a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f16479b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ T f16480c;

    /* renamed from: d, reason: collision with root package name */
    public int f16481d;

    public C1866Q(T r12, AbstractC1783c r22) {
        this.f16480c = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r22) {
        this.f16479b = r22;
        this.f16481d |= Integer.MIN_VALUE;
        return this.f16480c.a(this);
    }
}
