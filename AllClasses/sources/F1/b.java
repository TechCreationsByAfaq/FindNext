package F1;

import u5.AbstractC1783c;

/* loaded from: classes.dex */
public final class b extends AbstractC1783c {

    /* renamed from: a, reason: collision with root package name */
    public c f2237a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f2238b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c f2239c;

    /* renamed from: d, reason: collision with root package name */
    public int f2240d;

    public b(c r12, AbstractC1783c r22) {
        this.f2239c = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r22) {
        this.f2238b = r22;
        this.f2240d |= Integer.MIN_VALUE;
        return this.f2239c.a(null, this);
    }
}
