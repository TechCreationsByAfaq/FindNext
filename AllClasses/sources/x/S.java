package x;

import u5.AbstractC1783c;

/* loaded from: classes.dex */
public final class S extends AbstractC1783c {

    /* renamed from: a, reason: collision with root package name */
    public T f16490a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f16491b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ T f16492c;

    /* renamed from: d, reason: collision with root package name */
    public int f16493d;

    public S(T r12, AbstractC1783c r22) {
        this.f16492c = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r22) {
        this.f16491b = r22;
        this.f16493d |= Integer.MIN_VALUE;
        return this.f16492c.c(this);
    }
}
