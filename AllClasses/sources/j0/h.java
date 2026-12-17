package J0;

import u5.AbstractC1783c;

/* loaded from: classes.dex */
public final class h extends AbstractC1783c {

    /* renamed from: a, reason: collision with root package name */
    public i f3095a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f3096b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f3097c;

    /* renamed from: d, reason: collision with root package name */
    public int f3098d;

    public h(i r12, AbstractC1783c r22) {
        this.f3097c = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r22) {
        this.f3096b = r22;
        this.f3098d |= Integer.MIN_VALUE;
        return this.f3097c.b(0.0f, this);
    }
}
