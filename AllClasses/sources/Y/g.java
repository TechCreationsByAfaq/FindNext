package y;

import u5.AbstractC1783c;

/* loaded from: classes.dex */
public final class g extends AbstractC1783c {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f17009a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f17010b;

    /* renamed from: c, reason: collision with root package name */
    public int f17011c;

    public g(h r12, AbstractC1783c r22) {
        this.f17010b = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r7) {
        this.f17009a = r7;
        this.f17011c |= Integer.MIN_VALUE;
        return h.b(this.f17010b, null, 0.0f, 0.0f, null, this);
    }
}
