package O;

import u5.AbstractC1783c;

/* loaded from: classes.dex */
public final class i extends AbstractC1783c {

    /* renamed from: a, reason: collision with root package name */
    public p f4400a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f4401b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p f4402c;

    /* renamed from: d, reason: collision with root package name */
    public int f4403d;

    public i(p r12, AbstractC1783c r22) {
        this.f4402c = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r22) {
        this.f4401b = r22;
        this.f4403d |= Integer.MIN_VALUE;
        return this.f4402c.a(this);
    }
}
